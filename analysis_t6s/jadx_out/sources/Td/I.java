package Td;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes5.dex */
public final class I extends Qd.i {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long[] f4941h;

    public I(BigInteger bigInteger) {
        super(2);
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.bitLength() > 193) {
            throw new IllegalArgumentException("x value invalid for SecT193FieldElement");
        }
        this.f4941h = com.facebook.imagepipeline.nativecode.b.B(bigInteger, 193);
    }

    @Override // Qd.x
    public final Qd.x a(Qd.x xVar) {
        long[] jArr = ((I) xVar).f4941h;
        long[] jArr2 = this.f4941h;
        return new I(new long[]{jArr2[0] ^ jArr[0], jArr2[1] ^ jArr[1], jArr2[2] ^ jArr[2], jArr2[3] ^ jArr[3]});
    }

    @Override // Qd.x
    public final Qd.x b() {
        long[] jArr = this.f4941h;
        return new I(new long[]{jArr[0] ^ 1, jArr[1], jArr[2], jArr[3]});
    }

    @Override // Qd.x
    public final Qd.x e(Qd.x xVar) {
        return m(xVar.i());
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof I) {
            return p000a.a.C(this.f4941h, ((I) obj).f4941h);
        }
        return false;
    }

    @Override // Qd.x
    public final int g() {
        return 193;
    }

    public final int hashCode() {
        return org.bouncycastle.util.d.k(this.f4941h, 4) ^ 1930015;
    }

    @Override // Qd.x
    public final Qd.x i() {
        long[] jArr = new long[4];
        long[] jArr2 = this.f4941h;
        if (p000a.a.b0(jArr2)) {
            throw new IllegalStateException();
        }
        long[] jArr3 = new long[4];
        long[] jArr4 = new long[4];
        long[] jArr5 = new long[8];
        AbstractC0251b.V(jArr2, jArr5);
        AbstractC0251b.H0(jArr5, jArr3);
        AbstractC0251b.A1(1, jArr3, jArr4);
        AbstractC0251b.j0(jArr3, jArr4, jArr3);
        AbstractC0251b.A1(1, jArr4, jArr4);
        AbstractC0251b.j0(jArr3, jArr4, jArr3);
        AbstractC0251b.A1(3, jArr3, jArr4);
        AbstractC0251b.j0(jArr3, jArr4, jArr3);
        AbstractC0251b.A1(6, jArr3, jArr4);
        AbstractC0251b.j0(jArr3, jArr4, jArr3);
        AbstractC0251b.A1(12, jArr3, jArr4);
        AbstractC0251b.j0(jArr3, jArr4, jArr3);
        AbstractC0251b.A1(24, jArr3, jArr4);
        AbstractC0251b.j0(jArr3, jArr4, jArr3);
        AbstractC0251b.A1(48, jArr3, jArr4);
        AbstractC0251b.j0(jArr3, jArr4, jArr3);
        AbstractC0251b.A1(96, jArr3, jArr4);
        AbstractC0251b.j0(jArr3, jArr4, jArr);
        return new I(jArr);
    }

    @Override // Qd.x
    public final boolean j() {
        return p000a.a.V(this.f4941h);
    }

    @Override // Qd.x
    public final boolean k() {
        return p000a.a.b0(this.f4941h);
    }

    @Override // Qd.x
    public final Qd.x m(Qd.x xVar) {
        long[] jArr = new long[4];
        AbstractC0251b.j0(this.f4941h, ((I) xVar).f4941h, jArr);
        return new I(jArr);
    }

    @Override // Qd.x
    public final Qd.x n(Qd.x xVar, Qd.x xVar2, Qd.x xVar3) {
        return o(xVar, xVar2, xVar3);
    }

    @Override // Qd.x
    public final Qd.x o(Qd.x xVar, Qd.x xVar2, Qd.x xVar3) {
        long[] jArr = ((I) xVar).f4941h;
        long[] jArr2 = ((I) xVar2).f4941h;
        long[] jArr3 = ((I) xVar3).f4941h;
        long[] jArr4 = new long[8];
        long[] jArr5 = new long[8];
        AbstractC0251b.D(this.f4941h, jArr, jArr5);
        AbstractC0251b.l(jArr4, jArr5, jArr4);
        long[] jArr6 = new long[8];
        AbstractC0251b.D(jArr2, jArr3, jArr6);
        AbstractC0251b.l(jArr4, jArr6, jArr4);
        long[] jArr7 = new long[4];
        AbstractC0251b.H0(jArr4, jArr7);
        return new I(jArr7);
    }

    @Override // Qd.x
    public final Qd.x q() {
        long[] jArr = this.f4941h;
        long jO = p289y3.a.O(jArr[0]);
        long jO2 = p289y3.a.O(jArr[1]);
        long j = (jO & 4294967295L) | (jO2 << 32);
        long j2 = (jO >>> 32) | (jO2 & (-4294967296L));
        long jO3 = p289y3.a.O(jArr[2]);
        long j3 = jO3 >>> 32;
        return new I(new long[]{j ^ (j2 << 8), ((((jO3 & 4294967295L) ^ (jArr[3] << 32)) ^ (j3 << 8)) ^ (j2 >>> 56)) ^ (j2 << 33), (j2 >>> 31) ^ (j3 << 33), jO3 >>> 63});
    }

    @Override // Qd.x
    public final Qd.x r() {
        long[] jArr = new long[4];
        long[] jArr2 = new long[8];
        AbstractC0251b.V(this.f4941h, jArr2);
        AbstractC0251b.H0(jArr2, jArr);
        return new I(jArr);
    }

    @Override // Qd.x
    public final Qd.x s(Qd.x xVar, Qd.x xVar2) {
        long[] jArr = ((I) xVar).f4941h;
        long[] jArr2 = ((I) xVar2).f4941h;
        long[] jArr3 = new long[8];
        long[] jArr4 = new long[8];
        AbstractC0251b.V(this.f4941h, jArr4);
        AbstractC0251b.l(jArr3, jArr4, jArr3);
        long[] jArr5 = new long[8];
        AbstractC0251b.D(jArr, jArr2, jArr5);
        AbstractC0251b.l(jArr3, jArr5, jArr3);
        long[] jArr6 = new long[4];
        AbstractC0251b.H0(jArr3, jArr6);
        return new I(jArr6);
    }

    @Override // Qd.x
    public final Qd.x t(int i3) {
        if (i3 < 1) {
            return this;
        }
        long[] jArr = new long[4];
        AbstractC0251b.A1(i3, this.f4941h, jArr);
        return new I(jArr);
    }

    @Override // Qd.x
    public final boolean v() {
        return (this.f4941h[0] & 1) != 0;
    }

    @Override // Qd.x
    public final BigInteger w() {
        return p000a.a.B0(this.f4941h);
    }

    @Override // Qd.i
    public final Qd.x x() {
        long[] jArr = new long[4];
        long[] jArr2 = new long[8];
        long[] jArr3 = this.f4941h;
        p000a.a.w(jArr3, jArr);
        for (int i3 = 1; i3 < 193; i3 += 2) {
            AbstractC0251b.V(jArr, jArr2);
            AbstractC0251b.H0(jArr2, jArr);
            AbstractC0251b.V(jArr, jArr2);
            AbstractC0251b.H0(jArr2, jArr);
            jArr[0] = jArr[0] ^ jArr3[0];
            jArr[1] = jArr[1] ^ jArr3[1];
            jArr[2] = jArr[2] ^ jArr3[2];
            jArr[3] = jArr[3] ^ jArr3[3];
        }
        return new I(jArr);
    }

    @Override // Qd.i
    public final boolean y() {
        return true;
    }

    @Override // Qd.i
    public final int z() {
        return ((int) this.f4941h[0]) & 1;
    }

    public I(long[] jArr) {
        super(2);
        this.f4941h = jArr;
    }

    @Override // Qd.x
    public final Qd.x p() {
        return this;
    }
}
