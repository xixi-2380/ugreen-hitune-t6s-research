package j$.time;

import j$.time.chrono.Chronology;
import j$.time.format.DateTimeParseException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Objects;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes2.dex */
public final class Period implements j$.time.temporal.p, Serializable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Period f33173d = new Period(0, 0, 0);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Pattern f33174e = Pattern.compile("([-+]?)P(?:([-+]?[0-9]+)Y)?(?:([-+]?[0-9]+)M)?(?:([-+]?[0-9]+)W)?(?:([-+]?[0-9]+)D)?", 2);
    private static final long serialVersionUID = -3587258372562876L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f33175a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f33176b;
    public final int c;

    static {
        b.a(new Object[]{j$.time.temporal.b.YEARS, j$.time.temporal.b.MONTHS, j$.time.temporal.b.DAYS});
    }

    public static Period parse(CharSequence charSequence) {
        Objects.requireNonNull(charSequence, "text");
        Matcher matcher = f33174e.matcher(charSequence);
        if (matcher.matches()) {
            int i3 = 1;
            int iStart = matcher.start(1);
            int iEnd = matcher.end(1);
            if (iStart >= 0 && iEnd == iStart + 1 && charSequence.charAt(iStart) == '-') {
                i3 = -1;
            }
            int iStart2 = matcher.start(2);
            int iEnd2 = matcher.end(2);
            int iStart3 = matcher.start(3);
            int iEnd3 = matcher.end(3);
            int iStart4 = matcher.start(4);
            int iEnd4 = matcher.end(4);
            int iStart5 = matcher.start(5);
            int iEnd5 = matcher.end(5);
            if (iStart2 >= 0 || iStart3 >= 0 || iStart4 >= 0 || iStart5 >= 0) {
                try {
                    return a(b(charSequence, iStart2, iEnd2, i3), b(charSequence, iStart3, iEnd3, i3), Math.addExact(b(charSequence, iStart5, iEnd5, i3), Math.multiplyExact(b(charSequence, iStart4, iEnd4, i3), 7)));
                } catch (NumberFormatException e10) {
                    throw new DateTimeParseException("Text cannot be parsed to a Period", charSequence, e10);
                }
            }
        }
        throw new DateTimeParseException("Text cannot be parsed to a Period", charSequence);
    }

    public static int b(CharSequence charSequence, int i3, int i10, int i11) {
        if (i3 < 0 || i10 < 0) {
            return 0;
        }
        if (charSequence.charAt(i3) == '+') {
            i3++;
        }
        try {
            return Math.multiplyExact(Integer.parseInt(charSequence.subSequence(i3, i10).toString(), 10), i11);
        } catch (ArithmeticException e10) {
            throw new DateTimeParseException("Text cannot be parsed to a Period", charSequence, e10);
        }
    }

    public static Period a(int i3, int i10, int i11) {
        if ((i3 | i10 | i11) == 0) {
            return f33173d;
        }
        return new Period(i3, i10, i11);
    }

    public Period(int i3, int i10, int i11) {
        this.f33175a = i3;
        this.f33176b = i10;
        this.c = i11;
    }

    @Override // j$.time.temporal.p
    public final j$.time.temporal.m r(j$.time.temporal.m mVar) {
        Chronology chronology = (Chronology) mVar.d(j$.time.temporal.r.f33387b);
        if (chronology == null || j$.time.chrono.q.f33224d.equals(chronology)) {
            int i3 = this.f33176b;
            if (i3 != 0) {
                long j = (((long) this.f33175a) * 12) + ((long) i3);
                if (j != 0) {
                    mVar = mVar.b(j, j$.time.temporal.b.MONTHS);
                }
            } else {
                int i10 = this.f33175a;
                if (i10 != 0) {
                    mVar = mVar.b(i10, j$.time.temporal.b.YEARS);
                }
            }
            int i11 = this.c;
            return i11 != 0 ? mVar.b(i11, j$.time.temporal.b.DAYS) : mVar;
        }
        throw new c("Chronology mismatch, expected: ISO, actual: " + chronology.p());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Period) {
            Period period = (Period) obj;
            if (this.f33175a == period.f33175a && this.f33176b == period.f33176b && this.c == period.c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Integer.rotateLeft(this.c, 16) + Integer.rotateLeft(this.f33176b, 8) + this.f33175a;
    }

    public final String toString() {
        if (this == f33173d) {
            return "P0D";
        }
        StringBuilder sb2 = new StringBuilder("P");
        int i3 = this.f33175a;
        if (i3 != 0) {
            sb2.append(i3);
            sb2.append('Y');
        }
        int i10 = this.f33176b;
        if (i10 != 0) {
            sb2.append(i10);
            sb2.append('M');
        }
        int i11 = this.c;
        if (i11 != 0) {
            sb2.append(i11);
            sb2.append('D');
        }
        return sb2.toString();
    }

    private Object writeReplace() {
        return new o((byte) 14, this);
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }
}
