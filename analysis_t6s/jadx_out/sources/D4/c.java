package D4;

import C4.AbstractC0166a;
import C4.G;
import C4.RunnableC0170e;
import android.graphics.SurfaceTexture;
import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import com.google.android.exoplayer2.util.EGLSurfaceTexture$GlException;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class c extends HandlerThread implements Handler.Callback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public RunnableC0170e f823a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Handler f824b;
    public Error c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public RuntimeException f825d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public d f826e;

    public final void a(int i3) {
        EGLConfig eGLConfig;
        char c;
        int[] iArr;
        int[] iArr2;
        EGLSurface eGLSurfaceEglCreatePbufferSurface;
        this.f823a.getClass();
        RunnableC0170e runnableC0170e = this.f823a;
        int[] iArr3 = runnableC0170e.f594b;
        EGLDisplay eGLDisplayEglGetDisplay = EGL14.eglGetDisplay(0);
        if (eGLDisplayEglGetDisplay == null) {
            throw new EGLSurfaceTexture$GlException("eglGetDisplay failed");
        }
        int[] iArr4 = new int[2];
        if (!EGL14.eglInitialize(eGLDisplayEglGetDisplay, iArr4, 0, iArr4, 1)) {
            throw new EGLSurfaceTexture$GlException("eglInitialize failed");
        }
        runnableC0170e.c = eGLDisplayEglGetDisplay;
        EGLConfig[] eGLConfigArr = new EGLConfig[1];
        int[] iArr5 = new int[1];
        boolean zEglChooseConfig = EGL14.eglChooseConfig(eGLDisplayEglGetDisplay, RunnableC0170e.f592g, 0, eGLConfigArr, 0, 1, iArr5, 0);
        if (!zEglChooseConfig || iArr5[0] <= 0 || (eGLConfig = eGLConfigArr[0]) == null) {
            Object[] objArr = {Boolean.valueOf(zEglChooseConfig), Integer.valueOf(iArr5[0]), eGLConfigArr[0]};
            int i10 = G.f575a;
            throw new EGLSurfaceTexture$GlException(String.format(Locale.US, "eglChooseConfig failed: success=%b, numConfigs[0]=%d, configs[0]=%s", objArr));
        }
        EGLDisplay eGLDisplay = runnableC0170e.c;
        if (i3 == 0) {
            c = 4;
            iArr = new int[]{12440, 2, 12344};
        } else {
            c = 4;
            iArr = new int[]{12440, 2, 12992, 1, 12344};
        }
        EGLContext eGLContextEglCreateContext = EGL14.eglCreateContext(eGLDisplay, eGLConfig, EGL14.EGL_NO_CONTEXT, iArr, 0);
        if (eGLContextEglCreateContext == null) {
            throw new EGLSurfaceTexture$GlException("eglCreateContext failed");
        }
        runnableC0170e.f595d = eGLContextEglCreateContext;
        EGLDisplay eGLDisplay2 = runnableC0170e.c;
        if (i3 == 1) {
            eGLSurfaceEglCreatePbufferSurface = EGL14.EGL_NO_SURFACE;
        } else {
            if (i3 == 2) {
                iArr2 = new int[7];
                iArr2[0] = 12375;
                iArr2[1] = 1;
                iArr2[2] = 12374;
                iArr2[3] = 1;
                iArr2[c] = 12992;
                iArr2[5] = 1;
                iArr2[6] = 12344;
            } else {
                iArr2 = new int[5];
                iArr2[0] = 12375;
                iArr2[1] = 1;
                iArr2[2] = 12374;
                iArr2[3] = 1;
                iArr2[c] = 12344;
            }
            eGLSurfaceEglCreatePbufferSurface = EGL14.eglCreatePbufferSurface(eGLDisplay2, eGLConfig, iArr2, 0);
            if (eGLSurfaceEglCreatePbufferSurface == null) {
                throw new EGLSurfaceTexture$GlException("eglCreatePbufferSurface failed");
            }
        }
        if (!EGL14.eglMakeCurrent(eGLDisplay2, eGLSurfaceEglCreatePbufferSurface, eGLSurfaceEglCreatePbufferSurface, eGLContextEglCreateContext)) {
            throw new EGLSurfaceTexture$GlException("eglMakeCurrent failed");
        }
        runnableC0170e.f596e = eGLSurfaceEglCreatePbufferSurface;
        GLES20.glGenTextures(1, iArr3, 0);
        AbstractC0166a.g();
        SurfaceTexture surfaceTexture = new SurfaceTexture(iArr3[0]);
        runnableC0170e.f597f = surfaceTexture;
        surfaceTexture.setOnFrameAvailableListener(runnableC0170e);
        SurfaceTexture surfaceTexture2 = this.f823a.f597f;
        surfaceTexture2.getClass();
        this.f826e = new d(this, surfaceTexture2, i3 != 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void b() {
        this.f823a.getClass();
        RunnableC0170e runnableC0170e = this.f823a;
        runnableC0170e.f593a.removeCallbacks(runnableC0170e);
        try {
            SurfaceTexture surfaceTexture = runnableC0170e.f597f;
            if (surfaceTexture != null) {
                surfaceTexture.release();
                GLES20.glDeleteTextures(1, runnableC0170e.f594b, 0);
            }
        } finally {
            EGLDisplay eGLDisplay = runnableC0170e.c;
            if (eGLDisplay != null && !eGLDisplay.equals(EGL14.EGL_NO_DISPLAY)) {
                EGLDisplay eGLDisplay2 = runnableC0170e.c;
                EGLSurface eGLSurface = EGL14.EGL_NO_SURFACE;
                EGL14.eglMakeCurrent(eGLDisplay2, eGLSurface, eGLSurface, EGL14.EGL_NO_CONTEXT);
            }
            EGLSurface eGLSurface2 = runnableC0170e.f596e;
            if (eGLSurface2 != null && !eGLSurface2.equals(EGL14.EGL_NO_SURFACE)) {
                EGL14.eglDestroySurface(runnableC0170e.c, runnableC0170e.f596e);
            }
            EGLContext eGLContext = runnableC0170e.f595d;
            if (eGLContext != null) {
                EGL14.eglDestroyContext(runnableC0170e.c, eGLContext);
            }
            if (G.f575a >= 19) {
                EGL14.eglReleaseThread();
            }
            EGLDisplay eGLDisplay3 = runnableC0170e.c;
            if (eGLDisplay3 != null && !eGLDisplay3.equals(EGL14.EGL_NO_DISPLAY)) {
                EGL14.eglTerminate(runnableC0170e.c);
            }
            runnableC0170e.c = null;
            runnableC0170e.f595d = null;
            runnableC0170e.f596e = null;
            runnableC0170e.f597f = null;
        }
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        int i3 = message.what;
        try {
            if (i3 == 1) {
                try {
                    a(message.arg1);
                    synchronized (this) {
                        notify();
                    }
                    return true;
                } catch (Error e10) {
                    AbstractC0166a.l("DummySurface", "Failed to initialize dummy surface", e10);
                    this.c = e10;
                    synchronized (this) {
                        notify();
                    }
                } catch (RuntimeException e11) {
                    AbstractC0166a.l("DummySurface", "Failed to initialize dummy surface", e11);
                    this.f825d = e11;
                    synchronized (this) {
                        notify();
                    }
                }
            } else if (i3 == 2) {
                try {
                    b();
                    quit();
                    return true;
                } catch (Throwable th) {
                    try {
                        AbstractC0166a.l("DummySurface", "Failed to release dummy surface", th);
                        return true;
                    } finally {
                        quit();
                    }
                }
            }
            return true;
        } catch (Throwable th2) {
            synchronized (this) {
                notify();
                throw th2;
            }
        }
    }
}
