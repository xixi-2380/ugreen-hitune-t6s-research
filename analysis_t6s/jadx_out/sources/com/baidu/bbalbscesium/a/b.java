package com.baidu.bbalbscesium.a;

import androidx.appcompat.widget.d1;
import java.io.ObjectStreamField;
import java.io.Serializable;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;
import p167n.B;

/* JADX INFO: loaded from: classes.dex */
public class b implements Serializable, Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final /* synthetic */ boolean f15742a = true;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final ObjectStreamField[] f15743b = {new ObjectStreamField("bits", long[].class)};
    private long[] c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private transient int f15744d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private transient boolean f15745e;

    public b() {
        this.f15744d = 0;
        this.f15745e = false;
        g(64);
        this.f15745e = false;
    }

    public static b a(long[] jArr) {
        int length = jArr.length;
        while (length > 0 && jArr[length - 1] == 0) {
            length--;
        }
        return new b(Arrays.copyOf(jArr, length));
    }

    private static int f(int i3) {
        return i3 >> 6;
    }

    private void g(int i3) {
        this.c = new long[f(i3 - 1) + 1];
    }

    private void h(int i3) {
        long[] jArr = this.c;
        if (jArr.length < i3) {
            this.c = Arrays.copyOf(this.c, Math.max(jArr.length * 2, i3));
            this.f15745e = false;
        }
    }

    private void i(int i3) {
        int i10 = i3 + 1;
        if (this.f15744d < i10) {
            h(i10);
            this.f15744d = i10;
        }
    }

    public int b() {
        int i3 = this.f15744d;
        if (i3 == 0) {
            return 0;
        }
        return (64 - Long.numberOfLeadingZeros(this.c[i3 - 1])) + ((i3 - 1) * 64);
    }

    public int c() {
        int iBitCount = 0;
        for (int i3 = 0; i3 < this.f15744d; i3++) {
            iBitCount += Long.bitCount(this.c[i3]);
        }
        return iBitCount;
    }

    public Object clone() {
        if (!this.f15745e) {
            f();
        }
        try {
            b bVar = (b) super.clone();
            bVar.c = (long[]) this.c.clone();
            bVar.d();
            return bVar;
        } catch (CloneNotSupportedException unused) {
            throw new InternalError();
        }
    }

    public int d(int i3) {
        if (i3 < 0) {
            throw new IndexOutOfBoundsException(B.b(i3, "fromIndex < 0: "));
        }
        d();
        int iF = f(i3);
        if (iF >= this.f15744d) {
            return -1;
        }
        long j = this.c[iF] & ((-1) << i3);
        while (j == 0) {
            iF++;
            if (iF == this.f15744d) {
                return -1;
            }
            j = this.c[iF];
        }
        return Long.numberOfTrailingZeros(j) + (iF * 64);
    }

    public int e(int i3) {
        if (i3 < 0) {
            throw new IndexOutOfBoundsException(B.b(i3, "fromIndex < 0: "));
        }
        d();
        int iF = f(i3);
        if (iF >= this.f15744d) {
            return i3;
        }
        long j = (~this.c[iF]) & ((-1) << i3);
        while (j == 0) {
            iF++;
            int i10 = this.f15744d;
            if (iF == i10) {
                return i10 * 64;
            }
            j = ~this.c[iF];
        }
        return Long.numberOfTrailingZeros(j) + (iF * 64);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof b)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        b bVar = (b) obj;
        d();
        bVar.d();
        if (this.f15744d != bVar.f15744d) {
            return false;
        }
        for (int i3 = 0; i3 < this.f15744d; i3++) {
            if (this.c[i3] != bVar.c[i3]) {
                return false;
            }
        }
        return true;
    }

    public int hashCode() {
        int i3 = this.f15744d;
        long j = 1234;
        while (true) {
            int i10 = i3 - 1;
            if (i10 < 0) {
                return (int) ((j >> 32) ^ j);
            }
            j ^= this.c[i10] * ((long) i3);
            i3 = i10;
        }
    }

    public String toString() {
        d();
        int i3 = this.f15744d;
        StringBuilder sb2 = new StringBuilder(((i3 > 128 ? c() : i3 * 64) * 6) + 2);
        sb2.append('{');
        int iD = d(0);
        if (iD != -1) {
            sb2.append(iD);
            int i10 = iD + 1;
            while (true) {
                int iD2 = d(i10);
                if (iD2 < 0) {
                    break;
                }
                int iE = e(iD2);
                while (true) {
                    sb2.append(", ");
                    sb2.append(iD2);
                    int i11 = iD2 + 1;
                    if (i11 >= iE) {
                        break;
                    }
                    iD2 = i11;
                }
                i10 = iD2 + 2;
            }
        }
        sb2.append('}');
        return sb2.toString();
    }

    public b(int i3) {
        this.f15744d = 0;
        this.f15745e = false;
        if (i3 < 0) {
            throw new NegativeArraySizeException(B.b(i3, "nbits < 0: "));
        }
        g(i3);
        this.f15745e = true;
    }

    private void f() {
        int i3 = this.f15744d;
        long[] jArr = this.c;
        if (i3 != jArr.length) {
            this.c = Arrays.copyOf(jArr, i3);
            d();
        }
    }

    public void a(int i3) {
        if (i3 < 0) {
            throw new IndexOutOfBoundsException(B.b(i3, "bitIndex < 0: "));
        }
        int iF = f(i3);
        i(iF);
        long[] jArr = this.c;
        jArr[iF] = jArr[iF] | (1 << i3);
        d();
    }

    public void b(int i3) {
        if (i3 < 0) {
            throw new IndexOutOfBoundsException(B.b(i3, "bitIndex < 0: "));
        }
        int iF = f(i3);
        if (iF >= this.f15744d) {
            return;
        }
        long[] jArr = this.c;
        jArr[iF] = jArr[iF] & (~(1 << i3));
        e();
        d();
    }

    public b c(int i3, int i10) {
        long j;
        int i11 = i10;
        d(i3, i10);
        d();
        int iB = b();
        int i12 = 0;
        if (iB <= i3 || i3 == i11) {
            return new b(0);
        }
        if (i11 > iB) {
            i11 = iB;
        }
        int i13 = i11 - i3;
        b bVar = new b(i13);
        int iF = f(i13 - 1);
        int i14 = iF + 1;
        int iF2 = f(i3);
        int i15 = i3 & 63;
        boolean z10 = i15 == 0;
        while (i12 < iF) {
            long[] jArr = bVar.c;
            long[] jArr2 = this.c;
            jArr[i12] = z10 ? jArr2[iF2] : (jArr2[iF2] >>> i3) | (jArr2[iF2 + 1] << (-i3));
            i12++;
            iF2++;
        }
        long j2 = (-1) >>> (-i11);
        long[] jArr3 = bVar.c;
        if (((i11 - 1) & 63) < i15) {
            long[] jArr4 = this.c;
            j = ((jArr4[iF2 + 1] & j2) << (-i3)) | (jArr4[iF2] >>> i3);
        } else {
            j = (this.c[iF2] & j2) >>> i3;
        }
        jArr3[iF] = j;
        bVar.f15744d = i14;
        bVar.e();
        bVar.d();
        return bVar;
    }

    public void c(b bVar) {
        int iMin = Math.min(this.f15744d, bVar.f15744d);
        int i3 = this.f15744d;
        int i10 = bVar.f15744d;
        if (i3 < i10) {
            h(i10);
            this.f15744d = bVar.f15744d;
        }
        for (int i11 = 0; i11 < iMin; i11++) {
            long[] jArr = this.c;
            jArr[i11] = jArr[i11] ^ bVar.c[i11];
        }
        int i12 = bVar.f15744d;
        if (iMin < i12) {
            System.arraycopy(bVar.c, iMin, this.c, iMin, i12 - iMin);
        }
        e();
        d();
    }

    public boolean c(int i3) {
        if (i3 < 0) {
            throw new IndexOutOfBoundsException(B.b(i3, "bitIndex < 0: "));
        }
        d();
        int iF = f(i3);
        return iF < this.f15744d && (this.c[iF] & (1 << i3)) != 0;
    }

    private void d() {
        int i3;
        int i10;
        boolean z10 = f15742a;
        if (!z10 && (i10 = this.f15744d) != 0 && this.c[i10 - 1] == 0) {
            throw new AssertionError();
        }
        if (!z10 && ((i3 = this.f15744d) < 0 || i3 > this.c.length)) {
            throw new AssertionError();
        }
        if (z10) {
            return;
        }
        int i11 = this.f15744d;
        long[] jArr = this.c;
        if (i11 != jArr.length && jArr[i11] != 0) {
            throw new AssertionError();
        }
    }

    private void e() {
        int i3 = this.f15744d - 1;
        while (i3 >= 0 && this.c[i3] == 0) {
            i3--;
        }
        this.f15744d = i3 + 1;
    }

    private b(long[] jArr) {
        this.f15744d = 0;
        this.f15745e = false;
        this.c = jArr;
        this.f15744d = jArr.length;
        d();
    }

    private static void d(int i3, int i10) {
        if (i3 < 0) {
            throw new IndexOutOfBoundsException(B.b(i3, "fromIndex < 0: "));
        }
        if (i10 < 0) {
            throw new IndexOutOfBoundsException(B.b(i10, "toIndex < 0: "));
        }
        if (i3 > i10) {
            throw new IndexOutOfBoundsException(d1.k(i3, i10, "fromIndex: ", " > toIndex: "));
        }
    }

    public void a(int i3, int i10) {
        d(i3, i10);
        if (i3 == i10) {
            return;
        }
        int iF = f(i3);
        int iF2 = f(i10 - 1);
        i(iF2);
        long j = (-1) << i3;
        long j2 = (-1) >>> (-i10);
        if (iF == iF2) {
            long[] jArr = this.c;
            jArr[iF] = (j2 & j) | jArr[iF];
        } else {
            long[] jArr2 = this.c;
            jArr2[iF] = j | jArr2[iF];
            while (true) {
                iF++;
                if (iF >= iF2) {
                    break;
                } else {
                    this.c[iF] = -1;
                }
            }
            long[] jArr3 = this.c;
            jArr3[iF2] = j2 | jArr3[iF2];
        }
        d();
    }

    public void b(int i3, int i10) {
        int iF;
        d(i3, i10);
        if (i3 != i10 && (iF = f(i3)) < this.f15744d) {
            int iF2 = f(i10 - 1);
            if (iF2 >= this.f15744d) {
                i10 = b();
                iF2 = this.f15744d - 1;
            }
            long j = (-1) << i3;
            long j2 = (-1) >>> (-i10);
            if (iF == iF2) {
                long[] jArr = this.c;
                jArr[iF] = (~(j2 & j)) & jArr[iF];
            } else {
                long[] jArr2 = this.c;
                jArr2[iF] = (~j) & jArr2[iF];
                while (true) {
                    iF++;
                    if (iF >= iF2) {
                        break;
                    } else {
                        this.c[iF] = 0;
                    }
                }
                long[] jArr3 = this.c;
                jArr3[iF2] = (~j2) & jArr3[iF2];
            }
            e();
            d();
        }
    }

    public void a(int i3, int i10, boolean z10) {
        if (z10) {
            a(i3, i10);
        } else {
            b(i3, i10);
        }
    }

    public void b(b bVar) {
        if (this == bVar) {
            return;
        }
        int iMin = Math.min(this.f15744d, bVar.f15744d);
        int i3 = this.f15744d;
        int i10 = bVar.f15744d;
        if (i3 < i10) {
            h(i10);
            this.f15744d = bVar.f15744d;
        }
        for (int i11 = 0; i11 < iMin; i11++) {
            long[] jArr = this.c;
            jArr[i11] = jArr[i11] | bVar.c[i11];
        }
        if (iMin < bVar.f15744d) {
            System.arraycopy(bVar.c, iMin, this.c, iMin, this.f15744d - iMin);
        }
        d();
    }

    public void a(int i3, boolean z10) {
        if (z10) {
            a(i3);
        } else {
            b(i3);
        }
    }

    public void a(b bVar) {
        if (this == bVar) {
            return;
        }
        while (true) {
            int i3 = this.f15744d;
            if (i3 <= bVar.f15744d) {
                break;
            }
            long[] jArr = this.c;
            int i10 = i3 - 1;
            this.f15744d = i10;
            jArr[i10] = 0;
        }
        for (int i11 = 0; i11 < this.f15744d; i11++) {
            long[] jArr2 = this.c;
            jArr2[i11] = jArr2[i11] & bVar.c[i11];
        }
        e();
        d();
    }

    public byte[] a() {
        int i3 = this.f15744d;
        if (i3 == 0) {
            return new byte[0];
        }
        int i10 = i3 - 1;
        int i11 = i10 * 8;
        for (long j = this.c[i10]; j != 0; j >>>= 8) {
            i11++;
        }
        byte[] bArr = new byte[i11];
        ByteBuffer byteBufferOrder = ByteBuffer.wrap(bArr).order(ByteOrder.LITTLE_ENDIAN);
        for (int i12 = 0; i12 < i10; i12++) {
            byteBufferOrder.putLong(this.c[i12]);
        }
        for (long j2 = this.c[i10]; j2 != 0; j2 >>>= 8) {
            byteBufferOrder.put((byte) (255 & j2));
        }
        return bArr;
    }

    public void d(b bVar) {
        for (int iMin = Math.min(this.f15744d, bVar.f15744d) - 1; iMin >= 0; iMin--) {
            long[] jArr = this.c;
            jArr[iMin] = jArr[iMin] & (~bVar.c[iMin]);
        }
        e();
        d();
    }
}
