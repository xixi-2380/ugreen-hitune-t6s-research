package Td;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes5.dex */
public final class r extends Qd.j {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final BigInteger f5042i = new BigInteger(1, se.b.c("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFEFFFFFC2F"));

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int[] f5043h;

    public r(BigInteger bigInteger) {
        super(2);
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.compareTo(f5042i) >= 0) {
            throw new IllegalArgumentException("x value invalid for SecP256K1FieldElement");
        }
        int[] iArrE = p000a.a.E(bigInteger);
        if (iArrE[7] == -1) {
            int[] iArr = AbstractC0251b.f5001v;
            if (p000a.a.O(iArrE, iArr)) {
                p000a.a.z0(iArr, iArrE);
            }
        }
        this.f5043h = iArrE;
    }

    @Override // Qd.x
    public final Qd.x a(Qd.x xVar) {
        int[] iArr = new int[8];
        if (p000a.a.d(this.f5043h, ((r) xVar).f5043h, iArr) != 0 || (iArr[7] == -1 && p000a.a.O(iArr, AbstractC0251b.f5001v))) {
            com.facebook.imagepipeline.nativecode.b.b(8, 977, iArr);
        }
        return new r(iArr);
    }

    @Override // Qd.x
    public final Qd.x b() {
        int[] iArr = new int[8];
        if (com.facebook.imagepipeline.nativecode.b.H(8, this.f5043h, iArr) != 0 || (iArr[7] == -1 && p000a.a.O(iArr, AbstractC0251b.f5001v))) {
            com.facebook.imagepipeline.nativecode.b.b(8, 977, iArr);
        }
        return new r(iArr);
    }

    @Override // Qd.x
    public final Qd.x e(Qd.x xVar) {
        int[] iArr = new int[8];
        F0.a.m(AbstractC0251b.f5001v, ((r) xVar).f5043h, iArr);
        AbstractC0251b.m0(iArr, this.f5043h, iArr);
        return new r(iArr);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof r) {
            return p000a.a.B(this.f5043h, ((r) obj).f5043h);
        }
        return false;
    }

    @Override // Qd.x
    public final int g() {
        return f5042i.bitLength();
    }

    public final int hashCode() {
        return f5042i.hashCode() ^ org.bouncycastle.util.d.j(this.f5043h, 8);
    }

    @Override // Qd.x
    public final Qd.x i() {
        int[] iArr = new int[8];
        F0.a.m(AbstractC0251b.f5001v, this.f5043h, iArr);
        return new r(iArr);
    }

    @Override // Qd.x
    public final boolean j() {
        return p000a.a.U(this.f5043h);
    }

    @Override // Qd.x
    public final boolean k() {
        return p000a.a.a0(this.f5043h);
    }

    @Override // Qd.x
    public final Qd.x m(Qd.x xVar) {
        int[] iArr = new int[8];
        AbstractC0251b.m0(this.f5043h, ((r) xVar).f5043h, iArr);
        return new r(iArr);
    }

    @Override // Qd.x
    public final Qd.x p() {
        int[] iArr;
        int[] iArr2 = new int[8];
        int[] iArr3 = AbstractC0251b.f5001v;
        int i3 = 0;
        int i10 = 0;
        while (true) {
            iArr = this.f5043h;
            if (i3 >= 8) {
                break;
            }
            i10 |= iArr[i3];
            i3++;
        }
        if (((((i10 >>> 1) | (i10 & 1)) - 1) >> 31) != 0) {
            p000a.a.x0(iArr3, iArr3, iArr2);
        } else {
            p000a.a.x0(iArr3, iArr, iArr2);
        }
        return new r(iArr2);
    }

    @Override // Qd.x
    public final Qd.x q() {
        int[] iArr = this.f5043h;
        if (p000a.a.a0(iArr) || p000a.a.U(iArr)) {
            return this;
        }
        int[] iArr2 = new int[8];
        AbstractC0251b.m1(iArr, iArr2);
        AbstractC0251b.m0(iArr2, iArr, iArr2);
        int[] iArr3 = new int[8];
        AbstractC0251b.m1(iArr2, iArr3);
        AbstractC0251b.m0(iArr3, iArr, iArr3);
        int[] iArr4 = new int[8];
        AbstractC0251b.B1(3, iArr3, iArr4);
        AbstractC0251b.m0(iArr4, iArr3, iArr4);
        AbstractC0251b.B1(3, iArr4, iArr4);
        AbstractC0251b.m0(iArr4, iArr3, iArr4);
        AbstractC0251b.B1(2, iArr4, iArr4);
        AbstractC0251b.m0(iArr4, iArr2, iArr4);
        int[] iArr5 = new int[8];
        AbstractC0251b.B1(11, iArr4, iArr5);
        AbstractC0251b.m0(iArr5, iArr4, iArr5);
        AbstractC0251b.B1(22, iArr5, iArr4);
        AbstractC0251b.m0(iArr4, iArr5, iArr4);
        int[] iArr6 = new int[8];
        AbstractC0251b.B1(44, iArr4, iArr6);
        AbstractC0251b.m0(iArr6, iArr4, iArr6);
        int[] iArr7 = new int[8];
        AbstractC0251b.B1(88, iArr6, iArr7);
        AbstractC0251b.m0(iArr7, iArr6, iArr7);
        AbstractC0251b.B1(44, iArr7, iArr6);
        AbstractC0251b.m0(iArr6, iArr4, iArr6);
        AbstractC0251b.B1(3, iArr6, iArr4);
        AbstractC0251b.m0(iArr4, iArr3, iArr4);
        AbstractC0251b.B1(23, iArr4, iArr4);
        AbstractC0251b.m0(iArr4, iArr5, iArr4);
        AbstractC0251b.B1(6, iArr4, iArr4);
        AbstractC0251b.m0(iArr4, iArr2, iArr4);
        AbstractC0251b.B1(2, iArr4, iArr4);
        AbstractC0251b.m1(iArr4, iArr2);
        if (p000a.a.B(iArr, iArr2)) {
            return new r(iArr4);
        }
        return null;
    }

    @Override // Qd.x
    public final Qd.x r() {
        int[] iArr = new int[8];
        AbstractC0251b.m1(this.f5043h, iArr);
        return new r(iArr);
    }

    @Override // Qd.x
    public final Qd.x u(Qd.x xVar) {
        int[] iArr = new int[8];
        AbstractC0251b.P1(this.f5043h, ((r) xVar).f5043h, iArr);
        return new r(iArr);
    }

    @Override // Qd.x
    public final boolean v() {
        return p000a.a.J(this.f5043h) == 1;
    }

    @Override // Qd.x
    public final BigInteger w() {
        return p000a.a.A0(this.f5043h);
    }

    public r(int[] iArr) {
        super(2);
        this.f5043h = iArr;
    }
}
