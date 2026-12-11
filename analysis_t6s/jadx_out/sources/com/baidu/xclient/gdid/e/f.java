package com.baidu.xclient.gdid.e;

import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.egl.EGLContext;
import javax.microedition.khronos.egl.EGLDisplay;
import javax.microedition.khronos.egl.EGLSurface;
import javax.microedition.khronos.opengles.GL10;

/* JADX INFO: loaded from: classes.dex */
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public EGL10 f19222a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public EGLDisplay f19223b;
    public EGLConfig c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public EGLSurface f19224d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public EGLContext f19225e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public GL10 f19226f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Object f19228h;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f19227g = 1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f19229i = 8;
    public int j = 8;
    public int k = 8;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f19230l = 8;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f19231m = 16;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f19232n = 4;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public EGLContext f19233o = EGL10.EGL_NO_CONTEXT;

    public final EGLSurface a(int[] iArr) {
        int i3 = this.f19227g;
        if (i3 != 2) {
            return i3 != 3 ? this.f19222a.eglCreatePbufferSurface(this.f19223b, this.c, iArr) : this.f19222a.eglCreateWindowSurface(this.f19223b, this.c, this.f19228h, iArr);
        }
        return this.f19222a.eglCreatePixmapSurface(this.f19223b, this.c, this.f19228h, iArr);
    }

    public void b() {
        EGL10 egl10 = this.f19222a;
        EGLDisplay eGLDisplay = this.f19223b;
        EGLSurface eGLSurface = EGL10.EGL_NO_SURFACE;
        egl10.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, EGL10.EGL_NO_CONTEXT);
        this.f19222a.eglDestroySurface(this.f19223b, this.f19224d);
        this.f19222a.eglDestroyContext(this.f19223b, this.f19225e);
        this.f19222a.eglTerminate(this.f19223b);
    }

    public void a() {
        EGL10 egl10 = this.f19222a;
        EGLDisplay eGLDisplay = this.f19223b;
        EGLSurface eGLSurface = this.f19224d;
        egl10.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, this.f19225e);
        this.f19226f = (GL10) this.f19225e.getGL();
    }

    public boolean a(int i3, int i10) {
        int[] iArr = {12324, this.f19229i, 12323, this.j, 12322, this.k, 12321, this.f19230l, 12325, this.f19231m, 12352, this.f19232n, 12344};
        EGL10 egl10 = (EGL10) EGLContext.getEGL();
        this.f19222a = egl10;
        EGLDisplay eGLDisplayEglGetDisplay = egl10.eglGetDisplay(EGL10.EGL_DEFAULT_DISPLAY);
        this.f19223b = eGLDisplayEglGetDisplay;
        this.f19222a.eglInitialize(eGLDisplayEglGetDisplay, new int[2]);
        int[] iArr2 = new int[1];
        this.f19222a.eglChooseConfig(this.f19223b, iArr, null, 0, iArr2);
        int i11 = iArr2[0];
        if (i11 == 0) {
            return false;
        }
        EGLConfig[] eGLConfigArr = new EGLConfig[i11];
        this.f19222a.eglChooseConfig(this.f19223b, iArr, eGLConfigArr, i11, iArr2);
        this.c = eGLConfigArr[0];
        this.f19224d = a(new int[]{12375, i3, 12374, i10, 12344});
        this.f19225e = this.f19222a.eglCreateContext(this.f19223b, this.c, this.f19233o, new int[]{12440, 2, 12344});
        a();
        return true;
    }
}
