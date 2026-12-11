package Td;

import com.alibaba.fastjson.asm.Opcodes;
import java.math.BigInteger;

/* JADX INFO: loaded from: classes5.dex */
public final class X extends Qd.i {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long[] f4964h;

    public X(BigInteger bigInteger) {
        super(2);
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.bitLength() > 571) {
            throw new IllegalArgumentException("x value invalid for SecT571FieldElement");
        }
        this.f4964h = com.facebook.imagepipeline.nativecode.b.B(bigInteger, 571);
    }

    @Override // Qd.x
    public final Qd.x a(Qd.x xVar) {
        long[] jArr = new long[9];
        AbstractC0251b.b(this.f4964h, ((X) xVar).f4964h, jArr);
        return new X(jArr);
    }

    @Override // Qd.x
    public final Qd.x b() {
        long[] jArr = new long[9];
        long[] jArr2 = this.f4964h;
        jArr[0] = jArr2[0] ^ 1;
        for (int i3 = 1; i3 < 9; i3++) {
            jArr[i3] = jArr2[i3];
        }
        return new X(jArr);
    }

    @Override // Qd.x
    public final Qd.x e(Qd.x xVar) {
        return m(xVar.i());
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof X)) {
            return false;
        }
        long[] jArr = this.f4964h;
        long[] jArr2 = ((X) obj).f4964h;
        for (int i3 = 8; i3 >= 0; i3--) {
            if (jArr[i3] != jArr2[i3]) {
                return false;
            }
        }
        return true;
    }

    @Override // Qd.x
    public final int g() {
        return 571;
    }

    public final int hashCode() {
        return org.bouncycastle.util.d.k(this.f4964h, 9) ^ 5711052;
    }

    @Override // Qd.x
    public final Qd.x i() {
        long[] jArr = new long[9];
        long[] jArr2 = this.f4964h;
        if (com.bumptech.glide.e.A(jArr2)) {
            throw new IllegalStateException();
        }
        long[] jArr3 = new long[9];
        long[] jArr4 = new long[9];
        long[] jArr5 = new long[9];
        AbstractC0251b.d1(jArr2, jArr5);
        AbstractC0251b.d1(jArr5, jArr3);
        AbstractC0251b.d1(jArr3, jArr4);
        AbstractC0251b.f0(jArr3, jArr4, jArr3);
        AbstractC0251b.w1(2, jArr3, jArr4);
        AbstractC0251b.f0(jArr3, jArr4, jArr3);
        AbstractC0251b.f0(jArr3, jArr5, jArr3);
        AbstractC0251b.w1(5, jArr3, jArr4);
        AbstractC0251b.f0(jArr3, jArr4, jArr3);
        AbstractC0251b.w1(5, jArr4, jArr4);
        AbstractC0251b.f0(jArr3, jArr4, jArr3);
        AbstractC0251b.w1(15, jArr3, jArr4);
        AbstractC0251b.f0(jArr3, jArr4, jArr5);
        AbstractC0251b.w1(30, jArr5, jArr3);
        AbstractC0251b.w1(30, jArr3, jArr4);
        AbstractC0251b.f0(jArr3, jArr4, jArr3);
        AbstractC0251b.w1(60, jArr3, jArr4);
        AbstractC0251b.f0(jArr3, jArr4, jArr3);
        AbstractC0251b.w1(60, jArr4, jArr4);
        AbstractC0251b.f0(jArr3, jArr4, jArr3);
        AbstractC0251b.w1(Opcodes.GETFIELD, jArr3, jArr4);
        AbstractC0251b.f0(jArr3, jArr4, jArr3);
        AbstractC0251b.w1(Opcodes.GETFIELD, jArr4, jArr4);
        AbstractC0251b.f0(jArr3, jArr4, jArr3);
        AbstractC0251b.f0(jArr3, jArr5, jArr);
        return new X(jArr);
    }

    @Override // Qd.x
    public final boolean j() {
        long[] jArr = this.f4964h;
        if (jArr[0] == 1) {
            for (int i3 = 1; i3 < 9; i3++) {
                if (jArr[i3] == 0) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // Qd.x
    public final boolean k() {
        return com.bumptech.glide.e.A(this.f4964h);
    }

    @Override // Qd.x
    public final Qd.x m(Qd.x xVar) {
        long[] jArr = new long[9];
        AbstractC0251b.f0(this.f4964h, ((X) xVar).f4964h, jArr);
        return new X(jArr);
    }

    @Override // Qd.x
    public final Qd.x n(Qd.x xVar, Qd.x xVar2, Qd.x xVar3) {
        return o(xVar, xVar2, xVar3);
    }

    @Override // Qd.x
    public final Qd.x o(Qd.x xVar, Qd.x xVar2, Qd.x xVar3) {
        long[] jArr = this.f4964h;
        long[] jArr2 = ((X) xVar).f4964h;
        long[] jArr3 = ((X) xVar2).f4964h;
        long[] jArr4 = ((X) xVar3).f4964h;
        long[] jArr5 = new long[18];
        AbstractC0251b.s0(jArr, jArr2, jArr5);
        AbstractC0251b.s0(jArr3, jArr4, jArr5);
        long[] jArr6 = new long[9];
        AbstractC0251b.D0(jArr5, jArr6);
        return new X(jArr6);
    }

    @Override // Qd.x
    public final Qd.x q() {
        long[] jArr = new long[9];
        long[] jArr2 = this.f4964h;
        long[] jArr3 = new long[9];
        long[] jArr4 = new long[9];
        int i3 = 0;
        for (int i10 = 0; i10 < 4; i10++) {
            int i11 = i3 + 1;
            long jO = p289y3.a.O(jArr2[i3]);
            i3 += 2;
            long jO2 = p289y3.a.O(jArr2[i11]);
            jArr3[i10] = (4294967295L & jO) | (jO2 << 32);
            jArr4[i10] = (jO >>> 32) | ((-4294967296L) & jO2);
        }
        long jO3 = p289y3.a.O(jArr2[i3]);
        jArr3[4] = 4294967295L & jO3;
        jArr4[4] = jO3 >>> 32;
        AbstractC0251b.f0(jArr4, AbstractC0251b.f4982H, jArr);
        AbstractC0251b.b(jArr, jArr3, jArr);
        return new X(jArr);
    }

    @Override // Qd.x
    public final Qd.x r() {
        long[] jArr = new long[9];
        AbstractC0251b.d1(this.f4964h, jArr);
        return new X(jArr);
    }

    @Override // Qd.x
    public final Qd.x s(Qd.x xVar, Qd.x xVar2) {
        long[] jArr = this.f4964h;
        long[] jArr2 = ((X) xVar).f4964h;
        long[] jArr3 = ((X) xVar2).f4964h;
        long[] jArr4 = new long[18];
        long[] jArr5 = new long[18];
        AbstractC0251b.U(jArr, jArr5);
        AbstractC0251b.j(jArr4, jArr5, jArr4);
        AbstractC0251b.s0(jArr2, jArr3, jArr4);
        long[] jArr6 = new long[9];
        AbstractC0251b.D0(jArr4, jArr6);
        return new X(jArr6);
    }

    @Override // Qd.x
    public final Qd.x t(int i3) {
        if (i3 < 1) {
            return this;
        }
        long[] jArr = new long[9];
        AbstractC0251b.w1(i3, this.f4964h, jArr);
        return new X(jArr);
    }

    @Override // Qd.x
    public final boolean v() {
        return (this.f4964h[0] & 1) != 0;
    }

    @Override // Qd.x
    public final BigInteger w() {
        long[] jArr = this.f4964h;
        byte[] bArr = new byte[72];
        for (int i3 = 0; i3 < 9; i3++) {
            long j = jArr[i3];
            if (j != 0) {
                org.bouncycastle.util.d.s((8 - i3) << 3, j, bArr);
            }
        }
        return new BigInteger(1, bArr);
    }

    @Override // Qd.i
    public final Qd.x x() {
        long[] jArr = new long[9];
        long[] jArr2 = this.f4964h;
        long[] jArr3 = new long[18];
        jArr[0] = jArr2[0];
        jArr[1] = jArr2[1];
        jArr[2] = jArr2[2];
        jArr[3] = jArr2[3];
        jArr[4] = jArr2[4];
        jArr[5] = jArr2[5];
        jArr[6] = jArr2[6];
        jArr[7] = jArr2[7];
        jArr[8] = jArr2[8];
        for (int i3 = 1; i3 < 571; i3 += 2) {
            AbstractC0251b.U(jArr, jArr3);
            AbstractC0251b.D0(jArr3, jArr);
            AbstractC0251b.U(jArr, jArr3);
            AbstractC0251b.D0(jArr3, jArr);
            for (int i10 = 0; i10 < 9; i10++) {
                jArr[i10] = jArr[i10] ^ jArr2[i10];
            }
        }
        return new X(jArr);
    }

    @Override // Qd.i
    public final boolean y() {
        return true;
    }

    @Override // Qd.i
    public final int z() {
        long[] jArr = this.f4964h;
        long j = jArr[0];
        long j2 = jArr[8];
        return ((int) ((j ^ (j2 >>> 49)) ^ (j2 >>> 57))) & 1;
    }

    public X(long[] jArr) {
        super(2);
        this.f4964h = jArr;
    }

    @Override // Qd.x
    public final Qd.x p() {
        return this;
    }
}
