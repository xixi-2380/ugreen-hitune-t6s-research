package Td;

import java.math.BigInteger;
import java.util.Random;

/* JADX INFO: renamed from: Td.p, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public final class C0265p extends Qd.j {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final BigInteger f5037i = new BigInteger(1, se.b.c("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFF000000000000000000000001"));

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int[] f5038h;

    public C0265p(BigInteger bigInteger) {
        super(2);
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.compareTo(f5037i) >= 0) {
            throw new IllegalArgumentException("x value invalid for SecP224R1FieldElement");
        }
        int[] iArrS = R5.a.s(bigInteger);
        if (iArrS[6] == -1) {
            int[] iArr = AbstractC0251b.f4998s;
            if (R5.a.B(iArrS, iArr)) {
                long j = (((long) iArrS[0]) & 4294967295L) - (((long) iArr[0]) & 4294967295L);
                iArrS[0] = (int) j;
                long j2 = ((((long) iArrS[1]) & 4294967295L) - (((long) iArr[1]) & 4294967295L)) + (j >> 32);
                iArrS[1] = (int) j2;
                long j3 = ((((long) iArrS[2]) & 4294967295L) - (((long) iArr[2]) & 4294967295L)) + (j2 >> 32);
                iArrS[2] = (int) j3;
                long j9 = ((((long) iArrS[3]) & 4294967295L) - (((long) iArr[3]) & 4294967295L)) + (j3 >> 32);
                iArrS[3] = (int) j9;
                long j10 = ((((long) iArrS[4]) & 4294967295L) - (((long) iArr[4]) & 4294967295L)) + (j9 >> 32);
                iArrS[4] = (int) j10;
                long j11 = ((((long) iArrS[5]) & 4294967295L) - (((long) iArr[5]) & 4294967295L)) + (j10 >> 32);
                iArrS[5] = (int) j11;
                iArrS[6] = (int) (((((long) iArrS[6]) & 4294967295L) - (((long) iArr[6]) & 4294967295L)) + (j11 >> 32));
            }
        }
        this.f5038h = iArrS;
    }

    @Override // Qd.x
    public final Qd.x a(Qd.x xVar) {
        int[] iArr = new int[7];
        AbstractC0251b.c(this.f5038h, ((C0265p) xVar).f5038h, iArr);
        return new C0265p(iArr);
    }

    @Override // Qd.x
    public final Qd.x b() {
        int[] iArr = new int[7];
        if (com.facebook.imagepipeline.nativecode.b.H(7, this.f5038h, iArr) != 0 || (iArr[6] == -1 && R5.a.B(iArr, AbstractC0251b.f4998s))) {
            AbstractC0251b.q(iArr);
        }
        return new C0265p(iArr);
    }

    @Override // Qd.x
    public final Qd.x e(Qd.x xVar) {
        int[] iArr = new int[7];
        F0.a.m(AbstractC0251b.f4998s, ((C0265p) xVar).f5038h, iArr);
        AbstractC0251b.k0(iArr, this.f5038h, iArr);
        return new C0265p(iArr);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C0265p) {
            return R5.a.r(this.f5038h, ((C0265p) obj).f5038h);
        }
        return false;
    }

    @Override // Qd.x
    public final int g() {
        return f5037i.bitLength();
    }

    public final int hashCode() {
        return f5037i.hashCode() ^ org.bouncycastle.util.d.j(this.f5038h, 7);
    }

    @Override // Qd.x
    public final Qd.x i() {
        int[] iArr = new int[7];
        F0.a.m(AbstractC0251b.f4998s, this.f5038h, iArr);
        return new C0265p(iArr);
    }

    @Override // Qd.x
    public final boolean j() {
        return R5.a.D(this.f5038h);
    }

    @Override // Qd.x
    public final boolean k() {
        return R5.a.G(this.f5038h);
    }

    @Override // Qd.x
    public final Qd.x m(Qd.x xVar) {
        int[] iArr = new int[7];
        AbstractC0251b.k0(this.f5038h, ((C0265p) xVar).f5038h, iArr);
        return new C0265p(iArr);
    }

    @Override // Qd.x
    public final Qd.x p() {
        int[] iArr;
        int[] iArr2 = new int[7];
        int[] iArr3 = AbstractC0251b.f4998s;
        int i3 = 0;
        int i10 = 0;
        while (true) {
            iArr = this.f5038h;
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
        return new C0265p(iArr2);
    }

    @Override // Qd.x
    public final Qd.x q() {
        int[] iArr;
        int[] iArr2;
        int[] iArr3 = AbstractC0251b.f4998s;
        int[] iArr4 = this.f5038h;
        if (R5.a.G(iArr4) || R5.a.D(iArr4)) {
            return this;
        }
        int[] iArr5 = new int[7];
        int i3 = 0;
        int i10 = 0;
        for (int i11 = 0; i11 < 7; i11++) {
            i10 |= iArr4[i11];
        }
        int i12 = 1;
        if (((((i10 >>> 1) | (i10 & 1)) - 1) >> 31) != 0) {
            R5.a.T(iArr3, iArr3, iArr5);
        } else {
            R5.a.T(iArr3, iArr4, iArr5);
        }
        Random random = new Random();
        int[] iArr6 = new int[7];
        int i13 = iArr3[6];
        int i14 = i13 | (i13 >>> 1);
        int i15 = i14 | (i14 >>> 2);
        int i16 = i15 | (i15 >>> 4);
        int i17 = i16 | (i16 >>> 8);
        int i18 = i17 | (i17 >>> 16);
        do {
            for (int i19 = 0; i19 != 7; i19++) {
                iArr6[i19] = random.nextInt();
            }
            iArr6[6] = iArr6[6] & i18;
        } while (com.facebook.imagepipeline.nativecode.b.F(7, iArr6, iArr3));
        int[] iArr7 = new int[7];
        int[] iArr8 = new int[7];
        int[] iArr9 = new int[7];
        R5.a.n(iArr4, iArr8);
        for (int i20 = 0; i20 < 7; i20++) {
            R5.a.n(iArr8, iArr9);
            int i21 = 1 << i20;
            int[] iArr10 = new int[14];
            do {
                R5.a.Q(iArr8, iArr10);
                AbstractC0251b.I0(iArr10, iArr8);
                i21--;
            } while (i21 > 0);
            AbstractC0251b.k0(iArr8, iArr9, iArr8);
        }
        int[] iArr11 = new int[14];
        R5.a.Q(iArr8, iArr11);
        AbstractC0251b.I0(iArr11, iArr8);
        int i22 = 95;
        while (true) {
            i22--;
            if (i22 <= 0) {
                break;
            }
            R5.a.Q(iArr8, iArr11);
            AbstractC0251b.I0(iArr11, iArr8);
        }
        if (!R5.a.D(iArr8)) {
            return null;
        }
        loop6: while (true) {
            int[] iArr12 = new int[7];
            R5.a.n(iArr6, iArr12);
            int[] iArr13 = new int[7];
            iArr13[i3] = i12;
            int[] iArr14 = new int[7];
            R5.a.n(iArr5, iArr14);
            int[] iArr15 = new int[7];
            int[] iArr16 = new int[7];
            while (i3 < 7) {
                R5.a.n(iArr12, iArr15);
                R5.a.n(iArr13, iArr16);
                int i23 = i12 << i3;
                while (true) {
                    i23--;
                    if (i23 >= 0) {
                        AbstractC0251b.k0(iArr13, iArr12, iArr13);
                        AbstractC0251b.T1(iArr13, iArr13);
                        AbstractC0251b.l1(iArr12, iArr7);
                        AbstractC0251b.c(iArr14, iArr7, iArr12);
                        AbstractC0251b.k0(iArr14, iArr7, iArr14);
                        AbstractC0251b.W0(com.facebook.imagepipeline.nativecode.b.c0(7, iArr14), iArr14);
                    }
                }
                AbstractC0251b.k0(iArr13, iArr16, iArr7);
                AbstractC0251b.k0(iArr7, iArr5, iArr7);
                AbstractC0251b.k0(iArr12, iArr15, iArr14);
                AbstractC0251b.c(iArr14, iArr7, iArr14);
                AbstractC0251b.k0(iArr12, iArr16, iArr7);
                R5.a.n(iArr14, iArr12);
                AbstractC0251b.k0(iArr13, iArr15, iArr13);
                AbstractC0251b.c(iArr13, iArr7, iArr13);
                AbstractC0251b.l1(iArr13, iArr14);
                AbstractC0251b.k0(iArr14, iArr5, iArr14);
                i3++;
                i12 = 1;
            }
            iArr = new int[7];
            iArr2 = new int[7];
            for (int i24 = 1; i24 < 96; i24++) {
                R5.a.n(iArr12, iArr);
                R5.a.n(iArr13, iArr2);
                AbstractC0251b.k0(iArr13, iArr12, iArr13);
                AbstractC0251b.T1(iArr13, iArr13);
                AbstractC0251b.l1(iArr12, iArr7);
                AbstractC0251b.c(iArr14, iArr7, iArr12);
                AbstractC0251b.k0(iArr14, iArr7, iArr14);
                AbstractC0251b.W0(com.facebook.imagepipeline.nativecode.b.c0(7, iArr14), iArr14);
                if (R5.a.G(iArr12)) {
                    break loop6;
                }
            }
            if (com.facebook.imagepipeline.nativecode.b.H(7, iArr6, iArr6) != 0 || (iArr6[6] == -1 && R5.a.B(iArr6, iArr3))) {
                AbstractC0251b.q(iArr6);
            }
            i3 = 0;
            i12 = 1;
        }
        F0.a.m(iArr3, iArr2, iArr7);
        AbstractC0251b.k0(iArr7, iArr, iArr7);
        AbstractC0251b.l1(iArr7, iArr6);
        if (R5.a.r(iArr4, iArr6)) {
            return new C0265p(iArr7);
        }
        return null;
    }

    @Override // Qd.x
    public final Qd.x r() {
        int[] iArr = new int[7];
        AbstractC0251b.l1(this.f5038h, iArr);
        return new C0265p(iArr);
    }

    @Override // Qd.x
    public final Qd.x u(Qd.x xVar) {
        int[] iArr = new int[7];
        AbstractC0251b.O1(this.f5038h, ((C0265p) xVar).f5038h, iArr);
        return new C0265p(iArr);
    }

    @Override // Qd.x
    public final boolean v() {
        return R5.a.v(this.f5038h) == 1;
    }

    @Override // Qd.x
    public final BigInteger w() {
        return R5.a.V(this.f5038h);
    }

    public C0265p(int[] iArr) {
        super(2);
        this.f5038h = iArr;
    }
}
