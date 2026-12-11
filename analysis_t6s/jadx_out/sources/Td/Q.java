package Td;

import com.realsil.sdk.dfu.DfuException;
import java.math.BigInteger;

/* JADX INFO: loaded from: classes5.dex */
public final class Q extends Qd.i {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long[] f4954h;

    public Q(BigInteger bigInteger) {
        super(2);
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.bitLength() > 283) {
            throw new IllegalArgumentException("x value invalid for SecT283FieldElement");
        }
        this.f4954h = com.facebook.imagepipeline.nativecode.b.B(bigInteger, DfuException.ERROR_DFU_ROLE_SWAP_FAILED);
    }

    @Override // Qd.x
    public final Qd.x a(Qd.x xVar) {
        long[] jArr = ((Q) xVar).f4954h;
        long[] jArr2 = this.f4954h;
        return new Q(new long[]{jArr2[0] ^ jArr[0], jArr2[1] ^ jArr[1], jArr2[2] ^ jArr[2], jArr2[3] ^ jArr[3], jArr2[4] ^ jArr[4]});
    }

    @Override // Qd.x
    public final Qd.x b() {
        long[] jArr = this.f4954h;
        return new Q(new long[]{jArr[0] ^ 1, jArr[1], jArr[2], jArr[3], jArr[4]});
    }

    @Override // Qd.x
    public final Qd.x e(Qd.x xVar) {
        return m(xVar.i());
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Q)) {
            return false;
        }
        long[] jArr = ((Q) obj).f4954h;
        for (int i3 = 4; i3 >= 0; i3--) {
            if (this.f4954h[i3] != jArr[i3]) {
                return false;
            }
        }
        return true;
    }

    @Override // Qd.x
    public final int g() {
        return DfuException.ERROR_DFU_ROLE_SWAP_FAILED;
    }

    public final int hashCode() {
        return org.bouncycastle.util.d.k(this.f4954h, 5) ^ 2831275;
    }

    @Override // Qd.x
    public final Qd.x i() {
        long[] jArr = new long[5];
        for (int i3 = 0; i3 < 5; i3++) {
            long[] jArr2 = this.f4954h;
            if (jArr2[i3] != 0) {
                long[] jArr3 = new long[5];
                long[] jArr4 = new long[5];
                AbstractC0251b.b1(jArr2, jArr3);
                AbstractC0251b.d0(jArr3, jArr2, jArr3);
                AbstractC0251b.u1(2, jArr3, jArr4);
                AbstractC0251b.d0(jArr4, jArr3, jArr4);
                AbstractC0251b.u1(4, jArr4, jArr3);
                AbstractC0251b.d0(jArr3, jArr4, jArr3);
                AbstractC0251b.u1(8, jArr3, jArr4);
                AbstractC0251b.d0(jArr4, jArr3, jArr4);
                AbstractC0251b.b1(jArr4, jArr4);
                AbstractC0251b.d0(jArr4, jArr2, jArr4);
                AbstractC0251b.u1(17, jArr4, jArr3);
                AbstractC0251b.d0(jArr3, jArr4, jArr3);
                AbstractC0251b.b1(jArr3, jArr3);
                AbstractC0251b.d0(jArr3, jArr2, jArr3);
                AbstractC0251b.u1(35, jArr3, jArr4);
                AbstractC0251b.d0(jArr4, jArr3, jArr4);
                AbstractC0251b.u1(70, jArr4, jArr3);
                AbstractC0251b.d0(jArr3, jArr4, jArr3);
                AbstractC0251b.b1(jArr3, jArr3);
                AbstractC0251b.d0(jArr3, jArr2, jArr3);
                AbstractC0251b.u1(141, jArr3, jArr4);
                AbstractC0251b.d0(jArr4, jArr3, jArr4);
                AbstractC0251b.b1(jArr4, jArr);
                return new Q(jArr);
            }
        }
        throw new IllegalStateException();
    }

    @Override // Qd.x
    public final boolean j() {
        long[] jArr = this.f4954h;
        if (jArr[0] == 1) {
            for (int i3 = 1; i3 < 5; i3++) {
                if (jArr[i3] == 0) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // Qd.x
    public final boolean k() {
        for (int i3 = 0; i3 < 5; i3++) {
            if (this.f4954h[i3] != 0) {
                return false;
            }
        }
        return true;
    }

    @Override // Qd.x
    public final Qd.x m(Qd.x xVar) {
        long[] jArr = new long[5];
        AbstractC0251b.d0(this.f4954h, ((Q) xVar).f4954h, jArr);
        return new Q(jArr);
    }

    @Override // Qd.x
    public final Qd.x n(Qd.x xVar, Qd.x xVar2, Qd.x xVar3) {
        return o(xVar, xVar2, xVar3);
    }

    @Override // Qd.x
    public final Qd.x o(Qd.x xVar, Qd.x xVar2, Qd.x xVar3) {
        long[] jArr = ((Q) xVar).f4954h;
        long[] jArr2 = ((Q) xVar2).f4954h;
        long[] jArr3 = ((Q) xVar3).f4954h;
        long[] jArr4 = new long[9];
        long[] jArr5 = new long[10];
        AbstractC0251b.A(this.f4954h, jArr, jArr5);
        AbstractC0251b.i(jArr4, jArr5, jArr4);
        long[] jArr6 = new long[10];
        AbstractC0251b.A(jArr2, jArr3, jArr6);
        AbstractC0251b.i(jArr4, jArr6, jArr4);
        long[] jArr7 = new long[5];
        AbstractC0251b.B0(jArr4, jArr7);
        return new Q(jArr7);
    }

    @Override // Qd.x
    public final Qd.x q() {
        long[] jArr = new long[5];
        long[] jArr2 = this.f4954h;
        long jO = p289y3.a.O(jArr2[0]);
        long jO2 = p289y3.a.O(jArr2[1]);
        long j = (jO & 4294967295L) | (jO2 << 32);
        long jO3 = p289y3.a.O(jArr2[2]);
        long jO4 = p289y3.a.O(jArr2[3]);
        long j2 = (jO3 & 4294967295L) | (jO4 << 32);
        long jO5 = p289y3.a.O(jArr2[4]);
        AbstractC0251b.d0(new long[]{(jO >>> 32) | (jO2 & (-4294967296L)), (jO3 >>> 32) | (jO4 & (-4294967296L)), jO5 >>> 32, 0, 0}, AbstractC0251b.f4981G, jArr);
        jArr[0] = jArr[0] ^ j;
        jArr[1] = jArr[1] ^ j2;
        jArr[2] = jArr[2] ^ (4294967295L & jO5);
        return new Q(jArr);
    }

    @Override // Qd.x
    public final Qd.x r() {
        long[] jArr = new long[5];
        AbstractC0251b.b1(this.f4954h, jArr);
        return new Q(jArr);
    }

    @Override // Qd.x
    public final Qd.x s(Qd.x xVar, Qd.x xVar2) {
        long[] jArr = ((Q) xVar).f4954h;
        long[] jArr2 = ((Q) xVar2).f4954h;
        long[] jArr3 = new long[9];
        long[] jArr4 = new long[9];
        AbstractC0251b.T(this.f4954h, jArr4);
        AbstractC0251b.i(jArr3, jArr4, jArr3);
        long[] jArr5 = new long[10];
        AbstractC0251b.A(jArr, jArr2, jArr5);
        AbstractC0251b.i(jArr3, jArr5, jArr3);
        long[] jArr6 = new long[5];
        AbstractC0251b.B0(jArr3, jArr6);
        return new Q(jArr6);
    }

    @Override // Qd.x
    public final Qd.x t(int i3) {
        if (i3 < 1) {
            return this;
        }
        long[] jArr = new long[5];
        AbstractC0251b.u1(i3, this.f4954h, jArr);
        return new Q(jArr);
    }

    @Override // Qd.x
    public final boolean v() {
        return (this.f4954h[0] & 1) != 0;
    }

    @Override // Qd.x
    public final BigInteger w() {
        byte[] bArr = new byte[40];
        for (int i3 = 0; i3 < 5; i3++) {
            long j = this.f4954h[i3];
            if (j != 0) {
                org.bouncycastle.util.d.s((4 - i3) << 3, j, bArr);
            }
        }
        return new BigInteger(1, bArr);
    }

    @Override // Qd.i
    public final Qd.x x() {
        long[] jArr = new long[9];
        long[] jArr2 = this.f4954h;
        long[] jArr3 = {jArr2[0], jArr2[1], jArr2[2], jArr2[3], jArr2[4]};
        for (int i3 = 1; i3 < 283; i3 += 2) {
            AbstractC0251b.T(jArr3, jArr);
            AbstractC0251b.B0(jArr, jArr3);
            AbstractC0251b.T(jArr3, jArr);
            AbstractC0251b.B0(jArr, jArr3);
            jArr3[0] = jArr3[0] ^ jArr2[0];
            jArr3[1] = jArr3[1] ^ jArr2[1];
            jArr3[2] = jArr3[2] ^ jArr2[2];
            jArr3[3] = jArr3[3] ^ jArr2[3];
            jArr3[4] = jArr3[4] ^ jArr2[4];
        }
        return new Q(jArr3);
    }

    @Override // Qd.i
    public final boolean y() {
        return true;
    }

    @Override // Qd.i
    public final int z() {
        long[] jArr = this.f4954h;
        return ((int) ((jArr[4] >>> 15) ^ jArr[0])) & 1;
    }

    public Q(long[] jArr) {
        super(2);
        this.f4954h = jArr;
    }

    @Override // Qd.x
    public final Qd.x p() {
        return this;
    }
}
