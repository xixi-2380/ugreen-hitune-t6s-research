package com.facebook.soloader;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashSet;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class j extends y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20432a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f20433b;

    /* JADX WARN: Code duplicated, block: B:6:0x004a  */
    public j(l lVar, l lVar2) throws IOException {
        File file;
        File file2;
        File file3 = new File("/data/local/tmp/exopackage/" + lVar.f20445d.getPackageName() + "/native-libs/");
        ArrayList arrayList = new ArrayList();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        String[] supportedAbis = SysUtil$MarshmallowSysdeps.getSupportedAbis();
        int length = supportedAbis.length;
        int i3 = 0;
        int i10 = 0;
        while (i10 < length) {
            String str = supportedAbis[i10];
            File file4 = new File(file3, str);
            if (file4.isDirectory()) {
                linkedHashSet.add(str);
                File file5 = new File(file4, "metadata.txt");
                if (file5.isFile()) {
                    FileReader fileReader = new FileReader(file5);
                    try {
                        BufferedReader bufferedReader = new BufferedReader(fileReader);
                        while (true) {
                            try {
                                String line = bufferedReader.readLine();
                                if (line == null) {
                                    file = file3;
                                    bufferedReader.close();
                                    fileReader.close();
                                    break;
                                }
                                if (line.length() != 0) {
                                    int iIndexOf = line.indexOf(32);
                                    if (iIndexOf == -1) {
                                        throw new RuntimeException("illegal line in exopackage metadata: [" + line + "]");
                                    }
                                    String str2 = line.substring(i3, iIndexOf) + ".so";
                                    int size = arrayList.size();
                                    while (true) {
                                        if (i3 >= size) {
                                            file2 = file3;
                                            String strSubstring = line.substring(iIndexOf + 1);
                                            arrayList.add(new k(str2, strSubstring.substring(strSubstring.indexOf(45), strSubstring.indexOf(".so")), new File(file4, strSubstring)));
                                            break;
                                        } else {
                                            file2 = file3;
                                            if (((k) arrayList.get(i3)).f20443a.equals(str2)) {
                                                break;
                                            }
                                            i3++;
                                            file3 = file2;
                                        }
                                    }
                                    file3 = file2;
                                    i3 = 0;
                                }
                            } catch (Throwable th) {
                                try {
                                    bufferedReader.close();
                                    throw th;
                                } catch (Throwable th2) {
                                    th.addSuppressed(th2);
                                    throw th;
                                }
                            }
                            try {
                                fileReader.close();
                                throw th;
                            } catch (Throwable th3) {
                                th.addSuppressed(th3);
                                throw th;
                            }
                        }
                    } catch (Throwable th4) {
                        fileReader.close();
                        throw th4;
                    }
                }
                file = file3;
            } else {
                file = file3;
            }
            i10++;
            file3 = file;
            i3 = 0;
        }
        this.f20433b = (k[]) arrayList.toArray(new k[arrayList.size()]);
    }

    @Override // com.facebook.soloader.y
    public final x[] c() {
        switch (this.f20432a) {
            case 0:
                return (k[]) this.f20433b;
            default:
                ArrayList arrayList = new ArrayList();
                for (p pVar : ((b) this.f20433b).f20417e) {
                    pVar.getClass();
                    o oVar = new o(pVar, pVar);
                    try {
                        n[] nVarArrL = oVar.f20435a;
                        if (nVarArrL == null) {
                            nVarArrL = oVar.l();
                            oVar.f20435a = nVarArrL;
                        }
                        arrayList.addAll(Arrays.asList(nVarArrL));
                        oVar.close();
                    } catch (Throwable th) {
                        try {
                            oVar.close();
                            break;
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                        throw th;
                    }
                }
                return (x[]) arrayList.toArray(new x[arrayList.size()]);
        }
    }

    @Override // com.facebook.soloader.y
    public final void d(File file) throws IOException {
        switch (this.f20432a) {
            case 0:
                byte[] bArr = new byte[32768];
                for (k kVar : (k[]) this.f20433b) {
                    FileInputStream fileInputStream = new FileInputStream(kVar.c);
                    try {
                        q qVar = new q(kVar, fileInputStream);
                        fileInputStream = null;
                        try {
                            y.a(qVar, bArr, file);
                            qVar.close();
                        } catch (Throwable th) {
                            try {
                                qVar.close();
                                break;
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                            }
                            throw th;
                        }
                    } catch (Throwable th3) {
                        if (fileInputStream != null) {
                            fileInputStream.close();
                        }
                        throw th3;
                    }
                }
                return;
            default:
                for (p pVar : ((b) this.f20433b).f20417e) {
                    pVar.getClass();
                    o oVar = new o(pVar, pVar);
                    try {
                        oVar.d(file);
                        oVar.close();
                    } catch (Throwable th4) {
                        try {
                            oVar.close();
                            break;
                        } catch (Throwable th5) {
                            th4.addSuppressed(th5);
                        }
                        throw th4;
                    }
                }
                return;
        }
    }

    public j(b bVar) {
        this.f20433b = bVar;
    }
}
