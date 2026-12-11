package Td;

import java.math.BigInteger;

/* JADX INFO: renamed from: Td.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public final class C0257h extends Qd.j {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final BigInteger f5017i = new BigInteger(1, se.b.c("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFEFFFFAC73"));

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int[] f5018h;

    public C0257h(BigInteger bigInteger) {
        super(2);
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.compareTo(f5017i) >= 0) {
            throw new IllegalArgumentException("x value invalid for SecP160R2FieldElement");
        }
        int[] iArrU = J.c.u(bigInteger);
        if (iArrU[4] == -1) {
            int[] iArr = AbstractC0251b.f4988g;
            if (J.c.H(iArrU, iArr)) {
                J.c.Z(iArr, iArrU);
            }
        }
        this.f5018h = iArrU;
    }

    @Override // Qd.x
    public final Qd.x a(Qd.x xVar) {
        int[] iArr = new int[5];
        if (J.c.f(this.f5018h, ((C0257h) xVar).f5018h, iArr) != 0 || (iArr[4] == -1 && J.c.H(iArr, AbstractC0251b.f4988g))) {
            com.facebook.imagepipeline.nativecode.b.b(5, 21389, iArr);
        }
        return new C0257h(iArr);
    }

    @Override // Qd.x
    public final Qd.x b() {
        int[] iArr = new int[5];
        if (com.facebook.imagepipeline.nativecode.b.H(5, this.f5018h, iArr) != 0 || (iArr[4] == -1 && J.c.H(iArr, AbstractC0251b.f4988g))) {
            com.facebook.imagepipeline.nativecode.b.b(5, 21389, iArr);
        }
        return new C0257h(iArr);
    }

    @Override // Qd.x
    public final Qd.x e(Qd.x xVar) {
        int[] iArr = new int[5];
        F0.a.m(AbstractC0251b.f4988g, ((C0257h) xVar).f5018h, iArr);
        AbstractC0251b.c0(iArr, this.f5018h, iArr);
        return new C0257h(iArr);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C0257h) {
            return J.c.t(this.f5018h, ((C0257h) obj).f5018h);
        }
        return false;
    }

    @Override // Qd.x
    public final int g() {
        return f5017i.bitLength();
    }

    public final int hashCode() {
        return f5017i.hashCode() ^ org.bouncycastle.util.d.j(this.f5018h, 5);
    }

    @Override // Qd.x
    public final Qd.x i() {
        int[] iArr = new int[5];
        F0.a.m(AbstractC0251b.f4988g, this.f5018h, iArr);
        return new C0257h(iArr);
    }

    @Override // Qd.x
    public final boolean j() {
        return J.c.L(this.f5018h);
    }

    @Override // Qd.x
    public final boolean k() {
        return J.c.M(this.f5018h);
    }

    @Override // Qd.x
    public final Qd.x m(Qd.x xVar) {
        int[] iArr = new int[5];
        AbstractC0251b.c0(this.f5018h, ((C0257h) xVar).f5018h, iArr);
        return new C0257h(iArr);
    }

    @Override // Qd.x
    public final Qd.x p() {
        int[] iArr;
        int[] iArr2 = new int[5];
        int[] iArr3 = AbstractC0251b.f4988g;
        int i3 = 0;
        int i10 = 0;
        while (true) {
            iArr = this.f5018h;
            if (i3 >= 5) {
                break;
            }
            i10 |= iArr[i3];
            i3++;
        }
        if (((((i10 >>> 1) | (i10 & 1)) - 1) >> 31) != 0) {
            J.c.Y(iArr3, iArr3, iArr2);
        } else {
            J.c.Y(iArr3, iArr, iArr2);
        }
        return new C0257h(iArr2);
    }

    @Override // Qd.x
    public final Qd.x q() {
        int[] iArr = this.f5018h;
        if (J.c.M(iArr) || J.c.L(iArr)) {
            return this;
        }
        int[] iArr2 = new int[5];
        AbstractC0251b.f1(iArr, iArr2);
        AbstractC0251b.c0(iArr2, iArr, iArr2);
        int[] iArr3 = new int[5];
        AbstractC0251b.f1(iArr2, iArr3);
        AbstractC0251b.c0(iArr3, iArr, iArr3);
        int[] iArr4 = new int[5];
        AbstractC0251b.f1(iArr3, iArr4);
        AbstractC0251b.c0(iArr4, iArr, iArr4);
        int[] iArr5 = new int[5];
        AbstractC0251b.t1(3, iArr4, iArr5);
        AbstractC0251b.c0(iArr5, iArr3, iArr5);
        AbstractC0251b.t1(7, iArr5, iArr4);
        AbstractC0251b.c0(iArr4, iArr5, iArr4);
        AbstractC0251b.t1(3, iArr4, iArr5);
        AbstractC0251b.c0(iArr5, iArr3, iArr5);
        int[] iArr6 = new int[5];
        AbstractC0251b.t1(14, iArr5, iArr6);
        AbstractC0251b.c0(iArr6, iArr4, iArr6);
        AbstractC0251b.t1(31, iArr6, iArr4);
        AbstractC0251b.c0(iArr4, iArr6, iArr4);
        AbstractC0251b.t1(62, iArr4, iArr6);
        AbstractC0251b.c0(iArr6, iArr4, iArr6);
        AbstractC0251b.t1(3, iArr6, iArr4);
        AbstractC0251b.c0(iArr4, iArr3, iArr4);
        AbstractC0251b.t1(18, iArr4, iArr4);
        AbstractC0251b.c0(iArr4, iArr5, iArr4);
        AbstractC0251b.t1(2, iArr4, iArr4);
        AbstractC0251b.c0(iArr4, iArr, iArr4);
        AbstractC0251b.t1(3, iArr4, iArr4);
        AbstractC0251b.c0(iArr4, iArr2, iArr4);
        AbstractC0251b.t1(6, iArr4, iArr4);
        AbstractC0251b.c0(iArr4, iArr3, iArr4);
        AbstractC0251b.t1(2, iArr4, iArr4);
        AbstractC0251b.c0(iArr4, iArr, iArr4);
        AbstractC0251b.f1(iArr4, iArr2);
        if (J.c.t(iArr, iArr2)) {
            return new C0257h(iArr4);
        }
        return null;
    }

    @Override // Qd.x
    public final Qd.x r() {
        int[] iArr = new int[5];
        AbstractC0251b.f1(this.f5018h, iArr);
        return new C0257h(iArr);
    }

    @Override // Qd.x
    public final Qd.x u(Qd.x xVar) {
        int[] iArr = new int[5];
        AbstractC0251b.K1(this.f5018h, ((C0257h) xVar).f5018h, iArr);
        return new C0257h(iArr);
    }

    @Override // Qd.x
    public final boolean v() {
        return J.c.v(this.f5018h) == 1;
    }

    @Override // Qd.x
    public final BigInteger w() {
        return J.c.a0(this.f5018h);
    }

    public C0257h(int[] iArr) {
        super(2);
        this.f5018h = iArr;
    }
}
