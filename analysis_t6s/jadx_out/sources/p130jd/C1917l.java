package p130jd;

import java.io.IOException;
import java.math.BigInteger;
import java.util.Arrays;
import org.bouncycastle.util.d;
import org.bouncycastle.util.f;
import p082g1.a;

/* JADX INFO: renamed from: jd.l, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public final class C1917l extends AbstractC1924t {
    public static final C1907b c = new C1907b(C1917l.class, 9);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f33679a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f33680b;

    public C1917l(long j) {
        this.f33679a = BigInteger.valueOf(j).toByteArray();
        this.f33680b = 0;
    }

    public static C1917l s(Object obj) {
        if (obj == null || (obj instanceof C1917l)) {
            return (C1917l) obj;
        }
        if (!(obj instanceof byte[])) {
            throw new IllegalArgumentException("illegal object in getInstance: ".concat(obj.getClass().getName()));
        }
        try {
            return (C1917l) c.Y0((byte[]) obj);
        } catch (Exception e10) {
            throw new IllegalArgumentException("encoding error in getInstance: " + e10.toString());
        }
    }

    public static int x(int i3, int i10, byte[] bArr) {
        int length = bArr.length;
        int iMax = Math.max(i3, length - 4);
        int i11 = i10 & bArr[iMax];
        while (true) {
            iMax++;
            if (iMax >= length) {
                return i11;
            }
            i11 = (i11 << 8) | (bArr[iMax] & 255);
        }
    }

    public static boolean z(byte[] bArr) {
        int length = bArr.length;
        if (length != 0) {
            return (length == 1 || bArr[0] != (bArr[1] >> 7) || f.b("org.bouncycastle.asn1.allow_unsafe_integer")) ? false : true;
        }
        return true;
    }

    public final long A() {
        byte[] bArr = this.f33679a;
        int length = bArr.length;
        int i3 = this.f33680b;
        if (length - i3 > 8) {
            throw new ArithmeticException("ASN.1 Integer out of long range");
        }
        int length2 = bArr.length;
        int iMax = Math.max(i3, length2 - 8);
        long j = bArr[iMax];
        while (true) {
            iMax++;
            if (iMax >= length2) {
                return j;
            }
            j = (j << 8) | ((long) (bArr[iMax] & 255));
        }
    }

    @Override // p130jd.AbstractC1924t
    public final boolean h(AbstractC1924t abstractC1924t) {
        if (abstractC1924t instanceof C1917l) {
            return Arrays.equals(this.f33679a, ((C1917l) abstractC1924t).f33679a);
        }
        return false;
    }

    @Override // p130jd.AbstractC1924t, p130jd.AbstractC1919n
    public final int hashCode() {
        return d.h(this.f33679a);
    }

    @Override // p130jd.AbstractC1924t
    public final void i(a aVar, boolean z10) throws IOException {
        aVar.p(2, this.f33679a, z10);
    }

    @Override // p130jd.AbstractC1924t
    public final boolean j() {
        return false;
    }

    @Override // p130jd.AbstractC1924t
    public final int n(boolean z10) {
        return a.i(this.f33679a.length, z10);
    }

    public final BigInteger t() {
        return new BigInteger(1, this.f33679a);
    }

    public final String toString() {
        return u().toString();
    }

    public final BigInteger u() {
        return new BigInteger(this.f33679a);
    }

    public final boolean v(int i3) {
        byte[] bArr = this.f33679a;
        int length = bArr.length;
        int i10 = this.f33680b;
        return length - i10 <= 4 && x(i10, -1, bArr) == i3;
    }

    public final int w() {
        byte[] bArr = this.f33679a;
        int length = bArr.length;
        int i3 = this.f33680b;
        int i10 = length - i3;
        if (i10 > 4 || (i10 == 4 && (bArr[i3] & 128) != 0)) {
            throw new ArithmeticException("ASN.1 Integer out of positive int range");
        }
        return x(i3, 255, bArr);
    }

    public final int y() {
        byte[] bArr = this.f33679a;
        int length = bArr.length;
        int i3 = this.f33680b;
        if (length - i3 <= 4) {
            return x(i3, -1, bArr);
        }
        throw new ArithmeticException("ASN.1 Integer out of int range");
    }

    public C1917l(BigInteger bigInteger) {
        this.f33679a = bigInteger.toByteArray();
        this.f33680b = 0;
    }

    public C1917l(byte[] bArr) {
        if (z(bArr)) {
            throw new IllegalArgumentException("malformed integer");
        }
        this.f33679a = bArr;
        int length = bArr.length - 1;
        int i3 = 0;
        while (i3 < length) {
            int i10 = i3 + 1;
            if (bArr[i3] != (bArr[i10] >> 7)) {
                break;
            } else {
                i3 = i10;
            }
        }
        this.f33680b = i3;
    }
}
