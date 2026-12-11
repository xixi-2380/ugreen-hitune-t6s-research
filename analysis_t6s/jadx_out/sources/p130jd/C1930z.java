package p130jd;

import java.io.IOException;
import java.util.Arrays;
import org.bouncycastle.util.d;
import org.bouncycastle.util.h;
import p082g1.a;

/* JADX INFO: renamed from: jd.z, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public final class C1930z extends AbstractC1924t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f33712a;

    static {
        new C1907b(C1930z.class, 20);
    }

    public C1930z(byte[] bArr) {
        byte b10;
        byte b11;
        if (bArr.length < 2) {
            throw new IllegalArgumentException("UTCTime string too short");
        }
        this.f33712a = bArr;
        if (bArr.length <= 0 || (b10 = bArr[0]) < 48 || b10 > 57 || bArr.length <= 1 || (b11 = bArr[1]) < 48 || b11 > 57) {
            throw new IllegalArgumentException("illegal characters in UTCTime string");
        }
    }

    @Override // p130jd.AbstractC1924t
    public final boolean h(AbstractC1924t abstractC1924t) {
        if (!(abstractC1924t instanceof C1930z)) {
            return false;
        }
        return Arrays.equals(this.f33712a, ((C1930z) abstractC1924t).f33712a);
    }

    @Override // p130jd.AbstractC1924t, p130jd.AbstractC1919n
    public final int hashCode() {
        return d.h(this.f33712a);
    }

    @Override // p130jd.AbstractC1924t
    public final void i(a aVar, boolean z10) throws IOException {
        aVar.p(23, this.f33712a, z10);
    }

    @Override // p130jd.AbstractC1924t
    public final boolean j() {
        return false;
    }

    @Override // p130jd.AbstractC1924t
    public final int n(boolean z10) {
        return a.i(this.f33712a.length, z10);
    }

    public final String toString() {
        return h.a(this.f33712a);
    }
}
