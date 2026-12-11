from pathlib import Path
import subprocess
import zipfile

root = Path(__file__).resolve().parent
java_bin = Path(r'C:\Program Files (x86)\Android\openjdk\jdk-17.0.14\bin')
sdk = root.parent / 'tools' / 'android-build'
tools = sdk / 'android-15'
platform = sdk / 'android-35' / 'android.jar'
out = root / 'build'
classes = out / 'classes'
dex = out / 'dex'
for path in (out, classes, dex):
    path.mkdir(exist_ok=True)

def run(*args):
    subprocess.run([str(x) for x in args], check=True, cwd=root)

sources = list((root / 'src').rglob('*.java'))
run(java_bin/'javac.exe', '-encoding', 'UTF-8', '-source', '8', '-target', '8',
    '-cp', platform, '-d', classes, *sources, root/'ProtocolTest.java')
run(java_bin/'java.exe', '-cp', classes, 'ProtocolTest')
run(java_bin/'java.exe', '-cp', tools/'lib'/'d8.jar', 'com.android.tools.r8.D8',
    '--min-api', '24', '--lib', platform, '--output', dex,
    *list((classes/'org').rglob('*.class')))
raw = out/'unsigned.apk'
run(tools/'aapt2.exe', 'link', '-I', platform, '--manifest', root/'AndroidManifest.xml', '-o', raw)
with zipfile.ZipFile(raw, 'a') as archive:
    archive.write(dex/'classes.dex', 'classes.dex')
aligned = out/'aligned.apk'
run(tools/'zipalign.exe', '-f', '4', raw, aligned)
key = out/'diagnostic.keystore'
if not key.exists():
    run(java_bin/'keytool.exe', '-genkeypair', '-keystore', key,
        '-alias', 'diagnostic', '-storepass', 'readonly-test-key', '-keypass', 'readonly-test-key',
        '-keyalg', 'RSA', '-keysize', '2048', '-validity', '3650', '-dname', 'CN=T6sReadOnly')
apk = root/'T6s-ReadOnly-0.1.apk'
run(java_bin/'java.exe', '-jar', tools/'lib'/'apksigner.jar', 'sign', '--ks', key,
    '--ks-pass', 'pass:readonly-test-key', '--key-pass', 'pass:readonly-test-key', '--out', apk, aligned)
run(java_bin/'java.exe', '-jar', tools/'lib'/'apksigner.jar', 'verify', apk)
print('Built:', apk)
