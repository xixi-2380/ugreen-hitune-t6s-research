package com.baidu.platform.comapi.map;

import android.graphics.Bitmap;
import android.opengl.GLDebugHelper;
import android.opengl.GLException;
import android.util.Log;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import com.jieli.jl_bt_ota.constant.ErrorCode;
import java.io.Writer;
import java.lang.ref.WeakReference;
import java.nio.IntBuffer;
import java.util.ArrayList;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.egl.EGLContext;
import javax.microedition.khronos.egl.EGLDisplay;
import javax.microedition.khronos.egl.EGLSurface;
import javax.microedition.khronos.opengles.GL;
import javax.microedition.khronos.opengles.GL10;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
class f implements ag {
    private static final j c = new j();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private WeakReference<SurfaceView> f18872a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f18873b = 60;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final WeakReference<f> f18874d = new WeakReference<>(this);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private i f18875e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private ap f18876f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f18877g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private e f18878h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private InterfaceC0108f f18879i;
    private g j;
    private k k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f18880l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f18881m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f18882n;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public interface e {
        EGLConfig a(EGL10 egl10, EGLDisplay eGLDisplay);
    }

    /* JADX INFO: renamed from: com.baidu.platform.comapi.map.f$f, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public interface InterfaceC0108f {
        EGLContext a(EGL10 egl10, EGLDisplay eGLDisplay, EGLConfig eGLConfig);

        void a(EGL10 egl10, EGLDisplay eGLDisplay, EGLContext eGLContext);
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public interface g {
        EGLSurface a(EGL10 egl10, EGLDisplay eGLDisplay, EGLConfig eGLConfig, Object obj);

        void a(EGL10 egl10, EGLDisplay eGLDisplay, EGLSurface eGLSurface);
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class i extends Thread {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f18899a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f18900b;
        private boolean c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f18901d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f18902e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f18903f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private boolean f18904g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private boolean f18905h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private boolean f18906i;
        private boolean j;
        private boolean k;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private boolean f18912q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private h f18916u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private WeakReference<f> f18917v;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private ArrayList<Runnable> f18913r = new ArrayList<>();

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private boolean f18914s = true;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private Runnable f18915t = null;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private int f18907l = 0;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private int f18908m = 0;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private boolean f18910o = true;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private int f18909n = 1;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private boolean f18911p = false;

        public i(WeakReference<f> weakReference) {
            this.f18917v = weakReference;
            setPriority(10);
        }

        private void i() {
            if (this.f18906i) {
                this.f18906i = false;
                this.f18916u.e();
            }
        }

        private void j() {
            if (this.f18905h) {
                this.f18916u.f();
                this.f18905h = false;
                f.c.b(this);
            }
        }

        /* JADX WARN: Code duplicated, block: B:194:0x026d A[EXC_TOP_SPLITTER, SYNTHETIC] */
        private void k() throws InterruptedException {
            boolean z10;
            int iE;
            boolean z11;
            i iVar = this;
            iVar.f18916u = new h(iVar.f18917v);
            iVar.f18905h = false;
            iVar.f18906i = false;
            iVar.f18911p = false;
            boolean z12 = false;
            boolean z13 = false;
            boolean z14 = false;
            boolean z15 = false;
            boolean z16 = false;
            boolean z17 = false;
            boolean z18 = false;
            boolean z19 = false;
            int i3 = 0;
            int i10 = 0;
            Runnable runnable = null;
            GL10 gl10 = null;
            while (true) {
                Runnable runnableRemove = null;
                while (true) {
                    try {
                        synchronized (com.baidu.platform.a.a.f18588a) {
                            while (true) {
                                if (iVar.f18899a) {
                                    synchronized (com.baidu.platform.a.a.f18588a) {
                                        iVar.i();
                                        iVar.j();
                                    }
                                    return;
                                }
                                if (!iVar.f18913r.isEmpty()) {
                                    runnableRemove = iVar.f18913r.remove(0);
                                    break;
                                }
                                boolean z20 = iVar.f18901d;
                                boolean z21 = iVar.c;
                                if (z20 != z21) {
                                    iVar.f18901d = z21;
                                    com.baidu.platform.a.a.f18588a.notifyAll();
                                } else {
                                    z21 = false;
                                }
                                if (iVar.k) {
                                    iVar.i();
                                    iVar.j();
                                    iVar.k = false;
                                    z14 = true;
                                }
                                if (z12) {
                                    iVar.i();
                                    iVar.j();
                                    z12 = false;
                                }
                                if (z21 && iVar.f18906i) {
                                    iVar.i();
                                }
                                if (z21 && iVar.f18905h) {
                                    f fVar = iVar.f18917v.get();
                                    if (!(fVar == null ? false : fVar.f18882n)) {
                                        iVar.j();
                                    }
                                }
                                if (!iVar.f18902e && !iVar.f18904g) {
                                    if (iVar.f18906i) {
                                        iVar.i();
                                    }
                                    iVar.f18904g = true;
                                    iVar.f18903f = false;
                                    com.baidu.platform.a.a.f18588a.notifyAll();
                                }
                                if (iVar.f18902e && iVar.f18904g) {
                                    iVar.f18904g = false;
                                    com.baidu.platform.a.a.f18588a.notifyAll();
                                }
                                if (z13) {
                                    iVar.f18911p = false;
                                    iVar.f18912q = true;
                                    com.baidu.platform.a.a.f18588a.notifyAll();
                                    z13 = false;
                                }
                                Runnable runnable2 = iVar.f18915t;
                                if (runnable2 != null) {
                                    iVar.f18915t = null;
                                    runnable = runnable2;
                                }
                                if (iVar.l()) {
                                    if (!iVar.f18905h) {
                                        if (z14) {
                                            z14 = false;
                                        } else {
                                            try {
                                                iVar.f18916u.a();
                                                iVar.f18905h = true;
                                                com.baidu.platform.a.a.f18588a.notifyAll();
                                                z15 = true;
                                            } catch (RuntimeException e10) {
                                                f.c.b(iVar);
                                                throw e10;
                                            }
                                        }
                                    }
                                    if (iVar.f18905h && !iVar.f18906i) {
                                        iVar.f18906i = true;
                                        z16 = true;
                                        z17 = true;
                                        z18 = true;
                                    }
                                    if (iVar.f18906i) {
                                        if (iVar.f18914s) {
                                            i3 = iVar.f18907l;
                                            i10 = iVar.f18908m;
                                            iVar.f18911p = true;
                                            iVar.f18914s = false;
                                            z16 = true;
                                            z18 = true;
                                        }
                                        iVar.f18910o = false;
                                        com.baidu.platform.a.a.f18588a.notifyAll();
                                        if (!iVar.f18911p) {
                                            break;
                                        }
                                        z19 = true;
                                        break;
                                    }
                                } else if (runnable != null) {
                                    Log.w("GLRenderControl", "Warning, !readyToDraw() but waiting for draw finished! Early reporting draw finished.");
                                    runnable.run();
                                    runnable = null;
                                }
                                com.baidu.platform.a.a.f18588a.wait();
                                iVar = this;
                            }
                        }
                        if (runnableRemove != null) {
                            break;
                        }
                        if (z16) {
                            if (iVar.f18916u.b()) {
                                Object obj = com.baidu.platform.a.a.f18588a;
                                synchronized (obj) {
                                    iVar.j = true;
                                    obj.notifyAll();
                                }
                                z16 = false;
                            } else {
                                Object obj2 = com.baidu.platform.a.a.f18588a;
                                synchronized (obj2) {
                                    iVar.j = true;
                                    iVar.f18903f = true;
                                    obj2.notifyAll();
                                }
                            }
                            synchronized (com.baidu.platform.a.a.f18588a) {
                                i();
                                j();
                                throw th;
                            }
                        }
                        if (z17) {
                            gl10 = (GL10) iVar.f18916u.c();
                            z17 = false;
                        }
                        if (z15) {
                            f fVar2 = iVar.f18917v.get();
                            if (fVar2 != null) {
                                try {
                                    z10 = false;
                                    fVar2.f18876f.a(null, fVar2.c(), fVar2.d(), 0);
                                    Log.d("GLRenderControl", "mRenderer.onSurfaceCreated");
                                } catch (Throwable th) {
                                    Log.d("GLRenderControl", "mRenderer.onSurfaceCreated");
                                    throw th;
                                }
                            } else {
                                z10 = false;
                            }
                            z15 = z10;
                        } else {
                            z12 = z12;
                            z13 = z13;
                            z10 = false;
                        }
                        if (z18) {
                            f fVar3 = iVar.f18917v.get();
                            if (fVar3 != null) {
                                try {
                                    fVar3.f18876f.a(i3, i10);
                                    Log.d("GLRenderControl", "mRenderer.onSurfaceChanged");
                                } catch (Throwable th2) {
                                    Log.d("GLRenderControl", "mRenderer.onSurfaceChanged");
                                    throw th2;
                                }
                            }
                            z18 = z10;
                        }
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        f fVar4 = iVar.f18917v.get();
                        if (fVar4 != null) {
                            try {
                                fVar4.f18876f.a(gl10);
                                if (runnable != null) {
                                    runnable.run();
                                    runnable = null;
                                }
                                iE = fVar4.e();
                            } catch (Throwable th3) {
                                throw th3;
                            }
                        } else {
                            iE = 60;
                        }
                        int iD = iVar.f18916u.d();
                        if (iD == 12288) {
                            z11 = true;
                        } else if (iD != 12302) {
                            h.a("GLThread", "eglSwapBuffers", iD);
                            Object obj3 = com.baidu.platform.a.a.f18588a;
                            synchronized (obj3) {
                                z11 = true;
                                iVar.f18903f = true;
                                obj3.notifyAll();
                            }
                        } else {
                            z11 = true;
                            z12 = true;
                        }
                        if (z19) {
                            z13 = z11;
                            z19 = false;
                        } else {
                            z13 = z13;
                        }
                        long jCurrentTimeMillis2 = System.currentTimeMillis();
                        if (iE < 60 && iE > 0) {
                            long j = ((long) (1000 / iE)) - (jCurrentTimeMillis2 - jCurrentTimeMillis);
                            if (j > 1) {
                                Object obj4 = com.baidu.platform.a.a.f18588a;
                                synchronized (obj4) {
                                    obj4.wait(j);
                                }
                            }
                        }
                        iVar = this;
                        z12 = z12;
                    } catch (Throwable th4) {
                        synchronized (com.baidu.platform.a.a.f18588a) {
                            i();
                            j();
                            throw th4;
                        }
                    }
                }
                runnableRemove.run();
            }
        }

