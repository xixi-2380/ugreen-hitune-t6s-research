package Td;

import java.math.BigInteger;

/* JADX INFO: renamed from: Td.j, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public final class C0259j extends Qd.j {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final BigInteger f5022i = new BigInteger(1, se.b.c("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFEFFFFEE37"));

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int[] f5023h;

    public C0259j(BigInteger bigInteger) {
        super(2);
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.compareTo(f5022i) >= 0) {
            throw new IllegalArgumentException("x value invalid for SecP192K1FieldElement");
        }
        int[] iArrW = Q3.l.w(bigInteger);
        if (iArrW[5] == -1) {
            int[] iArr = AbstractC0251b.j;
            if (Q3.l.C(iArrW, iArr)) {
                Q3.l.c0(iArr, iArrW);
            }
        }
        this.f5023h = iArrW;
    }

    @Override // Qd.x
    public final Qd.x a(Qd.x xVar) {
        int[] iArr = new int[6];
        if (Q3.l.d(this.f5023h, ((C0259j) xVar).f5023h, iArr) != 0 || (iArr[5] == -1 && Q3.l.C(iArr, AbstractC0251b.j))) {
            com.facebook.imagepipeline.nativecode.b.b(6, 4553, iArr);
        }
        return new C0259j(iArr);
    }

    @Override // Qd.x
    public final Qd.x b() {
        int[] iArr = new int[6];
        if (com.facebook.imagepipeline.nativecode.b.H(6, this.f5023h, iArr) != 0 || (iArr[5] == -1 && Q3.l.C(iArr, AbstractC0251b.j))) {
            com.facebook.imagepipeline.nativecode.b.b(6, 4553, iArr);
        }
        return new C0259j(iArr);
    }

    @Override // Qd.x
    public final Qd.x e(Qd.x xVar) {
        int[] iArr = new int[6];
        F0.a.m(AbstractC0251b.j, ((C0259j) xVar).f5023h, iArr);
        AbstractC0251b.e0(iArr, this.f5023h, iArr);
        return new C0259j(iArr);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C0259j) {
            return Q3.l.t(this.f5023h, ((C0259j) obj).f5023h);
        }
        return false;
    }

    @Override // Qd.x
    public final int g() {
        return f5022i.bitLength();
    }

    public final int hashCode() {
        return f5022i.hashCode() ^ org.bouncycastle.util.d.j(this.f5023h, 6);
    }

    @Override // Qd.x
    public final Qd.x i() {
        int[] iArr = new int[6];
        F0.a.m(AbstractC0251b.j, this.f5023h, iArr);
        return new C0259j(iArr);
    }

    @Override // Qd.x
    public final boolean j() {
        return Q3.l.I(this.f5023h);
    }

    @Override // Qd.x
    public final boolean k() {
        return Q3.l.J(this.f5023h);
    }

    @Override // Qd.x
    public final Qd.x m(Qd.x xVar) {
        int[] iArr = new int[6];
        AbstractC0251b.e0(this.f5023h, ((C0259j) xVar).f5023h, iArr);
        return new C0259j(iArr);
    }

    @Override // Qd.x
    public final Qd.x p() {
        int[] iArr;
        int[] iArr2 = new int[6];
        int[] iArr3 = AbstractC0251b.j;
        int i3 = 0;
        int i10 = 0;
        while (true) {
            iArr = this.f5023h;
            if (i3 >= 6) {
                break;
            }
            i10 |= iArr[i3];
            i3++;
        }
        if (((((i10 >>> 1) | (i10 & 1)) - 1) >> 31) != 0) {
            Q3.l.a0(iArr3, iArr3, iArr2);
        } else {
            Q3.l.a0(iArr3, iArr, iArr2);
        }
        return new C0259j(iArr2);
    }

    @Override // Qd.x
    public final Qd.x q() {
        int[] iArr = this.f5023h;
        if (Q3.l.J(iArr) || Q3.l.I(iArr)) {
            return this;
        }
        int[] iArr2 = new int[6];
        AbstractC0251b.h1(iArr, iArr2);
        AbstractC0251b.e0(iArr2, iArr, iArr2);
        int[] iArr3 = new int[6];
        AbstractC0251b.h1(iArr2, iArr3);
        AbstractC0251b.e0(iArr3, iArr, iArr3);
        int[] iArr4 = new int[6];
        AbstractC0251b.v1(3, iArr3, iArr4);
        AbstractC0251b.e0(iArr4, iArr3, iArr4);
        AbstractC0251b.v1(2, iArr4, iArr4);
        AbstractC0251b.e0(iArr4, iArr2, iArr4);
        AbstractC0251b.v1(8, iArr4, iArr2);
        AbstractC0251b.e0(iArr2, iArr4, iArr2);
        AbstractC0251b.v1(3, iArr2, iArr4);
        AbstractC0251b.e0(iArr4, iArr3, iArr4);
        int[] iArr5 = new int[6];
        AbstractC0251b.v1(16, iArr4, iArr5);
        AbstractC0251b.e0(iArr5, iArr2, iArr5);
        AbstractC0251b.v1(35, iArr5, iArr2);
        AbstractC0251b.e0(iArr2, iArr5, iArr2);
        AbstractC0251b.v1(70, iArr2, iArr5);
        AbstractC0251b.e0(iArr5, iArr2, iArr5);
        AbstractC0251b.v1(19, iArr5, iArr2);
        AbstractC0251b.e0(iArr2, iArr4, iArr2);
        AbstractC0251b.v1(20, iArr2, iArr2);
        AbstractC0251b.e0(iArr2, iArr4, iArr2);
        AbstractC0251b.v1(4, iArr2, iArr2);
        AbstractC0251b.e0(iArr2, iArr3, iArr2);
        AbstractC0251b.v1(6, iArr2, iArr2);
        AbstractC0251b.e0(iArr2, iArr3, iArr2);
        AbstractC0251b.h1(iArr2, iArr2);
        AbstractC0251b.h1(iArr2, iArr3);
        if (Q3.l.t(iArr, iArr3)) {
            return new C0259j(iArr2);
        }
        return null;
    }

    @Override // Qd.x
    public final Qd.x r() {
        int[] iArr = new int[6];
        AbstractC0251b.h1(this.f5023h, iArr);
        return new C0259j(iArr);
    }

    @Override // Qd.x
    public final Qd.x u(Qd.x xVar) {
        int[] iArr = new int[6];
        AbstractC0251b.L1(this.f5023h, ((C0259j) xVar).f5023h, iArr);
        return new C0259j(iArr);
    }

    @Override // Qd.x
    public final boolean v() {
        return Q3.l.x(this.f5023h) == 1;
    }

    @Override // Qd.x
    public final BigInteger w() {
        return Q3.l.d0(this.f5023h);
    }

    public C0259j(int[] iArr) {
        super(2);
        this.f5023h = iArr;
    }
}
