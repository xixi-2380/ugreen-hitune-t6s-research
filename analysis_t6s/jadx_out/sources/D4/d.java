package D4;

import C4.AbstractC0166a;
import C4.G;
import C4.RunnableC0170e;
import android.content.Context;
import android.graphics.SurfaceTexture;
import android.opengl.EGL14;
import android.os.Handler;
import android.view.Surface;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class d extends Surface {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static int f827d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static boolean f828e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f829a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c f830b;
    public boolean c;

    public d(c cVar, SurfaceTexture surfaceTexture, boolean z10) {
        super(surfaceTexture);
        this.f830b = cVar;
        this.f829a = z10;
    }

    public static int a(Context context) {
        String strEglQueryString;
        String strEglQueryString2;
        int i3 = G.f575a;
        if (i3 >= 24 && ((i3 >= 26 || !("samsung".equals(G.c) || "XT1650".equals(G.f577d))) && ((i3 >= 26 || context.getPackageManager().hasSystemFeature("android.hardware.vr.high_performance")) && (strEglQueryString = EGL14.eglQueryString(EGL14.eglGetDisplay(0), 12373)) != null && strEglQueryString.contains("EGL_EXT_protected_content")))) {
            return (i3 >= 17 && (strEglQueryString2 = EGL14.eglQueryString(EGL14.eglGetDisplay(0), 12373)) != null && strEglQueryString2.contains("EGL_KHR_surfaceless_context")) ? 1 : 2;
        }
        return 0;
    }

    public static synchronized boolean b(Context context) {
        try {
            if (!f828e) {
                f827d = a(context);
                f828e = true;
            }
        } catch (Throwable th) {
            throw th;
        }
        return f827d != 0;
    }

    public static d c(Context context, boolean z10) {
        boolean z11 = false;
        AbstractC0166a.i(!z10 || b(context));
        c cVar = new c("ExoPlayer:DummySurface");
        int i3 = z10 ? f827d : 0;
        cVar.start();
        Handler handler = new Handler(cVar.getLooper(), cVar);
        cVar.f824b = handler;
        cVar.f823a = new RunnableC0170e(handler);
        synchronized (cVar) {
            cVar.f824b.obtainMessage(1, i3, 0).sendToTarget();
            while (cVar.f826e == null && cVar.f825d == null && cVar.c == null) {
                try {
                    cVar.wait();
                } catch (InterruptedException unused) {
                    z11 = true;
                }
            }
        }
        if (z11) {
            Thread.currentThread().interrupt();
        }
        RuntimeException runtimeException = cVar.f825d;
        if (runtimeException != null) {
            throw runtimeException;
        }
        Error error = cVar.c;
        if (error != null) {
            throw error;
        }
        d dVar = cVar.f826e;
        dVar.getClass();
        return dVar;
    }

    @Override // android.view.Surface
    public final void release() {
        super.release();
        synchronized (this.f830b) {
            try {
                if (!this.c) {
                    c cVar = this.f830b;
                    cVar.f824b.getClass();
                    cVar.f824b.sendEmptyMessage(2);
                    this.c = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
