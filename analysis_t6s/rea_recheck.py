"""Save REA evidence for the selected APK, using one local JADX session."""
import json
import os
import subprocess
import sys
from pathlib import Path


ROOT = Path(__file__).resolve().parent
TOOL = ROOT / 'tools' / 'rea'
OUTPUT = ROOT / 'rea_evidence'
METHODS = {
    'rcsp-eq': ('com.jieli.jl_rcsp.util.CommandBuilder', 'buildGetEqPresetAndEqValueCmd'),
    'rcsp-keys': ('com.jieli.jl_rcsp.util.CommandBuilder', 'buildGetADVInfoCmdWithAll'),
    'rcsp-target': ('com.jieli.jl_rcsp.impl.RcspOpImpl', 'switchConnectedDevice'),
    'spp-write': ('com.ugreen.webview.refactor.BluetoothController', 'writeBuffer'),
    'ota-check': ('com.ugreen.webview.refactor.OtaUpdateController', 'getOtaInfo'),
    'ota-file': ('com.ugreen.webview.refactor.OtaUpdateController', 'generateOtaFile'),
    'ota-rn-check': ('com.ugreen.rnmodule.ear.UGRNEarphoneOtaModule', 'checkUpdate'),
}


def main(apk):
    OUTPUT.mkdir(exist_ok=True)
    environment = os.environ.copy()
    environment.setdefault('JAVA_HOME', r'C:\Program Files (x86)\Android\openjdk\jdk-17.0.14')
    environment['REA_JADX_MCP_JAR'] = str(TOOL / 'jadx-headless-mcp-0.7.1-all.jar')
    modules = TOOL / 'node_modules'
    command = [modules / 'node-win-x64/bin/node.exe', modules / 'rea-agents/scripts/rea.mjs']
    with subprocess.Popen([*command, '--mcp'], env=environment, stdin=subprocess.PIPE,
                          stdout=subprocess.PIPE, encoding='utf-8') as process:
        sequence = 0

        def send(message):
            process.stdin.write(json.dumps({'jsonrpc': '2.0', **message}) + '\n')
            process.stdin.flush()

        def request(method, params):
            nonlocal sequence
            sequence += 1
            send({'id': sequence, 'method': method, 'params': params})
            for line in process.stdout:
                response = json.loads(line)
                if response.get('id') == sequence:
                    if 'error' in response:
                        raise RuntimeError(response['error'])
                    return response['result']
            raise RuntimeError('REA exited before answering ' + method)

        def collect(name, tool, arguments):
            result = request('tools/call', {'name': tool, 'arguments': {'path': apk, **arguments}})
            if result.get('isError'):
                raise RuntimeError(result.get('content'))
            evidence = result.get('structuredContent')
            if not evidence:
                evidence = json.loads(result['content'][0]['text'])
            if 'evidence_id' not in evidence:
                raise RuntimeError('Missing evidence ID for ' + name)
            if evidence['subject']['local_path'] != apk:
                raise RuntimeError('Unexpected source path for ' + name)
            (OUTPUT / (name + '.json')).write_text(json.dumps(evidence, ensure_ascii=False, indent=2), encoding='utf-8')
            print(name, evidence['evidence_id'], flush=True)

        try:
            request('initialize', {'protocolVersion': '2025-06-18', 'capabilities': {},
                                   'clientInfo': {'name': 't6s-rea-audit', 'version': '1'}})
            send({'method': 'notifications/initialized'})
            collect('package', 'inspect_android_package', {})
            collect('signature', 'inspect_apk_signature', {})
            for name, (class_name, method_name) in METHODS.items():
                collect(name, 'inspect_android_method', {'class_name': class_name, 'method_name': method_name})
        finally:
            process.stdin.close()
            try:
                process.wait(timeout=15)
            except subprocess.TimeoutExpired:
                process.terminate()
                process.wait()


if __name__ == '__main__':
    main(str(Path(sys.argv[1]).resolve(strict=True)))
