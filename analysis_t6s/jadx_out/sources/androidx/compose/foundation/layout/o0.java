package androidx.compose.foundation.layout;

import androidx.compose.ui.layout.InterfaceC0755l;
import androidx.compose.ui.node.InterfaceC0788u;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class o0 extends androidx.compose.ui.o implements InterfaceC0788u {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public float f8746n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public float f8747o;

    @Override // androidx.compose.ui.node.InterfaceC0788u
    public final int d(androidx.compose.ui.node.L l3, InterfaceC0755l interfaceC0755l, int i3) {
        int iA = interfaceC0755l.A(i3);
        int iL = !T.e.a(this.f8746n, Float.NaN) ? l3.L(this.f8746n) : 0;
        return iA < iL ? iL : iA;
    }

    @Override // androidx.compose.ui.node.InterfaceC0788u
    public final int p(androidx.compose.ui.node.L l3, InterfaceC0755l interfaceC0755l, int i3) {
        int iT = interfaceC0755l.t(i3);
        int iL = !T.e.a(this.f8747o, Float.NaN) ? l3.L(this.f8747o) : 0;
        return iT < iL ? iL : iT;
    }

    @Override // androidx.compose.ui.node.InterfaceC0788u
    public final int r(androidx.compose.ui.node.L l3, InterfaceC0755l interfaceC0755l, int i3) {
        int iB = interfaceC0755l.B(i3);
        int iL = !T.e.a(this.f8746n, Float.NaN) ? l3.L(this.f8746n) : 0;
        return iB < iL ? iL : iB;
    }

    @Override // androidx.compose.ui.node.InterfaceC0788u
    public final int s(androidx.compose.ui.node.L l3, InterfaceC0755l interfaceC0755l, int i3) {
        int iD = interfaceC0755l.d(i3);
        int iL = !T.e.a(this.f8747o, Float.NaN) ? l3.L(this.f8747o) : 0;
        return iD < iL ? iL : iD;
    }

    @Override // androidx.compose.ui.node.InterfaceC0788u
    public final androidx.compose.ui.layout.I t(androidx.compose.ui.layout.J j, androidx.compose.ui.layout.G g3, long j2) {
        int iK;
        int iJ = 0;
        if (T.e.a(this.f8746n, Float.NaN) || T.a.k(j2) != 0) {
            iK = T.a.k(j2);
        } else {
            iK = j.L(this.f8746n);
            int i3 = T.a.i(j2);
            if (iK > i3) {
                iK = i3;
            }
            if (iK < 0) {
                iK = 0;
            }
        }
        int i10 = T.a.i(j2);
        if (T.e.a(this.f8747o, Float.NaN) || T.a.j(j2) != 0) {
            iJ = T.a.j(j2);
        } else {
            int iL = j.L(this.f8747o);
            int iH = T.a.h(j2);
            if (iL > iH) {
                iL = iH;
            }
            if (iL >= 0) {
                iJ = iL;
            }
        }
        final androidx.compose.ui.layout.V vC = g3.C(kotlin.reflect.full.a.a(iK, i10, iJ, T.a.h(j2)));
        return j.S(vC.f11483a, vC.f11484b, kotlin.collections.E.J(), new Function1() { // from class: androidx.compose.foundation.layout.UnspecifiedConstraintsNode$measure$1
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
