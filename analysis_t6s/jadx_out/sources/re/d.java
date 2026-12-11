package re;

import androidx.compose.foundation.text.o;

/* JADX INFO: loaded from: classes5.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int[] f37547a;

    public d(byte[] bArr) {
        int i3;
        if (bArr.length <= 4) {
            throw new IllegalArgumentException("invalid encoding");
        }
        int iB = p000a.b.b(0, bArr);
        int i10 = iB - 1;
        int i11 = c.f37546a;
        if (i10 == 0) {
            i3 = 1;
        } else {
            i3 = 0;
            for (i10 = i10 < 0 ? -i10 : i10; i10 > 0; i10 >>>= 8) {
                i3++;
            }
        }
        if (bArr.length != (iB * i3) + 4) {
            throw new IllegalArgumentException("invalid encoding");
        }
        this.f37547a = new int[iB];
        for (int i12 = 0; i12 < iB; i12++) {
            int[] iArr = this.f37547a;
            int i13 = (i12 * i3) + 4;
            int i14 = 0;
            for (int i15 = i3 - 1; i15 >= 0; i15--) {
                i14 |= (bArr[i13 + i15] & 255) << (i15 * 8);
            }
            iArr[i12] = i14;
        }
        int[] iArr2 = this.f37547a;
        int length = iArr2.length;
        boolean[] zArr = new boolean[length];
        for (int i16 : iArr2) {
            if (i16 < 0 || i16 >= length || zArr[i16]) {
                throw new IllegalArgumentException("invalid encoding");
            }
            zArr[i16] = true;
        }
    }

    public final byte[] a() {
        int i3;
        int[] iArr = this.f37547a;
        int length = iArr.length;
        int i10 = length - 1;
        int i11 = c.f37546a;
        if (i10 == 0) {
            i3 = 1;
        } else {
            if (i10 < 0) {
                i10 = -i10;
            }
            i3 = 0;
            while (i10 > 0) {
                i3++;
                i10 >>>= 8;
            }
        }
        byte[] bArr = new byte[(length * i3) + 4];
        p000a.b.a(length, 0, bArr);
        for (int i12 = 0; i12 < length; i12++) {
            int i13 = iArr[i12];
            int i14 = (i12 * i3) + 4;
            for (int i15 = i3 - 1; i15 >= 0; i15--) {
                bArr[i14 + i15] = (byte) (i13 >>> (i15 * 8));
            }
        }
        return bArr;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof d) {
            return p000a.a.D(this.f37547a, ((d) obj).f37547a);
        }
        return false;
    }

    public final int hashCode() {
        return org.bouncycastle.util.d.i(this.f37547a);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("[");
        int[] iArr = this.f37547a;
        sb2.append(iArr[0]);
        String string = sb2.toString();
        for (int i3 = 1; i3 < iArr.length; i3++) {
            StringBuilder sbR = D0.c.r(string, ", ");
            sbR.append(iArr[i3]);
            string = sbR.toString();
        }
        return o.m(string, "]");
    }
}
