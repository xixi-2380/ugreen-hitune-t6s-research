package Td;

import java.math.BigInteger;

/* JADX INFO: renamed from: Td.l, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public final class C0261l extends Qd.j {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final BigInteger f5027i = new BigInteger(1, se.b.c("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFEFFFFFFFFFFFFFFFF"));

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int[] f5028h;

    public C0261l(BigInteger bigInteger) {
        super(2);
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.compareTo(f5027i) >= 0) {
            throw new IllegalArgumentException("x value invalid for SecP192R1FieldElement");
        }
        int[] iArrW = Q3.l.w(bigInteger);
        if (iArrW[5] == -1) {
            int[] iArr = AbstractC0251b.f4992m;
            if (Q3.l.C(iArrW, iArr)) {
                Q3.l.c0(iArr, iArrW);
            }
        }
        this.f5028h = iArrW;
    }

    @Override // Qd.x
    public final Qd.x a(Qd.x xVar) {
        int[] iArr = new int[6];
        if (Q3.l.d(this.f5028h, ((C0261l) xVar).f5028h, iArr) != 0 || (iArr[5] == -1 && Q3.l.C(iArr, AbstractC0251b.f4992m))) {
            AbstractC0251b.p(iArr);
        }
        return new C0261l(iArr);
    }

    @Override // Qd.x
    public final Qd.x b() {
        int[] iArr = new int[6];
        if (com.facebook.imagepipeline.nativecode.b.H(6, this.f5028h, iArr) != 0 || (iArr[5] == -1 && Q3.l.C(iArr, AbstractC0251b.f4992m))) {
            AbstractC0251b.p(iArr);
        }
        return new C0261l(iArr);
    }

    @Override // Qd.x
    public final Qd.x e(Qd.x xVar) {
        int[] iArr = new int[6];
        F0.a.m(AbstractC0251b.f4992m, ((C0261l) xVar).f5028h, iArr);
        AbstractC0251b.g0(iArr, this.f5028h, iArr);
        return new C0261l(iArr);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C0261l) {
            return Q3.l.t(this.f5028h, ((C0261l) obj).f5028h);
        }
        return false;
    }

    @Override // Qd.x
    public final int g() {
        return f5027i.bitLength();
    }

    public final int hashCode() {
        return f5027i.hashCode() ^ org.bouncycastle.util.d.j(this.f5028h, 6);
    }

    @Override // Qd.x
    public final Qd.x i() {
        int[] iArr = new int[6];
        F0.a.m(AbstractC0251b.f4992m, this.f5028h, iArr);
        return new C0261l(iArr);
    }

    @Override // Qd.x
    public final boolean j() {
        return Q3.l.I(this.f5028h);
    }

    @Override // Qd.x
    public final boolean k() {
        return Q3.l.J(this.f5028h);
    }

    @Override // Qd.x
    public final Qd.x m(Qd.x xVar) {
        int[] iArr = new int[6];
        AbstractC0251b.g0(this.f5028h, ((C0261l) xVar).f5028h, iArr);
        return new C0261l(iArr);
    }

    @Override // Qd.x
    public final Qd.x p() {
        int[] iArr;
        int[] iArr2 = new int[6];
        int[] iArr3 = AbstractC0251b.f4992m;
        int i3 = 0;
        int i10 = 0;
        while (true) {
            iArr = this.f5028h;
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
        return new C0261l(iArr2);
    }

    @Override // Qd.x
    public final Qd.x q() {
        int[] iArr = this.f5028h;
        if (Q3.l.J(iArr) || Q3.l.I(iArr)) {
            return this;
        }
        int[] iArr2 = new int[6];
        int[] iArr3 = new int[6];
        AbstractC0251b.j1(iArr, iArr2);
        AbstractC0251b.g0(iArr2, iArr, iArr2);
        AbstractC0251b.x1(2, iArr2, iArr3);
        AbstractC0251b.g0(iArr3, iArr2, iArr3);
        AbstractC0251b.x1(4, iArr3, iArr2);
        AbstractC0251b.g0(iArr2, iArr3, iArr2);
        AbstractC0251b.x1(8, iArr2, iArr3);
        AbstractC0251b.g0(iArr3, iArr2, iArr3);
        AbstractC0251b.x1(16, iArr3, iArr2);
        AbstractC0251b.g0(iArr2, iArr3, iArr2);
        AbstractC0251b.x1(32, iArr2, iArr3);
        AbstractC0251b.g0(iArr3, iArr2, iArr3);
        AbstractC0251b.x1(64, iArr3, iArr2);
        AbstractC0251b.g0(iArr2, iArr3, iArr2);
        AbstractC0251b.x1(62, iArr2, iArr2);
        AbstractC0251b.j1(iArr2, iArr3);
        if (Q3.l.t(iArr, iArr3)) {
            return new C0261l(iArr2);
        }
        return null;
    }

    @Override // Qd.x
    public final Qd.x r() {
        int[] iArr = new int[6];
        AbstractC0251b.j1(this.f5028h, iArr);
        return new C0261l(iArr);
    }

    @Override // Qd.x
    public final Qd.x u(Qd.x xVar) {
        int[] iArr = new int[6];
        AbstractC0251b.M1(this.f5028h, ((C0261l) xVar).f5028h, iArr);
        return new C0261l(iArr);
    }

    @Override // Qd.x
    public final boolean v() {
        return Q3.l.x(this.f5028h) == 1;
    }

    @Override // Qd.x
    public final BigInteger w() {
        return Q3.l.d0(this.f5028h);
    }

    public C0261l(int[] iArr) {
        super(2);
        this.f5028h = iArr;
    }
}
