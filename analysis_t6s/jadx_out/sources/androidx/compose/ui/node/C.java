package androidx.compose.ui.node;

import androidx.compose.ui.layout.AbstractC0744a;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C extends AbstractC0769a {
    public final /* synthetic */ int j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C(InterfaceC0770b interfaceC0770b, int i3) {
        super(interfaceC0770b);
        this.j = i3;
    }

    @Override // androidx.compose.ui.node.AbstractC0769a
    public final long b(Y y6, long j) {
        switch (this.j) {
            case 0:
                return y6.e1(j);
            default:
                M mM0 = y6.M0();
                kotlin.jvm.internal.h.d(mM0);
                long j2 = mM0.j;
                int i3 = T.i.c;
                return F.c.g(p000a.a.b((int) (j2 >> 32), (int) (j2 & 4294967295L)), j);
        }
    }

    @Override // androidx.compose.ui.node.AbstractC0769a
    public final Map c(Y y6) {
        switch (this.j) {
            case 0:
                return y6.x0().a();
            default:
                M mM0 = y6.M0();
                kotlin.jvm.internal.h.d(mM0);
                return mM0.x0().a();
        }
    }

    @Override // androidx.compose.ui.node.AbstractC0769a
    public final int d(Y y6, AbstractC0744a abstractC0744a) {
        switch (this.j) {
            case 0:
                return y6.P(abstractC0744a);
            default:
                M mM0 = y6.M0();
                kotlin.jvm.internal.h.d(mM0);
                return mM0.P(abstractC0744a);
        }
    }
}