        private boolean l() {
            if (this.f18901d || !this.f18902e || this.f18903f || this.f18907l <= 0 || this.f18908m <= 0) {
                return false;
            }
            return this.f18910o || this.f18909n == 1;
        }

        public int b() {
            int i3;
            synchronized (com.baidu.platform.a.a.f18588a) {
                i3 = this.f18909n;
            }
            return i3;
        }

        public void c() {
            Object obj = com.baidu.platform.a.a.f18588a;
            synchronized (obj) {
                this.f18910o = true;
                obj.notifyAll();
            }
        }

        public void d() {
            Object obj = com.baidu.platform.a.a.f18588a;
            synchronized (obj) {
                this.f18902e = true;
                this.j = false;
                obj.notifyAll();
                while (this.f18904g && !this.j && !this.f18900b) {
                    try {
                        com.baidu.platform.a.a.f18588a.wait();
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                    }
                }
            }
        }

        public void e() {
            Object obj = com.baidu.platform.a.a.f18588a;
            synchronized (obj) {
                this.f18902e = false;
                obj.notifyAll();
                while (!this.f18904g && !this.f18900b) {
                    try {
                        com.baidu.platform.a.a.f18588a.wait();
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                    }
                }
            }
        }

        public void f() {
            Object obj = com.baidu.platform.a.a.f18588a;
            synchronized (obj) {
                this.c = true;
                obj.notifyAll();
                while (!this.f18900b && !this.f18901d) {
                    try {
                        com.baidu.platform.a.a.f18588a.wait();
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                    }
                }
            }
        }

