package Td;

import java.math.BigInteger;

/* JADX INFO: renamed from: Td.n, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public final class C0263n extends Qd.j {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final BigInteger f5032i = new BigInteger(1, se.b.c("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFEFFFFE56D"));
    public static final int[] j = {868209154, -587542221, 579297866, -1014948952, -1470801668, 514782679, -1897982644};

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int[] f5033h;

    public C0263n(BigInteger bigInteger) {
        super(2);
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.compareTo(f5032i) >= 0) {
            throw new IllegalArgumentException("x value invalid for SecP224K1FieldElement");
        }
        int[] iArrS = R5.a.s(bigInteger);
        if (iArrS[6] == -1 && R5.a.B(iArrS, AbstractC0251b.f4995p)) {
            com.facebook.imagepipeline.nativecode.b.b(7, 6803, iArrS);
        }
        this.f5033h = iArrS;
    }

    @Override // Qd.x
    public final Qd.x a(Qd.x xVar) {
        int[] iArr = new int[7];
        if (R5.a.c(this.f5033h, ((C0263n) xVar).f5033h, iArr) != 0 || (iArr[6] == -1 && R5.a.B(iArr, AbstractC0251b.f4995p))) {
            com.facebook.imagepipeline.nativecode.b.b(7, 6803, iArr);
        }
        return new C0263n(iArr);
    }

    @Override // Qd.x
    public final Qd.x b() {
        int[] iArr = new int[7];
        if (com.facebook.imagepipeline.nativecode.b.H(7, this.f5033h, iArr) != 0 || (iArr[6] == -1 && R5.a.B(iArr, AbstractC0251b.f4995p))) {
            com.facebook.imagepipeline.nativecode.b.b(7, 6803, iArr);
        }
        return new C0263n(iArr);
    }

    @Override // Qd.x
    public final Qd.x e(Qd.x xVar) {
        int[] iArr = new int[7];
        F0.a.m(AbstractC0251b.f4995p, ((C0263n) xVar).f5033h, iArr);
        AbstractC0251b.i0(iArr, this.f5033h, iArr);
        return new C0263n(iArr);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C0263n) {
            return R5.a.r(this.f5033h, ((C0263n) obj).f5033h);
        }
        return false;
    }

    @Override // Qd.x
    public final int g() {
        return f5032i.bitLength();
    }

    public final int hashCode() {
        return f5032i.hashCode() ^ org.bouncycastle.util.d.j(this.f5033h, 7);
    }

    @Override // Qd.x
    public final Qd.x i() {
        int[] iArr = new int[7];
        F0.a.m(AbstractC0251b.f4995p, this.f5033h, iArr);
        return new C0263n(iArr);
    }

    @Override // Qd.x
    public final boolean j() {
        return R5.a.D(this.f5033h);
    }

    @Override // Qd.x
    public final boolean k() {
        return R5.a.G(this.f5033h);
    }

    @Override // Qd.x
    public final Qd.x m(Qd.x xVar) {
        int[] iArr = new int[7];
        AbstractC0251b.i0(this.f5033h, ((C0263n) xVar).f5033h, iArr);
        return new C0263n(iArr);
    }

    @Override // Qd.x
    public final Qd.x p() {
        int[] iArr;
        int[] iArr2 = new int[7];
        int[] iArr3 = AbstractC0251b.f4995p;
        int i3 = 0;
        int i10 = 0;
        while (true) {
            iArr = this.f5033h;
            if (i3 >= 7) {
                break;
            }
            i10 |= iArr[i3];
            i3++;
        }
        if (((((i10 >>> 1) | (i10 & 1)) - 1) >> 31) != 0) {
            R5.a.T(iArr3, iArr3, iArr2);
        } else {
            R5.a.T(iArr3, iArr, iArr2);
        }
        return new C0263n(iArr2);
    }

    @Override // Qd.x
    public final Qd.x q() {
        int[] iArr = this.f5033h;
        if (R5.a.G(iArr) || R5.a.D(iArr)) {
            return this;
        }
        int[] iArr2 = new int[7];
        AbstractC0251b.k1(iArr, iArr2);
        AbstractC0251b.i0(iArr2, iArr, iArr2);
        AbstractC0251b.k1(iArr2, iArr2);
        AbstractC0251b.i0(iArr2, iArr, iArr2);
        int[] iArr3 = new int[7];
        AbstractC0251b.k1(iArr2, iArr3);
        AbstractC0251b.i0(iArr3, iArr, iArr3);
        int[] iArr4 = new int[7];
        AbstractC0251b.z1(4, iArr3, iArr4);
        AbstractC0251b.i0(iArr4, iArr3, iArr4);
        int[] iArr5 = new int[7];
        AbstractC0251b.z1(3, iArr4, iArr5);
        AbstractC0251b.i0(iArr5, iArr2, iArr5);
        AbstractC0251b.z1(8, iArr5, iArr5);
        AbstractC0251b.i0(iArr5, iArr4, iArr5);
        AbstractC0251b.z1(4, iArr5, iArr4);
        AbstractC0251b.i0(iArr4, iArr3, iArr4);
        AbstractC0251b.z1(19, iArr4, iArr3);
        AbstractC0251b.i0(iArr3, iArr5, iArr3);
        int[] iArr6 = new int[7];
        AbstractC0251b.z1(42, iArr3, iArr6);
        AbstractC0251b.i0(iArr6, iArr3, iArr6);
        AbstractC0251b.z1(23, iArr6, iArr3);
        AbstractC0251b.i0(iArr3, iArr4, iArr3);
        AbstractC0251b.z1(84, iArr3, iArr4);
        AbstractC0251b.i0(iArr4, iArr6, iArr4);
        AbstractC0251b.z1(20, iArr4, iArr4);
        AbstractC0251b.i0(iArr4, iArr5, iArr4);
        AbstractC0251b.z1(3, iArr4, iArr4);
        AbstractC0251b.i0(iArr4, iArr, iArr4);
        AbstractC0251b.z1(2, iArr4, iArr4);
        AbstractC0251b.i0(iArr4, iArr, iArr4);
        AbstractC0251b.z1(4, iArr4, iArr4);
        AbstractC0251b.i0(iArr4, iArr2, iArr4);
        AbstractC0251b.k1(iArr4, iArr4);
        AbstractC0251b.k1(iArr4, iArr6);
        if (R5.a.r(iArr, iArr6)) {
            return new C0263n(iArr4);
        }
        AbstractC0251b.i0(iArr4, j, iArr4);
        AbstractC0251b.k1(iArr4, iArr6);
        if (R5.a.r(iArr, iArr6)) {
            return new C0263n(iArr4);
        }
        return null;
    }

    @Override // Qd.x
    public final Qd.x r() {
        int[] iArr = new int[7];
        AbstractC0251b.k1(this.f5033h, iArr);
        return new C0263n(iArr);
    }

    @Override // Qd.x
    public final Qd.x u(Qd.x xVar) {
        int[] iArr = new int[7];
        AbstractC0251b.N1(this.f5033h, ((C0263n) xVar).f5033h, iArr);
        return new C0263n(iArr);
    }

    @Override // Qd.x
    public final boolean v() {
        return R5.a.v(this.f5033h) == 1;
    }

    @Override // Qd.x
    public final BigInteger w() {
        return R5.a.V(this.f5033h);
    }

    public C0263n(int[] iArr) {
        super(2);
        this.f5033h = iArr;
    }
}
