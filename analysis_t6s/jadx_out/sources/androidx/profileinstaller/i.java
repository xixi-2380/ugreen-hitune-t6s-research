package androidx.profileinstaller;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.AssetFileDescriptor;
import android.os.Build;
import java.io.File;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final androidx.concurrent.futures.h f13257a = new androidx.concurrent.futures.h();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Object f13258b = new Object();
    public static w2.c c = null;

    public static long a(Context context) {
        PackageManager packageManager = context.getApplicationContext().getPackageManager();
        return Build.VERSION.SDK_INT >= 33 ? g.a(packageManager, context).lastUpdateTime : packageManager.getPackageInfo(context.getPackageName(), 0).lastUpdateTime;
    }

    public static w2.c b() {
        w2.c cVar = new w2.c(11);
        c = cVar;
        androidx.concurrent.futures.h hVar = f13257a;
        hVar.getClass();
        if (androidx.concurrent.futures.g.f12563f.l(hVar, null, cVar)) {
            androidx.concurrent.futures.g.b(hVar);
        }
        return c;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x00f4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:109:0x00a8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:20:0x002c  */
    /* JADX WARN: Code duplicated, block: B:21:0x002e  */
    /* JADX WARN: Code duplicated, block: B:43:0x006f  */
    /* JADX WARN: Code duplicated, block: B:49:0x0092  */
    /* JADX WARN: Code duplicated, block: B:58:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:67:0x00c3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:68:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:69:0x00c8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:70:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:71:0x00cc A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:72:0x00ce  */
    public static void c(Context context, boolean z10) {
        int i3;
        boolean z11;
        int i10;
        File file;
        boolean z12;
        File file2;
        long length;
        boolean z13;
        File file3;
        h hVarA;
        h hVar;
        int i11;
        AssetFileDescriptor assetFileDescriptorOpenFd;
        if (z10 || c == null) {
            synchronized (f13258b) {
                if (z10) {
                    i3 = 0;
                    assetFileDescriptorOpenFd = context.getAssets().openFd("dexopt/baseline.prof");
                    if (assetFileDescriptorOpenFd.getLength() > 0) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    assetFileDescriptorOpenFd.close();
                    i10 = Build.VERSION.SDK_INT;
                    if (i10 >= 28) {
                        file = new File(new File("/data/misc/profiles/ref/", context.getPackageName()), "primary.prof");
                        long length2 = file.length();
                        if (file.exists()) {
                            z12 = false;
                        } else {
                            z12 = false;
                        }
                        file2 = new File(new File("/data/misc/profiles/cur/0/", context.getPackageName()), "primary.prof");
                        length = file2.length();
                        if (file2.exists()) {
                            z13 = false;
                        } else {
                            z13 = false;
                        }
                        long jA = a(context);
                        file3 = new File(context.getFilesDir(), "profileInstalled");
                        if (file3.exists()) {
                            hVarA = h.a(file3);
                        } else {
                            hVarA = null;
                        }
                        if (hVarA == null) {
                            if (!z11) {
                                i3 = 327680;
                            } else if (z12) {
                                i3 = 1;
                            } else if (z13) {
                                i3 = 2;
                            }
                        } else if (!z11) {
                            i3 = 327680;
                        } else if (z12) {
                            i3 = 1;
                        } else if (z13) {
                            i3 = 2;
                        }
                        if (z10) {
                            i3 = 2;
                        }
                        if (hVarA != null) {
                            i3 = 3;
                        }
                        hVar = new h(1, i3, jA, length);
                        if (hVarA != null) {
                            hVar.b(file3);
                        } else {
                            hVar.b(file3);
                        }
                        b();
                        return;
                    }
                    b();
                    return;
                }
                if (c != null) {
                    return;
                }
                i3 = 0;
                try {
                    assetFileDescriptorOpenFd = context.getAssets().openFd("dexopt/baseline.prof");
                    try {
                        if (assetFileDescriptorOpenFd.getLength() > 0) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        assetFileDescriptorOpenFd.close();
                    } catch (Throwable th) {
                        if (assetFileDescriptorOpenFd == null) {
                            throw th;
                        }
                        try {
                            assetFileDescriptorOpenFd.close();
                            throw th;
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                            throw th;
                        }
                    }
                } catch (IOException unused) {
                    z11 = false;
                }
                i10 = Build.VERSION.SDK_INT;
                if (i10 >= 28 && i10 != 30) {
                    file = new File(new File("/data/misc/profiles/ref/", context.getPackageName()), "primary.prof");
                    long length3 = file.length();
                    if (file.exists() || length3 <= 0) {
                        z12 = false;
                    } else {
                        z12 = true;
                    }
                    file2 = new File(new File("/data/misc/profiles/cur/0/", context.getPackageName()), "primary.prof");
                    length = file2.length();
                    if (file2.exists() || length <= 0) {
                        z13 = false;
                    } else {
                        z13 = true;
                    }
                    try {
                        long jA2 = a(context);
                        file3 = new File(context.getFilesDir(), "profileInstalled");
                        if (file3.exists()) {
                            try {
                                hVarA = h.a(file3);
                            } catch (IOException unused2) {
                                b();
                                return;
                            }
                        } else {
                            hVarA = null;
                        }
                        if (hVarA == null && hVarA.c == jA2 && (i11 = hVarA.f13255b) != 2) {
                            i3 = i11;
                        } else if (!z11) {
                            i3 = 327680;
                        } else if (z12) {
                            i3 = 1;
                        } else if (z13) {
                            i3 = 2;
                        }
                        if (z10 && z13 && i3 != 1) {
                            i3 = 2;
                        }
                        if (hVarA != null && hVarA.f13255b == 2 && i3 == 1 && length3 < hVarA.f13256d) {
                            i3 = 3;
                        }
                        hVar = new h(1, i3, jA2, length);
                        if (hVarA != null || !hVarA.equals(hVar)) {
                            try {
                                hVar.b(file3);
                            } catch (IOException unused3) {
                            }
                        }
                        b();
                        return;
                    } catch (PackageManager.NameNotFoundException unused4) {
                        b();
                        return;
                    }
                }
                b();
                return;
                throw th;
            }
        }
    }
}
