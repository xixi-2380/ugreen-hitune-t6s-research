package p130jd;

import java.io.IOException;
import java.util.Arrays;
import org.bouncycastle.util.d;
import org.bouncycastle.util.h;
import p082g1.a;

/* JADX INFO: loaded from: classes5.dex */
public final class U extends AbstractC1924t implements InterfaceC1929y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f33648a;

    static {
        new C1907b(U.class, 7);
    }

    public U(byte[] bArr) {
        if (bArr == null) {
            throw new NullPointerException("'contents' cannot be null");
        }
        this.f33648a = bArr;
    }

    @Override // p130jd.InterfaceC1929y
    public final String getString() {
        return h.a(this.f33648a);
    }

    @Override // p130jd.AbstractC1924t
    public final boolean h(AbstractC1924t abstractC1924t) {
        if (abstractC1924t instanceof U) {
            return Arrays.equals(this.f33648a, ((U) abstractC1924t).f33648a);
        }
        return false;
    }

    @Override // p130jd.AbstractC1924t, p130jd.AbstractC1919n
    public final int hashCode() {
        return d.h(this.f33648a);
    }

    @Override // p130jd.AbstractC1924t
    public final void i(a aVar, boolean z10) throws IOException {
        aVar.p(25, this.f33648a, z10);
    }

    @Override // p130jd.AbstractC1924t
    public final boolean j() {
        return false;
    }

    @Override // p130jd.AbstractC1924t
    public final int n(boolean z10) {
        return a.i(this.f33648a.length, z10);
    }
}
