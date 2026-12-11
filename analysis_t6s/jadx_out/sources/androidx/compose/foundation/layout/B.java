package androidx.compose.foundation.layout;

import androidx.compose.ui.node.InterfaceC0788u;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class B extends androidx.compose.ui.o implements InterfaceC0788u {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public Direction f8600n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public float f8601o;

    @Override // androidx.compose.ui.node.InterfaceC0788u
    public final androidx.compose.ui.layout.I t(androidx.compose.ui.layout.J j, androidx.compose.ui.layout.G g3, long j2) {
        int iK;
        int i3;
        int iH;
        int iP;
        if (!T.a.e(j2) || this.f8600n == Direction.Vertical) {
            iK = T.a.k(j2);
            i3 = T.a.i(j2);
        } else {
            iK = p000a.a.p(p078fc.b.X(T.a.i(j2) * this.f8601o), T.a.k(j2), T.a.i(j2));
            i3 = iK;
        }
        if (!T.a.d(j2) || this.f8600n == Direction.Horizontal) {
            int iJ = T.a.j(j2);
            iH = T.a.h(j2);
            iP = iJ;
        } else {
            iP = p000a.a.p(p078fc.b.X(T.a.h(j2) * this.f8601o), T.a.j(j2), T.a.h(j2));
            iH = iP;
        }
        final androidx.compose.ui.layout.V vC = g3.C(kotlin.reflect.full.a.a(iK, i3, iP, iH));
        return j.S(vC.f11483a, vC.f11484b, kotlin.collections.E.J(), new Function1() { // from class: androidx.compose.foundation.layout.FillNode$measure$1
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
