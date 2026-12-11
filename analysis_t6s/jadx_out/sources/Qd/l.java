package Qd;

import java.math.BigInteger;
import java.util.Random;

/* JADX INFO: loaded from: classes5.dex */
public final class l extends j {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final BigInteger f4345h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final BigInteger f4346i;
    public final BigInteger j;

    public l(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3) {
        super(2);
        if (bigInteger3 == null || bigInteger3.signum() < 0 || bigInteger3.compareTo(bigInteger) >= 0) {
            throw new IllegalArgumentException("x value invalid in Fp field element");
        }
        this.f4345h = bigInteger;
        this.f4346i = bigInteger2;
        this.j = bigInteger3;
    }

    @Override // Qd.x
    public final x a(x xVar) {
        BigInteger bigIntegerAdd = this.j.add(xVar.w());
        BigInteger bigInteger = this.f4345h;
        if (bigIntegerAdd.compareTo(bigInteger) >= 0) {
            bigIntegerAdd = bigIntegerAdd.subtract(bigInteger);
        }
        return new l(bigInteger, this.f4346i, bigIntegerAdd);
    }

    @Override // Qd.x
    public final x b() {
        BigInteger bigIntegerAdd = this.j.add(a.f4324b);
        BigInteger bigInteger = this.f4345h;
        if (bigIntegerAdd.compareTo(bigInteger) == 0) {
            bigIntegerAdd = a.f4323a;
        }
        return new l(bigInteger, this.f4346i, bigIntegerAdd);
    }

    @Override // Qd.x
    public final x e(x xVar) {
        return new l(this.f4345h, this.f4346i, y(this.j, x(xVar.w())));
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        return this.f4345h.equals(lVar.f4345h) && this.j.equals(lVar.j);
    }

    @Override // Qd.x
    public final int g() {
        return this.f4345h.bitLength();
    }

    public final int hashCode() {
        return this.f4345h.hashCode() ^ this.j.hashCode();
    }

    @Override // Qd.x
    public final x i() {
        return new l(this.f4345h, this.f4346i, x(this.j));
    }

    @Override // Qd.x
    public final x m(x xVar) {
        return new l(this.f4345h, this.f4346i, y(this.j, xVar.w()));
    }

    @Override // Qd.x
    public final x n(x xVar, x xVar2, x xVar3) {
        return new l(this.f4345h, this.f4346i, z(this.j.multiply(xVar.w()).subtract(xVar2.w().multiply(xVar3.w()))));
    }

    @Override // Qd.x
    public final x o(x xVar, x xVar2, x xVar3) {
        return new l(this.f4345h, this.f4346i, z(this.j.multiply(xVar.w()).add(xVar2.w().multiply(xVar3.w()))));
    }

    @Override // Qd.x
    public final x p() {
        BigInteger bigInteger = this.j;
        if (bigInteger.signum() == 0) {
            return this;
        }
        BigInteger bigInteger2 = this.f4346i;
        BigInteger bigInteger3 = this.f4345h;
        return new l(bigInteger3, bigInteger2, bigInteger3.subtract(bigInteger));
    }

