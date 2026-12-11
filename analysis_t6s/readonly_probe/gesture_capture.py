"""Capture a bounded, passive gesture window; all ADB operations are reads."""
from pathlib import Path
import json
import subprocess
import sys

root = Path(__file__).resolve().parent
adb = root.parent/'tools/platform-tools/adb.exe'
folder = root.parent/'device_capture/gesture'
folder.mkdir(exist_ok=True)
action, phase = sys.argv[1:]
if action not in ('begin', 'end') or phase not in ('phone', 'windows'):
    raise SystemExit('Usage: gesture_capture.py begin|end phone|windows')

def read(*args):
    result = subprocess.run([str(adb), *args], capture_output=True, check=True)
    return result.stdout

raw = read('exec-out','run-as','org.ugreenresearch.t6sreadonly','cat','files/capture.jsonl')
rows = [json.loads(x) for x in raw.splitlines() if x.strip()]
phone_time = int(read('shell','date','+%s').strip())*1000
media = read('shell','dumpsys','media_session').decode('utf8', 'replace')
state_lines = [line for line in media.splitlines()
               if 'PlaybackState' in line or 'Media button session is' in line]
marker_path = folder/f'{phase}-begin.json'
if action == 'begin':
    marker = {'phase':phase, 'begin_phone_time':phone_time, 'start_row':len(rows),
              'media_state_before':state_lines}
    marker_path.write_text(json.dumps(marker, ensure_ascii=False, indent=2),encoding='utf8')
    print(json.dumps({'phase':phase,'recording_started':True,'existing_rows':len(rows)}))
else:
    marker = json.loads(marker_path.read_text(encoding='utf8'))
    events = rows[marker['start_row']:]
    tags = ['AvrcpTargetService:V','AvrcpControllerService:V','AvrcpNativeInterface:V',
            'MediaSessionService:V','MediaSessionRecord:V','MediaSessionStack:V','*:S']
    logs = read('logcat','-d','-v','epoch','-t','2000',*tags).decode('utf8','replace')
    # Preserve only logs at or after this window; omit earlier media history.
    chosen=[]
    for line in logs.splitlines():
        try:
            if float(line.split()[0])*1000 >= marker['begin_phone_time']: chosen.append(line)
        except (ValueError,IndexError):
            pass
    (folder/f'{phase}-media-logcat.txt').write_text('\n'.join(chosen),encoding='utf8')
    report={**marker,'end_phone_time':phone_time,'events':events,'media_state_after':state_lines,
            'rx_chunks':sum(e['kind']=='rx' for e in events),
            'tx_commands': [bytes.fromhex(e['value'])[3] for e in events if e['kind']=='tx'],
            'media_log_lines':len(chosen)}
    (folder/f'{phase}-result.json').write_text(json.dumps(report,ensure_ascii=False,indent=2),encoding='utf8')
    print(json.dumps({k:report[k] for k in ['phase','rx_chunks','tx_commands','media_log_lines']}))
