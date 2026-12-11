package p130jd;

import java.io.IOException;
import p082g1.a;

/* JADX INFO: loaded from: classes5.dex */
public final class J extends AbstractC1928x {
    @Override // p130jd.AbstractC1924t
    public final void i(a aVar, boolean z10) throws IOException {
        aVar.q(49, z10, this.f33710a);
    }

    @Override // p130jd.AbstractC1924t
    public final int n(boolean z10) {
        int iN = z10 ? 4 : 3;
        for (InterfaceC1912g interfaceC1912g : this.f33710a) {
            iN += interfaceC1912g.e().n(true);
        }
        return iN;
    }
}
