package androidx.compose.foundation.layout;

import androidx.compose.ui.node.InterfaceC0788u;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class Q extends androidx.compose.ui.o implements InterfaceC0788u {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public float f8648n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public float f8649o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f8650p;

    @Override // androidx.compose.ui.node.InterfaceC0788u
    public final androidx.compose.ui.layout.I t(final androidx.compose.ui.layout.J j, androidx.compose.ui.layout.G g3, long j2) {
        final androidx.compose.ui.layout.V vC = g3.C(j2);
        return j.S(vC.f11483a, vC.f11484b, kotlin.collections.E.J(), new Function1() { // from class: androidx.compose.foundation.layout.OffsetNode$measure$1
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
                Q q3 = this.this$0;
                if (q3.f8650p) {
                    androidx.compose.ui.layout.U.g(u3, vC, j.L(q3.f8648n), j.L(this.this$0.f8649o));
                } else {
                    androidx.compose.ui.layout.U.d(u3, vC, j.L(q3.f8648n), j.L(this.this$0.f8649o));
                }
            }
        });
    }
}
