package androidx.compose.foundation.layout;

import androidx.compose.ui.node.InterfaceC0788u;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class T extends androidx.compose.ui.o implements InterfaceC0788u {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public float f8658n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public float f8659o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public float f8660p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public float f8661q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f8662r;

    @Override // androidx.compose.ui.node.InterfaceC0788u
    public final androidx.compose.ui.layout.I t(final androidx.compose.ui.layout.J j, androidx.compose.ui.layout.G g3, long j2) {
        int iL = j.L(this.f8660p) + j.L(this.f8658n);
        int iL2 = j.L(this.f8661q) + j.L(this.f8659o);
        final androidx.compose.ui.layout.V vC = g3.C(kotlin.reflect.full.a.M(-iL, -iL2, j2));
        return j.S(kotlin.reflect.full.a.n(vC.f11483a + iL, j2), kotlin.reflect.full.a.m(vC.f11484b + iL2, j2), kotlin.collections.E.J(), new Function1() { // from class: androidx.compose.foundation.layout.PaddingNode$measure$1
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
                T t3 = this.this$0;
                if (t3.f8662r) {
                    androidx.compose.ui.layout.U.g(u3, vC, j.L(t3.f8658n), j.L(this.this$0.f8659o));
                } else {
                    androidx.compose.ui.layout.U.d(u3, vC, j.L(t3.f8658n), j.L(this.this$0.f8659o));
                }
            }
        });
    }
}
