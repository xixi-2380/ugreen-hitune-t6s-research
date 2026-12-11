package androidx.compose.material3;

import androidx.compose.ui.layout.InterfaceC0761s;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class R3 extends Ac.c implements InterfaceC0761s {
    public final boolean c;

    public R3(boolean z10, Function1 function1) {
        super(function1, 6);
        this.c = z10;
    }

    @Override // Ac.c
    public final boolean equals(Object obj) {
        R3 r3 = obj instanceof R3 ? (R3) obj : null;
        return r3 != null && this.c == r3.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c);
    }

    @Override // androidx.compose.ui.layout.InterfaceC0761s
    public final androidx.compose.ui.layout.I t(androidx.compose.ui.layout.J j, androidx.compose.ui.layout.G g3, long j2) {
        final androidx.compose.ui.layout.V vC = g3.C(j2);
        return !this.c ? j.S(0, 0, kotlin.collections.E.J(), new Function1() { // from class: androidx.compose.material3.VisibleModifier$measure$1
            public final void invoke(androidx.compose.ui.layout.U u3) {
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((androidx.compose.ui.layout.U) obj);
                return kotlin.m.f33901a;
            }
        }) : j.S(vC.f11483a, vC.f11484b, kotlin.collections.E.J(), new Function1() { // from class: androidx.compose.material3.VisibleModifier$measure$2
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((androidx.compose.ui.layout.U) obj);
                return kotlin.m.f33901a;
            }

            public final void invoke(androidx.compose.ui.layout.U u3) {
                androidx.compose.ui.layout.U.d(u3, vC, 0, 0);
            }
        });
    }
}
