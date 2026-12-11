package com.baidu.platform.comapi.map;

import android.graphics.Bitmap;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
class ar implements ag {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected boolean f18793b;
    private int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private a f18794d;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private WeakReference<SurfaceView> f18797g;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f18795e = true;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final WeakReference<ar> f18796f = new WeakReference<>(this);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected ap f18792a = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f18798h = 60;

    public ar(SurfaceView surfaceView) {
        this.f18797g = new WeakReference<>(surfaceView);
    }

    private void c() {
        if (this.f18794d != null) {
            throw new IllegalStateException("setRenderer has already been called for this instance.");
        }
    }

    @Override // com.baidu.platform.comapi.map.ag
    public Bitmap a(int i3, int i10, int i11, int i12, Object obj, Bitmap.Config config) {
        return null;
    }

    @Override // com.baidu.platform.comapi.map.ag
    public void d(int i3) {
        this.f18794d.a(i3);
    }

    @Override // com.baidu.platform.comapi.map.ag
    public int e() {
        return this.f18798h;
    }

    @Override // com.baidu.platform.comapi.map.ag
    public int f() {
        return this.c;
    }

    public void finalize() throws Throwable {
        try {
            a aVar = this.f18794d;
            if (aVar != null) {
                aVar.e();
            }
        } finally {
            super.finalize();
        }
    }

    @Override // com.baidu.platform.comapi.map.ag
    public int g() {
        return this.f18794d.a();
    }

    @Override // com.baidu.platform.comapi.map.ag
    public void h() {
        this.f18794d.b();
    }

    @Override // com.baidu.platform.comapi.map.ag
    public void i() {
        this.f18794d.c();
    }

    @Override // com.baidu.platform.comapi.map.ag
    public void j() {
        this.f18794d.d();
    }

    @Override // com.baidu.platform.comapi.map.ag
    public void k() {
        if (this.f18793b && this.f18792a != null) {
            a aVar = this.f18794d;
            int iA = aVar != null ? aVar.a() : 1;
            a aVar2 = new a(this.f18796f);
            this.f18794d = aVar2;
            if (iA != 1) {
                aVar2.a(iA);
            }
            this.f18794d.start();
        }
        this.f18793b = false;
    }

