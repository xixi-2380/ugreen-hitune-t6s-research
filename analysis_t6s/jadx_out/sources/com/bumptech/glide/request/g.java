package com.bumptech.glide.request;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.util.Log;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.A;
import com.bumptech.glide.load.engine.GlideException;
import com.bumptech.glide.load.engine.l;
import com.bumptech.glide.load.engine.n;
import com.bumptech.glide.load.engine.r;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class g implements c, p028c2.d {

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public static final boolean f19595D = Log.isLoggable("GlideRequest", 2);

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public int f19596A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public boolean f19597B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public final RuntimeException f19598C;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f19599a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p083g2.e f19600b;
    public final Object c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final e f19601d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final d f19602e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Context f19603f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final com.bumptech.glide.f f19604g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Object f19605h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Class f19606i;
    public final a j;
    public final int k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f19607l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Priority f19608m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final p028c2.e f19609n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final List f19610o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final d2.a f19611p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final Executor f19612q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public A f19613r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public com.ugreen.unisdk.h6magic.jl.operate.c f19614s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public long f19615t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public volatile n f19616u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public SingleRequest$Status f19617v;
    public Drawable w;
    public Drawable x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public Drawable f19618y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public int f19619z;

    public g(Context context, com.bumptech.glide.f fVar, Object obj, Object obj2, Class cls, a aVar, int i3, int i10, Priority priority, p028c2.e eVar, e eVar2, ArrayList arrayList, d dVar, n nVar, d2.a aVar2, Executor executor) {
        this.f19599a = f19595D ? String.valueOf(hashCode()) : null;
        this.f19600b = new p083g2.e();
        this.c = obj;
        this.f19603f = context;
        this.f19604g = fVar;
        this.f19605h = obj2;
        this.f19606i = cls;
        this.j = aVar;
        this.k = i3;
        this.f19607l = i10;
        this.f19608m = priority;
        this.f19609n = eVar;
        this.f19601d = eVar2;
        this.f19610o = arrayList;
        this.f19602e = dVar;
        this.f19616u = nVar;
        this.f19611p = aVar2;
        this.f19612q = executor;
        this.f19617v = SingleRequest$Status.PENDING;
        if (this.f19598C == null && ((Map) fVar.f19279h.f2105b).containsKey(com.bumptech.glide.d.class)) {
            this.f19598C = new RuntimeException("Glide request origin trace");
        }
    }

    @Override // com.bumptech.glide.request.c
    public final boolean a() {
        boolean z10;
        synchronized (this.c) {
            z10 = this.f19617v == SingleRequest$Status.COMPLETE;
        }
        return z10;
    }

    @Override // com.bumptech.glide.request.c
    public final boolean b() {
        boolean z10;
        synchronized (this.c) {
            z10 = this.f19617v == SingleRequest$Status.CLEARED;
        }
        return z10;
    }

    @Override // com.bumptech.glide.request.c
    public final void begin() {
        synchronized (this.c) {
            try {
                if (this.f19597B) {
                    throw new IllegalStateException("You can't start or clear loads in RequestListener or Target callbacks. If you're trying to start a fallback request when a load fails, use RequestBuilder#error(RequestBuilder). Otherwise consider posting your into() or clear() calls to the main thread using a Handler instead.");
                }
                this.f19600b.a();
                int i3 = p071f2.h.f30298b;
                this.f19615t = SystemClock.elapsedRealtimeNanos();
                if (this.f19605h == null) {
                    if (p071f2.n.j(this.k, this.f19607l)) {
                        this.f19619z = this.k;
                        this.f19596A = this.f19607l;
                    }
                    if (this.f19618y == null) {
                        this.j.getClass();
                        this.f19618y = null;
                    }
                    g(new GlideException("Received null model"), this.f19618y == null ? 5 : 3);
                    return;
                }
                SingleRequest$Status singleRequest$Status = this.f19617v;
                if (singleRequest$Status == SingleRequest$Status.RUNNING) {
                    throw new IllegalArgumentException("Cannot restart a running request");
                }
                if (singleRequest$Status == SingleRequest$Status.COMPLETE) {
                    h(this.f19613r, DataSource.MEMORY_CACHE, false);
                    return;
                }
                List<e> list = this.f19610o;
                if (list != null) {
                    for (e eVar : list) {
                    }
                }
                SingleRequest$Status singleRequest$Status2 = SingleRequest$Status.WAITING_FOR_SIZE;
                this.f19617v = singleRequest$Status2;
                if (p071f2.n.j(this.k, this.f19607l)) {
                    j(this.k, this.f19607l);
                } else {
                    this.f19609n.c(this);
                }
                SingleRequest$Status singleRequest$Status3 = this.f19617v;
                if (singleRequest$Status3 == SingleRequest$Status.RUNNING || singleRequest$Status3 == singleRequest$Status2) {
                    d dVar = this.f19602e;
                    if (dVar == null || dVar.c(this)) {
                        this.f19609n.d(d());
                    }
                }
                if (f19595D) {
                    e("finished run method in " + p071f2.h.a(this.f19615t));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void c() {
        if (this.f19597B) {
            throw new IllegalStateException("You can't start or clear loads in RequestListener or Target callbacks. If you're trying to start a fallback request when a load fails, use RequestBuilder#error(RequestBuilder). Otherwise consider posting your into() or clear() calls to the main thread using a Handler instead.");
        }
        this.f19600b.a();
        this.f19609n.a(this);
        com.ugreen.unisdk.h6magic.jl.operate.c cVar = this.f19614s;
        if (cVar != null) {
            synchronized (((n) cVar.f29911d)) {
                ((r) cVar.f29910b).h((g) cVar.c);
            }
            this.f19614s = null;
        }
    }

    @Override // com.bumptech.glide.request.c
    public final void clear() {
        synchronized (this.c) {
            try {
                if (this.f19597B) {
                    throw new IllegalStateException("You can't start or clear loads in RequestListener or Target callbacks. If you're trying to start a fallback request when a load fails, use RequestBuilder#error(RequestBuilder). Otherwise consider posting your into() or clear() calls to the main thread using a Handler instead.");
                }
                this.f19600b.a();
                SingleRequest$Status singleRequest$Status = this.f19617v;
                SingleRequest$Status singleRequest$Status2 = SingleRequest$Status.CLEARED;
                if (singleRequest$Status == singleRequest$Status2) {
                    return;
                }
                c();
                A a2 = this.f19613r;
                if (a2 != null) {
                    this.f19613r = null;
                } else {
                    a2 = null;
                }
                d dVar = this.f19602e;
                if (dVar == null || dVar.h(this)) {
                    this.f19609n.e(d());
                }
                this.f19617v = singleRequest$Status2;
                if (a2 != null) {
                    this.f19616u.getClass();
                    n.f(a2);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final Drawable d() {
        if (this.x == null) {
            a aVar = this.j;
            aVar.getClass();
            this.x = null;
            int i3 = aVar.f19572e;
            if (i3 > 0) {
                aVar.getClass();
                Context context = this.f19603f;
                this.x = p289y3.a.B(context, context, i3, context.getTheme());
            }
        }
        return this.x;
    }

    public final void e(String str) {
        StringBuilder sbR = D0.c.r(str, " this: ");
        sbR.append(this.f19599a);
        Log.v("GlideRequest", sbR.toString());
    }

    @Override // com.bumptech.glide.request.c
    public final boolean f(c cVar) {
        int i3;
        int i10;
        Object obj;
        Class cls;
        a aVar;
        Priority priority;
        int size;
        int i11;
        int i12;
        Object obj2;
        Class cls2;
        a aVar2;
        Priority priority2;
        int size2;
        boolean zEquals;
        if (!(cVar instanceof g)) {
            return false;
        }
        synchronized (this.c) {
            try {
                i3 = this.k;
                i10 = this.f19607l;
                obj = this.f19605h;
                cls = this.f19606i;
                aVar = this.j;
                priority = this.f19608m;
                List list = this.f19610o;
                size = list != null ? list.size() : 0;
            } catch (Throwable th) {
                throw th;
            }
        }
        g gVar = (g) cVar;
        synchronized (gVar.c) {
            try {
                i11 = gVar.k;
                i12 = gVar.f19607l;
                obj2 = gVar.f19605h;
                cls2 = gVar.f19606i;
                aVar2 = gVar.j;
                priority2 = gVar.f19608m;
                List list2 = gVar.f19610o;
                size2 = list2 != null ? list2.size() : 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (i3 == i11 && i10 == i12) {
            char[] cArr = p071f2.n.f30308a;
            if (obj == null) {
                zEquals = obj2 == null;
            } else {
                zEquals = obj.equals(obj2);
            }
            if (zEquals && cls.equals(cls2) && aVar.equals(aVar2) && priority == priority2 && size == size2) {
                return true;
            }
        }
        return false;
    }

    public final void g(GlideException glideException, int i3) {
        Drawable drawableD;
        this.f19600b.a();
        synchronized (this.c) {
            try {
                glideException.setOrigin(this.f19598C);
                int i10 = this.f19604g.f19280i;
                if (i10 <= i3) {
                    Log.w("Glide", "Load failed for [" + this.f19605h + "] with dimensions [" + this.f19619z + "x" + this.f19596A + "]", glideException);
                    if (i10 <= 4) {
                        glideException.logRootCauses("Glide");
                    }
                }
                this.f19614s = null;
                this.f19617v = SingleRequest$Status.FAILED;
                d dVar = this.f19602e;
                if (dVar != null) {
                    dVar.e(this);
                }
                boolean z10 = true;
                this.f19597B = true;
                try {
                    List<e> list = this.f19610o;
                    if (list != null) {
                        for (e eVar : list) {
                            d dVar2 = this.f19602e;
                            if (dVar2 != null) {
                                dVar2.getRoot().a();
                            }
                            eVar.j(glideException);
                        }
                    }
                    e eVar2 = this.f19601d;
                    if (eVar2 != null) {
                        d dVar3 = this.f19602e;
                        if (dVar3 != null) {
                            dVar3.getRoot().a();
                        }
                        eVar2.j(glideException);
                    }
                    d dVar4 = this.f19602e;
                    if (dVar4 != null && !dVar4.c(this)) {
                        z10 = false;
                    }
                    if (z10) {
                        if (this.f19605h == null) {
                            if (this.f19618y == null) {
                                this.j.getClass();
                                this.f19618y = null;
                            }
                            drawableD = this.f19618y;
                        } else {
                            drawableD = null;
                        }
                        if (drawableD == null) {
                            if (this.w == null) {
                                a aVar = this.j;
                                aVar.getClass();
                                this.w = null;
                                int i11 = aVar.f19571d;
                                if (i11 > 0) {
                                    Context context = this.f19603f;
                                    this.j.getClass();
                                    this.w = p289y3.a.B(context, context, i11, context.getTheme());
                                }
                            }
                            drawableD = this.w;
                        }
                        if (drawableD == null) {
                            drawableD = d();
                        }
                        this.f19609n.h(drawableD);
                    }
                    this.f19597B = false;
                } catch (Throwable th) {
                    this.f19597B = false;
                    throw th;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void h(A a2, DataSource dataSource, boolean z10) {
        this.f19600b.a();
        A a10 = null;
        try {
            synchronized (this.c) {
                try {
                    this.f19614s = null;
                    if (a2 == null) {
                        g(new GlideException("Expected to receive a Resource<R> with an object of " + this.f19606i + " inside, but instead got null."), 5);
                        return;
                    }
                    Object obj = a2.get();
                    try {
                        if (obj == null || !this.f19606i.isAssignableFrom(obj.getClass())) {
                            this.f19613r = null;
                            StringBuilder sb2 = new StringBuilder("Expected to receive an object of ");
                            sb2.append(this.f19606i);
                            sb2.append(" but instead got ");
                            sb2.append(obj != null ? obj.getClass() : "");
                            sb2.append("{");
                            sb2.append(obj);
                            sb2.append("} inside Resource{");
                            sb2.append(a2);
                            sb2.append("}.");
                            sb2.append(obj != null ? "" : " To indicate failure return a null Resource object, rather than a Resource object containing null data.");
                            g(new GlideException(sb2.toString()), 5);
                        } else {
                            d dVar = this.f19602e;
                            if (dVar == null || dVar.d(this)) {
                                i(a2, obj, dataSource);
                                return;
                            } else {
                                this.f19613r = null;
                                this.f19617v = SingleRequest$Status.COMPLETE;
                            }
                        }
                        this.f19616u.getClass();
                        n.f(a2);
                    } catch (Throwable th) {
                        a10 = a2;
                        th = th;
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            }
        } catch (Throwable th3) {
            if (a10 != null) {
                this.f19616u.getClass();
                n.f(a10);
            }
            throw th3;
        }
    }

    public final void i(A a2, Object obj, DataSource dataSource) {
        d dVar = this.f19602e;
        if (dVar != null) {
            dVar.getRoot().a();
        }
        this.f19617v = SingleRequest$Status.COMPLETE;
        this.f19613r = a2;
        if (this.f19604g.f19280i <= 3) {
            Log.d("Glide", "Finished loading " + obj.getClass().getSimpleName() + " from " + dataSource + " for " + this.f19605h + " with size [" + this.f19619z + "x" + this.f19596A + "] in " + p071f2.h.a(this.f19615t) + " ms");
        }
        if (dVar != null) {
            dVar.g(this);
        }
        this.f19597B = true;
        try {
            List list = this.f19610o;
            if (list != null) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    ((e) it.next()).k(obj);
                }
            }
            e eVar = this.f19601d;
            if (eVar != null) {
                eVar.k(obj);
            }
            this.f19611p.getClass();
            this.f19609n.b(obj);
        } finally {
            this.f19597B = false;
        }
    }

    @Override // com.bumptech.glide.request.c
    public final boolean isComplete() {
        boolean z10;
        synchronized (this.c) {
            z10 = this.f19617v == SingleRequest$Status.COMPLETE;
        }
        return z10;
    }

    @Override // com.bumptech.glide.request.c
    public final boolean isRunning() {
        boolean z10;
        synchronized (this.c) {
            try {
                SingleRequest$Status singleRequest$Status = this.f19617v;
                z10 = singleRequest$Status == SingleRequest$Status.RUNNING || singleRequest$Status == SingleRequest$Status.WAITING_FOR_SIZE;
            } catch (Throwable th) {
                throw th;
            }
        }
        return z10;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void j(int i3, int i10) throws Throwable {
        Object obj;
        g gVar = this;
        int iRound = i3;
        gVar.f19600b.a();
        Object obj2 = gVar.c;
        synchronized (obj2) {
            try {
                try {
                    boolean z10 = f19595D;
                    if (z10) {
                        gVar.e("Got onSizeReady in " + p071f2.h.a(gVar.f19615t));
                    }
                    if (gVar.f19617v == SingleRequest$Status.WAITING_FOR_SIZE) {
                        SingleRequest$Status singleRequest$Status = SingleRequest$Status.RUNNING;
                        gVar.f19617v = singleRequest$Status;
                        gVar.j.getClass();
                        if (iRound != Integer.MIN_VALUE) {
                            iRound = Math.round(iRound * 1.0f);
                        }
                        gVar.f19619z = iRound;
                        gVar.f19596A = i10 == Integer.MIN_VALUE ? i10 : Math.round(1.0f * i10);
                        if (z10) {
                            gVar.e("finished setup for calling load in " + p071f2.h.a(gVar.f19615t));
                        }
                        n nVar = gVar.f19616u;
                        com.bumptech.glide.f fVar = gVar.f19604g;
                        Object obj3 = gVar.f19605h;
                        a aVar = gVar.j;
                        N1.d dVar = aVar.f19576i;
                        try {
                            int i11 = gVar.f19619z;
                            int i12 = gVar.f19596A;
                            Class cls = aVar.f19579n;
                            try {
                                Class cls2 = gVar.f19606i;
                                Priority priority = gVar.f19608m;
                                l lVar = aVar.f19570b;
                                try {
                                    p071f2.b bVar = aVar.f19578m;
                                    boolean z11 = aVar.j;
                                    boolean z12 = aVar.f19582q;
                                    try {
                                        N1.g gVar2 = aVar.f19577l;
                                        boolean z13 = aVar.f19573f;
                                        boolean z14 = aVar.f19583r;
                                        Executor executor = gVar.f19612q;
                                        Object obj4 = obj2;
                                        try {
                                            gVar.f19614s = nVar.a(fVar, obj3, dVar, i11, i12, cls, cls2, priority, lVar, bVar, z11, z12, gVar2, z13, z14, gVar, executor);
                                            if (gVar.f19617v != singleRequest$Status) {
                                                gVar.f19614s = null;
                                            }
                                            if (z10) {
                                                gVar.e("finished onSizeReady in " + p071f2.h.a(gVar.f19615t));
                                            }
                                        } catch (Throwable th) {
                                            th = th;
                                            obj = obj4;
                                            throw th;
                                        }
                                    } catch (Throwable th2) {
                                        th = th2;
                                        obj = obj2;
                                    }
                                } catch (Throwable th3) {
                                    th = th3;
                                    obj = obj2;
                                }
                            } catch (Throwable th4) {
                                th = th4;
                                obj = obj2;
                            }
                        } catch (Throwable th5) {
                            th = th5;
                            obj = obj2;
                        }
                    }
                } catch (Throwable th6) {
                    th = th6;
                    obj = gVar;
                }
            } catch (Throwable th7) {
                th = th7;
                obj = obj2;
            }
        }
    }

    @Override // com.bumptech.glide.request.c
    public final void pause() {
        synchronized (this.c) {
            try {
                if (isRunning()) {
                    clear();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final String toString() {
        Object obj;
        Class cls;
        synchronized (this.c) {
            obj = this.f19605h;
            cls = this.f19606i;
        }
        return super.toString() + "[model=" + obj + ", transcodeClass=" + cls + "]";
    }
}
