package org.apache.commons.lang3.math;

import java.math.BigInteger;
import org.apache.commons.lang3.b;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class Fraction extends Number implements Comparable<Fraction> {
    private static final long serialVersionUID = 65382027393090L;
    private final int denominator;
    private transient int hashCode;
    private final int numerator;
    private transient String toProperString;
    private transient String toString;
    public static final Fraction ZERO = new Fraction(0, 1);
    public static final Fraction ONE = new Fraction(1, 1);
    public static final Fraction ONE_HALF = new Fraction(1, 2);
    public static final Fraction ONE_THIRD = new Fraction(1, 3);
    public static final Fraction TWO_THIRDS = new Fraction(2, 3);
    public static final Fraction ONE_QUARTER = new Fraction(1, 4);
    public static final Fraction TWO_QUARTERS = new Fraction(2, 4);
    public static final Fraction THREE_QUARTERS = new Fraction(3, 4);
    public static final Fraction ONE_FIFTH = new Fraction(1, 5);
    public static final Fraction TWO_FIFTHS = new Fraction(2, 5);
    public static final Fraction THREE_FIFTHS = new Fraction(3, 5);
    public static final Fraction FOUR_FIFTHS = new Fraction(4, 5);

    private Fraction(int i3, int i10) {
        this.numerator = i3;
        this.denominator = i10;
    }

    private static int addAndCheck(int i3, int i10) {
        long j = ((long) i3) + ((long) i10);
        if (j < -2147483648L || j > 2147483647L) {
            throw new ArithmeticException("overflow: add");
        }
        return (int) j;
    }

    private Fraction addSub(Fraction fraction, boolean z10) {
        b.a(fraction, "fraction", new Object[0]);
        if (this.numerator == 0) {
            return z10 ? fraction : fraction.negate();
        }
        if (fraction.numerator == 0) {
            return this;
        }
        int iGreatestCommonDivisor = greatestCommonDivisor(this.denominator, fraction.denominator);
        if (iGreatestCommonDivisor == 1) {
            int iMulAndCheck = mulAndCheck(this.numerator, fraction.denominator);
            int iMulAndCheck2 = mulAndCheck(fraction.numerator, this.denominator);
            return new Fraction(z10 ? addAndCheck(iMulAndCheck, iMulAndCheck2) : subAndCheck(iMulAndCheck, iMulAndCheck2), mulPosAndCheck(this.denominator, fraction.denominator));
        }
        BigInteger bigIntegerMultiply = BigInteger.valueOf(this.numerator).multiply(BigInteger.valueOf(fraction.denominator / iGreatestCommonDivisor));
        BigInteger bigIntegerMultiply2 = BigInteger.valueOf(fraction.numerator).multiply(BigInteger.valueOf(this.denominator / iGreatestCommonDivisor));
        BigInteger bigIntegerAdd = z10 ? bigIntegerMultiply.add(bigIntegerMultiply2) : bigIntegerMultiply.subtract(bigIntegerMultiply2);
        int iIntValue = bigIntegerAdd.mod(BigInteger.valueOf(iGreatestCommonDivisor)).intValue();
        int iGreatestCommonDivisor2 = iIntValue == 0 ? iGreatestCommonDivisor : greatestCommonDivisor(iIntValue, iGreatestCommonDivisor);
        BigInteger bigIntegerDivide = bigIntegerAdd.divide(BigInteger.valueOf(iGreatestCommonDivisor2));
        if (bigIntegerDivide.bitLength() <= 31) {
            return new Fraction(bigIntegerDivide.intValue(), mulPosAndCheck(this.denominator / iGreatestCommonDivisor, fraction.denominator / iGreatestCommonDivisor2));
        }
        throw new ArithmeticException("overflow: numerator too large after multiply");
    }

    public static Fraction getFraction(int i3, int i10) {
        if (i10 == 0) {
            throw new ArithmeticException("The denominator must not be zero");
        }
        if (i10 < 0) {
            if (i3 == Integer.MIN_VALUE || i10 == Integer.MIN_VALUE) {
                throw new ArithmeticException("overflow: can't negate");
            }
            i3 = -i3;
            i10 = -i10;
        }
        return new Fraction(i3, i10);
    }

    public static Fraction getReducedFraction(int i3, int i10) {
        if (i10 == 0) {
            throw new ArithmeticException("The denominator must not be zero");
        }
        if (i3 == 0) {
            return ZERO;
        }
        if (i10 == Integer.MIN_VALUE && (i3 & 1) == 0) {
            i3 /= 2;
            i10 /= 2;
        }
        if (i10 < 0) {
            if (i3 == Integer.MIN_VALUE || i10 == Integer.MIN_VALUE) {
                throw new ArithmeticException("overflow: can't negate");
            }
            i3 = -i3;
            i10 = -i10;
        }
        int iGreatestCommonDivisor = greatestCommonDivisor(i3, i10);
        return new Fraction(i3 / iGreatestCommonDivisor, i10 / iGreatestCommonDivisor);
    }

    private static int greatestCommonDivisor(int i3, int i10) {
        int i11;
        if (i3 == 0 || i10 == 0) {
            if (i3 == Integer.MIN_VALUE || i10 == Integer.MIN_VALUE) {
                throw new ArithmeticException("overflow: gcd is 2^31");
            }
            return Math.abs(i10) + Math.abs(i3);
        }
        if (Math.abs(i3) == 1 || Math.abs(i10) == 1) {
            return 1;
        }
        if (i3 > 0) {
            i3 = -i3;
        }
        if (i10 > 0) {
            i10 = -i10;
        }
        int i12 = 0;
        while (true) {
            i11 = i3 & 1;
            if (i11 != 0 || (i10 & 1) != 0 || i12 >= 31) {
                break;
            }
            i3 /= 2;
            i10 /= 2;
            i12++;
        }
        if (i12 == 31) {
            throw new ArithmeticException("overflow: gcd is 2^31");
        }
        int i13 = i11 == 1 ? i10 : -(i3 / 2);
        while (true) {
            if ((i13 & 1) == 0) {
                i13 /= 2;
            } else {
                if (i13 > 0) {
                    i3 = -i13;
                } else {
                    i10 = i13;
                }
                i13 = (i10 - i3) / 2;
                if (i13 == 0) {
                    return (-i3) * (1 << i12);
                }
            }
        }
    }

    private static int mulAndCheck(int i3, int i10) {
        long j = ((long) i3) * ((long) i10);
        if (j < -2147483648L || j > 2147483647L) {
            throw new ArithmeticException("overflow: mul");
        }
        return (int) j;
    }

    private static int mulPosAndCheck(int i3, int i10) {
        long j = ((long) i3) * ((long) i10);
        if (j <= 2147483647L) {
            return (int) j;
        }
        throw new ArithmeticException("overflow: mulPos");
    }

    private static int subAndCheck(int i3, int i10) {
        long j = ((long) i3) - ((long) i10);
        if (j < -2147483648L || j > 2147483647L) {
            throw new ArithmeticException("overflow: add");
        }
        return (int) j;
    }

    public Fraction abs() {
        return this.numerator >= 0 ? this : negate();
    }

    public Fraction add(Fraction fraction) {
        return addSub(fraction, true);
    }

    public Fraction divideBy(Fraction fraction) {
        b.a(fraction, "fraction", new Object[0]);
        if (fraction.numerator != 0) {
            return multiplyBy(fraction.invert());
        }
        throw new ArithmeticException("The fraction to divide by must not be zero");
    }

    @Override // java.lang.Number
    public double doubleValue() {
        return ((double) this.numerator) / ((double) this.denominator);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Fraction)) {
            return false;
        }
        Fraction fraction = (Fraction) obj;
        return getNumerator() == fraction.getNumerator() && getDenominator() == fraction.getDenominator();
    }

    @Override // java.lang.Number
    public float floatValue() {
        return this.numerator / this.denominator;
    }

    public int getDenominator() {
        return this.denominator;
    }

    public int getNumerator() {
        return this.numerator;
    }

    public int getProperNumerator() {
        return Math.abs(this.numerator % this.denominator);
    }

    public int getProperWhole() {
        return this.numerator / this.denominator;
    }

    public int hashCode() {
        if (this.hashCode == 0) {
            this.hashCode = getDenominator() + ((getNumerator() + 629) * 37);
        }
        return this.hashCode;
    }

    @Override // java.lang.Number
    public int intValue() {
        return this.numerator / this.denominator;
    }

    public Fraction invert() {
        int i3 = this.numerator;
        if (i3 == 0) {
            throw new ArithmeticException("Unable to invert zero.");
        }
        if (i3 != Integer.MIN_VALUE) {
            return i3 < 0 ? new Fraction(-this.denominator, -i3) : new Fraction(this.denominator, i3);
        }
        throw new ArithmeticException("overflow: can't negate numerator");
    }

    @Override // java.lang.Number
    public long longValue() {
        return ((long) this.numerator) / ((long) this.denominator);
    }

    public Fraction multiplyBy(Fraction fraction) {
        b.a(fraction, "fraction", new Object[0]);
        int i3 = this.numerator;
        if (i3 == 0 || fraction.numerator == 0) {
            return ZERO;
        }
        int iGreatestCommonDivisor = greatestCommonDivisor(i3, fraction.denominator);
        int iGreatestCommonDivisor2 = greatestCommonDivisor(fraction.numerator, this.denominator);
        return getReducedFraction(mulAndCheck(this.numerator / iGreatestCommonDivisor, fraction.numerator / iGreatestCommonDivisor2), mulPosAndCheck(this.denominator / iGreatestCommonDivisor2, fraction.denominator / iGreatestCommonDivisor));
    }

    public Fraction negate() {
        int i3 = this.numerator;
        if (i3 != Integer.MIN_VALUE) {
            return new Fraction(-i3, this.denominator);
        }
        throw new ArithmeticException("overflow: too large to negate");
    }

    public Fraction pow(int i3) {
        if (i3 == 1) {
            return this;
        }
        if (i3 == 0) {
            return ONE;
        }
        if (i3 < 0) {
            return i3 == Integer.MIN_VALUE ? invert().pow(2).pow(-(i3 / 2)) : invert().pow(-i3);
        }
        Fraction fractionMultiplyBy = multiplyBy(this);
        return i3 % 2 == 0 ? fractionMultiplyBy.pow(i3 / 2) : fractionMultiplyBy.pow(i3 / 2).multiplyBy(this);
    }

    public Fraction reduce() {
        int i3 = this.numerator;
        if (i3 == 0) {
            Fraction fraction = ZERO;
            if (!equals(fraction)) {
                return fraction;
            }
        } else {
            int iGreatestCommonDivisor = greatestCommonDivisor(Math.abs(i3), this.denominator);
            if (iGreatestCommonDivisor != 1) {
                return getFraction(this.numerator / iGreatestCommonDivisor, this.denominator / iGreatestCommonDivisor);
            }
        }
        return this;
    }

    public Fraction subtract(Fraction fraction) {
        return addSub(fraction, false);
    }

    public String toProperString() {
        if (this.toProperString == null) {
            int i3 = this.numerator;
            if (i3 == 0) {
                this.toProperString = "0";
            } else {
                int i10 = this.denominator;
                if (i3 == i10) {
                    this.toProperString = "1";
                } else if (i3 == i10 * (-1)) {
                    this.toProperString = "-1";
                } else {
                    if (i3 > 0) {
                        i3 = -i3;
                    }
                    if (i3 < (-i10)) {
                        int properNumerator = getProperNumerator();
                        if (properNumerator == 0) {
                            this.toProperString = Integer.toString(getProperWhole());
                        } else {
                            this.toProperString = getProperWhole() + " " + properNumerator + "/" + getDenominator();
                        }
                    } else {
                        this.toProperString = getNumerator() + "/" + getDenominator();
                    }
                }
            }
        }
        return this.toProperString;
    }

    public String toString() {
        if (this.toString == null) {
            this.toString = getNumerator() + "/" + getDenominator();
        }
        return this.toString;
    }

    @Override // java.lang.Comparable
    public int compareTo(Fraction fraction) {
        if (this == fraction) {
            return 0;
        }
        int i3 = this.numerator;
        int i10 = fraction.numerator;
        if (i3 == i10 && this.denominator == fraction.denominator) {
            return 0;
        }
        return Long.compare(((long) i3) * ((long) fraction.denominator), ((long) i10) * ((long) this.denominator));
    }

    public static Fraction getFraction(int i3, int i10, int i11) {
        if (i11 == 0) {
            throw new ArithmeticException("The denominator must not be zero");
        }
        if (i11 < 0) {
            throw new ArithmeticException("The denominator must not be negative");
        }
        if (i10 < 0) {
            throw new ArithmeticException("The numerator must not be negative");
        }
        long j = i3 < 0 ? (((long) i3) * ((long) i11)) - ((long) i10) : (((long) i3) * ((long) i11)) + ((long) i10);
        if (j >= -2147483648L && j <= 2147483647L) {
            return new Fraction((int) j, i11);
        }
        throw new ArithmeticException("Numerator too large to represent as an Integer.");
    }

    public static Fraction getFraction(double d10) {
        int i3;
        int i10;
        int i11 = d10 < 0.0d ? -1 : 1;
        double dAbs = Math.abs(d10);
        if (dAbs > 2.147483647E9d || Double.isNaN(dAbs)) {
            throw new ArithmeticException("The value must not be greater than Integer.MAX_VALUE or NaN");
        }
        int i12 = (int) dAbs;
        double d11 = dAbs - ((double) i12);
        int i13 = (int) d11;
        double d12 = d11 - ((double) i13);
        double d13 = Double.MAX_VALUE;
        int i14 = 1;
        int i15 = 1;
        double d14 = 1.0d;
        int i16 = 0;
        int i17 = 0;
        int i18 = 1;
        while (true) {
            int i19 = (int) (d14 / d12);
            double d15 = d14 - (((double) i19) * d12);
            int i20 = (i13 * i18) + i16;
            int i21 = (i13 * i17) + i14;
            i3 = i11;
            double dAbs2 = Math.abs(d11 - (((double) i20) / ((double) i21)));
            i10 = i15 + 1;
            if (d13 <= dAbs2 || i21 > 10000 || i21 <= 0 || i10 >= 25) {
                break;
            }
            d13 = dAbs2;
            i11 = i3;
            i15 = i10;
            i16 = i18;
            i14 = i17;
            i18 = i20;
            i17 = i21;
            i13 = i19;
            d14 = d12;
            d12 = d15;
        }
        if (i10 != 25) {
            return getReducedFraction(((i12 * i17) + i18) * i3, i17);
        }
        throw new ArithmeticException("Unable to convert double to fraction");
    }

    public static Fraction getFraction(String str) {
        b.a(str, "str", new Object[0]);
        if (str.indexOf(46) >= 0) {
            return getFraction(Double.parseDouble(str));
        }
        int iIndexOf = str.indexOf(32);
        if (iIndexOf > 0) {
            int i3 = Integer.parseInt(str.substring(0, iIndexOf));
            String strSubstring = str.substring(iIndexOf + 1);
            int iIndexOf2 = strSubstring.indexOf(47);
            if (iIndexOf2 >= 0) {
                return getFraction(i3, Integer.parseInt(strSubstring.substring(0, iIndexOf2)), Integer.parseInt(strSubstring.substring(iIndexOf2 + 1)));
            }
            throw new NumberFormatException("The fraction could not be parsed as the format X Y/Z");
        }
        int iIndexOf3 = str.indexOf(47);
        if (iIndexOf3 < 0) {
            return getFraction(Integer.parseInt(str), 1);
        }
        return getFraction(Integer.parseInt(str.substring(0, iIndexOf3)), Integer.parseInt(str.substring(iIndexOf3 + 1)));
    }
}
