package kotlin.reflect.jvm.internal.impl.types.checker;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.s;
import kotlin.collections.u;
import kotlin.reflect.jvm.internal.impl.descriptors.Q;
import kotlin.reflect.jvm.internal.impl.types.A;
import kotlin.reflect.jvm.internal.impl.types.AbstractC2018c;
import kotlin.reflect.jvm.internal.impl.types.AbstractC2032q;
import kotlin.reflect.jvm.internal.impl.types.C2028m;
import kotlin.reflect.jvm.internal.impl.types.F;
import kotlin.reflect.jvm.internal.impl.types.K;
import kotlin.reflect.jvm.internal.impl.types.N;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.types.W;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorTypeKind;
import kotlin.reflect.jvm.internal.impl.types.model.ArgumentList;
import kotlin.reflect.jvm.internal.impl.types.model.CaptureStatus;
import kotlin.reflect.jvm.internal.impl.types.model.TypeVariance;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class o implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final o f34870a = new o();

    @Override // kotlin.reflect.jvm.internal.impl.types.checker.b
    public final boolean A(Pc.f fVar) {
        return h.D(fVar);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.checker.b
    public final void C(Pc.c cVar) {
        h.M(cVar);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.checker.b
    public final boolean D(Pc.c cVar, Pc.c cVar2) {
        return h.w(cVar, cVar2);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.checker.b
    public final boolean F(Pc.c cVar) {
        kotlin.jvm.internal.h.g(cVar, "<this>");
        return h.G(N(cVar)) && !h.H(cVar);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.checker.b
    public final Pc.e G(Pc.c cVar, int i3) {
        kotlin.jvm.internal.h.g(cVar, "<this>");
        if (i3 < 0 || i3 >= h.c(cVar)) {
            return null;
        }
        return h.p(cVar, i3);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.checker.b
    public final Pc.b H(Pc.b bVar) {
        return h.Z(this, bVar);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.checker.b
    public final Q I(Pc.f fVar, int i3) {
        return h.q(fVar, i3);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.checker.b
    public final CaptureStatus J(Pc.a aVar) {
        return h.k(aVar);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.checker.b
    public final boolean K(Pc.f fVar) {
        return h.x(fVar);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.checker.b
    public final int L(Pc.f fVar) {
        return h.R(fVar);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.checker.b
    public final W M(Pc.a aVar) {
        return h.O(aVar);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.checker.b
    public final K N(Pc.b bVar) {
        kotlin.jvm.internal.h.g(bVar, "<this>");
        A aH = h.h(bVar);
        if (aH == null) {
            aH = n(bVar);
        }
        return h.W(aH);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.checker.b
    public final boolean O(Pc.c cVar) {
        kotlin.jvm.internal.h.g(cVar, "<this>");
        A aH = h.h(cVar);
        return (aH != null ? h.e(this, aH) : null) != null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.checker.b
    public final F P(Pc.b bVar) {
        return h.i(bVar);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.checker.b
    public final boolean Q(Q q3, Pc.f fVar) {
        return h.v(q3, fVar);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.checker.b
    public final Pc.e R(Pc.d dVar, int i3) {
        kotlin.jvm.internal.h.g(dVar, "<this>");
        if (dVar instanceof Pc.c) {
            return h.p((Pc.b) dVar, i3);
        }
        if (dVar instanceof ArgumentList) {
            Pc.e eVar = ((ArgumentList) dVar).get(i3);
            kotlin.jvm.internal.h.f(eVar, "get(...)");
            return eVar;
        }
        throw new IllegalStateException(("unknown type argument list type: " + dVar + ", " + kotlin.jvm.internal.k.f33897a.b(dVar.getClass())).toString());
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.checker.b
    public final W S(Pc.e eVar) {
        return h.r(eVar);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.checker.b
    public final boolean T(Pc.f fVar) {
        return h.G(fVar);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.checker.b
    public final boolean U(Pc.a aVar) {
        return aVar instanceof Hc.a;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.checker.b
    public final Pc.e V(Pc.b bVar, int i3) {
        return h.p(bVar, i3);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.checker.b
    public final W W(Pc.c cVar, Pc.c cVar2) {
        return h.m(this, cVar, cVar2);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.checker.b
    public final boolean X(Pc.f fVar) {
        return h.A(fVar);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.checker.b
    public final a Y(Pc.c cVar) {
        return h.U(this, cVar);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.checker.b
    public final Collection Z(Pc.f fVar) {
        return h.V(fVar);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.checker.b
    public final boolean a(Pc.f fVar, Pc.f fVar2) {
        return h.b(fVar, fVar2);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.checker.b
    public final A a0(AbstractC2032q abstractC2032q) {
        return h.Y(abstractC2032q);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.checker.b
    public final boolean b(Pc.b receiver) {
        kotlin.jvm.internal.h.g(receiver, "$receiver");
        return receiver instanceof p307zc.e;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.checker.b
    public final TypeVariance b0(Q receiver) {
        kotlin.jvm.internal.h.g(receiver, "$receiver");
        Variance varianceF = receiver.F();
        kotlin.jvm.internal.h.f(varianceF, "getVariance(...)");
        return com.th3rdwave.safeareacontext.g.o(varianceF);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.checker.b
    public final N c(Hc.b bVar) {
        return h.T(bVar);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.checker.b
    public final A c0(Pc.c cVar, CaptureStatus captureStatus) {
        return h.j(cVar, captureStatus);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.checker.b
    public final Pc.a d(Pc.c cVar) {
        return h.e(this, cVar);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.checker.b
    public final boolean d0(Pc.f fVar) {
        return h.y(fVar);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.checker.b
    public final void e(Pc.c cVar) {
        h.L(cVar);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.checker.b
    public final boolean e0(Pc.b bVar) {
        kotlin.jvm.internal.h.g(bVar, "<this>");
        return !kotlin.jvm.internal.h.b(h.W(n(bVar)), h.W(f(bVar)));
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.checker.b
    public final A f(Pc.b bVar) {
        A aY;
        kotlin.jvm.internal.h.g(bVar, "<this>");
        AbstractC2032q abstractC2032qG = h.g(bVar);
        if (abstractC2032qG != null && (aY = h.Y(abstractC2032qG)) != null) {
            return aY;
        }
        A aH = h.h(bVar);
        kotlin.jvm.internal.h.d(aH);
        return aH;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.checker.b
    public final A f0(C2028m c2028m) {
        return h.Q(c2028m);
    }

    public final Pc.b g(Pc.b bVar) {
        A aA0;
        kotlin.jvm.internal.h.g(bVar, "<this>");
        A aH = h.h(bVar);
        return (aH == null || (aA0 = h.a0(aH, true)) == null) ? bVar : aA0;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.checker.b
    public final boolean g0(Pc.f fVar) {
        return h.z(fVar);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.checker.b
    public final boolean h(Pc.c cVar) {
        return h.F(cVar);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.checker.b
    public final boolean h0(W w) {
        kotlin.jvm.internal.h.g(w, "<this>");
        return h.F(n(w)) != h.F(f(w));
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.checker.b
    public final k i(Pc.a aVar) {
        return h.X(aVar);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.checker.b
    public final boolean i0(Pc.f fVar) {
        return h.E(fVar);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.checker.b
    public final boolean j0(Pc.c cVar) {
        return h.B(cVar);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.checker.b
    public final boolean k(Pc.c cVar) {
        kotlin.jvm.internal.h.g(cVar, "<this>");
        return h.D(h.W(cVar));
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.checker.b
    public final AbstractC2032q k0(Pc.b bVar) {
        return h.g(bVar);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.checker.b
    public final boolean m(Pc.b bVar) {
        kotlin.jvm.internal.h.g(bVar, "<this>");
        A aH = h.h(bVar);
        return (aH != null ? h.f(aH) : null) != null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.checker.b
    public final A m0(Pc.c cVar, boolean z10) {
        return h.a0(cVar, z10);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.checker.b
    public final A n(Pc.b bVar) {
        A aN;
        kotlin.jvm.internal.h.g(bVar, "<this>");
        AbstractC2032q abstractC2032qG = h.g(bVar);
        if (abstractC2032qG != null && (aN = h.N(abstractC2032qG)) != null) {
            return aN;
        }
        A aH = h.h(bVar);
        kotlin.jvm.internal.h.d(aH);
        return aH;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.checker.b
    public final boolean n0(Pc.e eVar) {
        return h.K(eVar);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.checker.b
    public final A o0(AbstractC2032q abstractC2032q) {
        return h.N(abstractC2032q);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.checker.b
    public final Collection p(Pc.c cVar) {
        return h.S(this, cVar);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.checker.b
    public final TypeVariance q(Pc.e eVar) {
        return h.t(eVar);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.checker.b
    public final int q0(Pc.d dVar) {
        kotlin.jvm.internal.h.g(dVar, "<this>");
        if (dVar instanceof Pc.c) {
            return h.c((Pc.b) dVar);
        }
        if (dVar instanceof ArgumentList) {
            return ((ArgumentList) dVar).size();
        }
        throw new IllegalStateException(("unknown type argument list type: " + dVar + ", " + kotlin.jvm.internal.k.f33897a.b(dVar.getClass())).toString());
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.checker.b
    public final K r(Pc.c cVar) {
        return h.W(cVar);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.checker.b
    public final W r0(Pc.b bVar) {
        return h.P(bVar);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.checker.b
    public final Pc.c s(Pc.c cVar) {
        A aQ;
        kotlin.jvm.internal.h.g(cVar, "<this>");
        C2028m c2028mF = h.f(cVar);
        return (c2028mF == null || (aQ = h.Q(c2028mF)) == null) ? cVar : aQ;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.checker.b
    public final C2028m s0(Pc.c cVar) {
        return h.f(cVar);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.checker.b
    public final int t(Pc.b bVar) {
        return h.c(bVar);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.checker.b
    public final boolean u(Pc.c cVar) {
        kotlin.jvm.internal.h.g(cVar, "<this>");
        return h.y(h.W(cVar));
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.checker.b
    public final Pc.d v(Pc.c cVar) {
        return h.d(cVar);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.checker.b
    public final void w(Pc.b bVar) {
        kotlin.jvm.internal.h.g(bVar, "<this>");
        h.g(bVar);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.checker.b
    public final boolean x(Pc.a aVar) {
        return h.J(aVar);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.checker.b
    public final W y(ArrayList arrayList) {
        A a2;
        int size = arrayList.size();
        if (size == 0) {
            throw new IllegalStateException("Expected some types");
        }
        if (size == 1) {
            return (W) s.S0(arrayList);
        }
        ArrayList arrayList2 = new ArrayList(u.h0(arrayList));
        Iterator it = arrayList.iterator();
        boolean z10 = false;
        boolean z11 = false;
        while (it.hasNext()) {
            W w = (W) it.next();
            z10 = z10 || AbstractC2018c.j(w);
            if (w instanceof A) {
                a2 = (A) w;
            } else {
                if (!(w instanceof AbstractC2032q)) {
                    throw new NoWhenBranchMatchedException();
                }
                a2 = ((AbstractC2032q) w).f34890b;
                z11 = true;
            }
            arrayList2.add(a2);
        }
        if (z10) {
            return Oc.i.c(ErrorTypeKind.INTERSECTION_OF_ERROR_TYPES, arrayList.toString());
        }
        q qVar = q.f34873a;
        if (!z11) {
            return qVar.b(arrayList2);
        }
        ArrayList arrayList3 = new ArrayList(u.h0(arrayList));
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            arrayList3.add(AbstractC2018c.D((W) it2.next()));
        }
        return AbstractC2018c.e(qVar.b(arrayList2), qVar.b(arrayList3));
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.checker.b
    public final A z(Pc.b bVar) {
        return h.h(bVar);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.checker.b
    public final void l(Pc.c cVar, Pc.f fVar) {
    }
}
