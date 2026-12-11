package androidx.compose.ui;

import androidx.appcompat.widget.d1;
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
public final class s extends o implements InterfaceC0788u {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public float f12085n;

    @Override // androidx.compose.ui.node.InterfaceC0788u
    public final I t(J j, G g3, long j2) {
        final V vC = g3.C(j2);
        return j.S(vC.f11483a, vC.f11484b, E.J(), new Function1() { // from class: androidx.compose.ui.ZIndexNode$measure$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((U) obj);
                return kotlin.m.f33901a;
            }

            public final void invoke(U u3) {
                V v3 = vC;
                float f10 = this.f12085n;
                u3.getClass();
                U.c(v3, 0, 0, f10);
            }
        });
    }

    public final String toString() {
        return d1.q(new StringBuilder("ZIndexModifier(zIndex="), this.f12085n, ')');
    }
}
