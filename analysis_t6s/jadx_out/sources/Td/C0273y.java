package Td;

import java.math.BigInteger;

/* JADX INFO: renamed from: Td.y, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public final class C0273y extends Qd.i {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long[] f5059h;

    public C0273y(BigInteger bigInteger) {
        super(2);
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.bitLength() > 113) {
            throw new IllegalArgumentException("x value invalid for SecT113FieldElement");
        }
        this.f5059h = com.facebook.imagepipeline.nativecode.b.B(bigInteger, 113);
    }

    @Override // Qd.x
    public final Qd.x a(Qd.x xVar) {
        long[] jArr = ((C0273y) xVar).f5059h;
        long[] jArr2 = this.f5059h;
        return new C0273y(new long[]{jArr2[0] ^ jArr[0], jArr2[1] ^ jArr[1]});
    }

    @Override // Qd.x
    public final Qd.x b() {
        long[] jArr = this.f5059h;
        return new C0273y(new long[]{jArr[0] ^ 1, jArr[1]});
    }

    @Override // Qd.x
    public final Qd.x e(Qd.x xVar) {
        return m(xVar.i());
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C0273y)) {
            return false;
        }
        long[] jArr = ((C0273y) obj).f5059h;
        for (int i3 = 1; i3 >= 0; i3--) {
            if (this.f5059h[i3] != jArr[i3]) {
                return false;
            }
        }
        return true;
    }

    @Override // Qd.x
    public final int g() {
        return 113;
    }

    public final int hashCode() {
        return org.bouncycastle.util.d.k(this.f5059h, 2) ^ 113009;
    }

    @Override // Qd.x
    public final Qd.x i() {
        long[] jArr = new long[2];
        for (int i3 = 0; i3 < 2; i3++) {
            long[] jArr2 = this.f5059h;
            if (jArr2[i3] != 0) {
                long[] jArr3 = new long[2];
                long[] jArr4 = new long[2];
                long[] jArr5 = new long[4];
                p289y3.a.y(2, jArr2, jArr5);
                AbstractC0251b.F0(jArr5, jArr3);
                AbstractC0251b.h0(jArr3, jArr2, jArr3);
                long[] jArr6 = new long[4];
                p289y3.a.y(2, jArr3, jArr6);
                AbstractC0251b.F0(jArr6, jArr3);
                AbstractC0251b.h0(jArr3, jArr2, jArr3);
                AbstractC0251b.y1(3, jArr3, jArr4);
                AbstractC0251b.h0(jArr4, jArr3, jArr4);
                long[] jArr7 = new long[4];
                p289y3.a.y(2, jArr4, jArr7);
                AbstractC0251b.F0(jArr7, jArr4);
                AbstractC0251b.h0(jArr4, jArr2, jArr4);
                AbstractC0251b.y1(7, jArr4, jArr3);
                AbstractC0251b.h0(jArr3, jArr4, jArr3);
                AbstractC0251b.y1(14, jArr3, jArr4);
                AbstractC0251b.h0(jArr4, jArr3, jArr4);
                AbstractC0251b.y1(28, jArr4, jArr3);
                AbstractC0251b.h0(jArr3, jArr4, jArr3);
                AbstractC0251b.y1(56, jArr3, jArr4);
                AbstractC0251b.h0(jArr4, jArr3, jArr4);
                long[] jArr8 = new long[4];
                p289y3.a.y(2, jArr4, jArr8);
                AbstractC0251b.F0(jArr8, jArr);
                return new C0273y(jArr);
            }
        }
        throw new IllegalStateException();
    }

    @Override // Qd.x
    public final boolean j() {
        long[] jArr = this.f5059h;
        return jArr[0] == 1 && jArr[1] == 0;
    }

    @Override // Qd.x
    public final boolean k() {
        for (int i3 = 0; i3 < 2; i3++) {
            if (this.f5059h[i3] != 0) {
                return false;
            }
        }
        return true;
    }

    @Override // Qd.x
    public final Qd.x m(Qd.x xVar) {
        long[] jArr = new long[2];
        AbstractC0251b.h0(this.f5059h, ((C0273y) xVar).f5059h, jArr);
        return new C0273y(jArr);
    }

    @Override // Qd.x
    public final Qd.x n(Qd.x xVar, Qd.x xVar2, Qd.x xVar3) {
        return o(xVar, xVar2, xVar3);
    }

    @Override // Qd.x
    public final Qd.x o(Qd.x xVar, Qd.x xVar2, Qd.x xVar3) {
        long[] jArr = ((C0273y) xVar).f5059h;
        long[] jArr2 = ((C0273y) xVar2).f5059h;
        long[] jArr3 = ((C0273y) xVar3).f5059h;
        long[] jArr4 = new long[4];
        long[] jArr5 = new long[8];
        AbstractC0251b.C(this.f5059h, jArr, jArr5);
        AbstractC0251b.k(jArr4, jArr5, jArr4);
        long[] jArr6 = new long[8];
        AbstractC0251b.C(jArr2, jArr3, jArr6);
        AbstractC0251b.k(jArr4, jArr6, jArr4);
        long[] jArr7 = new long[2];
        AbstractC0251b.F0(jArr4, jArr7);
        return new C0273y(jArr7);
    }

    @Override // Qd.x
    public final Qd.x q() {
        long[] jArr = this.f5059h;
        long jO = p289y3.a.O(jArr[0]);
        long jO2 = p289y3.a.O(jArr[1]);
        long j = (4294967295L & jO) | (jO2 << 32);
        long j2 = (jO >>> 32) | (jO2 & (-4294967296L));
        return new C0273y(new long[]{((j2 << 57) ^ j) ^ (j2 << 5), (j2 >>> 59) ^ (j2 >>> 7)});
    }

    @Override // Qd.x
    public final Qd.x r() {
        long[] jArr = new long[2];
        long[] jArr2 = new long[4];
        p289y3.a.y(2, this.f5059h, jArr2);
        AbstractC0251b.F0(jArr2, jArr);
        return new C0273y(jArr);
    }

    @Override // Qd.x
    public final Qd.x s(Qd.x xVar, Qd.x xVar2) {
        long[] jArr = ((C0273y) xVar).f5059h;
        long[] jArr2 = ((C0273y) xVar2).f5059h;
        long[] jArr3 = new long[4];
        long[] jArr4 = new long[4];
        p289y3.a.y(2, this.f5059h, jArr4);
        AbstractC0251b.k(jArr3, jArr4, jArr3);
        long[] jArr5 = new long[8];
        AbstractC0251b.C(jArr, jArr2, jArr5);
        AbstractC0251b.k(jArr3, jArr5, jArr3);
        long[] jArr6 = new long[2];
        AbstractC0251b.F0(jArr3, jArr6);
        return new C0273y(jArr6);
    }

    @Override // Qd.x
    public final Qd.x t(int i3) {
        if (i3 < 1) {
            return this;
        }
        long[] jArr = new long[2];
        AbstractC0251b.y1(i3, this.f5059h, jArr);
        return new C0273y(jArr);
    }

    @Override // Qd.x
    public final boolean v() {
        return (this.f5059h[0] & 1) != 0;
    }

    @Override // Qd.x
    public final BigInteger w() {
        byte[] bArr = new byte[16];
        for (int i3 = 0; i3 < 2; i3++) {
            long j = this.f5059h[i3];
            if (j != 0) {
                org.bouncycastle.util.d.s((1 - i3) << 3, j, bArr);
            }
        }
        return new BigInteger(1, bArr);
    }

    @Override // Qd.i
    public final Qd.x x() {
        long[] jArr = new long[4];
        long[] jArr2 = this.f5059h;
        long[] jArr3 = {jArr2[0], jArr2[1]};
        for (int i3 = 1; i3 < 113; i3 += 2) {
            p289y3.a.y(2, jArr3, jArr);
            AbstractC0251b.F0(jArr, jArr3);
            p289y3.a.y(2, jArr3, jArr);
            AbstractC0251b.F0(jArr, jArr3);
            jArr3[0] = jArr3[0] ^ jArr2[0];
            jArr3[1] = jArr3[1] ^ jArr2[1];
        }
        return new C0273y(jArr3);
    }

    @Override // Qd.i
    public final int z() {
        return ((int) this.f5059h[0]) & 1;
    }

    public C0273y(long[] jArr) {
        super(2);
        this.f5059h = jArr;
    }

    @Override // Qd.x
    public final Qd.x p() {
        return this;
    }
}
