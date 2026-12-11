package p139ka;

import android.os.Looper;
import java.io.FileInputStream;
import java.io.FileNotFoundException;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class b extends Thread {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final FileInputStream f33790e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final byte[] f33793h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f33794i;
    public final int j;
    public long k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public a f33795l;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f33787a = b.class.getSimpleName();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f33788b = 1;
    public final int c = 2;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f33789d = 10;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Object f33791f = new Object();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f33792g = true;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Ba.b f33796m = new Ba.b(this, Looper.getMainLooper(), 13);

    public b(String str, int i3) {
        this.j = i3;
        this.f33793h = new byte[i3];
        try {
            this.f33790e = new FileInputStream(str);
        } catch (FileNotFoundException e10) {
            e10.printStackTrace();
        }
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x0078 */
    @Override // java.lang.Thread, java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void run() throws java.io.IOException {
        /*
            r3 = this;
            super.run()
            java.io.FileInputStream r0 = r3.f33790e
            kotlin.jvm.internal.h.d(r0)
            long r1 = r3.k
            r0.skip(r1)
            Ba.b r0 = r3.f33796m
            int r1 = r3.c
            android.os.Message r0 = r0.obtainMessage(r1)
            java.lang.String r1 = "obtainMessage(...)"
            kotlin.jvm.internal.h.f(r0, r1)
            Ba.b r1 = r3.f33796m
            r1.sendMessage(r0)
        L1f:
            java.io.FileInputStream r0 = r3.f33790e     // Catch: java.io.IOException -> L63
            kotlin.jvm.internal.h.d(r0)     // Catch: java.io.IOException -> L63
            byte[] r1 = r3.f33793h     // Catch: java.io.IOException -> L63
            int r0 = r0.read(r1)     // Catch: java.io.IOException -> L63
            r1 = -1
            if (r0 == r1) goto L48
            r3.f33794i = r0     // Catch: java.io.IOException -> L63
            Ba.b r1 = r3.f33796m     // Catch: java.io.IOException -> L63
            int r2 = r3.f33788b     // Catch: java.io.IOException -> L63
            android.os.Message r1 = r1.obtainMessage(r2)     // Catch: java.io.IOException -> L63
            java.lang.String r2 = "obtainMessage(...)"
            kotlin.jvm.internal.h.f(r1, r2)     // Catch: java.io.IOException -> L63
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)     // Catch: java.io.IOException -> L63
            r1.obj = r0     // Catch: java.io.IOException -> L63
            Ba.b r0 = r3.f33796m     // Catch: java.io.IOException -> L63
            r0.sendMessage(r1)     // Catch: java.io.IOException -> L63
            goto L6b
        L48:
            Ba.b r0 = r3.f33796m     // Catch: java.io.IOException -> L63
            int r1 = r3.f33789d     // Catch: java.io.IOException -> L63
            android.os.Message r0 = r0.obtainMessage(r1)     // Catch: java.io.IOException -> L63
            java.lang.String r1 = "obtainMessage(...)"
            kotlin.jvm.internal.h.f(r0, r1)     // Catch: java.io.IOException -> L63
            Ba.b r1 = r3.f33796m     // Catch: java.io.IOException -> L63
            r1.sendMessage(r0)     // Catch: java.io.IOException -> L63
            java.io.FileInputStream r0 = r3.f33790e     // Catch: java.io.IOException -> L63
            kotlin.jvm.internal.h.d(r0)     // Catch: java.io.IOException -> L63
            r0.close()     // Catch: java.io.IOException -> L63
            goto L6b
        L63:
            java.io.FileInputStream r0 = r3.f33790e     // Catch: java.io.IOException -> L6b
            kotlin.jvm.internal.h.d(r0)     // Catch: java.io.IOException -> L6b
            r0.close()     // Catch: java.io.IOException -> L6b
        L6b:
            boolean r0 = r3.f33792g
            if (r0 == 0) goto L1f
            java.lang.Object r0 = r3.f33791f
            monitor-enter(r0)
            java.lang.Object r1 = r3.f33791f     // Catch: java.lang.Throwable -> L78 java.lang.InterruptedException -> L7a
            r1.wait()     // Catch: java.lang.Throwable -> L78 java.lang.InterruptedException -> L7a
            goto L7e
        L78:
            r1 = move-exception
            goto L80
        L7a:
            r1 = move-exception
            r1.printStackTrace()     // Catch: java.lang.Throwable -> L78
        L7e:
            monitor-exit(r0)
            goto L1f
        L80:
            monitor-exit(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: p139ka.b.run():void");
    }
}