    @Override // com.baidu.platform.comapi.map.ag
    public void l() {
        a aVar = this.f18794d;
        if (aVar != null) {
            aVar.e();
        }
        this.f18793b = true;
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceChanged(SurfaceHolder surfaceHolder, int i3, int i10, int i11) {
        this.f18794d.a(surfaceHolder, i10, i11);
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceCreated(SurfaceHolder surfaceHolder) {
        this.f18794d.a(surfaceHolder);
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        this.f18794d.b(surfaceHolder);
    }

    @Override // android.view.SurfaceHolder.Callback2
    public void surfaceRedrawNeededAsync(SurfaceHolder surfaceHolder, Runnable runnable) {
        a aVar = this.f18794d;
        if (aVar != null) {
            aVar.a(runnable);
        }
    }

    @Override // com.baidu.platform.comapi.map.ag
    public ah.a b() {
        return ah.a.VULKAN;
    }

    @Override // com.baidu.platform.comapi.map.ag
    public void b(int i3) {
        this.c = i3;
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public class a extends Thread {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private WeakReference<ar> f18800b;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f18802e;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private boolean f18804g;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private ap f18808m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private SurfaceHolder f18809n;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private Runnable f18811p;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private long f18813r;
        private Object c = new Object();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f18803f = false;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private boolean f18805h = false;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private ArrayList<Runnable> f18810o = new ArrayList<>();

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private AtomicBoolean f18812q = new AtomicBoolean(false);

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f18801d = false;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private int f18806i = 0;
        private int j = 0;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private boolean f18807l = true;
        private int k = 1;

        public a(WeakReference<ar> weakReference) {
            this.f18813r = 0L;
            this.f18800b = weakReference;
            ar arVar = weakReference.get();
            this.f18808m = arVar.f18792a;
            SurfaceHolder surfaceHolderA = arVar.a();
            this.f18809n = surfaceHolderA;
            this.f18813r = VulkanDetect.getNativeWindow(surfaceHolderA.getSurface());
            setPriority(10);
        }

        /* JADX WARN: Code restructure failed: missing block: B:34:0x0068, code lost:
        
            r0 = r7.f18811p;
         */
        /* JADX WARN: Code restructure failed: missing block: B:35:0x006b, code lost:
        
            if (r0 == null) goto L39;
         */
        /* JADX WARN: Code restructure failed: missing block: B:36:0x006d, code lost:
        
            r7.f18811p = null;
         */
        /* JADX WARN: Code restructure failed: missing block: B:39:0x0072, code lost:
        
            r0 = null;
         */
        /* JADX WARN: Code restructure failed: missing block: B:40:0x0073, code lost:
        
            if (r1 <= 0) goto L77;
         */
        /* JADX WARN: Code restructure failed: missing block: B:41:0x0075, code lost:
        
            if (r2 <= 0) goto L78;
         */
        /* JADX WARN: Code restructure failed: missing block: B:42:0x0077, code lost:
        
            r1 = java.lang.System.currentTimeMillis();
            r7.f18808m.a(r7);
         */
        /* JADX WARN: Code restructure failed: missing block: B:43:0x0080, code lost:
        
            if (r0 == null) goto L45;
         */
        /* JADX WARN: Code restructure failed: missing block: B:44:0x0082, code lost:
        
            r0.run();
         */
        /* JADX WARN: Code restructure failed: missing block: B:45:0x0085, code lost:
        
            r0 = ((com.baidu.platform.comapi.map.ar) r7.f18799a.f18796f.get()).e();
            r3 = java.lang.System.currentTimeMillis();
         */
        /* JADX WARN: Code restructure failed: missing block: B:46:0x009b, code lost:
        
            if (r0 >= 60) goto L79;
         */
        /* JADX WARN: Code restructure failed: missing block: B:47:0x009d, code lost:
        
            if (r0 <= 0) goto L80;
         */
        /* JADX WARN: Code restructure failed: missing block: B:48:0x009f, code lost:
        
            r5 = ((long) (1000 / r0)) - (r3 - r1);
         */
        /* JADX WARN: Code restructure failed: missing block: B:49:0x00a9, code lost:
        
            if (r5 <= 1) goto L81;
         */
        /* JADX WARN: Code restructure failed: missing block: B:50:0x00ab, code lost:
        
            r0 = r7.c;
         */
        /* JADX WARN: Code restructure failed: missing block: B:51:0x00ad, code lost:
        
            monitor-enter(r0);
         */
        /* JADX WARN: Code restructure failed: missing block: B:52:0x00ae, code lost:
        
            r7.c.wait(r5);
         */
        /* JADX WARN: Code restructure failed: missing block: B:53:0x00b3, code lost:
        
            monitor-exit(r0);
         */
        /* JADX WARN: Code restructure failed: missing block: B:78:0x0000, code lost:
        
            continue;
         */
        /* JADX WARN: Code restructure failed: missing block: B:79:0x0000, code lost:
        
            continue;
         */
        /* JADX WARN: Code restructure failed: missing block: B:80:0x0000, code lost:
        
            continue;
         */
        /* JADX WARN: Code restructure failed: missing block: B:81:0x0000, code lost:
        
            continue;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        private void f() throws java.lang.InterruptedException {
            /*
                Method dump skipped, instruction units count: 203
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.baidu.platform.comapi.map.ar.a.f():void");
        }

        private boolean g() {
            if (this.f18801d) {
                return false;
            }
            return this.f18802e || !this.f18803f || ar.this.f18795e || this.f18806i <= 0 || this.j <= 0 || !(this.f18807l || this.k == 1);
        }

        private Runnable h() {
            synchronized (this) {
                try {
                    if (this.f18810o.size() <= 0) {
                        return null;
                    }
                    return this.f18810o.remove(0);
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public void a(int i3) {
            if (i3 < 0 || i3 > 1) {
                throw new IllegalArgumentException("renderMode");
            }
            synchronized (this.c) {
                try {
                    this.k = i3;
                    if (i3 == 1) {
                        this.c.notifyAll();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public void b() {
            synchronized (this.c) {
                this.f18807l = true;
                this.c.notifyAll();
            }
        }

        public void c() {
            synchronized (this.c) {
                this.f18802e = true;
            }
        }

        public void d() {
            synchronized (this.c) {
                this.f18802e = false;
                this.c.notifyAll();
            }
        }

        public void e() {
            synchronized (this.c) {
                this.f18801d = true;
                this.c.notifyAll();
            }
            try {
                join();
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            }
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            setName("VkThread " + getId());
            try {
                f();
            } catch (InterruptedException e10) {
                e10.printStackTrace();
            }
        }

        public void b(SurfaceHolder surfaceHolder) {
            synchronized (this.c) {
                this.f18803f = false;
                this.c.notifyAll();
                while (!this.f18804g && isAlive()) {
                    try {
                        this.c.wait();
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                    }
                }
                this.f18808m.a(surfaceHolder);
            }
        }

        public int a() {
            int i3;
            synchronized (this.c) {
                i3 = this.k;
            }
            return i3;
        }

        public void a(SurfaceHolder surfaceHolder) {
            synchronized (this.c) {
                try {
                    long nativeWindow = VulkanDetect.getNativeWindow(surfaceHolder.getSurface());
                    if (this.f18813r != nativeWindow) {
                        this.f18813r = nativeWindow;
                        this.f18812q.set(true);
                        this.f18808m.a(surfaceHolder, 1, 1, 1);
                    }
                    this.f18803f = true;
                    this.c.notifyAll();
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public void b(Runnable runnable) {
            synchronized (this) {
                this.f18810o.add(runnable);
            }
        }

        public void a(Runnable runnable) {
            synchronized (this.c) {
                try {
                    if (Thread.currentThread() == this) {
                        return;
                    }
                    this.f18807l = true;
                    this.f18811p = runnable;
                    this.c.notifyAll();
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public void a(SurfaceHolder surfaceHolder, int i3, int i10) {
            synchronized (this.c) {
                this.f18806i = i3;
                this.j = i10;
                ar.this.f18795e = true;
                this.c.notifyAll();
                while (!this.f18805h && isAlive()) {
                    try {
                        this.c.wait();
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                    }
                }
                this.f18808m.a(i3, i10);
                ar.this.f18795e = false;
                this.c.notifyAll();
            }
        }
    }

    public SurfaceHolder a() {
        return this.f18797g.get().getHolder();
    }

    @Override // com.baidu.platform.comapi.map.ag
    public void a(int i3) {
        if (i3 <= 0) {
            return;
        }
        if (i3 > 60) {
            i3 = 60;
        }
        this.f18798h = i3;
    }

    @Override // com.baidu.platform.comapi.map.ag
    public void a(ap apVar) {
        c();
        this.f18792a = apVar;
        a aVar = new a(this.f18796f);
        this.f18794d = aVar;
        aVar.start();
    }

    @Override // com.baidu.platform.comapi.map.ag
    public void a(Runnable runnable) {
        this.f18794d.b(runnable);
    }

    @Override // android.view.SurfaceHolder.Callback2
    @Deprecated
    public void surfaceRedrawNeeded(SurfaceHolder surfaceHolder) {
    }
}
