package p130jd;

import java.io.IOException;
import java.util.Arrays;
import org.bouncycastle.util.d;
import p082g1.a;

/* JADX INFO: renamed from: jd.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public final class C1914i extends AbstractC1924t {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final C1914i[] f33672b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f33673a;

    static {
        new C1907b(C1914i.class, 3);
        f33672b = new C1914i[12];
    }

    public C1914i(byte[] bArr, boolean z10) {
        if (C1917l.z(bArr)) {
            throw new IllegalArgumentException("malformed enumerated");
        }
        int i3 = 0;
        if ((bArr[0] & 128) != 0) {
            throw new IllegalArgumentException("enumerated must be non-negative");
        }
        this.f33673a = z10 ? d.b(bArr) : bArr;
        int length = bArr.length - 1;
        while (i3 < length) {
            byte b10 = bArr[i3];
            i3++;
            if (b10 != (bArr[i3] >> 7)) {
                return;
            }
        }
    }

    public static C1914i s(byte[] bArr, boolean z10) {
        if (bArr.length > 1) {
            return new C1914i(bArr, z10);
        }
        if (bArr.length == 0) {
            throw new IllegalArgumentException("ENUMERATED has zero length");
        }
        int i3 = bArr[0] & 255;
        if (i3 >= 12) {
            return new C1914i(bArr, z10);
        }
        C1914i[] c1914iArr = f33672b;
        C1914i c1914i = c1914iArr[i3];
        if (c1914i != null) {
            return c1914i;
        }
        C1914i c1914i2 = new C1914i(bArr, z10);
        c1914iArr[i3] = c1914i2;
        return c1914i2;
    }

    @Override // p130jd.AbstractC1924t
    public final boolean h(AbstractC1924t abstractC1924t) {
        if (abstractC1924t instanceof C1914i) {
            return Arrays.equals(this.f33673a, ((C1914i) abstractC1924t).f33673a);
        }
        return false;
    }

    @Override // p130jd.AbstractC1924t, p130jd.AbstractC1919n
    public final int hashCode() {
        return d.h(this.f33673a);
    }

    @Override // p130jd.AbstractC1924t
    public final void i(a aVar, boolean z10) throws IOException {
        aVar.p(10, this.f33673a, z10);
    }

    @Override // p130jd.AbstractC1924t
    public final boolean j() {
        return false;
    }

    @Override // p130jd.AbstractC1924t
    public final int n(boolean z10) {
        return a.i(this.f33673a.length, z10);
    }
}
