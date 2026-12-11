package Td;

import java.math.BigInteger;

/* JADX INFO: renamed from: Td.v, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public final class C0270v extends Qd.j {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final BigInteger f5052i = new BigInteger(1, se.b.c("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFEFFFFFFFF0000000000000000FFFFFFFF"));

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int[] f5053h;

    public C0270v(BigInteger bigInteger) {
        super(2);
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.compareTo(f5052i) >= 0) {
            throw new IllegalArgumentException("x value invalid for SecP384R1FieldElement");
        }
        int[] iArrA = com.facebook.imagepipeline.nativecode.b.A(bigInteger, 384);
        if (iArrA[11] == -1) {
            int[] iArr = AbstractC0251b.f4975A;
            if (com.facebook.imagepipeline.nativecode.b.F(12, iArrA, iArr)) {
                com.facebook.imagepipeline.nativecode.b.i0(12, iArr, iArrA);
            }
        }
        this.f5053h = iArrA;
    }

    @Override // Qd.x
    public final Qd.x a(Qd.x xVar) {
        int[] iArr = new int[12];
        if (com.facebook.imagepipeline.nativecode.b.a(12, this.f5053h, ((C0270v) xVar).f5053h, iArr) != 0 || (iArr[11] == -1 && com.facebook.imagepipeline.nativecode.b.F(12, iArr, AbstractC0251b.f4975A))) {
            AbstractC0251b.s(iArr);
        }
        return new C0270v(iArr);
    }

    @Override // Qd.x
    public final Qd.x b() {
        int[] iArr = new int[12];
        if (com.facebook.imagepipeline.nativecode.b.H(12, this.f5053h, iArr) != 0 || (iArr[11] == -1 && com.facebook.imagepipeline.nativecode.b.F(12, iArr, AbstractC0251b.f4975A))) {
            AbstractC0251b.s(iArr);
        }
        return new C0270v(iArr);
    }

    @Override // Qd.x
    public final Qd.x e(Qd.x xVar) {
        int[] iArr = new int[12];
        F0.a.m(AbstractC0251b.f4975A, ((C0270v) xVar).f5053h, iArr);
        AbstractC0251b.q0(iArr, this.f5053h, iArr);
        return new C0270v(iArr);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C0270v) {
            return com.facebook.imagepipeline.nativecode.b.x(12, this.f5053h, ((C0270v) obj).f5053h);
        }
        return false;
    }

    @Override // Qd.x
    public final int g() {
        return f5052i.bitLength();
    }

    public final int hashCode() {
        return f5052i.hashCode() ^ org.bouncycastle.util.d.j(this.f5053h, 12);
    }

    @Override // Qd.x
    public final Qd.x i() {
        int[] iArr = new int[12];
        F0.a.m(AbstractC0251b.f4975A, this.f5053h, iArr);
        return new C0270v(iArr);
    }

    @Override // Qd.x
    public final boolean j() {
        return com.facebook.imagepipeline.nativecode.b.N(12, this.f5053h);
    }

    @Override // Qd.x
    public final boolean k() {
        return com.facebook.imagepipeline.nativecode.b.O(12, this.f5053h);
    }

    @Override // Qd.x
    public final Qd.x m(Qd.x xVar) {
        int[] iArr = new int[12];
        AbstractC0251b.q0(this.f5053h, ((C0270v) xVar).f5053h, iArr);
        return new C0270v(iArr);
    }

    @Override // Qd.x
    public final Qd.x p() {
        int[] iArr;
        int[] iArr2 = new int[12];
        int[] iArr3 = AbstractC0251b.f4975A;
        int i3 = 0;
        int i10 = 0;
        while (true) {
            iArr = this.f5053h;
            if (i3 >= 12) {
                break;
            }
            i10 |= iArr[i3];
            i3++;
        }
        if (((((i10 >>> 1) | (i10 & 1)) - 1) >> 31) != 0) {
            com.facebook.imagepipeline.nativecode.b.f0(12, iArr3, iArr3, iArr2);
        } else {
            com.facebook.imagepipeline.nativecode.b.f0(12, iArr3, iArr, iArr2);
        }
        return new C0270v(iArr2);
    }

    @Override // Qd.x
    public final Qd.x q() {
        int[] iArr = this.f5053h;
        if (com.facebook.imagepipeline.nativecode.b.O(12, iArr) || com.facebook.imagepipeline.nativecode.b.N(12, iArr)) {
            return this;
        }
        int[] iArr2 = new int[12];
        int[] iArr3 = new int[12];
        int[] iArr4 = new int[12];
        int[] iArr5 = new int[12];
        AbstractC0251b.o1(iArr, iArr2);
        AbstractC0251b.q0(iArr2, iArr, iArr2);
        AbstractC0251b.F1(2, iArr2, iArr3);
        AbstractC0251b.q0(iArr3, iArr2, iArr3);
        AbstractC0251b.o1(iArr3, iArr3);
        AbstractC0251b.q0(iArr3, iArr, iArr3);
        AbstractC0251b.F1(5, iArr3, iArr4);
        AbstractC0251b.q0(iArr4, iArr3, iArr4);
        AbstractC0251b.F1(5, iArr4, iArr5);
        AbstractC0251b.q0(iArr5, iArr3, iArr5);
        AbstractC0251b.F1(15, iArr5, iArr3);
        AbstractC0251b.q0(iArr3, iArr5, iArr3);
        AbstractC0251b.F1(2, iArr3, iArr4);
        AbstractC0251b.q0(iArr2, iArr4, iArr2);
        AbstractC0251b.F1(28, iArr4, iArr4);
        AbstractC0251b.q0(iArr3, iArr4, iArr3);
        AbstractC0251b.F1(60, iArr3, iArr4);
        AbstractC0251b.q0(iArr4, iArr3, iArr4);
        AbstractC0251b.F1(120, iArr4, iArr3);
        AbstractC0251b.q0(iArr3, iArr4, iArr3);
        AbstractC0251b.F1(15, iArr3, iArr3);
        AbstractC0251b.q0(iArr3, iArr5, iArr3);
        AbstractC0251b.F1(33, iArr3, iArr3);
        AbstractC0251b.q0(iArr3, iArr2, iArr3);
        AbstractC0251b.F1(64, iArr3, iArr3);
        AbstractC0251b.q0(iArr3, iArr, iArr3);
        AbstractC0251b.F1(30, iArr3, iArr2);
        AbstractC0251b.o1(iArr2, iArr3);
        if (com.facebook.imagepipeline.nativecode.b.x(12, iArr, iArr3)) {
            return new C0270v(iArr2);
        }
        return null;
    }

    @Override // Qd.x
    public final Qd.x r() {
        int[] iArr = new int[12];
        AbstractC0251b.o1(this.f5053h, iArr);
        return new C0270v(iArr);
    }

    @Override // Qd.x
    public final Qd.x u(Qd.x xVar) {
        int[] iArr = new int[12];
        AbstractC0251b.R1(this.f5053h, ((C0270v) xVar).f5053h, iArr);
        return new C0270v(iArr);
    }

    @Override // Qd.x
    public final boolean v() {
        return com.facebook.imagepipeline.nativecode.b.C(this.f5053h) == 1;
    }

    @Override // Qd.x
    public final BigInteger w() {
        return com.facebook.imagepipeline.nativecode.b.k0(12, this.f5053h);
    }

    public C0270v(int[] iArr) {
        super(2);
        this.f5053h = iArr;
    }
}
