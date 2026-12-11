package androidx.compose.foundation.lazy;

import androidx.compose.runtime.C0676f0;
import androidx.compose.ui.layout.G;
import androidx.compose.ui.layout.I;
import androidx.compose.ui.layout.J;
import androidx.compose.ui.layout.U;
import androidx.compose.ui.layout.V;
import androidx.compose.ui.node.InterfaceC0788u;
import kotlin.collections.E;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class u extends androidx.compose.ui.o implements InterfaceC0788u {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public float f9072n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public C0676f0 f9073o;

    @Override // androidx.compose.ui.node.InterfaceC0788u
    public final I t(J j, G g3, long j2) {
        C0676f0 c0676f0 = this.f9073o;
        int iX = (c0676f0 == null || ((Number) c0676f0.getValue()).intValue() == Integer.MAX_VALUE) ? Integer.MAX_VALUE : p078fc.b.X(((Number) c0676f0.getValue()).floatValue() * this.f9072n);
        int iK = iX != Integer.MAX_VALUE ? iX : T.a.k(j2);
        int iJ = T.a.j(j2);
        if (iX == Integer.MAX_VALUE) {
            iX = T.a.i(j2);
        }
        final V vC = g3.C(kotlin.reflect.full.a.a(iK, iX, iJ, T.a.h(j2)));
        return j.S(vC.f11483a, vC.f11484b, E.J(), new Function1() { // from class: androidx.compose.foundation.lazy.ParentSizeNode$measure$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((U) obj);
                return kotlin.m.f33901a;
            }

            public final void invoke(U u3) {
                U.d(u3, vC, 0, 0);
            }
        });
    }
}
