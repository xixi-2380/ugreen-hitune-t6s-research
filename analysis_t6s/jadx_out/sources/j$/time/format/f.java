package j$.time.format;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.math.RoundingMode;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public final class f extends i {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f33285g;

    @Override // j$.time.format.i
    public final boolean b(u uVar) {
        return uVar.c && this.f33290b == this.c && !this.f33285g;
    }

    @Override // j$.time.format.i, j$.time.format.e
    public final int z(u uVar, CharSequence charSequence, int i3) {
        boolean z10 = uVar.c;
        DateTimeFormatter dateTimeFormatter = uVar.f33324a;
        int i10 = (z10 || b(uVar)) ? this.f33290b : 0;
        int i11 = (uVar.c || b(uVar)) ? this.c : 9;
        int length = charSequence.length();
        if (i3 != length) {
            if (this.f33285g) {
                if (charSequence.charAt(i3) == dateTimeFormatter.c.c) {
                    i3++;
                } else if (i10 > 0) {
                    return ~i3;
                }
            }
            int i12 = i3;
            int i13 = i10 + i12;
            if (i13 > length) {
                return ~i12;
            }
            int iMin = Math.min(i11 + i12, length);
            int i14 = 0;
            int i15 = i12;
            while (i15 < iMin) {
                int i16 = i15 + 1;
                int iCharAt = charSequence.charAt(i15) - dateTimeFormatter.c.f33275a;
                if (iCharAt < 0 || iCharAt > 9) {
                    iCharAt = -1;
                }
                if (iCharAt < 0) {
                    if (i16 >= i13) {
                        break;
                    }
                    return ~i12;
                }
                i14 = (i14 * 10) + iCharAt;
                i15 = i16;
            }
            BigDecimal bigDecimalMovePointLeft = new BigDecimal(i14).movePointLeft(i15 - i12);
            j$.time.temporal.u uVarI = this.f33289a.I();
            BigDecimal bigDecimalValueOf = BigDecimal.valueOf(uVarI.f33392a);
            return uVar.f(this.f33289a, bigDecimalMovePointLeft.multiply(BigDecimal.valueOf(uVarI.f33394d).subtract(bigDecimalValueOf).add(BigDecimal.ONE)).setScale(0, RoundingMode.FLOOR).add(bigDecimalValueOf).longValueExact(), i12, i15);
        }
        if (i10 > 0) {
            return ~i3;
        }
        return i3;
    }

    public f(j$.time.temporal.q qVar, int i3, int i10, boolean z10) {
        this(qVar, i3, i10, z10, 0);
        Objects.requireNonNull(qVar, "field");
        j$.time.temporal.u uVarI = qVar.I();
        if (uVarI.f33392a != uVarI.f33393b || uVarI.c != uVarI.f33394d) {
            throw new IllegalArgumentException(j$.time.d.a("Field must have a fixed set of values: ", qVar));
        }
        if (i3 < 0 || i3 > 9) {
            throw new IllegalArgumentException("Minimum width must be from 0 to 9 inclusive but was " + i3);
        }
        if (i10 < 1 || i10 > 9) {
            throw new IllegalArgumentException("Maximum width must be from 1 to 9 inclusive but was " + i10);
        }
        if (i10 >= i3) {
            return;
        }
        throw new IllegalArgumentException("Maximum width must exceed or equal the minimum width but " + i10 + " < " + i3);
    }

    public f(j$.time.temporal.q qVar, int i3, int i10, boolean z10, int i11) {
        super(qVar, i3, i10, C.NOT_NEGATIVE, i11);
        this.f33285g = z10;
    }

    @Override // j$.time.format.i
    public final i d() {
        if (this.f33292e == -1) {
            return this;
        }
        return new f(this.f33289a, this.f33290b, this.c, this.f33285g, -1);
    }

    @Override // j$.time.format.i
    public final i e(int i3) {
        return new f(this.f33289a, this.f33290b, this.c, this.f33285g, this.f33292e + i3);
    }

    @Override // j$.time.format.i, j$.time.format.e
    public final boolean r(w wVar, StringBuilder sb2) {
        j$.time.temporal.q qVar = this.f33289a;
        Long lA = wVar.a(qVar);
        if (lA == null) {
            return false;
        }
        DecimalStyle decimalStyle = wVar.f33332b.c;
        long jLongValue = lA.longValue();
        j$.time.temporal.u uVarI = qVar.I();
        uVarI.b(jLongValue, qVar);
        BigDecimal bigDecimalValueOf = BigDecimal.valueOf(uVarI.f33392a);
        BigDecimal bigDecimalAdd = BigDecimal.valueOf(uVarI.f33394d).subtract(bigDecimalValueOf).add(BigDecimal.ONE);
        BigDecimal bigDecimalSubtract = BigDecimal.valueOf(jLongValue).subtract(bigDecimalValueOf);
        RoundingMode roundingMode = RoundingMode.FLOOR;
        BigDecimal bigDecimalDivide = bigDecimalSubtract.divide(bigDecimalAdd, 9, roundingMode);
        BigDecimal bigDecimal = BigDecimal.ZERO;
        if (bigDecimalDivide.compareTo(bigDecimal) != 0) {
            bigDecimal = bigDecimalDivide.signum() == 0 ? new BigDecimal(BigInteger.ZERO, 0) : bigDecimalDivide.stripTrailingZeros();
        }
        int iScale = bigDecimal.scale();
        boolean z10 = this.f33285g;
        int i3 = this.f33290b;
        if (iScale != 0) {
            String strA = decimalStyle.a(bigDecimal.setScale(Math.min(Math.max(bigDecimal.scale(), i3), this.c), roundingMode).toPlainString().substring(2));
            if (z10) {
                sb2.append(decimalStyle.c);
            }
            sb2.append(strA);
            return true;
        }
        if (i3 > 0) {
            if (z10) {
                sb2.append(decimalStyle.c);
            }
            for (int i10 = 0; i10 < i3; i10++) {
                sb2.append(decimalStyle.f33275a);
            }
        }
        return true;
    }

    @Override // j$.time.format.i
    public final String toString() {
        return "Fraction(" + this.f33289a + "," + this.f33290b + "," + this.c + (this.f33285g ? ",DecimalPoint" : "") + ")";
    }
}