    @Override // Qd.x
    public final x q() {
        BigInteger bigInteger;
        int i3;
        BigInteger bigInteger2;
        if (k() || j()) {
            return this;
        }
        BigInteger bigInteger3 = this.f4345h;
        int i10 = 0;
        if (!bigInteger3.testBit(0)) {
            throw new RuntimeException("not done yet");
        }
        int i11 = 1;
        boolean zTestBit = bigInteger3.testBit(1);
        x xVar = null;
        BigInteger bigInteger4 = this.f4346i;
        BigInteger bigInteger5 = this.j;
        BigInteger bigInteger6 = a.f4324b;
        if (zTestBit) {
            l lVar = new l(bigInteger3, bigInteger4, bigInteger5.modPow(bigInteger3.shiftRight(2).add(bigInteger6), bigInteger3));
            if (lVar.r().equals(this)) {
                return lVar;
            }
            return null;
        }
        boolean zTestBit2 = bigInteger3.testBit(2);
        BigInteger bigIntegerZ = a.c;
        if (zTestBit2) {
            BigInteger bigIntegerModPow = bigInteger5.modPow(bigInteger3.shiftRight(3), bigInteger3);
            BigInteger bigIntegerY = y(bigIntegerModPow, bigInteger5);
            if (y(bigIntegerY, bigIntegerModPow).equals(bigInteger6)) {
                l lVar2 = new l(bigInteger3, bigInteger4, bigIntegerY);
                if (lVar2.r().equals(this)) {
                    return lVar2;
                }
                return null;
            }
            l lVar3 = new l(bigInteger3, bigInteger4, z(bigIntegerY.multiply(bigIntegerZ.modPow(bigInteger3.shiftRight(2), bigInteger3))));
            if (lVar3.r().equals(this)) {
                return lVar3;
            }
            return null;
        }
        BigInteger bigIntegerShiftRight = bigInteger3.shiftRight(1);
        if (!bigInteger5.modPow(bigIntegerShiftRight, bigInteger3).equals(bigInteger6)) {
            return null;
        }
        BigInteger bigIntegerShiftLeft = bigInteger5.shiftLeft(1);
        if (bigIntegerShiftLeft.compareTo(bigInteger3) >= 0) {
            bigIntegerShiftLeft = bigIntegerShiftLeft.subtract(bigInteger3);
        }
        BigInteger bigIntegerShiftLeft2 = bigIntegerShiftLeft.shiftLeft(1);
        if (bigIntegerShiftLeft2.compareTo(bigInteger3) >= 0) {
            bigIntegerShiftLeft2 = bigIntegerShiftLeft2.subtract(bigInteger3);
        }
        BigInteger bigIntegerAdd = bigIntegerShiftRight.add(bigInteger6);
        BigInteger bigIntegerSubtract = bigInteger3.subtract(bigInteger6);
        Random random = new Random();
        while (true) {
            BigInteger bigInteger7 = new BigInteger(bigInteger3.bitLength(), random);
            if (bigInteger7.compareTo(bigInteger3) >= 0 || !z(bigInteger7.multiply(bigInteger7).subtract(bigIntegerShiftLeft2)).modPow(bigIntegerShiftRight, bigInteger3).equals(bigIntegerSubtract)) {
                bigInteger = bigIntegerShiftRight;
                i3 = i10;
                i10 = i3;
                bigIntegerShiftRight = bigInteger;
            } else {
                int iBitLength = bigIntegerAdd.bitLength();
                x xVar2 = xVar;
                int lowestSetBit = bigIntegerAdd.getLowestSetBit();
                int i12 = iBitLength - i11;
                int i13 = i10;
                bigInteger = bigIntegerShiftRight;
                BigInteger bigIntegerY2 = bigInteger6;
                BigInteger bigIntegerY3 = bigIntegerY2;
                BigInteger bigInteger8 = bigIntegerY3;
                BigInteger bigInteger9 = bigIntegerZ;
                Random random2 = random;
                BigInteger bigIntegerZ2 = bigInteger7;
                while (true) {
                    bigInteger2 = bigIntegerSubtract;
                    int i14 = lowestSetBit + 1;
                    bigIntegerY2 = y(bigIntegerY2, bigIntegerY3);
                    if (i12 < i14) {
                        break;
                    }
                    if (bigIntegerAdd.testBit(i12)) {
                        bigIntegerY3 = y(bigIntegerY2, bigInteger5);
                        BigInteger bigIntegerY4 = y(bigInteger8, bigIntegerZ2);
                        bigIntegerZ = z(bigIntegerZ2.multiply(bigIntegerZ).subtract(bigInteger7.multiply(bigIntegerY2)));
                        bigIntegerZ2 = z(bigIntegerZ2.multiply(bigIntegerZ2).subtract(bigIntegerY3.shiftLeft(1)));
                        bigInteger8 = bigIntegerY4;
                    } else {
                        BigInteger bigIntegerZ3 = z(bigInteger8.multiply(bigIntegerZ).subtract(bigIntegerY2));
                        BigInteger bigIntegerZ4 = z(bigIntegerZ2.multiply(bigIntegerZ).subtract(bigInteger7.multiply(bigIntegerY2)));
                        bigIntegerZ = z(bigIntegerZ.multiply(bigIntegerZ).subtract(bigIntegerY2.shiftLeft(1)));
                        bigIntegerZ2 = bigIntegerZ4;
                        bigInteger8 = bigIntegerZ3;
                        bigIntegerY3 = bigIntegerY2;
                    }
                    i12--;
                    bigIntegerSubtract = bigInteger2;
                }
                BigInteger bigIntegerY5 = y(bigIntegerY2, bigInteger5);
                BigInteger bigIntegerZ5 = z(bigInteger8.multiply(bigIntegerZ).subtract(bigIntegerY2));
                BigInteger bigIntegerZ6 = z(bigIntegerZ2.multiply(bigIntegerZ).subtract(bigInteger7.multiply(bigIntegerY2)));
                BigInteger bigIntegerZ7 = z(bigIntegerY2.multiply(bigIntegerY5));
                for (int i15 = 1; i15 <= lowestSetBit; i15++) {
                    bigIntegerZ5 = y(bigIntegerZ5, bigIntegerZ6);
                    bigIntegerZ6 = z(bigIntegerZ6.multiply(bigIntegerZ6).subtract(bigIntegerZ7.shiftLeft(1)));
                    bigIntegerZ7 = z(bigIntegerZ7.multiply(bigIntegerZ7));
                }
                BigInteger[] bigIntegerArr = {bigIntegerZ5, bigIntegerZ6};
                BigInteger bigInteger10 = bigIntegerArr[i13];
                BigInteger bigIntegerSubtract2 = bigIntegerArr[1];
                if (y(bigIntegerSubtract2, bigIntegerSubtract2).equals(bigIntegerShiftLeft2)) {
                    if (bigIntegerSubtract2.testBit(i13)) {
                        bigIntegerSubtract2 = bigInteger3.subtract(bigIntegerSubtract2);
                    }
                    return new l(bigInteger3, bigInteger4, bigIntegerSubtract2.shiftRight(1));
                }
                i3 = i13;
                if (bigInteger10.equals(bigInteger6)) {
                    i10 = i3;
                    i11 = 1;
                    xVar = xVar2;
                    bigIntegerShiftRight = bigInteger;
                    bigIntegerZ = bigInteger9;
                    random = random2;
                    bigIntegerSubtract = bigInteger2;
                } else {
                    if (!bigInteger10.equals(bigInteger2)) {
                        return xVar2;
                    }
                    i11 = 1;
                    xVar = xVar2;
                    bigIntegerZ = bigInteger9;
                    random = random2;
                    bigIntegerSubtract = bigInteger2;
                    i10 = i3;
                    bigIntegerShiftRight = bigInteger;
                }
            }
        }
    }

