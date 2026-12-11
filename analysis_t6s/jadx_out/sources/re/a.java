package re;

import java.lang.reflect.Array;

/* JADX INFO: loaded from: classes5.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f37541a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f37542b;
    public int[][] c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f37543d;

    public a(a aVar) {
        this.f37542b = aVar.f37542b;
        this.f37541a = aVar.f37541a;
        this.f37543d = aVar.f37543d;
        this.c = new int[aVar.c.length][];
        int i3 = 0;
        while (true) {
            int[][] iArr = this.c;
            if (i3 >= iArr.length) {
                return;
            }
            int[] iArr2 = aVar.c[i3];
            int[] iArr3 = new int[iArr2.length];
            System.arraycopy(iArr2, 0, iArr3, 0, iArr2.length);
            iArr[i3] = iArr3;
            i3++;
        }
    }

    public final byte[] a() {
        int[][] iArr = this.c;
        int i3 = (this.f37542b + 7) >>> 3;
        int i10 = this.f37541a;
        int i11 = 8;
        byte[] bArr = new byte[(i3 * i10) + 8];
        p000a.b.a(i10, 0, bArr);
        p000a.b.a(this.f37542b, 4, bArr);
        int i12 = this.f37542b;
        int i13 = i12 >>> 5;
        int i14 = i12 & 31;
        for (int i15 = 0; i15 < this.f37541a; i15++) {
            int i16 = 0;
            while (i16 < i13) {
                p000a.b.a(iArr[i15][i16], i11, bArr);
                i16++;
                i11 += 4;
            }
            int i17 = 0;
            while (i17 < i14) {
                bArr[i11] = (byte) ((iArr[i15][i13] >>> i17) & 255);
                i17 += 8;
                i11++;
            }
        }
        return bArr;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        if (this.f37541a != aVar.f37541a || this.f37542b != aVar.f37542b || this.f37543d != aVar.f37543d) {
            return false;
        }
        for (int i3 = 0; i3 < this.f37541a; i3++) {
            if (!p000a.a.D(this.c[i3], aVar.c[i3])) {
                return false;
            }
        }
        return true;
    }

    public final int hashCode() {
        int i3 = (((this.f37541a * 31) + this.f37542b) * 31) + this.f37543d;
        for (int i10 = 0; i10 < this.f37541a; i10++) {
            i3 = (i3 * 31) + org.bouncycastle.util.d.i(this.c[i10]);
        }
        return i3;
    }

    public final String toString() {
        int[][] iArr = this.c;
        int i3 = this.f37543d;
        int i10 = this.f37542b & 31;
        int i11 = i10 == 0 ? i3 : i3 - 1;
        StringBuffer stringBuffer = new StringBuffer();
        for (int i12 = 0; i12 < this.f37541a; i12++) {
            stringBuffer.append(i12 + ": ");
            for (int i13 = 0; i13 < i11; i13++) {
                int i14 = iArr[i12][i13];
                for (int i15 = 0; i15 < 32; i15++) {
                    if (((i14 >>> i15) & 1) == 0) {
                        stringBuffer.append('0');
                    } else {
                        stringBuffer.append('1');
                    }
                }
                stringBuffer.append(' ');
            }
            int i16 = iArr[i12][i3 - 1];
            for (int i17 = 0; i17 < i10; i17++) {
                if (((i16 >>> i17) & 1) == 0) {
                    stringBuffer.append('0');
                } else {
                    stringBuffer.append('1');
                }
            }
            stringBuffer.append('\n');
        }
        return stringBuffer.toString();
    }

    public a(byte[] bArr) {
        if (bArr.length < 9) {
            throw new ArithmeticException("given array is not an encoded matrix over GF(2)");
        }
        this.f37541a = p000a.b.b(0, bArr);
        int iB = p000a.b.b(4, bArr);
        this.f37542b = iB;
        int i3 = this.f37541a;
        int i10 = ((iB + 7) >>> 3) * i3;
        if (i3 > 0) {
            int i11 = 8;
            if (i10 == bArr.length - 8) {
                int i12 = (iB + 31) >>> 5;
                this.f37543d = i12;
                this.c = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, i3, i12);
                int i13 = this.f37542b;
                int i14 = i13 >> 5;
                int i15 = i13 & 31;
                for (int i16 = 0; i16 < this.f37541a; i16++) {
                    int i17 = 0;
                    while (i17 < i14) {
                        this.c[i16][i17] = p000a.b.b(i11, bArr);
                        i17++;
                        i11 += 4;
                    }
                    int i18 = 0;
                    while (i18 < i15) {
                        int[] iArr = this.c[i16];
                        iArr[i14] = ((bArr[i11] & 255) << i18) ^ iArr[i14];
                        i18 += 8;
                        i11++;
                    }
                }
                return;
            }
        }
        throw new ArithmeticException("given array is not an encoded matrix over GF(2)");
    }
}
