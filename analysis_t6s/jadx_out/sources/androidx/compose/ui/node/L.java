package androidx.compose.ui.node;

import androidx.appcompat.widget.d1;
import androidx.compose.ui.layout.AbstractC0744a;
import java.util.Map;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class L extends androidx.compose.ui.layout.V implements androidx.compose.ui.layout.J {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f11642f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f11643g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final androidx.compose.ui.layout.D f11644h = new androidx.compose.ui.layout.D(this, 0);

    public static void A0(Y y6) {
        C c;
        Y y10 = y6.j;
        B b10 = y6.f11682i;
        if (!kotlin.jvm.internal.h.b(y10 != null ? y10.f11682i : null, b10)) {
            b10.f11548A.f11634o.f11618t.g();
            return;
        }
        InterfaceC0770b interfaceC0770bI = b10.f11548A.f11634o.i();
        if (interfaceC0770bI == null || (c = ((I) interfaceC0770bI).f11618t) == null) {
            return;
        }
        c.g();
    }

    public abstract void B0();

    @Override // androidx.compose.ui.layout.InterfaceC0756m
    public boolean F() {
        return false;
    }

    @Override // androidx.compose.ui.layout.V
    public final int P(AbstractC0744a abstractC0744a) {
        int iO0;
        if (!u0() || (iO0 = o0(abstractC0744a)) == Integer.MIN_VALUE) {
            return Integer.MIN_VALUE;
        }
        long j = this.f11486e;
        int i3 = T.i.c;
        return iO0 + ((int) (j & 4294967295L));
    }

    @Override // androidx.compose.ui.layout.J
    public final androidx.compose.ui.layout.I S(int i3, int i10, Map map, Function1 function1) {
        if ((i3 & (-16777216)) == 0 && ((-16777216) & i10) == 0) {
            return new K(i3, i10, map, function1, this);
        }
        throw new IllegalStateException(d1.l(i3, i10, "Size(", " x ", ") is out of range. Each dimension must be between 0 and 16777215.").toString());
    }

    public abstract int o0(AbstractC0744a abstractC0744a);

    public abstract L p0();

    public abstract boolean u0();

    public abstract B w0();

    public abstract androidx.compose.ui.layout.I x0();

    public abstract long y0();
}
