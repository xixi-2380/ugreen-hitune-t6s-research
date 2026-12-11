package Td;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes5.dex */
public final class B extends Qd.i {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long[] f4929h;

    public B(BigInteger bigInteger) {
        super(2);
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.bitLength() > 131) {
            throw new IllegalArgumentException("x value invalid for SecT131FieldElement");
        }
        this.f4929h = com.facebook.imagepipeline.nativecode.b.B(bigInteger, 131);
    }

    @Override // Qd.x
    public final Qd.x a(Qd.x xVar) {
        long[] jArr = ((B) xVar).f4929h;
        long[] jArr2 = this.f4929h;
        return new B(new long[]{jArr2[0] ^ jArr[0], jArr2[1] ^ jArr[1], jArr2[2] ^ jArr[2]});
    }

    @Override // Qd.x
    public final Qd.x b() {
        long[] jArr = this.f4929h;
        return new B(new long[]{jArr[0] ^ 1, jArr[1], jArr[2]});
    }

    @Override // Qd.x
    public final Qd.x e(Qd.x xVar) {
        return m(xVar.i());
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof B)) {
            return false;
        }
        long[] jArr = ((B) obj).f4929h;
        for (int i3 = 2; i3 >= 0; i3--) {
            if (this.f4929h[i3] != jArr[i3]) {
                return false;
            }
        }
        return true;
    }

    @Override // Qd.x
    public final int g() {
        return 131;
    }

    public final int hashCode() {
        return org.bouncycastle.util.d.k(this.f4929h, 3) ^ 131832;
    }

    @Override // Qd.x
    public final Qd.x i() {
        long[] jArr = new long[3];
        long[] jArr2 = this.f4929h;
        if (Q3.l.K(jArr2)) {
            throw new IllegalStateException();
        }
        long[] jArr3 = new long[3];
        long[] jArr4 = new long[3];
        long[] jArr5 = new long[5];
        AbstractC0251b.S(jArr2, jArr5);
        AbstractC0251b.w0(jArr5, jArr3);
        AbstractC0251b.Y(jArr3, jArr2, jArr3);
        AbstractC0251b.q1(2, jArr3, jArr4);
        AbstractC0251b.Y(jArr4, jArr3, jArr4);
        AbstractC0251b.q1(4, jArr4, jArr3);
        AbstractC0251b.Y(jArr3, jArr4, jArr3);
        AbstractC0251b.q1(8, jArr3, jArr4);
        AbstractC0251b.Y(jArr4, jArr3, jArr4);
        AbstractC0251b.q1(16, jArr4, jArr3);
        AbstractC0251b.Y(jArr3, jArr4, jArr3);
        AbstractC0251b.q1(32, jArr3, jArr4);
        AbstractC0251b.Y(jArr4, jArr3, jArr4);
        long[] jArr6 = new long[5];
        AbstractC0251b.S(jArr4, jArr6);
        AbstractC0251b.w0(jArr6, jArr4);
        AbstractC0251b.Y(jArr4, jArr2, jArr4);
        AbstractC0251b.q1(65, jArr4, jArr3);
        AbstractC0251b.Y(jArr3, jArr4, jArr3);
        long[] jArr7 = new long[5];
        AbstractC0251b.S(jArr3, jArr7);
        AbstractC0251b.w0(jArr7, jArr);
        return new B(jArr);
    }

    @Override // Qd.x
    public final boolean j() {
        long[] jArr = this.f4929h;
        if (jArr[0] == 1) {
            for (int i3 = 1; i3 < 3; i3++) {
                if (jArr[i3] == 0) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // Qd.x
    public final boolean k() {
        return Q3.l.K(this.f4929h);
    }

    @Override // Qd.x
    public final Qd.x m(Qd.x xVar) {
        long[] jArr = new long[3];
        AbstractC0251b.Y(this.f4929h, ((B) xVar).f4929h, jArr);
        return new B(jArr);
    }

    @Override // Qd.x
    public final Qd.x n(Qd.x xVar, Qd.x xVar2, Qd.x xVar3) {
        return o(xVar, xVar2, xVar3);
    }

    @Override // Qd.x
    public final Qd.x o(Qd.x xVar, Qd.x xVar2, Qd.x xVar3) {
        long[] jArr = ((B) xVar).f4929h;
        long[] jArr2 = ((B) xVar2).f4929h;
        long[] jArr3 = ((B) xVar3).f4929h;
        long[] jArr4 = new long[5];
        long[] jArr5 = new long[8];
        AbstractC0251b.y(this.f4929h, jArr, jArr5);
        AbstractC0251b.g(jArr4, jArr5, jArr4);
        long[] jArr6 = new long[8];
        AbstractC0251b.y(jArr2, jArr3, jArr6);
        AbstractC0251b.g(jArr4, jArr6, jArr4);
        long[] jArr7 = new long[3];
        AbstractC0251b.w0(jArr4, jArr7);
        return new B(jArr7);
    }

    @Override // Qd.x
    public final Qd.x q() {
        long[] jArr = new long[3];
        long[] jArr2 = this.f4929h;
        long jO = p289y3.a.O(jArr2[0]);
        long jO2 = p289y3.a.O(jArr2[1]);
        long j = (jO & 4294967295L) | (jO2 << 32);
        long jO3 = p289y3.a.O(jArr2[2]);
        AbstractC0251b.Y(new long[]{(jO >>> 32) | (jO2 & (-4294967296L)), jO3 >>> 32, 0}, AbstractC0251b.f4979E, jArr);
        jArr[0] = jArr[0] ^ j;
        jArr[1] = jArr[1] ^ (jO3 & 4294967295L);
        return new B(jArr);
    }

    @Override // Qd.x
    public final Qd.x r() {
        long[] jArr = new long[3];
        long[] jArr2 = new long[5];
        AbstractC0251b.S(this.f4929h, jArr2);
        AbstractC0251b.w0(jArr2, jArr);
        return new B(jArr);
    }

    @Override // Qd.x
    public final Qd.x s(Qd.x xVar, Qd.x xVar2) {
        long[] jArr = ((B) xVar).f4929h;
        long[] jArr2 = ((B) xVar2).f4929h;
        long[] jArr3 = new long[5];
        long[] jArr4 = new long[5];
        AbstractC0251b.S(this.f4929h, jArr4);
        AbstractC0251b.g(jArr3, jArr4, jArr3);
        long[] jArr5 = new long[8];
        AbstractC0251b.y(jArr, jArr2, jArr5);
        AbstractC0251b.g(jArr3, jArr5, jArr3);
        long[] jArr6 = new long[3];
        AbstractC0251b.w0(jArr3, jArr6);
        return new B(jArr6);
    }

    @Override // Qd.x
    public final Qd.x t(int i3) {
        if (i3 < 1) {
            return this;
        }
        long[] jArr = new long[3];
        AbstractC0251b.q1(i3, this.f4929h, jArr);
        return new B(jArr);
    }

    @Override // Qd.x
    public final boolean v() {
        return (this.f4929h[0] & 1) != 0;
    }

    @Override // Qd.x
    public final BigInteger w() {
        return Q3.l.e0(this.f4929h);
    }

    @Override // Qd.i
    public final Qd.x x() {
        long[] jArr = new long[5];
        long[] jArr2 = this.f4929h;
        long[] jArr3 = {jArr2[0], jArr2[1], jArr2[2]};
        for (int i3 = 1; i3 < 131; i3 += 2) {
            AbstractC0251b.S(jArr3, jArr);
            AbstractC0251b.w0(jArr, jArr3);
            AbstractC0251b.S(jArr3, jArr);
            AbstractC0251b.w0(jArr, jArr3);
            jArr3[0] = jArr3[0] ^ jArr2[0];
            jArr3[1] = jArr3[1] ^ jArr2[1];
            jArr3[2] = jArr3[2] ^ jArr2[2];
        }
        return new B(jArr3);
    }

    @Override // Qd.i
    public final boolean y() {
        return true;
    }

    @Override // Qd.i
    public final int z() {
        long[] jArr = this.f4929h;
        return 1 & ((int) ((jArr[0] ^ (jArr[1] >>> 59)) ^ (jArr[2] >>> 1)));
    }

    public B(long[] jArr) {
        super(2);
        this.f4929h = jArr;
    }

    @Override // Qd.x
    public final Qd.x p() {
        return this;
    }
}
