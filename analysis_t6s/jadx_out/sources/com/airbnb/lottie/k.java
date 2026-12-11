package com.airbnb.lottie;

import android.content.Context;
import android.util.Pair;
import com.airbnb.lottie.network.FileExtension;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.util.concurrent.Callable;
import java.util.zip.GZIPInputStream;
import java.util.zip.ZipInputStream;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class k implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f14617a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f14618b;
    public final /* synthetic */ String c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f14619d;

    public /* synthetic */ k(Context context, String str, String str2, int i3) {
        this.f14617a = i3;
        this.f14618b = context;
        this.c = str;
        this.f14619d = str2;
    }

    /* JADX WARN: Code duplicated, block: B:48:0x009e  */
    @Override // java.util.concurrent.Callable
    public final Object call() {
        j jVar;
        A a2;
        boolean z10;
        j jVar2;
        Pair pair;
        A aG;
        G1.b bVar;
        switch (this.f14617a) {
            case 0:
                Context context = this.f14618b;
                String str = this.c;
                String str2 = this.f14619d;
                G1.d dVar = AbstractC1027c.f14588b;
                if (dVar == null) {
                    synchronized (G1.d.class) {
                        try {
                            dVar = AbstractC1027c.f14588b;
                            if (dVar == null) {
                                Context applicationContext = context.getApplicationContext();
                                G1.b bVar2 = AbstractC1027c.c;
                                if (bVar2 == null) {
                                    synchronized (G1.b.class) {
                                        try {
                                            bVar = AbstractC1027c.c;
                                            if (bVar == null) {
                                                bVar = new G1.b(new D4.k(applicationContext, 11), 0);
                                                AbstractC1027c.c = bVar;
                                            }
                                        } catch (Throwable th) {
                                            throw th;
                                        }
                                        break;
                                    }
                                    bVar2 = bVar;
                                }
                                dVar = new G1.d(bVar2, new p192p2.c());
                                AbstractC1027c.f14588b = dVar;
                            }
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                }
                G1.d dVar2 = dVar;
                G1.a aVarF = null;
                if (str2 != null) {
                    try {
                        File fileF = ((G1.b) dVar2.f2105b).f(str);
                        if (fileF == null) {
                            pair = null;
                        } else {
                            FileInputStream fileInputStream = new FileInputStream(fileF);
                            FileExtension fileExtension = fileF.getAbsolutePath().endsWith(".zip") ? FileExtension.ZIP : fileF.getAbsolutePath().endsWith(".gz") ? FileExtension.GZIP : FileExtension.JSON;
                            fileF.getAbsolutePath();
                            I1.d.a();
                            pair = new Pair(fileExtension, fileInputStream);
                        }
                    } catch (FileNotFoundException unused) {
                    }
                    if (pair == null) {
                        jVar = null;
                    } else {
                        FileExtension fileExtension2 = (FileExtension) pair.first;
                        InputStream inputStream = (InputStream) pair.second;
                        int i3 = G1.c.f2103a[fileExtension2.ordinal()];
                        if (i3 == 1) {
                            aG = n.g(context, new ZipInputStream(inputStream), str2);
                        } else if (i3 != 2) {
                            aG = n.d(inputStream, str2);
                        } else {
                            try {
                                aG = n.d(new GZIPInputStream(inputStream), str2);
                            } catch (IOException e10) {
                                aG = new A(e10);
                            }
                        }
                        jVar = aG.f14563a;
                        if (jVar == null) {
                            jVar = null;
                        }
                    }
                    break;
                } else {
                    jVar = null;
                }
                if (jVar != null) {
                    a2 = new A(jVar);
                } else {
                    I1.d.a();
                    I1.d.a();
                    try {
                        try {
                            aVarF = p192p2.c.f(str);
                            HttpURLConnection httpURLConnection = aVarF.f2100a;
                            try {
                                z10 = httpURLConnection.getResponseCode() / 100 == 2;
                            } catch (IOException unused2) {
                            }
                            if (z10) {
                                a2 = dVar2.i(context, str, httpURLConnection.getInputStream(), httpURLConnection.getContentType(), str2);
                                j jVar3 = a2.f14563a;
                                I1.d.a();
                            } else {
                                a2 = new A(new IllegalArgumentException(aVarF.a()));
                            }
                        } catch (Exception e11) {
                            a2 = new A(e11);
                            if (0 != 0) {
                            }
                            if (str2 != null) {
                                C1.g.f548b.f549a.k(str2, jVar2);
                            }
                            return a2;
                        }
                        try {
                            aVarF.close();
                        } catch (IOException e12) {
                            I1.d.c("LottieFetchResult close failed ", e12);
                        }
                        break;
                    } catch (Throwable th3) {
                        if (0 == 0) {
                            throw th3;
                        }
                        try {
                            aVarF.close();
                            throw th3;
                        } catch (IOException e13) {
                            I1.d.c("LottieFetchResult close failed ", e13);
                            throw th3;
                        }
                    }
                }
                if (str2 != null && (jVar2 = a2.f14563a) != null) {
                    C1.g.f548b.f549a.k(str2, jVar2);
                }
                return a2;
            default:
                return n.b(this.f14618b, this.c, this.f14619d);
        }
    }
}
