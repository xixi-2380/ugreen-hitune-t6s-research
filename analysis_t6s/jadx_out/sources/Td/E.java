package Td;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes5.dex */
public final class E extends Qd.i {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long[] f4934h;

    public E(BigInteger bigInteger) {
        super(2);
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.bitLength() > 163) {
            throw new IllegalArgumentException("x value invalid for SecT163FieldElement");
        }
        this.f4934h = com.facebook.imagepipeline.nativecode.b.B(bigInteger, 163);
    }

    @Override // Qd.x
    public final Qd.x a(Qd.x xVar) {
        long[] jArr = ((E) xVar).f4934h;
        long[] jArr2 = this.f4934h;
        return new E(new long[]{jArr2[0] ^ jArr[0], jArr2[1] ^ jArr[1], jArr2[2] ^ jArr[2]});
    }

    @Override // Qd.x
    public final Qd.x b() {
        long[] jArr = this.f4934h;
        return new E(new long[]{jArr[0] ^ 1, jArr[1], jArr[2]});
    }

    @Override // Qd.x
    public final Qd.x e(Qd.x xVar) {
        return m(xVar.i());
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof E)) {
            return false;
        }
        long[] jArr = ((E) obj).f4934h;
        for (int i3 = 2; i3 >= 0; i3--) {
            if (this.f4934h[i3] != jArr[i3]) {
                return false;
            }
        }
        return true;
    }

    @Override // Qd.x
    public final int g() {
        return 163;
    }

    public final int hashCode() {
        return org.bouncycastle.util.d.k(this.f4934h, 3) ^ 163763;
    }

    @Override // Qd.x
    public final Qd.x i() {
        long[] jArr = new long[3];
        long[] jArr2 = this.f4934h;
        if (Q3.l.K(jArr2)) {
            throw new IllegalStateException();
        }
        long[] jArr3 = new long[3];
        long[] jArr4 = new long[3];
        long[] jArr5 = new long[6];
        p289y3.a.y(3, jArr2, jArr5);
        AbstractC0251b.y0(jArr5, jArr3);
        AbstractC0251b.s1(1, jArr3, jArr4);
        AbstractC0251b.a0(jArr3, jArr4, jArr3);
        AbstractC0251b.s1(1, jArr4, jArr4);
        AbstractC0251b.a0(jArr3, jArr4, jArr3);
        AbstractC0251b.s1(3, jArr3, jArr4);
        AbstractC0251b.a0(jArr3, jArr4, jArr3);
        AbstractC0251b.s1(3, jArr4, jArr4);
        AbstractC0251b.a0(jArr3, jArr4, jArr3);
        AbstractC0251b.s1(9, jArr3, jArr4);
        AbstractC0251b.a0(jArr3, jArr4, jArr3);
        AbstractC0251b.s1(9, jArr4, jArr4);
        AbstractC0251b.a0(jArr3, jArr4, jArr3);
        AbstractC0251b.s1(27, jArr3, jArr4);
        AbstractC0251b.a0(jArr3, jArr4, jArr3);
        AbstractC0251b.s1(27, jArr4, jArr4);
        AbstractC0251b.a0(jArr3, jArr4, jArr3);
        AbstractC0251b.s1(81, jArr3, jArr4);
        AbstractC0251b.a0(jArr3, jArr4, jArr);
        return new E(jArr);
    }

    @Override // Qd.x
    public final boolean j() {
        long[] jArr = this.f4934h;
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
        return Q3.l.K(this.f4934h);
    }

    @Override // Qd.x
    public final Qd.x m(Qd.x xVar) {
        long[] jArr = new long[3];
        AbstractC0251b.a0(this.f4934h, ((E) xVar).f4934h, jArr);
        return new E(jArr);
    }

    @Override // Qd.x
    public final Qd.x n(Qd.x xVar, Qd.x xVar2, Qd.x xVar3) {
        return o(xVar, xVar2, xVar3);
    }

    @Override // Qd.x
    public final Qd.x o(Qd.x xVar, Qd.x xVar2, Qd.x xVar3) {
        long[] jArr = ((E) xVar).f4934h;
        long[] jArr2 = ((E) xVar2).f4934h;
        long[] jArr3 = ((E) xVar3).f4934h;
        long[] jArr4 = new long[6];
        long[] jArr5 = new long[8];
        AbstractC0251b.z(this.f4934h, jArr, jArr5);
        AbstractC0251b.h(jArr4, jArr5, jArr4);
        long[] jArr6 = new long[8];
        AbstractC0251b.z(jArr2, jArr3, jArr6);
        AbstractC0251b.h(jArr4, jArr6, jArr4);
        long[] jArr7 = new long[3];
        AbstractC0251b.y0(jArr4, jArr7);
        return new E(jArr7);
    }

    @Override // Qd.x
    public final Qd.x q() {
        long[] jArr = new long[3];
        long[] jArr2 = this.f4934h;
        long jO = p289y3.a.O(jArr2[0]);
        long jO2 = p289y3.a.O(jArr2[1]);
        long j = (jO & 4294967295L) | (jO2 << 32);
        long jO3 = p289y3.a.O(jArr2[2]);
        AbstractC0251b.a0(new long[]{(jO >>> 32) | (jO2 & (-4294967296L)), jO3 >>> 32, 0}, AbstractC0251b.f4980F, jArr);
        jArr[0] = jArr[0] ^ j;
        jArr[1] = jArr[1] ^ (jO3 & 4294967295L);
        return new E(jArr);
    }

    @Override // Qd.x
    public final Qd.x r() {
        long[] jArr = new long[3];
        long[] jArr2 = new long[6];
        p289y3.a.y(3, this.f4934h, jArr2);
        AbstractC0251b.y0(jArr2, jArr);
        return new E(jArr);
    }

    @Override // Qd.x
    public final Qd.x s(Qd.x xVar, Qd.x xVar2) {
        long[] jArr = ((E) xVar).f4934h;
        long[] jArr2 = ((E) xVar2).f4934h;
        long[] jArr3 = new long[6];
        long[] jArr4 = new long[6];
        p289y3.a.y(3, this.f4934h, jArr4);
        AbstractC0251b.h(jArr3, jArr4, jArr3);
        long[] jArr5 = new long[8];
        AbstractC0251b.z(jArr, jArr2, jArr5);
        AbstractC0251b.h(jArr3, jArr5, jArr3);
        long[] jArr6 = new long[3];
        AbstractC0251b.y0(jArr3, jArr6);
        return new E(jArr6);
    }

    @Override // Qd.x
    public final Qd.x t(int i3) {
        if (i3 < 1) {
            return this;
        }
        long[] jArr = new long[3];
        AbstractC0251b.s1(i3, this.f4934h, jArr);
        return new E(jArr);
    }

    @Override // Qd.x
    public final boolean v() {
        return (this.f4934h[0] & 1) != 0;
    }

    @Override // Qd.x
    public final BigInteger w() {
        return Q3.l.e0(this.f4934h);
    }

    @Override // Qd.i
    public final Qd.x x() {
        long[] jArr = new long[6];
        long[] jArr2 = this.f4934h;
        long[] jArr3 = {jArr2[0], jArr2[1], jArr2[2]};
        for (int i3 = 1; i3 < 163; i3 += 2) {
            p289y3.a.y(3, jArr3, jArr);
            AbstractC0251b.y0(jArr, jArr3);
            p289y3.a.y(3, jArr3, jArr);
            AbstractC0251b.y0(jArr, jArr3);
            jArr3[0] = jArr3[0] ^ jArr2[0];
            jArr3[1] = jArr3[1] ^ jArr2[1];
            jArr3[2] = jArr3[2] ^ jArr2[2];
        }
        return new E(jArr3);
    }

    @Override // Qd.i
    public final boolean y() {
        return true;
    }

    @Override // Qd.i
    public final int z() {
        long[] jArr = this.f4934h;
        return ((int) ((jArr[2] >>> 29) ^ jArr[0])) & 1;
    }

    public E(long[] jArr) {
        super(2);
        this.f4934h = jArr;
    }

    @Override // Qd.x
    public final Qd.x p() {
        return this;
    }
}
