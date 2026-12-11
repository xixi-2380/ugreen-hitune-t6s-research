package Td;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes5.dex */
public final class O extends Qd.i {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long[] f4951h;

    public O(BigInteger bigInteger) {
        super(2);
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.bitLength() > 239) {
            throw new IllegalArgumentException("x value invalid for SecT239FieldElement");
        }
        this.f4951h = com.facebook.imagepipeline.nativecode.b.B(bigInteger, 239);
    }

    @Override // Qd.x
    public final Qd.x a(Qd.x xVar) {
        long[] jArr = ((O) xVar).f4951h;
        long[] jArr2 = this.f4951h;
        return new O(new long[]{jArr2[0] ^ jArr[0], jArr2[1] ^ jArr[1], jArr2[2] ^ jArr[2], jArr2[3] ^ jArr[3]});
    }

    @Override // Qd.x
    public final Qd.x b() {
        long[] jArr = this.f4951h;
        return new O(new long[]{jArr[0] ^ 1, jArr[1], jArr[2], jArr[3]});
    }

    @Override // Qd.x
    public final Qd.x e(Qd.x xVar) {
        return m(xVar.i());
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof O) {
            return p000a.a.C(this.f4951h, ((O) obj).f4951h);
        }
        return false;
    }

    @Override // Qd.x
    public final int g() {
        return 239;
    }

    public final int hashCode() {
        return org.bouncycastle.util.d.k(this.f4951h, 4) ^ 23900158;
    }

    @Override // Qd.x
    public final Qd.x i() {
        long[] jArr = new long[4];
        long[] jArr2 = this.f4951h;
        if (p000a.a.b0(jArr2)) {
            throw new IllegalStateException();
        }
        long[] jArr3 = new long[4];
        long[] jArr4 = new long[4];
        AbstractC0251b.i1(jArr2, jArr3);
        AbstractC0251b.n0(jArr3, jArr2, jArr3);
        AbstractC0251b.i1(jArr3, jArr3);
        AbstractC0251b.n0(jArr3, jArr2, jArr3);
        AbstractC0251b.E1(3, jArr3, jArr4);
        AbstractC0251b.n0(jArr4, jArr3, jArr4);
        AbstractC0251b.i1(jArr4, jArr4);
        AbstractC0251b.n0(jArr4, jArr2, jArr4);
        AbstractC0251b.E1(7, jArr4, jArr3);
        AbstractC0251b.n0(jArr3, jArr4, jArr3);
        AbstractC0251b.E1(14, jArr3, jArr4);
        AbstractC0251b.n0(jArr4, jArr3, jArr4);
        AbstractC0251b.i1(jArr4, jArr4);
        AbstractC0251b.n0(jArr4, jArr2, jArr4);
        AbstractC0251b.E1(29, jArr4, jArr3);
        AbstractC0251b.n0(jArr3, jArr4, jArr3);
        AbstractC0251b.i1(jArr3, jArr3);
        AbstractC0251b.n0(jArr3, jArr2, jArr3);
        AbstractC0251b.E1(59, jArr3, jArr4);
        AbstractC0251b.n0(jArr4, jArr3, jArr4);
        AbstractC0251b.i1(jArr4, jArr4);
        AbstractC0251b.n0(jArr4, jArr2, jArr4);
        AbstractC0251b.E1(119, jArr4, jArr3);
        AbstractC0251b.n0(jArr3, jArr4, jArr3);
        AbstractC0251b.i1(jArr3, jArr);
        return new O(jArr);
    }

    @Override // Qd.x
    public final boolean j() {
        return p000a.a.V(this.f4951h);
    }

    @Override // Qd.x
    public final boolean k() {
        return p000a.a.b0(this.f4951h);
    }

    @Override // Qd.x
    public final Qd.x m(Qd.x xVar) {
        long[] jArr = new long[4];
        AbstractC0251b.n0(this.f4951h, ((O) xVar).f4951h, jArr);
        return new O(jArr);
    }

    @Override // Qd.x
    public final Qd.x n(Qd.x xVar, Qd.x xVar2, Qd.x xVar3) {
        return o(xVar, xVar2, xVar3);
    }

    @Override // Qd.x
    public final Qd.x o(Qd.x xVar, Qd.x xVar2, Qd.x xVar3) {
        long[] jArr = ((O) xVar).f4951h;
        long[] jArr2 = ((O) xVar2).f4951h;
        long[] jArr3 = ((O) xVar3).f4951h;
        long[] jArr4 = new long[8];
        long[] jArr5 = new long[8];
        AbstractC0251b.F(this.f4951h, jArr, jArr5);
        AbstractC0251b.n(jArr4, jArr5, jArr4);
        long[] jArr6 = new long[8];
        AbstractC0251b.F(jArr2, jArr3, jArr6);
        AbstractC0251b.n(jArr4, jArr6, jArr4);
        long[] jArr7 = new long[4];
        AbstractC0251b.L0(jArr4, jArr7);
        return new O(jArr7);
    }

    @Override // Qd.x
    public final Qd.x q() {
        long[] jArr = new long[4];
        long[] jArr2 = this.f4951h;
        boolean z10 = false;
        long jO = p289y3.a.O(jArr2[0]);
        boolean z11 = true;
        long jO2 = p289y3.a.O(jArr2[1]);
        long j = (jO & 4294967295L) | (jO2 << 32);
        long j2 = (jO >>> 32) | (jO2 & (-4294967296L));
        long jO3 = p289y3.a.O(jArr2[2]);
        long jO4 = p289y3.a.O(jArr2[3]);
        long j3 = (jO3 & 4294967295L) | (jO4 << 32);
        long j9 = (jO3 >>> 32) | (jO4 & (-4294967296L));
        long j10 = j9 >>> 49;
        long j11 = (j2 >>> 49) | (j9 << 15);
        long j12 = j9 ^ (j2 << 15);
        long[] jArr3 = new long[8];
        int[] iArr = {39, 120};
        int i3 = 0;
        while (i3 < 2) {
            int i10 = iArr[i3];
            int i11 = i10 >>> 6;
            boolean z12 = z10;
            int i12 = i10 & 63;
            jArr3[i11] = jArr3[i11] ^ (j2 << i12);
            int i13 = i11 + 1;
            boolean z13 = z11;
            int i14 = -i12;
            jArr3[i13] = jArr3[i13] ^ ((j12 << i12) | (j2 >>> i14));
            int i15 = i11 + 2;
            jArr3[i15] = jArr3[i15] ^ ((j11 << i12) | (j12 >>> i14));
            int i16 = i11 + 3;
            jArr3[i16] = jArr3[i16] ^ ((j10 << i12) | (j11 >>> i14));
            int i17 = i11 + 4;
            jArr3[i17] = jArr3[i17] ^ (j10 >>> i14);
            i3++;
            z10 = z12;
            z11 = z13;
        }
        boolean z14 = z10;
        boolean z15 = z11;
        AbstractC0251b.L0(jArr3, jArr);
        jArr[z14 ? 1 : 0] = jArr[z14 ? 1 : 0] ^ j;
        jArr[z15 ? 1 : 0] = jArr[z15 ? 1 : 0] ^ j3;
        return new O(jArr);
    }

    @Override // Qd.x
    public final Qd.x r() {
        long[] jArr = new long[4];
        AbstractC0251b.i1(this.f4951h, jArr);
        return new O(jArr);
    }

    @Override // Qd.x
    public final Qd.x s(Qd.x xVar, Qd.x xVar2) {
        long[] jArr = ((O) xVar).f4951h;
        long[] jArr2 = ((O) xVar2).f4951h;
        long[] jArr3 = new long[8];
        long[] jArr4 = new long[8];
        p289y3.a.y(4, this.f4951h, jArr4);
        AbstractC0251b.n(jArr3, jArr4, jArr3);
        long[] jArr5 = new long[8];
        AbstractC0251b.F(jArr, jArr2, jArr5);
        AbstractC0251b.n(jArr3, jArr5, jArr3);
        long[] jArr6 = new long[4];
        AbstractC0251b.L0(jArr3, jArr6);
        return new O(jArr6);
    }

    @Override // Qd.x
    public final Qd.x t(int i3) {
        if (i3 < 1) {
            return this;
        }
        long[] jArr = new long[4];
        AbstractC0251b.E1(i3, this.f4951h, jArr);
        return new O(jArr);
    }

    @Override // Qd.x
    public final boolean v() {
        return (this.f4951h[0] & 1) != 0;
    }

    @Override // Qd.x
    public final BigInteger w() {
        return p000a.a.B0(this.f4951h);
    }

    @Override // Qd.i
    public final Qd.x x() {
        long[] jArr = new long[4];
        long[] jArr2 = new long[8];
        long[] jArr3 = this.f4951h;
        p000a.a.w(jArr3, jArr);
        for (int i3 = 1; i3 < 239; i3 += 2) {
            p289y3.a.y(4, jArr, jArr2);
            AbstractC0251b.L0(jArr2, jArr);
            p289y3.a.y(4, jArr, jArr2);
            AbstractC0251b.L0(jArr2, jArr);
            jArr[0] = jArr[0] ^ jArr3[0];
            jArr[1] = jArr[1] ^ jArr3[1];
            jArr[2] = jArr[2] ^ jArr3[2];
            jArr[3] = jArr[3] ^ jArr3[3];
        }
        return new O(jArr);
    }

    @Override // Qd.i
    public final boolean y() {
        return true;
    }

    @Override // Qd.i
    public final int z() {
        long[] jArr = this.f4951h;
        return 1 & ((int) ((jArr[0] ^ (jArr[1] >>> 17)) ^ (jArr[2] >>> 34)));
    }

    public O(long[] jArr) {
        super(2);
        this.f4951h = jArr;
    }

    @Override // Qd.x
    public final Qd.x p() {
        return this;
    }
}