        public void g() {
            Object obj = com.baidu.platform.a.a.f18588a;
            synchronized (obj) {
                this.c = false;
                this.f18910o = true;
                this.f18912q = false;
                obj.notifyAll();
                while (!this.f18900b && this.f18901d && !this.f18912q) {
                    try {
                        com.baidu.platform.a.a.f18588a.wait();
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                    }
                }
            }
        }

        public void h() {
            Object obj = com.baidu.platform.a.a.f18588a;
            synchronized (obj) {
                this.f18899a = true;
                obj.notifyAll();
                while (!this.f18900b) {
                    try {
                        com.baidu.platform.a.a.f18588a.wait();
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                    }
                }
            }
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            setName("GLThread " + getId());
            try {
                k();
            } catch (InterruptedException unused) {
            } finally {
                f.c.a(this);
            }
        }

        public boolean a() {
            return this.f18905h && this.f18906i && l();
        }

        public void a(int i3) {
            if (i3 >= 0 && i3 <= 1) {
                Object obj = com.baidu.platform.a.a.f18588a;
                synchronized (obj) {
                    this.f18909n = i3;
                    obj.notifyAll();
                }
                return;
            }
            throw new IllegalArgumentException("renderMode");
        }

        public void b(Runnable runnable) {
            if (runnable != null) {
                Object obj = com.baidu.platform.a.a.f18588a;
                synchronized (obj) {
                    this.f18913r.add(runnable);
                    obj.notifyAll();
                }
                return;
            }
            throw new IllegalArgumentException("r must not be null");
        }

