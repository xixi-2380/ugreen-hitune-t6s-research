package p130jd;

import java.io.IOException;
import java.util.Arrays;
import org.bouncycastle.util.d;
import org.bouncycastle.util.h;
import p082g1.a;

/* JADX INFO: loaded from: classes5.dex */
public final class a0 extends AbstractC1924t implements InterfaceC1929y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f33655a;

    static {
        new C1907b(a0.class, 15);
    }

    public a0(String str) {
        this.f33655a = h.b(str);
    }

    @Override // p130jd.InterfaceC1929y
    public final String getString() {
        return h.a(this.f33655a);
    }

    @Override // p130jd.AbstractC1924t
    public final boolean h(AbstractC1924t abstractC1924t) {
        if (abstractC1924t instanceof a0) {
            return Arrays.equals(this.f33655a, ((a0) abstractC1924t).f33655a);
        }
        return false;
    }

    @Override // p130jd.AbstractC1924t, p130jd.AbstractC1919n
    public final int hashCode() {
        return d.h(this.f33655a);
    }

    @Override // p130jd.AbstractC1924t
    public final void i(a aVar, boolean z10) throws IOException {
        aVar.p(19, this.f33655a, z10);
    }

    @Override // p130jd.AbstractC1924t
    public final boolean j() {
        return false;
    }

    @Override // p130jd.AbstractC1924t
    public final int n(boolean z10) {
        return a.i(this.f33655a.length, z10);
    }

    public final String toString() {
        return h.a(this.f33655a);
    }

    public a0(byte[] bArr) {
        this.f33655a = bArr;
    }
}
