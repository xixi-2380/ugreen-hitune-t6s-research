package Td;

import java.math.BigInteger;

/* JADX INFO: renamed from: Td.x, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public final class C0272x extends Qd.j {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final BigInteger f5057i = new BigInteger(1, se.b.c("01FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFF"));

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int[] f5058h;

    public C0272x(BigInteger bigInteger) {
        super(2);
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.compareTo(f5057i) >= 0) {
            throw new IllegalArgumentException("x value invalid for SecP521R1FieldElement");
        }
        int[] iArrA = com.facebook.imagepipeline.nativecode.b.A(bigInteger, 521);
        if (com.facebook.imagepipeline.nativecode.b.x(17, iArrA, AbstractC0251b.f4978D)) {
            for (int i3 = 0; i3 < 17; i3++) {
                iArrA[i3] = 0;
            }
        }
        this.f5058h = iArrA;
    }

    @Override // Qd.x
    public final Qd.x a(Qd.x xVar) {
        int[] iArr = new int[17];
        AbstractC0251b.d(this.f5058h, ((C0272x) xVar).f5058h, iArr);
        return new C0272x(iArr);
    }

    @Override // Qd.x
    public final Qd.x b() {
        int[] iArr = new int[17];
        int[] iArr2 = this.f5058h;
        int iH = com.facebook.imagepipeline.nativecode.b.H(16, iArr2, iArr) + iArr2[16];
        if (iH > 511 || (iH == 511 && com.facebook.imagepipeline.nativecode.b.x(16, iArr, AbstractC0251b.f4978D))) {
            iH = (com.facebook.imagepipeline.nativecode.b.I(iArr) + iH) & 511;
        }
        iArr[16] = iH;
        return new C0272x(iArr);
    }

    @Override // Qd.x
    public final Qd.x e(Qd.x xVar) {
        int[] iArr = new int[17];
        F0.a.m(AbstractC0251b.f4978D, ((C0272x) xVar).f5058h, iArr);
        AbstractC0251b.b0(iArr, this.f5058h, iArr);
        return new C0272x(iArr);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C0272x) {
            return com.facebook.imagepipeline.nativecode.b.x(17, this.f5058h, ((C0272x) obj).f5058h);
        }
        return false;
    }

    @Override // Qd.x
    public final int g() {
        return f5057i.bitLength();
    }

    public final int hashCode() {
        return f5057i.hashCode() ^ org.bouncycastle.util.d.j(this.f5058h, 17);
    }

    @Override // Qd.x
    public final Qd.x i() {
        int[] iArr = new int[17];
        F0.a.m(AbstractC0251b.f4978D, this.f5058h, iArr);
        return new C0272x(iArr);
    }

    @Override // Qd.x
    public final boolean j() {
        return com.facebook.imagepipeline.nativecode.b.N(17, this.f5058h);
    }

    @Override // Qd.x
    public final boolean k() {
        return com.facebook.imagepipeline.nativecode.b.O(17, this.f5058h);
    }

    @Override // Qd.x
    public final Qd.x m(Qd.x xVar) {
        int[] iArr = new int[17];
        AbstractC0251b.b0(this.f5058h, ((C0272x) xVar).f5058h, iArr);
        return new C0272x(iArr);
    }

    @Override // Qd.x
    public final Qd.x p() {
        int[] iArr;
        int[] iArr2 = new int[17];
        int[] iArr3 = AbstractC0251b.f4978D;
        int i3 = 0;
        int i10 = 0;
        while (true) {
            iArr = this.f5058h;
            if (i3 >= 17) {
                break;
            }
            i10 |= iArr[i3];
            i3++;
        }
        if (((((i10 >>> 1) | (i10 & 1)) - 1) >> 31) != 0) {
            com.facebook.imagepipeline.nativecode.b.f0(17, iArr3, iArr3, iArr2);
        } else {
            com.facebook.imagepipeline.nativecode.b.f0(17, iArr3, iArr, iArr2);
        }
        return new C0272x(iArr2);
    }

    @Override // Qd.x
    public final Qd.x q() {
        int[] iArr = this.f5058h;
        if (com.facebook.imagepipeline.nativecode.b.O(17, iArr) || com.facebook.imagepipeline.nativecode.b.N(17, iArr)) {
            return this;
        }
        int[] iArr2 = new int[17];
        int[] iArr3 = new int[17];
        int[] iArr4 = new int[33];
        AbstractC0251b.R(iArr, iArr4);
        AbstractC0251b.z0(iArr4, iArr2);
        int i3 = 519;
        while (true) {
            i3--;
            if (i3 <= 0) {
                break;
            }
            AbstractC0251b.R(iArr2, iArr4);
            AbstractC0251b.z0(iArr4, iArr2);
        }
        AbstractC0251b.e1(iArr2, iArr3);
        if (com.facebook.imagepipeline.nativecode.b.x(17, iArr, iArr3)) {
            return new C0272x(iArr2);
        }
        return null;
    }

    @Override // Qd.x
    public final Qd.x r() {
        int[] iArr = new int[17];
        AbstractC0251b.e1(this.f5058h, iArr);
        return new C0272x(iArr);
    }

    @Override // Qd.x
    public final Qd.x u(Qd.x xVar) {
        int[] iArr = new int[17];
        AbstractC0251b.J1(this.f5058h, ((C0272x) xVar).f5058h, iArr);
        return new C0272x(iArr);
    }

    @Override // Qd.x
    public final boolean v() {
        return com.facebook.imagepipeline.nativecode.b.C(this.f5058h) == 1;
    }

    @Override // Qd.x
    public final BigInteger w() {
        return com.facebook.imagepipeline.nativecode.b.k0(17, this.f5058h);
    }

    public C0272x(int[] iArr) {
        super(2);
        this.f5058h = iArr;
    }
}
