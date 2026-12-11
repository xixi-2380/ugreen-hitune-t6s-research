package p146l4;

import B4.D;
import B4.n;
import C4.AbstractC0166a;
import C4.G;
import Q3.e;
import Q3.f;
import android.os.Handler;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.J;
import com.google.android.exoplayer2.g0;
import com.google.android.exoplayer2.h0;
import java.util.HashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import p082g1.c;

/* JADX INFO: renamed from: l4.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class C2148l extends AbstractC2137a {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final HashMap f35590g = new HashMap();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Handler f35591h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public D f35592i;
    public final AbstractC2137a j;
    public final boolean k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final h0 f35593l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final g0 f35594m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public C2146j f35595n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public C2145i f35596o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f35597p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f35598q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f35599r;

    public C2148l(AbstractC2137a abstractC2137a, boolean z10) {
        boolean z11;
        this.j = abstractC2137a;
        if (z10) {
            abstractC2137a.getClass();
            z11 = true;
        } else {
            z11 = false;
        }
        this.k = z11;
        this.f35593l = new h0();
        this.f35594m = new g0();
        abstractC2137a.getClass();
        this.f35595n = new C2146j(new C2147k(abstractC2137a.f()), h0.f20810p, C2146j.f35587e);
    }

    @Override // p146l4.AbstractC2137a
    public final void c() {
        for (C2140d c2140d : this.f35590g.values()) {
            c2140d.f35570a.b(c2140d.f35571b);
        }
    }

    @Override // p146l4.AbstractC2137a
    public final void e() {
        for (C2140d c2140d : this.f35590g.values()) {
            c2140d.f35570a.d(c2140d.f35571b);
        }
    }

    @Override // p146l4.AbstractC2137a
    public final C f() {
        return this.j.f();
    }

    @Override // p146l4.AbstractC2137a
    public final void h(D d10) {
        this.f35592i = d10;
        this.f35591h = G.i(null);
        if (this.k) {
            return;
        }
        this.f35597p = true;
        p(this.j);
    }

    @Override // p146l4.AbstractC2137a
    public final void j(o oVar) {
        C2145i c2145i = (C2145i) oVar;
        if (c2145i.f35584e != null) {
            AbstractC2137a abstractC2137a = c2145i.f35583d;
            abstractC2137a.getClass();
            abstractC2137a.j(c2145i.f35584e);
        }
        if (oVar == this.f35596o) {
            this.f35596o = null;
        }
    }

    @Override // p146l4.AbstractC2137a
    public final void l() {
        this.f35598q = false;
        this.f35597p = false;
        HashMap map = this.f35590g;
        for (C2140d c2140d : map.values()) {
            AbstractC2137a abstractC2137a = c2140d.f35570a;
            c cVar = c2140d.c;
            abstractC2137a.k(c2140d.f35571b);
            abstractC2137a.n(cVar);
            abstractC2137a.m(cVar);
        }
        map.clear();
    }

    @Override // p146l4.AbstractC2137a
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public final C2145i a(q qVar, n nVar, long j) {
        C2145i c2145i = new C2145i(qVar, nVar, j);
        AbstractC0166a.i(c2145i.f35583d == null);
        AbstractC2137a abstractC2137a = this.j;
        c2145i.f35583d = abstractC2137a;
        if (this.f35598q) {
            Object obj = qVar.f35603a;
            if (this.f35595n.f35588d != null && obj.equals(C2146j.f35587e)) {
                obj = this.f35595n.f35588d;
            }
            q qVarB = qVar.b(obj);
            long j2 = c2145i.f35586g;
            if (j2 != -9223372036854775807L) {
                j = j2;
            }
            AbstractC2137a abstractC2137a2 = c2145i.f35583d;
            abstractC2137a2.getClass();
            o oVarA = abstractC2137a2.a(qVarB, nVar, j);
            c2145i.f35584e = oVarA;
            if (c2145i.f35585f != null) {
                oVarA.c(c2145i, j);
                return c2145i;
            }
        } else {
            this.f35596o = c2145i;
            if (!this.f35597p) {
                this.f35597p = true;
                p(abstractC2137a);
            }
        }
        return c2145i;
    }

    public final void p(AbstractC2137a abstractC2137a) {
        HashMap map = this.f35590g;
        AbstractC0166a.e(!map.containsKey(null));
        J j = new J(this, 1);
        c cVar = new c();
        cVar.c = this;
        int i3 = 0;
        q qVar = null;
        cVar.f30464a = new f(this.c.c, i3, qVar);
        cVar.f30465b = new f(this.f35561d.c, i3, qVar);
        map.put(null, new C2140d(abstractC2137a, j, cVar));
        Handler handler = this.f35591h;
        handler.getClass();
        abstractC2137a.getClass();
        f fVar = abstractC2137a.c;
        fVar.getClass();
        CopyOnWriteArrayList copyOnWriteArrayList = fVar.c;
        t tVar = new t();
        tVar.f35616a = handler;
        tVar.f35617b = cVar;
        copyOnWriteArrayList.add(tVar);
        this.f35591h.getClass();
        f fVar2 = abstractC2137a.f35561d;
        fVar2.getClass();
        CopyOnWriteArrayList copyOnWriteArrayList2 = fVar2.c;
        e eVar = new e();
        eVar.f4199a = cVar;
        copyOnWriteArrayList2.add(eVar);
        abstractC2137a.g(j, this.f35592i);
        if (this.f35560b.isEmpty()) {
            abstractC2137a.b(j);
        }
    }

    public final void q(long j) {
        C2145i c2145i = this.f35596o;
        int iB = this.f35595n.b(c2145i.f35581a.f35603a);
        if (iB == -1) {
            return;
        }
        C2146j c2146j = this.f35595n;
        g0 g0Var = this.f35594m;
        c2146j.f(iB, g0Var, false);
        long j2 = g0Var.f20798d;
        if (j2 != -9223372036854775807L && j >= j2) {
            j = Math.max(0L, j2 - 1);
        }
        c2145i.f35586g = j;
    }
}
