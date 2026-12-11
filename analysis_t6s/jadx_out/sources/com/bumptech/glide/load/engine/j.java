package com.bumptech.glide.load.engine;

import android.os.Build;
import android.os.SystemClock;
import android.util.Log;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.google.android.exoplayer2.AbstractC1141j;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class j implements InterfaceC1037e, Runnable, Comparable, p083g2.b {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public com.bumptech.glide.load.data.e f19418A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public volatile InterfaceC1038f f19419B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public volatile boolean f19420C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public volatile boolean f19421D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public boolean f19422E;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final m f19425d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final androidx.core.util.d f19426e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public com.bumptech.glide.f f19429h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public N1.d f19430i;
    public Priority j;
    public t k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f19431l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f19432m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public l f19433n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public N1.g f19434o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public r f19435p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f19436q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public DecodeJob$Stage f19437r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public DecodeJob$RunReason f19438s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public long f19439t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public Object f19440u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public Thread f19441v;
    public N1.d w;
    public N1.d x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public Object f19442y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public DataSource f19443z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g f19423a = new g();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f19424b = new ArrayList();
    public final p083g2.e c = new p083g2.e();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final com.google.common.reflect.x f19427f = new com.google.common.reflect.x(15, false);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final i f19428g = new i();

    public j(m mVar, com.google.common.reflect.x xVar) {
        this.f19425d = mVar;
        this.f19426e = xVar;
    }

    @Override // com.bumptech.glide.load.engine.InterfaceC1037e
    public final void a(N1.d dVar, Object obj, com.bumptech.glide.load.data.e eVar, DataSource dataSource, N1.d dVar2) {
        this.w = dVar;
        this.f19442y = obj;
        this.f19418A = eVar;
        this.f19443z = dataSource;
        this.x = dVar2;
        this.f19422E = dVar != this.f19423a.a().get(0);
        if (Thread.currentThread() != this.f19441v) {
            l(DecodeJob$RunReason.DECODE_DATA);
        } else {
            f();
        }
    }

    @Override // p083g2.b
    public final p083g2.e b() {
        return this.c;
    }

    @Override // com.bumptech.glide.load.engine.InterfaceC1037e
    public final void c(N1.d dVar, Exception exc, com.bumptech.glide.load.data.e eVar, DataSource dataSource) {
        eVar.a();
        GlideException glideException = new GlideException("Fetching data failed", exc);
        glideException.setLoggingDetails(dVar, dataSource, eVar.b());
        this.f19424b.add(glideException);
        if (Thread.currentThread() != this.f19441v) {
            l(DecodeJob$RunReason.SWITCH_TO_SOURCE_SERVICE);
        } else {
            m();
        }
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        j jVar = (j) obj;
        int iOrdinal = this.j.ordinal() - jVar.j.ordinal();
        return iOrdinal == 0 ? this.f19436q - jVar.f19436q : iOrdinal;
    }

    public final A d(com.bumptech.glide.load.data.e eVar, Object obj, DataSource dataSource) {
        if (obj == null) {
            eVar.a();
            return null;
        }
        try {
            int i3 = p071f2.h.f30298b;
            long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
            A aE = e(obj, dataSource);
            if (Log.isLoggable("DecodeJob", 2)) {
                i(jElapsedRealtimeNanos, "Decoded result " + aE, null);
            }
            return aE;
        } finally {
            eVar.a();
        }
    }

    public final A e(Object obj, DataSource dataSource) {
        Class<?> cls = obj.getClass();
        g gVar = this.f19423a;
        y yVarC = gVar.c(cls);
        N1.g gVar2 = this.f19434o;
        if (Build.VERSION.SDK_INT >= 26) {
            boolean z10 = dataSource == DataSource.RESOURCE_DISK_CACHE || gVar.f19413r;
            N1.f fVar = com.bumptech.glide.load.resource.bitmap.o.f19543i;
            Boolean bool = (Boolean) gVar2.c(fVar);
            if (bool == null || (bool.booleanValue() && !z10)) {
                gVar2 = new N1.g();
                p071f2.b bVar = this.f19434o.f3516b;
                p071f2.b bVar2 = gVar2.f3516b;
                bVar2.g(bVar);
                bVar2.put(fVar, Boolean.valueOf(z10));
            }
        }
        N1.g gVar3 = gVar2;
        com.bumptech.glide.load.data.g gVarG = this.f19429h.a().g(obj);
        try {
            return yVarC.a(this.f19431l, this.f19432m, gVar3, gVarG, new E(this, dataSource));
        } finally {
            gVarG.a();
        }
    }

    public final void f() {
        A aD;
        boolean zA;
        if (Log.isLoggable("DecodeJob", 2)) {
            i(this.f19439t, "Retrieved data", "data: " + this.f19442y + ", cache key: " + this.w + ", fetcher: " + this.f19418A);
        }
        z zVar = null;
        try {
            aD = d(this.f19418A, this.f19442y, this.f19443z);
        } catch (GlideException e10) {
            e10.setLoggingDetails(this.x, this.f19443z);
            this.f19424b.add(e10);
            aD = null;
        }
        if (aD == null) {
            m();
            return;
        }
        DataSource dataSource = this.f19443z;
        boolean z10 = this.f19422E;
        if (aD instanceof x) {
            ((x) aD).initialize();
        }
        if (((z) this.f19427f.f22066d) != null) {
            zVar = (z) z.f19503e.acquire();
            zVar.f19506d = false;
            zVar.c = true;
            zVar.f19505b = aD;
            aD = zVar;
        }
        o();
        r rVar = this.f19435p;
        synchronized (rVar) {
            rVar.f19477n = aD;
            rVar.f19478o = dataSource;
            rVar.f19485v = z10;
        }
        synchronized (rVar) {
            try {
                rVar.f19468b.a();
                if (rVar.f19484u) {
                    rVar.f19477n.recycle();
                    rVar.g();
                } else {
                    if (((ArrayList) rVar.f19467a.f19466b).isEmpty()) {
                        throw new IllegalStateException("Received a resource without any callbacks to notify");
                    }
                    if (rVar.f19479p) {
                        throw new IllegalStateException("Already have resource");
                    }
                    p183o6.a aVar = rVar.f19470e;
                    A a2 = rVar.f19477n;
                    boolean z11 = rVar.f19475l;
                    t tVar = rVar.k;
                    u uVar = rVar.c;
                    aVar.getClass();
                    rVar.f19482s = new v(a2, z11, true, tVar, uVar);
                    rVar.f19479p = true;
                    q qVar = rVar.f19467a;
                    qVar.getClass();
                    ArrayList<p> arrayList = new ArrayList((ArrayList) qVar.f19466b);
                    rVar.e(arrayList.size() + 1);
                    ((n) rVar.f19471f).d(rVar, rVar.k, rVar.f19482s);
                    for (p pVar : arrayList) {
                        pVar.f19464b.execute(new o(rVar, pVar.f19463a, 1));
                    }
                    rVar.d();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f19437r = DecodeJob$Stage.ENCODE;
        try {
            com.google.common.reflect.x xVar = this.f19427f;
            if (((z) xVar.f22066d) != null) {
                m mVar = this.f19425d;
                N1.g gVar = this.f19434o;
                xVar.getClass();
                try {
                    mVar.a().o((N1.d) xVar.f22065b, new com.ugreen.unisdk.h6magic.jl.operate.c(17, (N1.i) xVar.c, (z) xVar.f22066d, gVar));
                    ((z) xVar.f22066d).d();
                } catch (Throwable th2) {
                    ((z) xVar.f22066d).d();
                    throw th2;
                }
            }
            if (zVar != null) {
                zVar.d();
            }
            i iVar = this.f19428g;
            synchronized (iVar) {
                iVar.f19417b = true;
                zA = iVar.a();
            }
            if (zA) {
                k();
            }
        } catch (Throwable th3) {
            if (zVar != null) {
                zVar.d();
            }
            throw th3;
        }
    }

    public final InterfaceC1038f g() {
        int i3 = h.f19415b[this.f19437r.ordinal()];
        g gVar = this.f19423a;
        if (i3 == 1) {
            return new B(gVar, this);
        }
        if (i3 == 2) {
            return new C1035c(gVar.a(), gVar, this);
        }
        if (i3 == 3) {
            return new F(gVar, this);
        }
        if (i3 == 4) {
            return null;
        }
        throw new IllegalStateException("Unrecognized stage: " + this.f19437r);
    }

    public final DecodeJob$Stage h(DecodeJob$Stage decodeJob$Stage) {
        boolean z10;
        boolean z11;
        int i3 = h.f19415b[decodeJob$Stage.ordinal()];
        if (i3 == 1) {
            switch (this.f19433n.f19451a) {
                case 0:
                case 2:
                    z10 = false;
                    break;
                case 1:
                default:
                    z10 = true;
                    break;
            }
            return z10 ? DecodeJob$Stage.DATA_CACHE : h(DecodeJob$Stage.DATA_CACHE);
        }
        if (i3 == 2) {
            return DecodeJob$Stage.SOURCE;
        }
        if (i3 == 3 || i3 == 4) {
            return DecodeJob$Stage.FINISHED;
        }
        if (i3 != 5) {
            throw new IllegalArgumentException("Unrecognized stage: " + decodeJob$Stage);
        }
        switch (this.f19433n.f19451a) {
            case 0:
            case 1:
                z11 = false;
                break;
            case 2:
            default:
                z11 = true;
                break;
        }
        return z11 ? DecodeJob$Stage.RESOURCE_CACHE : h(DecodeJob$Stage.RESOURCE_CACHE);
    }

    public final void i(long j, String str, String str2) {
        StringBuilder sbR = D0.c.r(str, " in ");
        sbR.append(p071f2.h.a(j));
        sbR.append(", load key: ");
        sbR.append(this.k);
        sbR.append(str2 != null ? ", ".concat(str2) : "");
        sbR.append(", thread: ");
        sbR.append(Thread.currentThread().getName());
        Log.v("DecodeJob", sbR.toString());
    }

    public final void j() {
        boolean zA;
        o();
        GlideException glideException = new GlideException("Failed to load resource", new ArrayList(this.f19424b));
        r rVar = this.f19435p;
        synchronized (rVar) {
            rVar.f19480q = glideException;
        }
        synchronized (rVar) {
            try {
                rVar.f19468b.a();
                if (rVar.f19484u) {
                    rVar.g();
                } else {
                    if (((ArrayList) rVar.f19467a.f19466b).isEmpty()) {
                        throw new IllegalStateException("Received an exception without any callbacks to notify");
                    }
                    if (rVar.f19481r) {
                        throw new IllegalStateException("Already failed once");
                    }
                    rVar.f19481r = true;
                    t tVar = rVar.k;
                    q qVar = rVar.f19467a;
                    qVar.getClass();
                    ArrayList<p> arrayList = new ArrayList((ArrayList) qVar.f19466b);
                    rVar.e(arrayList.size() + 1);
                    ((n) rVar.f19471f).d(rVar, tVar, null);
                    for (p pVar : arrayList) {
                        pVar.f19464b.execute(new o(rVar, pVar.f19463a, 0));
                    }
                    rVar.d();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        i iVar = this.f19428g;
        synchronized (iVar) {
            iVar.c = true;
            zA = iVar.a();
        }
        if (zA) {
            k();
        }
    }

    public final void k() {
        i iVar = this.f19428g;
        synchronized (iVar) {
            iVar.f19417b = false;
            iVar.f19416a = false;
            iVar.c = false;
        }
        com.google.common.reflect.x xVar = this.f19427f;
        xVar.f22065b = null;
        xVar.c = null;
        xVar.f22066d = null;
        g gVar = this.f19423a;
        gVar.c = null;
        gVar.f19401d = null;
        gVar.f19409n = null;
        gVar.f19404g = null;
        gVar.k = null;
        gVar.f19406i = null;
        gVar.f19410o = null;
        gVar.j = null;
        gVar.f19411p = null;
        gVar.f19399a.clear();
        gVar.f19407l = false;
        gVar.f19400b.clear();
        gVar.f19408m = false;
        this.f19420C = false;
        this.f19429h = null;
        this.f19430i = null;
        this.f19434o = null;
        this.j = null;
        this.k = null;
        this.f19435p = null;
        this.f19437r = null;
        this.f19419B = null;
        this.f19441v = null;
        this.w = null;
        this.f19442y = null;
        this.f19443z = null;
        this.f19418A = null;
        this.f19439t = 0L;
        this.f19421D = false;
        this.f19440u = null;
        this.f19424b.clear();
        this.f19426e.release(this);
    }

    public final void l(DecodeJob$RunReason decodeJob$RunReason) {
        this.f19438s = decodeJob$RunReason;
        r rVar = this.f19435p;
        (rVar.f19476m ? rVar.f19474i : rVar.f19473h).execute(this);
    }

    public final void m() {
        this.f19441v = Thread.currentThread();
        int i3 = p071f2.h.f30298b;
        this.f19439t = SystemClock.elapsedRealtimeNanos();
        boolean zB = false;
        while (!this.f19421D && this.f19419B != null && !(zB = this.f19419B.b())) {
            this.f19437r = h(this.f19437r);
            this.f19419B = g();
            if (this.f19437r == DecodeJob$Stage.SOURCE) {
                l(DecodeJob$RunReason.SWITCH_TO_SOURCE_SERVICE);
                return;
            }
        }
        if ((this.f19437r == DecodeJob$Stage.FINISHED || this.f19421D) && !zB) {
            j();
        }
    }

    public final void n() {
        int i3 = h.f19414a[this.f19438s.ordinal()];
        if (i3 == 1) {
            this.f19437r = h(DecodeJob$Stage.INITIALIZE);
            this.f19419B = g();
            m();
        } else if (i3 == 2) {
            m();
        } else if (i3 == 3) {
            f();
        } else {
            throw new IllegalStateException("Unrecognized run reason: " + this.f19438s);
        }
    }

    public final void o() {
        this.c.a();
        if (this.f19420C) {
            throw new IllegalStateException("Already notified", this.f19424b.isEmpty() ? null : (Throwable) AbstractC1141j.k(1, this.f19424b));
        }
        this.f19420C = true;
    }

    @Override // java.lang.Runnable
    public final void run() {
        com.bumptech.glide.load.data.e eVar = this.f19418A;
        try {
            try {
                try {
                    if (this.f19421D) {
                        j();
                        if (eVar != null) {
                            eVar.a();
                            return;
                        }
                        return;
                    }
                    n();
                    if (eVar != null) {
                        eVar.a();
                    }
                } catch (Throwable th) {
                    if (Log.isLoggable("DecodeJob", 3)) {
                        Log.d("DecodeJob", "DecodeJob threw unexpectedly, isCancelled: " + this.f19421D + ", stage: " + this.f19437r, th);
                    }
                    if (this.f19437r != DecodeJob$Stage.ENCODE) {
                        this.f19424b.add(th);
                        j();
                    }
                    if (!this.f19421D) {
                        throw th;
                    }
                    throw th;
                }
            } catch (CallbackException e10) {
                throw e10;
            }
        } catch (Throwable th2) {
            if (eVar != null) {
                eVar.a();
            }
            throw th2;
        }
    }
}
