package Td;

import java.math.BigInteger;
import okhttp3.internal.http.HttpStatusCodesKt;

/* JADX INFO: loaded from: classes5.dex */
public final class U extends Qd.i {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long[] f4959h;

    public U(BigInteger bigInteger) {
        super(2);
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.bitLength() > 409) {
            throw new IllegalArgumentException("x value invalid for SecT409FieldElement");
        }
        this.f4959h = com.facebook.imagepipeline.nativecode.b.B(bigInteger, HttpStatusCodesKt.HTTP_CONFLICT);
    }

    @Override // Qd.x
    public final Qd.x a(Qd.x xVar) {
        long[] jArr = ((U) xVar).f4959h;
        long[] jArr2 = this.f4959h;
        return new U(new long[]{jArr2[0] ^ jArr[0], jArr2[1] ^ jArr[1], jArr2[2] ^ jArr[2], jArr2[3] ^ jArr[3], jArr2[4] ^ jArr[4], jArr2[5] ^ jArr[5], jArr2[6] ^ jArr[6]});
    }

    @Override // Qd.x
    public final Qd.x b() {
        long[] jArr = this.f4959h;
        return new U(new long[]{jArr[0] ^ 1, jArr[1], jArr[2], jArr[3], jArr[4], jArr[5], jArr[6]});
    }

    @Override // Qd.x
    public final Qd.x e(Qd.x xVar) {
        return m(xVar.i());
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof U)) {
            return false;
        }
        long[] jArr = ((U) obj).f4959h;
        for (int i3 = 6; i3 >= 0; i3--) {
            if (this.f4959h[i3] != jArr[i3]) {
                return false;
            }
        }
        return true;
    }

    @Override // Qd.x
    public final int g() {
        return HttpStatusCodesKt.HTTP_CONFLICT;
    }

    public final int hashCode() {
        return org.bouncycastle.util.d.k(this.f4959h, 7) ^ 4090087;
    }

    @Override // Qd.x
    public final Qd.x i() {
        long[] jArr = new long[7];
        for (int i3 = 0; i3 < 7; i3++) {
            long[] jArr2 = this.f4959h;
            if (jArr2[i3] != 0) {
                long[] jArr3 = new long[7];
                long[] jArr4 = new long[7];
                long[] jArr5 = new long[7];
                long[] jArr6 = new long[13];
                AbstractC0251b.W(jArr2, jArr6);
                AbstractC0251b.N0(jArr6, jArr3);
                AbstractC0251b.G1(1, jArr3, jArr4);
                AbstractC0251b.p0(jArr3, jArr4, jArr3);
                AbstractC0251b.G1(1, jArr4, jArr4);
                AbstractC0251b.p0(jArr3, jArr4, jArr3);
                AbstractC0251b.G1(3, jArr3, jArr4);
                AbstractC0251b.p0(jArr3, jArr4, jArr3);
                AbstractC0251b.G1(6, jArr3, jArr4);
                AbstractC0251b.p0(jArr3, jArr4, jArr3);
                AbstractC0251b.G1(12, jArr3, jArr4);
                AbstractC0251b.p0(jArr3, jArr4, jArr5);
                AbstractC0251b.G1(24, jArr5, jArr3);
                AbstractC0251b.G1(24, jArr3, jArr4);
                AbstractC0251b.p0(jArr3, jArr4, jArr3);
                AbstractC0251b.G1(48, jArr3, jArr4);
                AbstractC0251b.p0(jArr3, jArr4, jArr3);
                AbstractC0251b.G1(96, jArr3, jArr4);
                AbstractC0251b.p0(jArr3, jArr4, jArr3);
                AbstractC0251b.G1(192, jArr3, jArr4);
                AbstractC0251b.p0(jArr3, jArr4, jArr3);
                AbstractC0251b.p0(jArr3, jArr5, jArr);
                return new U(jArr);
            }
        }
        throw new IllegalStateException();
    }

    @Override // Qd.x
    public final boolean j() {
        long[] jArr = this.f4959h;
        if (jArr[0] == 1) {
            for (int i3 = 1; i3 < 7; i3++) {
                if (jArr[i3] == 0) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // Qd.x
    public final boolean k() {
        for (int i3 = 0; i3 < 7; i3++) {
            if (this.f4959h[i3] != 0) {
                return false;
            }
        }
        return true;
    }

    @Override // Qd.x
    public final Qd.x m(Qd.x xVar) {
        long[] jArr = new long[7];
        AbstractC0251b.p0(this.f4959h, ((U) xVar).f4959h, jArr);
        return new U(jArr);
    }

    @Override // Qd.x
    public final Qd.x n(Qd.x xVar, Qd.x xVar2, Qd.x xVar3) {
        return o(xVar, xVar2, xVar3);
    }

    @Override // Qd.x
    public final Qd.x o(Qd.x xVar, Qd.x xVar2, Qd.x xVar3) {
        long[] jArr = ((U) xVar).f4959h;
        long[] jArr2 = ((U) xVar2).f4959h;
        long[] jArr3 = ((U) xVar3).f4959h;
        long[] jArr4 = new long[13];
        long[] jArr5 = new long[14];
        AbstractC0251b.G(this.f4959h, jArr, jArr5);
        for (int i3 = 0; i3 < 13; i3++) {
            jArr4[i3] = jArr4[i3] ^ jArr5[i3];
        }
        long[] jArr6 = new long[14];
        AbstractC0251b.G(jArr2, jArr3, jArr6);
        for (int i10 = 0; i10 < 13; i10++) {
            jArr4[i10] = jArr4[i10] ^ jArr6[i10];
        }
        long[] jArr7 = new long[7];
        AbstractC0251b.N0(jArr4, jArr7);
        return new U(jArr7);
    }

    @Override // Qd.x
    public final Qd.x q() {
        long[] jArr = this.f4959h;
        long jO = p289y3.a.O(jArr[0]);
        long jO2 = p289y3.a.O(jArr[1]);
        long j = (jO & 4294967295L) | (jO2 << 32);
        long j2 = (jO >>> 32) | (jO2 & (-4294967296L));
        long jO3 = p289y3.a.O(jArr[2]);
        long jO4 = p289y3.a.O(jArr[3]);
        long j3 = (jO3 & 4294967295L) | (jO4 << 32);
        long j9 = (jO3 >>> 32) | (jO4 & (-4294967296L));
        long jO5 = p289y3.a.O(jArr[4]);
        long jO6 = p289y3.a.O(jArr[5]);
        long j10 = (jO5 >>> 32) | (jO6 & (-4294967296L));
        long jO7 = p289y3.a.O(jArr[6]);
        long j11 = jO7 >>> 32;
        return new U(new long[]{j ^ (j2 << 44), (j3 ^ (j9 << 44)) ^ (j2 >>> 20), (((jO5 & 4294967295L) | (jO6 << 32)) ^ (j10 << 44)) ^ (j9 >>> 20), (((jO7 & 4294967295L) ^ (j11 << 44)) ^ (j10 >>> 20)) ^ (j2 << 13), ((jO7 >>> 52) ^ (j9 << 13)) ^ (j2 >>> 51), (j10 << 13) ^ (j9 >>> 51), (j11 << 13) ^ (j10 >>> 51)});
    }

    @Override // Qd.x
    public final Qd.x r() {
        long[] jArr = new long[7];
        long[] jArr2 = new long[13];
        AbstractC0251b.W(this.f4959h, jArr2);
        AbstractC0251b.N0(jArr2, jArr);
        return new U(jArr);
    }

    @Override // Qd.x
    public final Qd.x s(Qd.x xVar, Qd.x xVar2) {
        long[] jArr = ((U) xVar).f4959h;
        long[] jArr2 = ((U) xVar2).f4959h;
        long[] jArr3 = new long[13];
        long[] jArr4 = new long[13];
        AbstractC0251b.W(this.f4959h, jArr4);
        for (int i3 = 0; i3 < 13; i3++) {
            jArr3[i3] = jArr3[i3] ^ jArr4[i3];
        }
        long[] jArr5 = new long[14];
        AbstractC0251b.G(jArr, jArr2, jArr5);
        for (int i10 = 0; i10 < 13; i10++) {
            jArr3[i10] = jArr3[i10] ^ jArr5[i10];
        }
        long[] jArr6 = new long[7];
        AbstractC0251b.N0(jArr3, jArr6);
        return new U(jArr6);
    }

    @Override // Qd.x
    public final Qd.x t(int i3) {
        if (i3 < 1) {
            return this;
        }
        long[] jArr = new long[7];
        AbstractC0251b.G1(i3, this.f4959h, jArr);
        return new U(jArr);
    }

    @Override // Qd.x
    public final boolean v() {
        return (this.f4959h[0] & 1) != 0;
    }

    @Override // Qd.x
    public final BigInteger w() {
        byte[] bArr = new byte[56];
        for (int i3 = 0; i3 < 7; i3++) {
            long j = this.f4959h[i3];
            if (j != 0) {
                org.bouncycastle.util.d.s((6 - i3) << 3, j, bArr);
            }
        }
        return new BigInteger(1, bArr);
    }

    @Override // Qd.i
    public final Qd.x x() {
        long[] jArr = new long[13];
        long[] jArr2 = this.f4959h;
        long[] jArr3 = {jArr2[0], jArr2[1], jArr2[2], jArr2[3], jArr2[4], jArr2[5], jArr2[6]};
        for (int i3 = 1; i3 < 409; i3 += 2) {
            AbstractC0251b.W(jArr3, jArr);
            AbstractC0251b.N0(jArr, jArr3);
            AbstractC0251b.W(jArr3, jArr);
            AbstractC0251b.N0(jArr, jArr3);
            jArr3[0] = jArr3[0] ^ jArr2[0];
            jArr3[1] = jArr3[1] ^ jArr2[1];
            jArr3[2] = jArr3[2] ^ jArr2[2];
            jArr3[3] = jArr3[3] ^ jArr2[3];
            jArr3[4] = jArr3[4] ^ jArr2[4];
            jArr3[5] = jArr3[5] ^ jArr2[5];
            jArr3[6] = jArr3[6] ^ jArr2[6];
        }
        return new U(jArr3);
    }

    @Override // Qd.i
    public final boolean y() {
        return true;
    }

    @Override // Qd.i
    public final int z() {
        return ((int) this.f4959h[0]) & 1;
    }

    public U(long[] jArr) {
        super(2);
        this.f4959h = jArr;
    }

    @Override // Qd.x
    public final Qd.x p() {
        return this;
    }
}
