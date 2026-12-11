package androidx.compose.foundation.layout;

import androidx.compose.ui.node.InterfaceC0788u;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class Y extends androidx.compose.ui.o implements InterfaceC0788u {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public U f8672n;

    @Override // androidx.compose.ui.node.InterfaceC0788u
    public final androidx.compose.ui.layout.I t(final androidx.compose.ui.layout.J j, androidx.compose.ui.layout.G g3, long j2) {
        float f10 = 0;
        if (Float.compare(this.f8672n.b(j.getLayoutDirection()), f10) < 0 || Float.compare(this.f8672n.d(), f10) < 0 || Float.compare(this.f8672n.c(j.getLayoutDirection()), f10) < 0 || Float.compare(this.f8672n.a(), f10) < 0) {
            throw new IllegalArgumentException("Padding must be non-negative");
        }
        int iL = j.L(this.f8672n.c(j.getLayoutDirection())) + j.L(this.f8672n.b(j.getLayoutDirection()));
        int iL2 = j.L(this.f8672n.a()) + j.L(this.f8672n.d());
        final androidx.compose.ui.layout.V vC = g3.C(kotlin.reflect.full.a.M(-iL, -iL2, j2));
        return j.S(kotlin.reflect.full.a.n(vC.f11483a + iL, j2), kotlin.reflect.full.a.m(vC.f11484b + iL2, j2), kotlin.collections.E.J(), new Function1() { // from class: androidx.compose.foundation.layout.PaddingValuesModifier$measure$2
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
                androidx.compose.ui.layout.V v3 = vC;
                androidx.compose.ui.layout.J j3 = j;
                androidx.compose.ui.layout.U.d(u3, v3, j3.L(this.f8672n.b(j3.getLayoutDirection())), j.L(this.f8672n.d()));
            }
        });
    }
}
