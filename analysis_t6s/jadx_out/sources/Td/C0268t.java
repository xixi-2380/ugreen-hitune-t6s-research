package Td;

import java.math.BigInteger;

/* JADX INFO: renamed from: Td.t, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public final class C0268t extends Qd.j {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final BigInteger f5047i = new BigInteger(1, se.b.c("FFFFFFFF00000001000000000000000000000000FFFFFFFFFFFFFFFFFFFFFFFF"));

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int[] f5048h;

    public C0268t(BigInteger bigInteger) {
        super(2);
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.compareTo(f5047i) >= 0) {
            throw new IllegalArgumentException("x value invalid for SecP256R1FieldElement");
        }
        int[] iArrE = p000a.a.E(bigInteger);
        if (iArrE[7] == -1) {
            int[] iArr = AbstractC0251b.f5002y;
            if (p000a.a.O(iArrE, iArr)) {
                p000a.a.z0(iArr, iArrE);
            }
        }
        this.f5048h = iArrE;
    }

    @Override // Qd.x
    public final Qd.x a(Qd.x xVar) {
        int[] iArr = new int[8];
        if (p000a.a.d(this.f5048h, ((C0268t) xVar).f5048h, iArr) != 0 || (iArr[7] == -1 && p000a.a.O(iArr, AbstractC0251b.f5002y))) {
            AbstractC0251b.r(iArr);
        }
        return new C0268t(iArr);
    }

    @Override // Qd.x
    public final Qd.x b() {
        int[] iArr = new int[8];
        if (com.facebook.imagepipeline.nativecode.b.H(8, this.f5048h, iArr) != 0 || (iArr[7] == -1 && p000a.a.O(iArr, AbstractC0251b.f5002y))) {
            AbstractC0251b.r(iArr);
        }
        return new C0268t(iArr);
    }

    @Override // Qd.x
    public final Qd.x e(Qd.x xVar) {
        int[] iArr = new int[8];
        F0.a.m(AbstractC0251b.f5002y, ((C0268t) xVar).f5048h, iArr);
        AbstractC0251b.o0(iArr, this.f5048h, iArr);
        return new C0268t(iArr);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C0268t) {
            return p000a.a.B(this.f5048h, ((C0268t) obj).f5048h);
        }
        return false;
    }

    @Override // Qd.x
    public final int g() {
        return f5047i.bitLength();
    }

    public final int hashCode() {
        return f5047i.hashCode() ^ org.bouncycastle.util.d.j(this.f5048h, 8);
    }

    @Override // Qd.x
    public final Qd.x i() {
        int[] iArr = new int[8];
        F0.a.m(AbstractC0251b.f5002y, this.f5048h, iArr);
        return new C0268t(iArr);
    }

    @Override // Qd.x
    public final boolean j() {
        return p000a.a.U(this.f5048h);
    }

    @Override // Qd.x
    public final boolean k() {
        return p000a.a.a0(this.f5048h);
    }

    @Override // Qd.x
    public final Qd.x m(Qd.x xVar) {
        int[] iArr = new int[8];
        AbstractC0251b.o0(this.f5048h, ((C0268t) xVar).f5048h, iArr);
        return new C0268t(iArr);
    }

    @Override // Qd.x
    public final Qd.x p() {
        int[] iArr;
        int[] iArr2 = new int[8];
        int[] iArr3 = AbstractC0251b.f5002y;
        int i3 = 0;
        int i10 = 0;
        while (true) {
            iArr = this.f5048h;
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
        return new C0268t(iArr2);
    }

    @Override // Qd.x
    public final Qd.x q() {
        int[] iArr = this.f5048h;
        if (p000a.a.a0(iArr) || p000a.a.U(iArr)) {
            return this;
        }
        int[] iArr2 = new int[8];
        int[] iArr3 = new int[8];
        AbstractC0251b.n1(iArr, iArr2);
        AbstractC0251b.o0(iArr2, iArr, iArr2);
        AbstractC0251b.D1(2, iArr2, iArr3);
        AbstractC0251b.o0(iArr3, iArr2, iArr3);
        AbstractC0251b.D1(4, iArr3, iArr2);
        AbstractC0251b.o0(iArr2, iArr3, iArr2);
        AbstractC0251b.D1(8, iArr2, iArr3);
        AbstractC0251b.o0(iArr3, iArr2, iArr3);
        AbstractC0251b.D1(16, iArr3, iArr2);
        AbstractC0251b.o0(iArr2, iArr3, iArr2);
        AbstractC0251b.D1(32, iArr2, iArr2);
        AbstractC0251b.o0(iArr2, iArr, iArr2);
        AbstractC0251b.D1(96, iArr2, iArr2);
        AbstractC0251b.o0(iArr2, iArr, iArr2);
        AbstractC0251b.D1(94, iArr2, iArr2);
        AbstractC0251b.n1(iArr2, iArr3);
        if (p000a.a.B(iArr, iArr3)) {
            return new C0268t(iArr2);
        }
        return null;
    }

    @Override // Qd.x
    public final Qd.x r() {
        int[] iArr = new int[8];
        AbstractC0251b.n1(this.f5048h, iArr);
        return new C0268t(iArr);
    }

    @Override // Qd.x
    public final Qd.x u(Qd.x xVar) {
        int[] iArr = new int[8];
        AbstractC0251b.Q1(this.f5048h, ((C0268t) xVar).f5048h, iArr);
        return new C0268t(iArr);
    }

    @Override // Qd.x
    public final boolean v() {
        return p000a.a.J(this.f5048h) == 1;
    }

    @Override // Qd.x
    public final BigInteger w() {
        return p000a.a.A0(this.f5048h);
    }

    public C0268t(int[] iArr) {
        super(2);
        this.f5048h = iArr;
    }
}
