package M3;

import C4.A;
import C4.C;
import C4.G;
import C4.j;
import C4.m;
import D4.v;
import He.d;
import Q3.g;
import android.os.Looper;
import android.os.SystemClock;
import android.util.SparseArray;
import com.google.android.exoplayer2.AbstractC1137f;
import com.google.android.exoplayer2.E;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.O;
import com.google.android.exoplayer2.PlaybackException;
import com.google.android.exoplayer2.Q;
import com.google.android.exoplayer2.T;
import com.google.android.exoplayer2.U;
import com.google.android.exoplayer2.g0;
import com.google.android.exoplayer2.h0;
import com.google.android.exoplayer2.i0;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.realsil.sdk.dfu.DfuException;
import java.io.IOException;
import java.util.List;
import p146l4.C2144h;
import p146l4.L;
import p146l4.p;
import p146l4.q;
import p146l4.u;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class b implements T, u, g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g0 f3346a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final h0 f3347b;
    public final d c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final SparseArray f3348d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public m f3349e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Ac.c f3350f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public C f3351g;

    public b() {
        int i3 = G.f575a;
        Looper looperMyLooper = Looper.myLooper();
        this.f3349e = new m(looperMyLooper == null ? Looper.getMainLooper() : looperMyLooper, A.f562a, new a(12));
        g0 g0Var = new g0();
        this.f3346a = g0Var;
        this.f3347b = new h0();
        d dVar = new d();
        dVar.f2552a = g0Var;
        dVar.f2553b = ImmutableList.of();
        dVar.c = ImmutableMap.of();
        this.c = dVar;
        this.f3348d = new SparseArray();
    }

    public final c A() {
        return C((q) this.c.f2554d);
    }

    public final c B(i0 i0Var, int i3, q qVar) {
        q qVar2 = i0Var.o() ? null : qVar;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        boolean z10 = i0Var.equals(this.f3350f.h1()) && i3 == this.f3350f.i1();
        long jC = 0;
        if (qVar2 == null || !qVar2.a()) {
            if (z10) {
                jC = this.f3350f.b1();
            } else if (!i0Var.o()) {
                jC = AbstractC1137f.c(i0Var.m(i3, this.f3347b, 0L).f20820l);
            }
        } else if (z10 && this.f3350f.d1() == qVar2.f35604b && this.f3350f.e1() == qVar2.c) {
            jC = this.f3350f.g1();
        }
        return new c(jElapsedRealtime, i0Var, i3, qVar2, jC, this.f3350f.h1(), this.f3350f.i1(), (q) this.c.f2554d, this.f3350f.g1(), this.f3350f.n1());
    }

    public final c C(q qVar) {
        this.f3350f.getClass();
        i0 i0Var = qVar == null ? null : (i0) ((ImmutableMap) this.c.c).get(qVar);
        if (qVar != null && i0Var != null) {
            return B(i0Var, i0Var.g(qVar.f35603a, this.f3346a).c, qVar);
        }
        int iI1 = this.f3350f.i1();
        i0 i0VarH1 = this.f3350f.h1();
        if (iI1 >= i0VarH1.n()) {
            i0VarH1 = i0.f20829a;
        }
        return B(i0VarH1, iI1, null);
    }

    public final c D(int i3, q qVar) {
        this.f3350f.getClass();
        i0 i0Var = i0.f20829a;
        if (qVar != null) {
            return ((i0) ((ImmutableMap) this.c.c).get(qVar)) != null ? C(qVar) : B(i0Var, i3, qVar);
        }
        i0 i0VarH1 = this.f3350f.h1();
        if (i3 < i0VarH1.n()) {
            i0Var = i0VarH1;
        }
        return B(i0Var, i3, null);
    }

    public final c E() {
        return C((q) this.c.f2556f);
    }

    public final void F(c cVar, int i3, j jVar) {
        this.f3348d.put(i3, cVar);
        m mVar = this.f3349e;
        mVar.b(i3, jVar);
        mVar.a();
    }

    @Override // com.google.android.exoplayer2.T, p044d4.f
    public final void b(p044d4.c cVar) {
        F(A(), 1007, new E.b(22));
    }

    @Override // com.google.android.exoplayer2.T, com.google.android.exoplayer2.S
    public final void c(int i3) {
        F(A(), 7, new a(0));
    }

    @Override // com.google.android.exoplayer2.T, com.google.android.exoplayer2.S
    public final void d(Q q3) {
        F(A(), 14, new E.b(23));
    }

    @Override // com.google.android.exoplayer2.T, com.google.android.exoplayer2.S
    public final void e(int i3, U u3, U u5) {
        Ac.c cVar = this.f3350f;
        cVar.getClass();
        d dVar = this.c;
        dVar.f2554d = d.q(cVar, (ImmutableList) dVar.f2553b, (q) dVar.f2555e, (g0) dVar.f2552a);
        F(A(), 12, new E.b(18));
    }

    @Override // com.google.android.exoplayer2.T, com.google.android.exoplayer2.S
    public final void f(E e10) {
        F(A(), 15, new E.b(10));
    }

    @Override // com.google.android.exoplayer2.T, com.google.android.exoplayer2.S
    public final void g(int i3) {
        Ac.c cVar = this.f3350f;
        cVar.getClass();
        d dVar = this.c;
        dVar.f2554d = d.q(cVar, (ImmutableList) dVar.f2553b, (q) dVar.f2555e, (g0) dVar.f2552a);
        dVar.v(cVar.h1());
        F(A(), 0, new E.b(9));
    }

    @Override // com.google.android.exoplayer2.T, com.google.android.exoplayer2.S
    public final void h(L l3, p301z4.m mVar) {
        F(A(), 2, new a(2));
    }

    @Override // com.google.android.exoplayer2.T, com.google.android.exoplayer2.S
    public final void i(O o3) {
        F(A(), 13, new E.b(24));
    }

    @Override // p146l4.u
    public final void j(int i3, q qVar, C2144h c2144h, p146l4.m mVar, IOException iOException, boolean z10) {
        F(D(i3, qVar), 1003, new a(11));
    }

    @Override // com.google.android.exoplayer2.T
    public final void k(boolean z10) {
        F(E(), 1017, new a(13));
    }

    @Override // com.google.android.exoplayer2.T
    public final void l(int i3, int i10) {
        F(E(), 1029, new a(3));
    }

    @Override // com.google.android.exoplayer2.T, com.google.android.exoplayer2.S
    public final void m() {
        F(A(), 9, new E.b(28));
    }

    @Override // com.google.android.exoplayer2.T, com.google.android.exoplayer2.S
    public final void n(boolean z10) {
        F(A(), 4, new E.b(11));
    }

    @Override // com.google.android.exoplayer2.T, com.google.android.exoplayer2.S
    public final void o(int i3, boolean z10) {
        F(A(), 6, new E.b(21));
    }

    @Override // com.google.android.exoplayer2.T, com.google.android.exoplayer2.S
    public final void p(com.google.android.exoplayer2.C c, int i3) {
        F(A(), 1, new E.b(29));
    }

    @Override // com.google.android.exoplayer2.T, com.google.android.exoplayer2.S
    public final void q(boolean z10) {
        F(A(), 8, new E.b(19));
    }

    @Override // com.google.android.exoplayer2.S
    public final void r(List list) {
        c cVarA = A();
        F(cVarA, 3, new G5.a(cVarA, list));
    }

    @Override // com.google.android.exoplayer2.S
    public final void s(int i3) {
        F(A(), 5, new E.b(17));
    }

    @Override // p146l4.u
    public final void t(int i3, q qVar, C2144h c2144h, p146l4.m mVar) {
        F(D(i3, qVar), 1001, new a(10));
    }

    @Override // p146l4.u
    public final void u(int i3, q qVar, C2144h c2144h, p146l4.m mVar) {
        F(D(i3, qVar), 1002, new a(9));
    }

    @Override // p146l4.u
    public final void v(int i3, q qVar, p146l4.m mVar) {
        F(D(i3, qVar), 1004, new E.b(20));
    }

    @Override // com.google.android.exoplayer2.S
    public final void w(PlaybackException playbackException) {
        p pVar;
        c cVarC = (!(playbackException instanceof ExoPlaybackException) || (pVar = ((ExoPlaybackException) playbackException).mediaPeriodId) == null) ? null : C(new q(pVar));
        if (cVarC == null) {
            cVarC = A();
        }
        F(cVarC, 11, new a(1));
    }

    @Override // com.google.android.exoplayer2.S
    public final void x(int i3, boolean z10) {
        F(A(), -1, new E.b(15));
    }

    @Override // p146l4.u
    public final void y(int i3, q qVar, C2144h c2144h, p146l4.m mVar) {
        F(D(i3, qVar), 1000, new a(5));
    }

    @Override // com.google.android.exoplayer2.T
    public final void z(v vVar) {
        F(E(), DfuException.ERROR_GATT_INVALID_PDU, new E.b(7));
    }
}
