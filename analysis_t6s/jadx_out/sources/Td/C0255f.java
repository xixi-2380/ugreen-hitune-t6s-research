package Td;

import java.math.BigInteger;

/* JADX INFO: renamed from: Td.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public final class C0255f extends Qd.j {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final BigInteger f5012i = new BigInteger(1, se.b.c("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFF7FFFFFFF"));

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int[] f5013h;

    public C0255f(BigInteger bigInteger) {
        super(2);
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.compareTo(f5012i) >= 0) {
            throw new IllegalArgumentException("x value invalid for SecP160R1FieldElement");
        }
        int[] iArrU = J.c.u(bigInteger);
        if (iArrU[4] == -1) {
            int[] iArr = AbstractC0251b.f4985d;
            if (J.c.H(iArrU, iArr)) {
                J.c.Z(iArr, iArrU);
            }
        }
        this.f5013h = iArrU;
    }

    @Override // Qd.x
    public final Qd.x a(Qd.x xVar) {
        int[] iArr = new int[5];
        if (J.c.f(this.f5013h, ((C0255f) xVar).f5013h, iArr) != 0 || (iArr[4] == -1 && J.c.H(iArr, AbstractC0251b.f4985d))) {
            com.facebook.imagepipeline.nativecode.b.g(5, -2147483647, iArr);
        }
        return new C0255f(iArr);
    }

    @Override // Qd.x
    public final Qd.x b() {
        int[] iArr = new int[5];
        if (com.facebook.imagepipeline.nativecode.b.H(5, this.f5013h, iArr) != 0 || (iArr[4] == -1 && J.c.H(iArr, AbstractC0251b.f4985d))) {
            com.facebook.imagepipeline.nativecode.b.g(5, -2147483647, iArr);
        }
        return new C0255f(iArr);
    }

    @Override // Qd.x
    public final Qd.x e(Qd.x xVar) {
        int[] iArr = new int[5];
        F0.a.m(AbstractC0251b.f4985d, ((C0255f) xVar).f5013h, iArr);
        AbstractC0251b.Z(iArr, this.f5013h, iArr);
        return new C0255f(iArr);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C0255f) {
            return J.c.t(this.f5013h, ((C0255f) obj).f5013h);
        }
        return false;
    }

    @Override // Qd.x
    public final int g() {
        return f5012i.bitLength();
    }

    public final int hashCode() {
        return f5012i.hashCode() ^ org.bouncycastle.util.d.j(this.f5013h, 5);
    }

    @Override // Qd.x
    public final Qd.x i() {
        int[] iArr = new int[5];
        F0.a.m(AbstractC0251b.f4985d, this.f5013h, iArr);
        return new C0255f(iArr);
    }

    @Override // Qd.x
    public final boolean j() {
        return J.c.L(this.f5013h);
    }

    @Override // Qd.x
    public final boolean k() {
        return J.c.M(this.f5013h);
    }

    @Override // Qd.x
    public final Qd.x m(Qd.x xVar) {
        int[] iArr = new int[5];
        AbstractC0251b.Z(this.f5013h, ((C0255f) xVar).f5013h, iArr);
        return new C0255f(iArr);
    }

    @Override // Qd.x
    public final Qd.x p() {
        int[] iArr;
        int[] iArr2 = new int[5];
        int[] iArr3 = AbstractC0251b.f4985d;
        int i3 = 0;
        int i10 = 0;
        while (true) {
            iArr = this.f5013h;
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
        return new C0255f(iArr2);
    }

    @Override // Qd.x
    public final Qd.x q() {
        int[] iArr = this.f5013h;
        if (J.c.M(iArr) || J.c.L(iArr)) {
            return this;
        }
        int[] iArr2 = new int[5];
        AbstractC0251b.c1(iArr, iArr2);
        AbstractC0251b.Z(iArr2, iArr, iArr2);
        int[] iArr3 = new int[5];
        AbstractC0251b.r1(2, iArr2, iArr3);
        AbstractC0251b.Z(iArr3, iArr2, iArr3);
        AbstractC0251b.r1(4, iArr3, iArr2);
        AbstractC0251b.Z(iArr2, iArr3, iArr2);
        AbstractC0251b.r1(8, iArr2, iArr3);
        AbstractC0251b.Z(iArr3, iArr2, iArr3);
        AbstractC0251b.r1(16, iArr3, iArr2);
        AbstractC0251b.Z(iArr2, iArr3, iArr2);
        AbstractC0251b.r1(32, iArr2, iArr3);
        AbstractC0251b.Z(iArr3, iArr2, iArr3);
        AbstractC0251b.r1(64, iArr3, iArr2);
        AbstractC0251b.Z(iArr2, iArr3, iArr2);
        AbstractC0251b.c1(iArr2, iArr3);
        AbstractC0251b.Z(iArr3, iArr, iArr3);
        AbstractC0251b.r1(29, iArr3, iArr3);
        AbstractC0251b.c1(iArr3, iArr2);
        if (J.c.t(iArr, iArr2)) {
            return new C0255f(iArr3);
        }
        return null;
    }

    @Override // Qd.x
    public final Qd.x r() {
        int[] iArr = new int[5];
        AbstractC0251b.c1(this.f5013h, iArr);
        return new C0255f(iArr);
    }

    @Override // Qd.x
    public final Qd.x u(Qd.x xVar) {
        int[] iArr = new int[5];
        AbstractC0251b.I1(this.f5013h, ((C0255f) xVar).f5013h, iArr);
        return new C0255f(iArr);
    }

    @Override // Qd.x
    public final boolean v() {
        return J.c.v(this.f5013h) == 1;
    }

    @Override // Qd.x
    public final BigInteger w() {
        return J.c.a0(this.f5013h);
    }

    public C0255f(int[] iArr) {
        super(2);
        this.f5013h = iArr;
    }
}
