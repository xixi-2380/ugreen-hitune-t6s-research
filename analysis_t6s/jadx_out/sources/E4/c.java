package E4;

import C4.D;
import Z1.n;
import Z1.o;
import Z1.p;
import android.opengl.Matrix;
import android.os.AsyncTask;
import android.util.Log;
import com.quick.qt.analytics.pro.az;
import com.ugreen.qrcode.CaptureActivity;
import java.io.File;
import java.util.concurrent.RejectedExecutionException;
import okio.Path;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ int f1244e = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f1245a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f1246b;
    public final Object c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f1247d;

    public c() {
        this.f1246b = new float[16];
        this.c = new float[16];
        this.f1247d = new D(0);
    }

    public static void d(float[] fArr, float[] fArr2) {
        Matrix.setIdentityM(fArr, 0);
        float f10 = fArr2[10];
        float f11 = fArr2[8];
        float fSqrt = (float) Math.sqrt((f11 * f11) + (f10 * f10));
        float f12 = fArr2[10] / fSqrt;
        fArr[0] = f12;
        float f13 = fArr2[8];
        fArr[2] = f13 / fSqrt;
        fArr[8] = (-f13) / fSqrt;
        fArr[10] = f12;
    }

    public void a() {
        L1.d.a((L1.d) this.f1247d, this, false);
    }

    public synchronized void b() {
        N9.a aVar = (N9.a) this.f1247d;
        if (aVar != null) {
            aVar.cancel(true);
            this.f1247d = null;
        }
    }

    public void c(boolean z10) {
        coil.disk.f fVar = (coil.disk.f) this.f1247d;
        synchronized (fVar) {
            try {
                if (this.f1245a) {
                    throw new IllegalStateException("editor is closed");
                }
                if (kotlin.jvm.internal.h.b(((coil.disk.c) this.f1246b).f14258g, this)) {
                    coil.disk.f.a(fVar, this, z10);
                }
                this.f1245a = true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public Path e(int i3) {
        Path path;
        coil.disk.f fVar = (coil.disk.f) this.f1247d;
        synchronized (fVar) {
            if (this.f1245a) {
                throw new IllegalStateException("editor is closed");
            }
            ((boolean[]) this.c)[i3] = true;
            Object obj = ((coil.disk.c) this.f1246b).f14255d.get(i3);
            coil.disk.e eVar = fVar.f14276p;
            Path path2 = (Path) obj;
            if (!eVar.exists(path2)) {
                coil.util.k.a(eVar.sink(path2));
            }
            path = (Path) obj;
        }
        return path;
    }

    public File f() {
        File file;
        synchronized (((L1.d) this.f1247d)) {
            try {
                L1.c cVar = (L1.c) this.f1246b;
                if (cVar.f3151f != this) {
                    throw new IllegalStateException();
                }
                if (!cVar.f3150e) {
                    ((boolean[]) this.c)[0] = true;
                }
                file = cVar.f3149d[0];
                ((L1.d) this.f1247d).f3153a.mkdirs();
            } catch (Throwable th) {
                throw th;
            }
        }
        return file;
    }

    public int[] g() {
        synchronized (this) {
            try {
                if (!this.f1245a) {
                    return null;
                }
                long[] jArr = (long[]) this.f1246b;
                int length = jArr.length;
                int i3 = 0;
                int i10 = 0;
                while (i3 < length) {
                    int i11 = i10 + 1;
                    int i12 = 1;
                    boolean z10 = jArr[i3] > 0;
                    boolean[] zArr = (boolean[]) this.c;
                    if (z10 != zArr[i10]) {
                        int[] iArr = (int[]) this.f1247d;
                        if (!z10) {
                            i12 = 2;
                        }
                        iArr[i10] = i12;
                    } else {
                        ((int[]) this.f1247d)[i10] = 0;
                    }
                    zArr[i10] = z10;
                    i3++;
                    i10 = i11;
                }
                this.f1245a = false;
                return (int[]) ((int[]) this.f1247d).clone();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public synchronized void h() {
        b();
        N9.a aVar = new N9.a(this, 1);
        this.f1247d = aVar;
        try {
            aVar.executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new Object[0]);
        } catch (RejectedExecutionException unused) {
            Log.w(az.aF, "Couldn't schedule inactivity task; ignoring");
        }
    }

    public c(p pVar) {
        pVar.getClass();
        this.f1246b = new com.facebook.imagepipeline.cache.g(6);
        this.c = (com.facebook.datasource.e) pVar.c;
        this.f1247d = (p206q2.a) pVar.f6473d;
        this.f1245a = pVar.f6472b;
    }

    public c(CaptureActivity captureActivity) {
        this.f1246b = captureActivity;
        this.c = new B6.a(this, 16);
        this.f1245a = false;
        h();
    }

    public c(com.bumptech.glide.load.engine.m mVar, n nVar) {
        this.f1247d = new o(this, 0);
        this.c = mVar;
        this.f1246b = nVar;
    }

    public c(int i3) {
        this.f1246b = new long[i3];
        this.c = new boolean[i3];
        this.f1247d = new int[i3];
    }

    public c(coil.disk.f fVar, coil.disk.c cVar) {
        this.f1247d = fVar;
        this.f1246b = cVar;
        this.c = new boolean[2];
    }

    public c(L1.d dVar, L1.c cVar) {
        this.f1247d = dVar;
        this.f1246b = cVar;
        this.c = cVar.f3150e ? null : new boolean[dVar.f3158g];
    }
}
