package androidx.compose.material3;

import androidx.compose.ui.node.InterfaceC0777i;
import androidx.compose.ui.node.InterfaceC0788u;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class N1 extends androidx.compose.ui.o implements InterfaceC0777i, InterfaceC0788u {
    @Override // androidx.compose.ui.node.InterfaceC0788u
    public final androidx.compose.ui.layout.I t(androidx.compose.ui.layout.J j, androidx.compose.ui.layout.G g3, long j2) {
        long j3 = AbstractC0627s1.f10486b;
        final androidx.compose.ui.layout.V vC = g3.C(j2);
        boolean z10 = this.f11766m && ((Boolean) androidx.compose.ui.node.E.o(this, AbstractC0627s1.f10485a)).booleanValue();
        final int iMax = z10 ? Math.max(vC.f11483a, j.L(T.g.b(j3))) : vC.f11483a;
        final int iMax2 = z10 ? Math.max(vC.f11484b, j.L(T.g.a(j3))) : vC.f11484b;
        return j.S(iMax, iMax2, kotlin.collections.E.J(), new Function1() { // from class: androidx.compose.material3.MinimumInteractiveModifierNode$measure$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((androidx.compose.ui.layout.U) obj);
                return kotlin.m.f33901a;
            }

            public final void invoke(androidx.compose.ui.layout.U u3) {
                androidx.compose.ui.layout.U.d(u3, vC, p078fc.b.X((iMax - vC.f11483a) / 2.0f), p078fc.b.X((iMax2 - vC.f11484b) / 2.0f));
            }
        });
    }
}
