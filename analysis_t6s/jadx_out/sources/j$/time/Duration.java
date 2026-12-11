package j$.time;

import j$.time.format.DateTimeParseException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Objects;
import java.util.regex.Matcher;

/* JADX INFO: loaded from: classes2.dex */
public final class Duration implements j$.time.temporal.p, Comparable<Duration>, Serializable {
    public static final Duration c = new Duration(0, 0);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final BigInteger f33150d = BigInteger.valueOf(1000000000);
    private static final long serialVersionUID = 3078945930695997490L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f33151a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f33152b;

    @Override // java.lang.Comparable
    public final int compareTo(Duration duration) {
        Duration duration2 = duration;
        int iCompare = Long.compare(this.f33151a, duration2.f33151a);
        return iCompare != 0 ? iCompare : this.f33152b - duration2.f33152b;
    }

    public static Duration ofSeconds(long j, long j2) {
        return z(Math.addExact(j, Math.floorDiv(j2, 1000000000L)), (int) Math.floorMod(j2, 1000000000L));
    }

    public static Duration I(long j) {
        long j2 = j / 1000000000;
        int i3 = (int) (j % 1000000000);
        if (i3 < 0) {
            i3 = (int) (((long) i3) + 1000000000);
            j2--;
        }
        return z(j2, i3);
    }

    public static Duration parse(CharSequence charSequence) {
        int i3;
        int i10;
        Objects.requireNonNull(charSequence, "text");
        Matcher matcher = e.f33239a.matcher(charSequence);
        if (matcher.matches()) {
            int iStart = matcher.start(3);
            int iEnd = matcher.end(3);
            if (iStart < 0 || iEnd != iStart + 1 || charSequence.charAt(iStart) != 'T') {
                int i11 = 1;
                int iStart2 = matcher.start(1);
                boolean z10 = iStart2 >= 0 && matcher.end(1) == iStart2 + 1 && charSequence.charAt(iStart2) == '-';
                int iStart3 = matcher.start(2);
                int iEnd2 = matcher.end(2);
                int iStart4 = matcher.start(4);
                int iEnd3 = matcher.end(4);
                int iStart5 = matcher.start(5);
                int iEnd4 = matcher.end(5);
                int iStart6 = matcher.start(6);
                int iEnd5 = matcher.end(6);
                int iStart7 = matcher.start(7);
                int iEnd6 = matcher.end(7);
                if (iStart3 >= 0 || iStart4 >= 0 || iStart5 >= 0 || iStart6 >= 0) {
                    long jP = P(charSequence, iStart3, iEnd2, 86400, "days");
                    long jP2 = P(charSequence, iStart4, iEnd3, 3600, "hours");
                    long jP3 = P(charSequence, iStart5, iEnd4, 60, "minutes");
                    long jP4 = P(charSequence, iStart6, iEnd5, 1, "seconds");
                    if (iStart6 >= 0 && charSequence.charAt(iStart6) == '-') {
                        i11 = -1;
                    }
                    if (iStart7 < 0 || iEnd6 < 0 || (i10 = iEnd6 - iStart7) == 0) {
                        i3 = 0;
                    } else {
                        try {
                            int i12 = Integer.parseInt(charSequence.subSequence(iStart7, iEnd6).toString(), 10);
                            for (i10 = iEnd6 - iStart7; i10 < 9; i10++) {
                                i12 *= 10;
                            }
                            i3 = i12 * i11;
                        } catch (ArithmeticException | NumberFormatException e10) {
                            throw ((DateTimeParseException) new DateTimeParseException("Text cannot be parsed to a Duration: fraction", charSequence).initCause(e10));
                        }
                    }
                    try {
                        return F(z10, jP, jP2, jP3, jP4, i3);
                    } catch (ArithmeticException e11) {
                        throw ((DateTimeParseException) new DateTimeParseException("Text cannot be parsed to a Duration: overflow", charSequence).initCause(e11));
                    }
                }
            }
        }
        throw new DateTimeParseException("Text cannot be parsed to a Duration", charSequence);
    }

