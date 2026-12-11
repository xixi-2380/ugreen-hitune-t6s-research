package Td;

import com.aliyun.alink.linksdk.alcs.coap.AlcsCoAPConstant;
import java.math.BigInteger;

/* JADX INFO: loaded from: classes5.dex */
public final class L extends Qd.i {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long[] f4946h;

    public L(BigInteger bigInteger) {
        super(2);
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.bitLength() > 233) {
            throw new IllegalArgumentException("x value invalid for SecT233FieldElement");
        }
        this.f4946h = com.facebook.imagepipeline.nativecode.b.B(bigInteger, 233);
    }

    @Override // Qd.x
    public final Qd.x a(Qd.x xVar) {
        long[] jArr = ((L) xVar).f4946h;
        long[] jArr2 = this.f4946h;
        return new L(new long[]{jArr2[0] ^ jArr[0], jArr2[1] ^ jArr[1], jArr2[2] ^ jArr[2], jArr2[3] ^ jArr[3]});
    }

    @Override // Qd.x
    public final Qd.x b() {
        long[] jArr = this.f4946h;
        return new L(new long[]{jArr[0] ^ 1, jArr[1], jArr[2], jArr[3]});
    }

    @Override // Qd.x
    public final Qd.x e(Qd.x xVar) {
        return m(xVar.i());
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof L) {
            return p000a.a.C(this.f4946h, ((L) obj).f4946h);
        }
        return false;
    }

    @Override // Qd.x
    public final int g() {
        return 233;
    }

    public final int hashCode() {
        return org.bouncycastle.util.d.k(this.f4946h, 4) ^ 2330074;
    }

    @Override // Qd.x
    public final Qd.x i() {
        long[] jArr = new long[4];
        long[] jArr2 = this.f4946h;
        if (p000a.a.b0(jArr2)) {
            throw new IllegalStateException();
        }
        long[] jArr3 = new long[4];
        long[] jArr4 = new long[4];
        AbstractC0251b.g1(jArr2, jArr3);
        AbstractC0251b.l0(jArr3, jArr2, jArr3);
        AbstractC0251b.g1(jArr3, jArr3);
        AbstractC0251b.l0(jArr3, jArr2, jArr3);
        AbstractC0251b.C1(3, jArr3, jArr4);
        AbstractC0251b.l0(jArr4, jArr3, jArr4);
        AbstractC0251b.g1(jArr4, jArr4);
        AbstractC0251b.l0(jArr4, jArr2, jArr4);
        AbstractC0251b.C1(7, jArr4, jArr3);
        AbstractC0251b.l0(jArr3, jArr4, jArr3);
        AbstractC0251b.C1(14, jArr3, jArr4);
        AbstractC0251b.l0(jArr4, jArr3, jArr4);
        AbstractC0251b.g1(jArr4, jArr4);
        AbstractC0251b.l0(jArr4, jArr2, jArr4);
        AbstractC0251b.C1(29, jArr4, jArr3);
        AbstractC0251b.l0(jArr3, jArr4, jArr3);
        AbstractC0251b.C1(58, jArr3, jArr4);
        AbstractC0251b.l0(jArr4, jArr3, jArr4);
        AbstractC0251b.C1(116, jArr4, jArr3);
        AbstractC0251b.l0(jArr3, jArr4, jArr3);
        AbstractC0251b.g1(jArr3, jArr);
        return new L(jArr);
    }

    @Override // Qd.x
    public final boolean j() {
        return p000a.a.V(this.f4946h);
    }

    @Override // Qd.x
    public final boolean k() {
        return p000a.a.b0(this.f4946h);
    }

    @Override // Qd.x
    public final Qd.x m(Qd.x xVar) {
        long[] jArr = new long[4];
        AbstractC0251b.l0(this.f4946h, ((L) xVar).f4946h, jArr);
        return new L(jArr);
    }

    @Override // Qd.x
    public final Qd.x n(Qd.x xVar, Qd.x xVar2, Qd.x xVar3) {
        return o(xVar, xVar2, xVar3);
    }

    @Override // Qd.x
    public final Qd.x o(Qd.x xVar, Qd.x xVar2, Qd.x xVar3) {
        long[] jArr = ((L) xVar).f4946h;
        long[] jArr2 = ((L) xVar2).f4946h;
        long[] jArr3 = ((L) xVar3).f4946h;
        long[] jArr4 = new long[8];
        long[] jArr5 = new long[8];
        AbstractC0251b.E(this.f4946h, jArr, jArr5);
        AbstractC0251b.m(jArr4, jArr5, jArr4);
        long[] jArr6 = new long[8];
        AbstractC0251b.E(jArr2, jArr3, jArr6);
        AbstractC0251b.m(jArr4, jArr6, jArr4);
        long[] jArr7 = new long[4];
        AbstractC0251b.J0(jArr4, jArr7);
        return new L(jArr7);
    }

    @Override // Qd.x
    public final Qd.x q() {
        long[] jArr = new long[4];
        long[] jArr2 = this.f4946h;
        long jO = p289y3.a.O(jArr2[0]);
        long jO2 = p289y3.a.O(jArr2[1]);
        long j = (jO & 4294967295L) | (jO2 << 32);
        long j2 = (jO >>> 32) | (jO2 & (-4294967296L));
        long jO3 = p289y3.a.O(jArr2[2]);
        long jO4 = p289y3.a.O(jArr2[3]);
        long j3 = (4294967295L & jO3) | (jO4 << 32);
        long j9 = (jO3 >>> 32) | (jO4 & (-4294967296L));
        long j10 = j9 >>> 27;
        long j11 = j9 ^ ((j2 >>> 27) | (j9 << 37));
        long j12 = j2 ^ (j2 << 37);
        long[] jArr3 = new long[8];
        int[] iArr = {32, 117, AlcsCoAPConstant.MessageFormat.RESPONSE_CODE_UPPER_BOUND};
        int i3 = 0;
        for (int i10 = 3; i3 < i10; i10 = 3) {
            int i11 = iArr[i3];
            int i12 = i11 >>> 6;
            int i13 = i11 & 63;
            jArr3[i12] = jArr3[i12] ^ (j12 << i13);
            int i14 = i12 + 1;
            int i15 = -i13;
            jArr3[i14] = jArr3[i14] ^ ((j11 << i13) | (j12 >>> i15));
            int i16 = i12 + 2;
            jArr3[i16] = jArr3[i16] ^ ((j10 << i13) | (j11 >>> i15));
            int i17 = i12 + 3;
            jArr3[i17] = jArr3[i17] ^ (j10 >>> i15);
            i3++;
        }
        AbstractC0251b.J0(jArr3, jArr);
        jArr[0] = jArr[0] ^ j;
        jArr[1] = jArr[1] ^ j3;
        return new L(jArr);
    }

    @Override // Qd.x
    public final Qd.x r() {
        long[] jArr = new long[4];
        AbstractC0251b.g1(this.f4946h, jArr);
        return new L(jArr);
    }

    @Override // Qd.x
    public final Qd.x s(Qd.x xVar, Qd.x xVar2) {
        long[] jArr = ((L) xVar).f4946h;
        long[] jArr2 = ((L) xVar2).f4946h;
        long[] jArr3 = new long[8];
        long[] jArr4 = new long[8];
        p289y3.a.y(4, this.f4946h, jArr4);
        AbstractC0251b.m(jArr3, jArr4, jArr3);
        long[] jArr5 = new long[8];
        AbstractC0251b.E(jArr, jArr2, jArr5);
        AbstractC0251b.m(jArr3, jArr5, jArr3);
        long[] jArr6 = new long[4];
        AbstractC0251b.J0(jArr3, jArr6);
        return new L(jArr6);
    }

    @Override // Qd.x
    public final Qd.x t(int i3) {
        if (i3 < 1) {
            return this;
        }
        long[] jArr = new long[4];
        AbstractC0251b.C1(i3, this.f4946h, jArr);
        return new L(jArr);
    }

    @Override // Qd.x
    public final boolean v() {
        return (this.f4946h[0] & 1) != 0;
    }

    @Override // Qd.x
    public final BigInteger w() {
        return p000a.a.B0(this.f4946h);
    }

    @Override // Qd.i
    public final Qd.x x() {
        long[] jArr = new long[4];
        long[] jArr2 = new long[8];
        long[] jArr3 = this.f4946h;
        p000a.a.w(jArr3, jArr);
        for (int i3 = 1; i3 < 233; i3 += 2) {
            p289y3.a.y(4, jArr, jArr2);
            AbstractC0251b.J0(jArr2, jArr);
            p289y3.a.y(4, jArr, jArr2);
            AbstractC0251b.J0(jArr2, jArr);
            jArr[0] = jArr[0] ^ jArr3[0];
            jArr[1] = jArr[1] ^ jArr3[1];
            jArr[2] = jArr[2] ^ jArr3[2];
            jArr[3] = jArr[3] ^ jArr3[3];
        }
        return new L(jArr);
    }

    @Override // Qd.i
    public final boolean y() {
        return true;
    }

    @Override // Qd.i
    public final int z() {
        long[] jArr = this.f4946h;
        return ((int) ((jArr[2] >>> 31) ^ jArr[0])) & 1;
    }

    public L(long[] jArr) {
        super(2);
        this.f4946h = jArr;
    }

    @Override // Qd.x
    public final Qd.x p() {
        return this;
    }
}
