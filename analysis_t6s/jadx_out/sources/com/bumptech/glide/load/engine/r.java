package com.bumptech.glide.load.engine;

import com.bumptech.glide.load.DataSource;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class r implements p083g2.b {
    public static final p183o6.a w = new p183o6.a(13);
    public final u c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final androidx.core.util.d f19469d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final s f19471f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Q1.e f19472g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Q1.e f19473h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Q1.e f19474i;
    public t k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f19475l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f19476m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public A f19477n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public DataSource f19478o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f19479p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public GlideException f19480q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f19481r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public v f19482s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public j f19483t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public volatile boolean f19484u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f19485v;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final q f19467a = new q(new ArrayList(2), 0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p083g2.e f19468b = new p083g2.e();
    public final AtomicInteger j = new AtomicInteger();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p183o6.a f19470e = w;

    public r(Q1.e eVar, Q1.e eVar2, Q1.e eVar3, Q1.e eVar4, n nVar, n nVar2, com.google.common.reflect.x xVar) {
        this.f19472g = eVar;
        this.f19473h = eVar2;
        this.f19474i = eVar4;
        this.f19471f = nVar;
        this.c = nVar2;
        this.f19469d = xVar;
    }

    public final synchronized void a(com.bumptech.glide.request.g gVar, Executor executor) {
        try {
            this.f19468b.a();
            ((ArrayList) this.f19467a.f19466b).add(new p(gVar, executor));
            if (this.f19479p) {
                e(1);
                executor.execute(new o(this, gVar, 1));
            } else if (this.f19481r) {
                e(1);
                executor.execute(new o(this, gVar, 0));
            } else {
                p071f2.f.a(!this.f19484u, "Cannot add callbacks to a cancelled EngineJob");
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // p083g2.b
    public final p083g2.e b() {
        return this.f19468b;
    }

    public final void c() {
        if (f()) {
            return;
        }
        this.f19484u = true;
        j jVar = this.f19483t;
        jVar.f19421D = true;
        InterfaceC1038f interfaceC1038f = jVar.f19419B;
        if (interfaceC1038f != null) {
            interfaceC1038f.cancel();
        }
        s sVar = this.f19471f;
        t tVar = this.k;
        n nVar = (n) sVar;
        synchronized (nVar) {
            org.bouncycastle.jcajce.util.a aVar = nVar.f19455a;
            aVar.getClass();
            HashMap map = (HashMap) aVar.f36565b;
            if (equals(map.get(tVar))) {
                map.remove(tVar);
            }
        }
    }

    public final void d() {
        v vVar;
        synchronized (this) {
            try {
                this.f19468b.a();
                p071f2.f.a(f(), "Not yet complete!");
                int iDecrementAndGet = this.j.decrementAndGet();
                p071f2.f.a(iDecrementAndGet >= 0, "Can't decrement below 0");
                if (iDecrementAndGet == 0) {
                    vVar = this.f19482s;
                    g();
                } else {
                    vVar = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (vVar != null) {
            vVar.d();
        }
    }

    public final synchronized void e(int i3) {
        v vVar;
        p071f2.f.a(f(), "Not yet complete!");
        if (this.j.getAndAdd(i3) == 0 && (vVar = this.f19482s) != null) {
            vVar.b();
        }
    }

    public final boolean f() {
        return this.f19481r || this.f19479p || this.f19484u;
    }

    public final synchronized void g() {
        boolean zA;
        if (this.k == null) {
            throw new IllegalArgumentException();
        }
        ((ArrayList) this.f19467a.f19466b).clear();
        this.k = null;
        this.f19482s = null;
        this.f19477n = null;
        this.f19481r = false;
        this.f19484u = false;
        this.f19479p = false;
        this.f19485v = false;
        j jVar = this.f19483t;
        i iVar = jVar.f19428g;
        synchronized (iVar) {
            iVar.f19416a = true;
            zA = iVar.a();
        }
        if (zA) {
            jVar.k();
        }
        this.f19483t = null;
        this.f19480q = null;
        this.f19478o = null;
        this.f19469d.release(this);
    }

    public final synchronized void h(com.bumptech.glide.request.g gVar) {
        try {
            this.f19468b.a();
            ((ArrayList) this.f19467a.f19466b).remove(new p(gVar, p071f2.f.f30296b));
            if (((ArrayList) this.f19467a.f19466b).isEmpty()) {
                c();
                if (this.f19479p || this.f19481r) {
                    if (this.j.get() == 0) {
                        g();
                    }
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