    public static long P(CharSequence charSequence, int i3, int i10, int i11, String str) {
        if (i3 < 0 || i10 < 0) {
            return 0L;
        }
        try {
            return Math.multiplyExact(Long.parseLong(charSequence.subSequence(i3, i10).toString(), 10), i11);
        } catch (ArithmeticException | NumberFormatException e10) {
            throw ((DateTimeParseException) new DateTimeParseException("Text cannot be parsed to a Duration: ".concat(str), charSequence).initCause(e10));
        }
    }

    public static Duration F(boolean z10, long j, long j2, long j3, long j9, int i3) {
        long jAddExact = Math.addExact(j, Math.addExact(j2, Math.addExact(j3, j9)));
        if (z10) {
            Duration durationOfSeconds = ofSeconds(jAddExact, i3);
            BigInteger bigIntegerExact = BigDecimal.valueOf(durationOfSeconds.f33151a).add(BigDecimal.valueOf(durationOfSeconds.f33152b, 9)).multiply(BigDecimal.valueOf(-1L)).movePointRight(9).toBigIntegerExact();
            BigInteger[] bigIntegerArrDivideAndRemainder = bigIntegerExact.divideAndRemainder(f33150d);
            if (bigIntegerArrDivideAndRemainder[0].bitLength() > 63) {
                throw new ArithmeticException("Exceeds capacity of Duration: " + bigIntegerExact);
            }
            return ofSeconds(bigIntegerArrDivideAndRemainder[0].longValue(), bigIntegerArrDivideAndRemainder[1].intValue());
        }
        return ofSeconds(jAddExact, i3);
    }

    public static Duration z(long j, int i3) {
        if ((((long) i3) | j) == 0) {
            return c;
        }
        return new Duration(j, i3);
    }

    public Duration(long j, int i3) {
        this.f33151a = j;
        this.f33152b = i3;
    }

    @Override // j$.time.temporal.p
    public final j$.time.temporal.m r(j$.time.temporal.m mVar) {
        long j = this.f33151a;
        if (j != 0) {
            mVar = mVar.b(j, j$.time.temporal.b.SECONDS);
        }
        int i3 = this.f33152b;
        return i3 != 0 ? mVar.b(i3, j$.time.temporal.b.NANOS) : mVar;
    }

    public long toMillis() {
        long j = this.f33151a;
        long j2 = this.f33152b;
        if (j < 0) {
            j++;
            j2 -= 1000000000;
        }
        return Math.addExact(Math.multiplyExact(j, 1000), j2 / 1000000);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Duration) {
            Duration duration = (Duration) obj;
            if (this.f33151a == duration.f33151a && this.f33152b == duration.f33152b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        long j = this.f33151a;
        return (this.f33152b * 51) + ((int) (j ^ (j >>> 32)));
    }

    public final String toString() {
        if (this == c) {
            return "PT0S";
        }
        long j = this.f33151a;
        if (j < 0 && this.f33152b > 0) {
            j++;
        }
        long j2 = j / 3600;
        int i3 = (int) ((j % 3600) / 60);
        int i10 = (int) (j % 60);
        StringBuilder sb2 = new StringBuilder(24);
        sb2.append("PT");
        if (j2 != 0) {
            sb2.append(j2);
            sb2.append('H');
        }
        if (i3 != 0) {
            sb2.append(i3);
            sb2.append('M');
        }
        if (i10 == 0 && this.f33152b == 0 && sb2.length() > 2) {
            return sb2.toString();
        }
        if (this.f33151a < 0 && this.f33152b > 0 && i10 == 0) {
            sb2.append("-0");
        } else {
            sb2.append(i10);
        }
        if (this.f33152b > 0) {
            int length = sb2.length();
            if (this.f33151a < 0) {
                sb2.append(2000000000 - ((long) this.f33152b));
            } else {
                sb2.append(((long) this.f33152b) + 1000000000);
            }
            while (sb2.charAt(sb2.length() - 1) == '0') {
                sb2.setLength(sb2.length() - 1);
            }
            sb2.setCharAt(length, '.');
        }
        sb2.append('S');
        return sb2.toString();
    }

    private Object writeReplace() {
        return new o((byte) 1, this);
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }
}