    @Override // Qd.x
    public final x r() {
        BigInteger bigInteger = this.j;
        return new l(this.f4345h, this.f4346i, y(bigInteger, bigInteger));
    }

    @Override // Qd.x
    public final x s(x xVar, x xVar2) {
        BigInteger bigIntegerW = xVar.w();
        BigInteger bigIntegerW2 = xVar2.w();
        BigInteger bigInteger = this.j;
        return new l(this.f4345h, this.f4346i, z(bigInteger.multiply(bigInteger).add(bigIntegerW.multiply(bigIntegerW2))));
    }

    @Override // Qd.x
    public final x u(x xVar) {
        BigInteger bigIntegerSubtract = this.j.subtract(xVar.w());
        int iSignum = bigIntegerSubtract.signum();
        BigInteger bigInteger = this.f4345h;
        if (iSignum < 0) {
            bigIntegerSubtract = bigIntegerSubtract.add(bigInteger);
        }
        return new l(bigInteger, this.f4346i, bigIntegerSubtract);
    }

    @Override // Qd.x
    public final BigInteger w() {
        return this.j;
    }

    public final BigInteger x(BigInteger bigInteger) {
        BigInteger bigInteger2 = org.bouncycastle.util.b.f36690a;
        BigInteger bigInteger3 = this.f4345h;
        if (!bigInteger3.testBit(0)) {
            throw new IllegalArgumentException("'M' must be odd");
        }
        if (bigInteger3.signum() != 1) {
            throw new ArithmeticException("BigInteger: modulus not positive");
        }
        if (bigInteger.signum() < 0 || bigInteger.compareTo(bigInteger3) >= 0) {
            bigInteger = bigInteger.mod(bigInteger3);
        }
        int iBitLength = bigInteger3.bitLength();
        int[] iArrA = com.facebook.imagepipeline.nativecode.b.A(bigInteger3, iBitLength);
        int[] iArrA2 = com.facebook.imagepipeline.nativecode.b.A(bigInteger, iBitLength);
        int length = iArrA.length;
        int[] iArr = new int[length];
        if (F0.a.O(iArrA, iArrA2, iArr) != 0) {
            return com.facebook.imagepipeline.nativecode.b.k0(length, iArr);
        }
        throw new ArithmeticException("BigInteger not invertible.");
    }

    public final BigInteger y(BigInteger bigInteger, BigInteger bigInteger2) {
        return z(bigInteger.multiply(bigInteger2));
    }

    public final BigInteger z(BigInteger bigInteger) {
        BigInteger bigInteger2 = this.f4345h;
        BigInteger bigInteger3 = this.f4346i;
        if (bigInteger3 == null) {
            return bigInteger.mod(bigInteger2);
        }
        boolean z10 = bigInteger.signum() < 0;
        if (z10) {
            bigInteger = bigInteger.abs();
        }
        int iBitLength = bigInteger2.bitLength();
        boolean zEquals = bigInteger3.equals(a.f4324b);
        while (bigInteger.bitLength() > iBitLength + 1) {
            BigInteger bigIntegerShiftRight = bigInteger.shiftRight(iBitLength);
            BigInteger bigIntegerSubtract = bigInteger.subtract(bigIntegerShiftRight.shiftLeft(iBitLength));
            if (!zEquals) {
                bigIntegerShiftRight = bigIntegerShiftRight.multiply(bigInteger3);
            }
            bigInteger = bigIntegerShiftRight.add(bigIntegerSubtract);
        }
        while (bigInteger.compareTo(bigInteger2) >= 0) {
            bigInteger = bigInteger.subtract(bigInteger2);
        }
        return (!z10 || bigInteger.signum() == 0) ? bigInteger : bigInteger2.subtract(bigInteger);
    }
}
