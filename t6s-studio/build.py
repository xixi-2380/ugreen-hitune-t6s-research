from pathlib import Path
import subprocess, zipfile, json, hashlib, os

root=Path(__file__).resolve().parent
java=Path(os.environ.get('T6S_JAVA_BIN',r'C:\Program Files (x86)\Android\openjdk\jdk-17.0.14\bin'))
sdk=root.parent/'analysis_t6s/tools/android-build'
tools=Path(os.environ.get('T6S_ANDROID_TOOLS',sdk/'android-15'))
platform=Path(os.environ.get('T6S_ANDROID_JAR',sdk/'android-35/android.jar'))
out=root/'build'
for p in (out,out/'tests',out/'classes',out/'dex',root/'dist'):p.mkdir(exist_ok=True)
def run(*args):
    subprocess.run([str(x) for x in args],cwd=root,check=True)

source=root/'app/src/main/java'
core=[source/'org/ugreenresearch/t6sstudio'/n for n in ('Protocol.java','DeviceState.java','StreamDecoder.java','MediaHandoff.java','RcspProbe.java')]
run(java/'javac.exe','-encoding','UTF-8','-d',out/'tests',*core,root/'tests/CoreTest.java')
run(java/'java.exe','-cp',out/'tests','CoreTest')
run('node','tests/model.test.js')
run('node','--check','app/assets/factory-eq.js')
run('node','--check','app/assets/app.js')
run(java/'javac.exe','-encoding','UTF-8','-source','8','-target','8','-cp',platform,
    '-d',out/'classes',*source.rglob('*.java'))
run(java/'java.exe','-cp',tools/'lib/d8.jar','com.android.tools.r8.D8',
    '--min-api','27','--lib',platform,'--output',out/'dex',*(out/'classes').rglob('*.class'))
unsigned=out/'unsigned.apk'
run(tools/'aapt2.exe','compile','--dir',root/'app/res','-o',out/'resources.zip')
run(tools/'aapt2.exe','link','-I',platform,'--manifest',root/'app/AndroidManifest.xml','-A',root/'app/assets','-o',unsigned,out/'resources.zip')
with zipfile.ZipFile(unsigned,'a') as archive:archive.write(out/'dex/classes.dex','classes.dex')
aligned=out/'aligned.apk'
run(tools/'zipalign.exe','-f','4',unsigned,aligned)
key=out/'studio.keystore'
if not key.exists():
    run(java/'keytool.exe','-genkeypair','-keystore',key,'-alias','studio',
        '-storepass','studio-local-build','-keypass','studio-local-build','-keyalg','RSA',
        '-keysize','2048','-validity','3650','-dname','CN=T6s Studio Local Build')
apk=root/'dist/T6s-Studio-0.2.10.apk'
run(java/'java.exe','-jar',tools/'lib/apksigner.jar','sign','--ks',key,
    '--ks-pass','pass:studio-local-build','--key-pass','pass:studio-local-build','--out',apk,aligned)
run(java/'java.exe','-jar',tools/'lib/apksigner.jar','verify','--verbose',apk)
info={'artifact':apk.name,'sha256':hashlib.sha256(apk.read_bytes()).hexdigest(),
      'size':apk.stat().st_size,'tested':['protocol CoreTest','profile model','JS syntax','APK signature'],
      'device_write_validation':'not performed; handset offline',
      'usb_handoff_device_validation':'not performed; Windows read-only API checked separately'}
(root/'dist/build-info.json').write_text(json.dumps(info,ensure_ascii=False,indent=2),encoding='utf8')
print(json.dumps(info,ensure_ascii=False,indent=2))