        public void a(Runnable runnable) {
            Object obj = com.baidu.platform.a.a.f18588a;
            synchronized (obj) {
                try {
                    if (Thread.currentThread() == this) {
                        return;
                    }
                    this.f18911p = true;
                    this.f18910o = true;
                    this.f18912q = false;
                    this.f18915t = runnable;
                    obj.notifyAll();
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public void a(int i3, int i10) {
            Object obj = com.baidu.platform.a.a.f18588a;
            synchronized (obj) {
                try {
                    this.f18907l = i3;
                    this.f18908m = i10;
                    this.f18914s = true;
                    this.f18910o = true;
                    this.f18912q = false;
                    if (Thread.currentThread() == this) {
                        return;
                    }
                    obj.notifyAll();
                    while (!this.f18900b && !this.f18901d && !this.f18912q && a()) {
                        try {
                            com.baidu.platform.a.a.f18588a.wait();
                        } catch (InterruptedException unused) {
                            Thread.currentThread().interrupt();
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static String f18918a = "GLThreadManager";

        private j() {
        }

        public void a(i iVar) {
            Object obj = com.baidu.platform.a.a.f18588a;
            synchronized (obj) {
                iVar.f18900b = true;
                obj.notifyAll();
            }
        }

        public void b(i iVar) {
            com.baidu.platform.a.a.f18588a.notifyAll();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public interface k {
        GL a(GL gl);
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class l extends Writer {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private StringBuilder f18919a = new StringBuilder();

        private void a() {
            if (this.f18919a.length() > 0) {
                Log.v("GLSurfaceView26", this.f18919a.toString());
                StringBuilder sb2 = this.f18919a;
                sb2.delete(0, sb2.length());
            }
        }

        @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            a();
        }

        @Override // java.io.Writer, java.io.Flushable
        public void flush() {
            a();
        }

        @Override // java.io.Writer
        public void write(char[] cArr, int i3, int i10) {
            for (int i11 = 0; i11 < i10; i11++) {
                char c = cArr[i3 + i11];
                if (c == '\n') {
                    a();
                } else {
                    this.f18919a.append(c);
                }
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public class m extends b {
        public m(boolean z10) {
            super(8, 8, 8, 0, z10 ? 16 : 0, 0, 1, 4);
        }
    }

    public f(SurfaceView surfaceView) {
        this.f18872a = new WeakReference<>(surfaceView);
    }

    private void n() {
        if (this.f18875e != null) {
            throw new IllegalStateException("setRenderer has already been called for this instance.");
        }
    }

    public void finalize() throws Throwable {
        try {
            i iVar = this.f18875e;
            if (iVar != null) {
                iVar.h();
            }
        } finally {
            super.finalize();
        }
    }

    @Override // com.baidu.platform.comapi.map.ag
    public void i() {
        this.f18875e.f();
    }

    @Override // com.baidu.platform.comapi.map.ag
    public void j() {
        this.f18875e.g();
    }

    @Override // com.baidu.platform.comapi.map.ag
    public void k() {
        if (this.f18877g && this.f18876f != null) {
            i iVar = this.f18875e;
            int iB = iVar != null ? iVar.b() : 1;
            i iVar2 = new i(this.f18874d);
            this.f18875e = iVar2;
            if (iB != 1) {
                iVar2.a(iB);
            }
            this.f18875e.start();
        }
        this.f18877g = false;
    }

    @Override // com.baidu.platform.comapi.map.ag
    public void l() {
        i iVar = this.f18875e;
        if (iVar != null) {
            iVar.h();
        }
        this.f18877g = true;
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceChanged(SurfaceHolder surfaceHolder, int i3, int i10, int i11) {
        this.f18875e.a(i10, i11);
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceCreated(SurfaceHolder surfaceHolder) {
        this.f18875e.d();
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        this.f18875e.e();
    }

    @Override // android.view.SurfaceHolder.Callback2
    public void surfaceRedrawNeededAsync(SurfaceHolder surfaceHolder, Runnable runnable) {
        i iVar = this.f18875e;
        if (iVar != null) {
            iVar.a(runnable);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class d implements g {
        private d() {
        }

        @Override // com.baidu.platform.comapi.map.f.g
        public EGLSurface a(EGL10 egl10, EGLDisplay eGLDisplay, EGLConfig eGLConfig, Object obj) {
            try {
                return egl10.eglCreateWindowSurface(eGLDisplay, eGLConfig, obj, null);
            } catch (IllegalArgumentException e10) {
                Log.e("GLRenderControl", "eglCreateWindowSurface", e10);
                return null;
            }
        }

        @Override // com.baidu.platform.comapi.map.f.g
        public void a(EGL10 egl10, EGLDisplay eGLDisplay, EGLSurface eGLSurface) {
            egl10.eglDestroySurface(eGLDisplay, eGLSurface);
        }
    }

    public SurfaceHolder a() {
        SurfaceView surfaceView = this.f18872a.get();
        if (surfaceView != null) {
            return surfaceView.getHolder();
        }
        return null;
    }

    @Override // com.baidu.platform.comapi.map.ag
    public ah.a b() {
        return ah.a.OPENGL_ES;
    }

    public int c() {
        SurfaceView surfaceView = this.f18872a.get();
        if (surfaceView != null) {
            return surfaceView.getWidth();
        }
        return 0;
    }

    public int d() {
        SurfaceView surfaceView = this.f18872a.get();
        if (surfaceView != null) {
            return surfaceView.getHeight();
        }
        return 0;
    }

    @Override // com.baidu.platform.comapi.map.ag
    public int e() {
        return this.f18873b;
    }

    @Override // com.baidu.platform.comapi.map.ag
    public int f() {
        return this.f18880l;
    }

    @Override // com.baidu.platform.comapi.map.ag
    public int g() {
        return this.f18875e.b();
    }

    @Override // com.baidu.platform.comapi.map.ag
    public void h() {
        this.f18875e.c();
    }

    @Override // com.baidu.platform.comapi.map.ag
    public void b(int i3) {
        this.f18880l = i3;
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public class c implements InterfaceC0108f {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f18893b;

        private c() {
            this.f18893b = 12440;
        }

        @Override // com.baidu.platform.comapi.map.f.InterfaceC0108f
        public EGLContext a(EGL10 egl10, EGLDisplay eGLDisplay, EGLConfig eGLConfig) {
            int[] iArr = {this.f18893b, f.this.f18881m, 12344};
            if (f.this.f18881m == 0) {
                iArr = null;
            }
            return egl10.eglCreateContext(eGLDisplay, eGLConfig, EGL10.EGL_NO_CONTEXT, iArr);
        }

        @Override // com.baidu.platform.comapi.map.f.InterfaceC0108f
        public void a(EGL10 egl10, EGLDisplay eGLDisplay, EGLContext eGLContext) {
            if (egl10.eglDestroyContext(eGLDisplay, eGLContext)) {
                return;
            }
            Log.e("DefaultContextFactory", "display:" + eGLDisplay + " context: " + eGLContext);
            h.a("eglDestroyContex", egl10.eglGetError());
        }
    }

    @Override // com.baidu.platform.comapi.map.ag
    public void a(int i3) {
        if (i3 <= 0) {
            return;
        }
        if (i3 > 60) {
            i3 = 60;
        }
        this.f18873b = i3;
    }

    public void b(boolean z10) {
        a(new m(z10));
    }

    public void c(int i3) {
        n();
        this.f18881m = i3;
    }

    @Override // com.baidu.platform.comapi.map.ag
    public void d(int i3) {
        this.f18875e.a(i3);
    }

    public void a(boolean z10) {
        this.f18882n = z10;
    }

    @Override // com.baidu.platform.comapi.map.ag
    public void a(ap apVar) {
        n();
        if (this.f18878h == null) {
            this.f18878h = new m(true);
        }
        if (this.f18879i == null) {
            this.f18879i = new c();
        }
        if (this.j == null) {
            this.j = new d();
        }
        this.f18876f = apVar;
        i iVar = new i(this.f18874d);
        this.f18875e = iVar;
        iVar.start();
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public abstract class a implements e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        protected int[] f18883a;

        public a(int[] iArr) {
            this.f18883a = a(iArr);
        }

        @Override // com.baidu.platform.comapi.map.f.e
        public EGLConfig a(EGL10 egl10, EGLDisplay eGLDisplay) {
            int[] iArr = new int[1];
            if (!egl10.eglChooseConfig(eGLDisplay, this.f18883a, null, 0, iArr)) {
                throw new IllegalArgumentException("eglChooseConfig failed");
            }
            int i3 = iArr[0];
            if (i3 <= 0) {
                throw new IllegalArgumentException("No configs match configSpec");
            }
            EGLConfig[] eGLConfigArr = new EGLConfig[i3];
            if (!egl10.eglChooseConfig(eGLDisplay, this.f18883a, eGLConfigArr, i3, iArr)) {
                throw new IllegalArgumentException("eglChooseConfig#2 failed");
            }
            EGLConfig eGLConfigA = a(egl10, eGLDisplay, eGLConfigArr);
            if (eGLConfigA != null) {
                return eGLConfigA;
            }
            throw new IllegalArgumentException("No config chosen");
        }

        public abstract EGLConfig a(EGL10 egl10, EGLDisplay eGLDisplay, EGLConfig[] eGLConfigArr);

        private int[] a(int[] iArr) {
            if (f.this.f18881m != 2 && f.this.f18881m != 3) {
                return iArr;
            }
            if (f.this.f18881m == 3) {
                int length = iArr.length;
                int[] iArr2 = new int[length + 2];
                int i3 = length - 1;
                System.arraycopy(iArr, 0, iArr2, 0, i3);
                iArr2[i3] = 12352;
                iArr2[length] = 64;
                iArr2[length + 1] = 12344;
                return iArr2;
            }
            int length2 = iArr.length;
            int[] iArr3 = new int[length2 - 2];
            int i10 = length2 - 5;
            System.arraycopy(iArr, 0, iArr3, 0, i10);
            iArr3[i10] = 12352;
            iArr3[length2 - 4] = 4;
            iArr3[length2 - 3] = 12344;
            return iArr3;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public class b extends a {
        protected int c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        protected int f18885d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        protected int f18886e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        protected int f18887f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        protected int f18888g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        protected int f18889h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        protected int f18890i;
        protected int j;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private int[] f18891l;

        public b(int i3, int i10, int i11, int i12, int i13, int i14, int i15, int i16) {
            super(new int[]{12324, i3, 12323, i10, 12322, i11, 12321, i12, 12325, i13, 12326, i14, 12338, i15, 12337, i16, 12344});
            this.f18891l = new int[1];
            this.c = i3;
            this.f18885d = i10;
            this.f18886e = i11;
            this.f18887f = i12;
            this.f18888g = i13;
            this.f18889h = i14;
            this.f18890i = i15;
            this.j = i16;
        }

        @Override // com.baidu.platform.comapi.map.f.a
        public EGLConfig a(EGL10 egl10, EGLDisplay eGLDisplay, EGLConfig[] eGLConfigArr) {
            int length = eGLConfigArr.length;
            EGLConfig eGLConfig = null;
            int i3 = 0;
            while (i3 < length) {
                EGLConfig eGLConfig2 = eGLConfigArr[i3];
                EGL10 egl11 = egl10;
                EGLDisplay eGLDisplay2 = eGLDisplay;
                int iA = a(egl11, eGLDisplay2, eGLConfig2, 12325, 0);
                int iA2 = a(egl11, eGLDisplay2, eGLConfig2, 12326, 0);
                if (iA >= this.f18888g && iA2 >= this.f18889h) {
                    int iA3 = a(egl11, eGLDisplay2, eGLConfig2, 12324, 0);
                    int iA4 = a(egl11, eGLDisplay2, eGLConfig2, 12323, 0);
                    int iA5 = a(egl11, eGLDisplay2, eGLConfig2, 12322, 0);
                    int iA6 = a(egl11, eGLDisplay2, eGLConfig2, 12321, 0);
                    if (iA3 == this.c && iA4 == this.f18885d && iA5 == this.f18886e && iA6 == this.f18887f) {
                        if (eGLConfig == null) {
                            eGLConfig = eGLConfig2;
                        }
                        if (a(egl11, eGLDisplay2, eGLConfig2, 12337, 0) == this.j) {
                            return eGLConfig2;
                        }
                    }
                }
                i3++;
                egl10 = egl11;
                eGLDisplay = eGLDisplay2;
            }
            return eGLConfig;
        }

        private int a(EGL10 egl10, EGLDisplay eGLDisplay, EGLConfig eGLConfig, int i3, int i10) {
            return egl10.eglGetConfigAttrib(eGLDisplay, eGLConfig, i3, this.f18891l) ? this.f18891l[0] : i10;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        EGL10 f18894a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        EGLDisplay f18895b;
        EGLSurface c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        EGLConfig f18896d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        EGLContext f18897e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private WeakReference<f> f18898f;

        public h(WeakReference<f> weakReference) {
            this.f18898f = weakReference;
        }

        private void g() {
            EGLSurface eGLSurface;
            EGLSurface eGLSurface2 = this.c;
            if (eGLSurface2 == null || eGLSurface2 == (eGLSurface = EGL10.EGL_NO_SURFACE)) {
                return;
            }
            this.f18894a.eglMakeCurrent(this.f18895b, eGLSurface, eGLSurface, EGL10.EGL_NO_CONTEXT);
            f fVar = this.f18898f.get();
            if (fVar != null) {
                fVar.j.a(this.f18894a, this.f18895b, this.c);
            }
            this.c = null;
        }

        public void a() {
            EGL10 egl10 = (EGL10) EGLContext.getEGL();
            this.f18894a = egl10;
            EGLDisplay eGLDisplayEglGetDisplay = egl10.eglGetDisplay(EGL10.EGL_DEFAULT_DISPLAY);
            this.f18895b = eGLDisplayEglGetDisplay;
            if (eGLDisplayEglGetDisplay == EGL10.EGL_NO_DISPLAY) {
                throw new RuntimeException("eglGetDisplay failed");
            }
            if (!this.f18894a.eglInitialize(eGLDisplayEglGetDisplay, new int[2])) {
                throw new RuntimeException("eglInitialize failed");
            }
            f fVar = this.f18898f.get();
            if (fVar == null) {
                this.f18896d = null;
                this.f18897e = null;
            } else {
                this.f18896d = fVar.f18878h.a(this.f18894a, this.f18895b);
                this.f18897e = fVar.f18879i.a(this.f18894a, this.f18895b, this.f18896d);
            }
            EGLContext eGLContext = this.f18897e;
            if (eGLContext == null || eGLContext == EGL10.EGL_NO_CONTEXT) {
                this.f18897e = null;
                a("createContext");
            }
            this.c = null;
        }

        public boolean b() {
            if (this.f18894a == null) {
                throw new RuntimeException("egl not initialized");
            }
            if (this.f18895b == null) {
                throw new RuntimeException("eglDisplay not initialized");
            }
            if (this.f18896d == null) {
                throw new RuntimeException("mEglConfig not initialized");
            }
            g();
            f fVar = this.f18898f.get();
            if (fVar != null) {
                this.c = fVar.j.a(this.f18894a, this.f18895b, this.f18896d, fVar.a());
            } else {
                this.c = null;
            }
            EGLSurface eGLSurface = this.c;
            if (eGLSurface == null || eGLSurface == EGL10.EGL_NO_SURFACE) {
                if (this.f18894a.eglGetError() == 12299) {
                    Log.e("EglHelper", "createWindowSurface returned EGL_BAD_NATIVE_WINDOW.");
                }
                return false;
            }
            if (this.f18894a.eglMakeCurrent(this.f18895b, eGLSurface, eGLSurface, this.f18897e)) {
                return true;
            }
            a("EGLHelper", "eglMakeCurrent", this.f18894a.eglGetError());
            return false;
        }

        public GL c() {
            GL gl = this.f18897e.getGL();
            f fVar = this.f18898f.get();
            if (fVar == null) {
                return gl;
            }
            if (fVar.k != null) {
                gl = fVar.k.a(gl);
            }
            if ((fVar.f18880l & 3) != 0) {
                return GLDebugHelper.wrap(gl, (fVar.f18880l & 1) == 0 ? 0 : 1, (fVar.f18880l & 2) != 0 ? new l() : null);
            }
            return gl;
        }

        public int d() {
            if (this.f18894a.eglSwapBuffers(this.f18895b, this.c)) {
                return 12288;
            }
            return this.f18894a.eglGetError();
        }

        public void e() {
            g();
        }

        public void f() {
            if (this.f18897e != null) {
                f fVar = this.f18898f.get();
                if (fVar != null) {
                    fVar.f18879i.a(this.f18894a, this.f18895b, this.f18897e);
                }
                this.f18897e = null;
            }
            EGLDisplay eGLDisplay = this.f18895b;
            if (eGLDisplay != null) {
                this.f18894a.eglTerminate(eGLDisplay);
                this.f18895b = null;
            }
        }

        private void a(String str) {
            a(str, this.f18894a.eglGetError());
        }

        public static void a(String str, int i3) {
            throw new RuntimeException(b(str, i3));
        }

        public static String b(String str, int i3) {
            StringBuilder sbR = D0.c.r(str, " failed: ");
            sbR.append(a(i3));
            return sbR.toString();
        }

        public static void a(String str, String str2, int i3) {
            Log.w(str, b(str2, i3));
        }

        private static String a(int i3) {
            switch (i3) {
                case 12288:
                    return "EGL_SUCCESS";
                case 12289:
                    return "EGL_NOT_INITIALIZED";
                case 12290:
                    return "EGL_BAD_ACCESS";
                case 12291:
                    return "EGL_BAD_ALLOC";
                case 12292:
                    return "EGL_BAD_ATTRIBUTE";
                case 12293:
                    return "EGL_BAD_CONFIG";
                case 12294:
                    return "EGL_BAD_CONTEXT";
                case ErrorCode.SUB_ERR_SEND_TIMEOUT /* 12295 */:
                    return "EGL_BAD_CURRENT_SURFACE";
                case ErrorCode.SUB_ERR_RESPONSE_BAD_STATUS /* 12296 */:
                    return "EGL_BAD_DISPLAY";
                case 12297:
                    return "EGL_BAD_MATCH";
                case ErrorCode.SUB_ERR_RESPONSE_BAD_RESULT /* 12298 */:
                    return "EGL_BAD_NATIVE_PIXMAP";
                case ErrorCode.SUB_ERR_WAITING_COMMAND_TIMEOUT /* 12299 */:
                    return "EGL_BAD_NATIVE_WINDOW";
                case 12300:
                    return "EGL_BAD_PARAMETER";
                case 12301:
                    return "EGL_BAD_SURFACE";
                case 12302:
                    return "EGL_CONTEXT_LOST";
                default:
                    return b(i3);
            }
        }

        private static String b(int i3) {
            return "0x" + Integer.toHexString(i3);
        }
    }

    public void a(InterfaceC0108f interfaceC0108f) {
        n();
        this.f18879i = interfaceC0108f;
    }

    public void a(e eVar) {
        n();
        this.f18878h = eVar;
    }

    public void a(int i3, int i10, int i11, int i12, int i13, int i14, int i15, int i16) {
        a(new b(i3, i10, i11, i12, i13, i14, i15, i16));
    }

    @Override // com.baidu.platform.comapi.map.ag
    public void a(Runnable runnable) {
        this.f18875e.b(runnable);
    }

    @Override // com.baidu.platform.comapi.map.ag
    public Bitmap a(int i3, int i10, int i11, int i12, Object obj, Bitmap.Config config) {
        return a(i3, i10, i11, i12, (GL10) obj, config);
    }

    private Bitmap a(int i3, int i10, int i11, int i12, GL10 gl10, Bitmap.Config config) {
        int i13 = i11 * i12;
        int[] iArr = new int[i13];
        int[] iArr2 = new int[i13];
        IntBuffer intBufferWrap = IntBuffer.wrap(iArr);
        intBufferWrap.position(0);
        try {
            gl10.glReadPixels(i3, i10, i11, i12, 6408, 5121, intBufferWrap);
            for (int i14 = 0; i14 < i12; i14++) {
                int i15 = i14 * i11;
                int i16 = ((i12 - i14) - 1) * i11;
                for (int i17 = 0; i17 < i11; i17++) {
                    int i18 = iArr[i15 + i17];
                    iArr2[i16 + i17] = (i18 & (-16711936)) | ((i18 << 16) & 16711680) | ((i18 >> 16) & 255);
                }
            }
            if (config == null) {
                return Bitmap.createBitmap(iArr2, i11, i12, Bitmap.Config.ARGB_8888);
            }
            return Bitmap.createBitmap(iArr2, i11, i12, config);
        } catch (GLException unused) {
            return null;
        } catch (OutOfMemoryError e10) {
            Log.e("OutOfMemoryError", " createBitmap cause OutOfMemoryError : " + e10.getMessage());
            return null;
        }
    }

    @Override // android.view.SurfaceHolder.Callback2
    @Deprecated
    public void surfaceRedrawNeeded(SurfaceHolder surfaceHolder) {
    }
}
