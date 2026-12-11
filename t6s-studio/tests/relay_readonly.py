"""Test loopback transport, stable session identity and invalid request rejection.
Never sends a valid play/pause request. No phone, audio or system settings change.
"""
import json, subprocess, tempfile, time, urllib.request, urllib.error, re
from pathlib import Path

script=Path(__file__).resolve().parents[1]/'windows/T6s-Relay.ps1'
statement="& ([scriptblock]::Create([IO.File]::ReadAllText('"+str(script).replace("'","''")+"'))) -Port 18766"
with tempfile.TemporaryDirectory(prefix='t6s-relay-test-') as folder:
    output=Path(folder)/'console.txt'
    with output.open('wb') as stream:
        process=subprocess.Popen([r'C:\Windows\System32\WindowsPowerShell\v1.0\powershell.exe','-NoProfile','-Command',statement],stdout=stream,stderr=subprocess.STDOUT,creationflags=subprocess.CREATE_NO_WINDOW)
        try:
            token=None
            for _ in range(80):
                log=output.read_text(errors='replace')
                found=re.search(r'Pairing code: ([a-f0-9]{32})',log)
                if found: token=found.group(1);break
                if process.poll() is not None: raise AssertionError('Relay failed to start: '+log)
                time.sleep(.1)
            assert token, 'Relay did not start'
            def request(path,code=200,body=None,authorized=True):
                headers={'X-T6s-Token':token} if authorized else {}
                data=json.dumps(body).encode() if body is not None else None
                req=urllib.request.Request('http://127.0.0.1:18766'+path,data=data,headers=headers)
                try: reply=urllib.request.urlopen(req,timeout=12)
                except urllib.error.HTTPError as e: reply=e
                assert reply.code==code,(reply.code,code)
                return json.load(reply)
            assert request('/status',403,authorized=False)['ok'] is False
            first=request('/status');second=request('/status')
            a={(s['name'],s['id']) for s in first['sessions']}
            b={(s['name'],s['id']) for s in second['sessions']}
            assert a==b,'Session identifiers changed across refresh'
            assert request('/control',400,{'id':'nonexistent','action':'play'})['ok'] is False
            if first['sessions']:
                assert request('/control',400,{'id':first['sessions'][0]['id'],'action':'toggle'})['ok'] is False
            assert request('/unknown',404)['ok'] is False
            assert first['protocol']==1 and first['transport']=='usb-loopback'
            print('Windows relay read-only tests passed; valid playback controls were not sent')
        finally:
            process.terminate();process.wait(timeout=10)
