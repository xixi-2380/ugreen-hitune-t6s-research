package androidx.compose.foundation.layout;

import androidx.compose.ui.layout.InterfaceC0755l;
import androidx.compose.ui.node.InterfaceC0788u;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class k0 extends androidx.compose.ui.o implements InterfaceC0788u {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public float f8729n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public float f8730o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public float f8731p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public float f8732q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f8733r;

    /* JADX WARN: Code duplicated, block: B:23:0x0043  */
    public final long M0(androidx.compose.ui.layout.J j) {
        int iL;
        int iL2;
        int iL3;
        int i3 = 0;
        if (T.e.a(this.f8731p, Float.NaN)) {
            iL = Integer.MAX_VALUE;
        } else {
            iL = j.L(this.f8731p);
            if (iL < 0) {
                iL = 0;
            }
        }
        if (T.e.a(this.f8732q, Float.NaN)) {
            iL2 = Integer.MAX_VALUE;
        } else {
            iL2 = j.L(this.f8732q);
            if (iL2 < 0) {
                iL2 = 0;
            }
        }
        if (T.e.a(this.f8729n, Float.NaN)) {
            iL3 = 0;
        } else {
            iL3 = j.L(this.f8729n);
            if (iL3 > iL) {
                iL3 = iL;
            }
            if (iL3 < 0) {
                iL3 = 0;
            }
            if (iL3 == Integer.MAX_VALUE) {
                iL3 = 0;
            }
        }
        if (!T.e.a(this.f8730o, Float.NaN)) {
            int iL4 = j.L(this.f8730o);
            if (iL4 > iL2) {
                iL4 = iL2;
            }
            if (iL4 < 0) {
                iL4 = 0;
            }
            if (iL4 != Integer.MAX_VALUE) {
                i3 = iL4;
            }
        }
        return kotlin.reflect.full.a.a(iL3, iL, i3, iL2);
    }

    @Override // androidx.compose.ui.node.InterfaceC0788u
    public final int d(androidx.compose.ui.node.L l3, InterfaceC0755l interfaceC0755l, int i3) {
        long jM0 = M0(l3);
        return T.a.g(jM0) ? T.a.i(jM0) : kotlin.reflect.full.a.n(interfaceC0755l.A(i3), jM0);
    }

    @Override // androidx.compose.ui.node.InterfaceC0788u
    public final int p(androidx.compose.ui.node.L l3, InterfaceC0755l interfaceC0755l, int i3) {
        long jM0 = M0(l3);
        return T.a.f(jM0) ? T.a.h(jM0) : kotlin.reflect.full.a.m(interfaceC0755l.t(i3), jM0);
    }

    @Override // androidx.compose.ui.node.InterfaceC0788u
    public final int r(androidx.compose.ui.node.L l3, InterfaceC0755l interfaceC0755l, int i3) {
        long jM0 = M0(l3);
        return T.a.g(jM0) ? T.a.i(jM0) : kotlin.reflect.full.a.n(interfaceC0755l.B(i3), jM0);
    }

    @Override // androidx.compose.ui.node.InterfaceC0788u
    public final int s(androidx.compose.ui.node.L l3, InterfaceC0755l interfaceC0755l, int i3) {
        long jM0 = M0(l3);
        return T.a.f(jM0) ? T.a.h(jM0) : kotlin.reflect.full.a.m(interfaceC0755l.d(i3), jM0);
    }

    @Override // androidx.compose.ui.node.InterfaceC0788u
    public final androidx.compose.ui.layout.I t(androidx.compose.ui.layout.J j, androidx.compose.ui.layout.G g3, long j2) {
        int iK;
        int i3;
        int iJ;
        int iH;
        long jA;
        long jM0 = M0(j);
        if (this.f8733r) {
            jA = kotlin.reflect.full.a.l(j2, jM0);
        } else {
            if (T.e.a(this.f8729n, Float.NaN)) {
                iK = T.a.k(j2);
                int i10 = T.a.i(jM0);
                if (iK > i10) {
                    iK = i10;
                }
            } else {
                iK = T.a.k(jM0);
            }
            if (T.e.a(this.f8731p, Float.NaN)) {
                i3 = T.a.i(j2);
                int iK2 = T.a.k(jM0);
                if (i3 < iK2) {
                    i3 = iK2;
                }
            } else {
                i3 = T.a.i(jM0);
            }
            if (T.e.a(this.f8730o, Float.NaN)) {
                iJ = T.a.j(j2);
                int iH2 = T.a.h(jM0);
                if (iJ > iH2) {
                    iJ = iH2;
                }
            } else {
                iJ = T.a.j(jM0);
            }
            if (T.e.a(this.f8732q, Float.NaN)) {
                iH = T.a.h(j2);
                int iJ2 = T.a.j(jM0);
                if (iH < iJ2) {
                    iH = iJ2;
                }
            } else {
                iH = T.a.h(jM0);
            }
            jA = kotlin.reflect.full.a.a(iK, i3, iJ, iH);
        }
        final androidx.compose.ui.layout.V vC = g3.C(jA);
        return j.S(vC.f11483a, vC.f11484b, kotlin.collections.E.J(), new Function1() { // from class: androidx.compose.foundation.layout.SizeNode$measure$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((androidx.compose.ui.layout.U) obj);
                return kotlin.m.f33901a;
            }

            public final void invoke(androidx.compose.ui.layout.U u3) {
                androidx.compose.ui.layout.U.g(u3, vC, 0, 0);
            }
        });
    }
}
