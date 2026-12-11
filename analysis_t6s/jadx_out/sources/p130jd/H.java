package p130jd;

import java.io.IOException;
import p082g1.a;

/* JADX INFO: loaded from: classes5.dex */
public final class H extends AbstractC1927w {
    @Override // p130jd.AbstractC1927w
    public final AbstractC1928x A() {
        return new J(false, this.f33709a);
    }

    @Override // p130jd.AbstractC1924t
    public final void i(a aVar, boolean z10) throws IOException {
        aVar.q(48, z10, this.f33709a);
    }

    @Override // p130jd.AbstractC1924t
    public final int n(boolean z10) {
        int iN = z10 ? 4 : 3;
        int length = this.f33709a.length;
        for (int i3 = 0; i3 < length; i3++) {
            iN += this.f33709a[i3].e().n(true);
        }
        return iN;
    }

    @Override // p130jd.AbstractC1927w
    public final AbstractC1908c x() {
        return new C(s());
    }

    @Override // p130jd.AbstractC1927w
    public final Q y() {
        return ((AbstractC1927w) r()).y();
    }

    @Override // p130jd.AbstractC1927w
    public final r z() {
        r[] rVarArrT = t();
        return new F(F.t(rVarArrT), rVarArrT);
    }
}
