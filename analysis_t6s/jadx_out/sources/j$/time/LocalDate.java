package j$.time;

import com.alibaba.fastjson.asm.Opcodes;
import com.aliyun.alink.linksdk.tmp.utils.ErrorCode;
import com.baidu.location.LocationClientOption;
import j$.time.chrono.Chronology;
import j$.time.chrono.InterfaceC1893b;
import j$.time.format.DateTimeFormatter;
import j$.time.temporal.TemporalAccessor;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public final class LocalDate implements j$.time.temporal.m, j$.time.temporal.n, InterfaceC1893b, Serializable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final LocalDate f33155d = of(-999999999, 1, 1);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final LocalDate f33156e = of(999999999, 12, 31);
    private static final long serialVersionUID = 2942565459149668126L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f33157a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final short f33158b;
    public final short c;

    static {
        of(1970, 1, 1);
    }

    public static LocalDate now() {
        return Z(b.b());
    }

    public static LocalDate of(int i3, int i10, int i11) {
        j$.time.temporal.a.YEAR.Y(i3);
        j$.time.temporal.a.MONTH_OF_YEAR.Y(i10);
        j$.time.temporal.a.DAY_OF_MONTH.Y(i11);
        return z(i3, i10, i11);
    }

    public static LocalDate b0(int i3, int i10) {
        long j = i3;
        j$.time.temporal.a.YEAR.Y(j);
        j$.time.temporal.a.DAY_OF_YEAR.Y(i10);
        boolean zX = j$.time.chrono.q.f33224d.X(j);
        if (i10 == 366 && !zX) {
            throw new c("Invalid date 'DayOfYear 366' as '" + i3 + "' is not a leap year");
        }
        Month monthI = Month.I(((i10 - 1) / 31) + 1);
        if (i10 > (monthI.z(zX) + monthI.r(zX)) - 1) {
            monthI = Month.f33167a[((((int) 1) + 12) + monthI.ordinal()) % 12];
        }
        return new LocalDate(i3, monthI.getValue(), (i10 - monthI.r(zX)) + 1);
    }

    public static LocalDate a0(long j) {
        long j2;
        j$.time.temporal.a.EPOCH_DAY.Y(j);
        long j3 = 719468 + j;
        if (j3 < 0) {
            long j9 = ((j + 719469) / 146097) - 1;
            j2 = j9 * 400;
            j3 += (-j9) * 146097;
        } else {
            j2 = 0;
        }
        long j10 = ((j3 * 400) + 591) / 146097;
        long j11 = j3 - ((j10 / 400) + (((j10 / 4) + (j10 * 365)) - (j10 / 100)));
        if (j11 < 0) {
            j10--;
            j11 = j3 - ((j10 / 400) + (((j10 / 4) + (365 * j10)) - (j10 / 100)));
        }
        int i3 = (int) j11;
        int i10 = ((i3 * 5) + 2) / Opcodes.IFEQ;
        int i11 = ((i10 + 2) % 12) + 1;
        int i12 = (i3 - (((i10 * ErrorCode.ERROR_CODE_ONLINEFAIL) + 5) / 10)) + 1;
        long j12 = j10 + j2 + ((long) (i10 / 10));
        j$.time.temporal.a aVar = j$.time.temporal.a.YEAR;
        return new LocalDate(aVar.f33369b.a(j12, aVar), i11, i12);
    }

    public static LocalDate F(TemporalAccessor temporalAccessor) {
        Objects.requireNonNull(temporalAccessor, "temporal");
        LocalDate localDate = (LocalDate) temporalAccessor.d(j$.time.temporal.r.f33390f);
        if (localDate != null) {
            return localDate;
        }
        throw new c("Unable to obtain LocalDate from TemporalAccessor: " + temporalAccessor + " of type " + temporalAccessor.getClass().getName());
    }

    public static LocalDate parse(CharSequence charSequence) {
        return parse(charSequence, DateTimeFormatter.f33256g);
    }

    public static LocalDate parse(CharSequence charSequence, DateTimeFormatter dateTimeFormatter) {
        Objects.requireNonNull(dateTimeFormatter, "formatter");
        return (LocalDate) dateTimeFormatter.a(charSequence, new f(1));
    }

    public static LocalDate z(int i3, int i10, int i11) {
        int i12 = 28;
        if (i11 > 28) {
            if (i10 != 2) {
                i12 = (i10 == 4 || i10 == 6 || i10 == 9 || i10 == 11) ? 30 : 31;
            } else if (j$.time.chrono.q.f33224d.X(i3)) {
                i12 = 29;
            }
            if (i11 > i12) {
                if (i11 == 29) {
                    throw new c("Invalid date 'February 29' as '" + i3 + "' is not a leap year");
                }
                throw new c("Invalid date '" + Month.I(i10).name() + " " + i11 + "'");
            }
        }
        return new LocalDate(i3, i10, i11);
    }

    public static LocalDate g0(int i3, int i10, int i11) {
        if (i10 == 2) {
            i11 = Math.min(i11, j$.time.chrono.q.f33224d.X((long) i3) ? 29 : 28);
        } else if (i10 == 4 || i10 == 6 || i10 == 9 || i10 == 11) {
            i11 = Math.min(i11, 30);
        }
        return new LocalDate(i3, i10, i11);
    }

    public LocalDate(int i3, int i10, int i11) {
        this.f33157a = i3;
        this.f33158b = (short) i10;
        this.c = (short) i11;
    }

    public static LocalDate Z(a aVar) {
        Instant instantOfEpochMilli = Instant.ofEpochMilli(System.currentTimeMillis());
        ZoneId zoneId = aVar.f33186a;
        Objects.requireNonNull(instantOfEpochMilli, "instant");
        Objects.requireNonNull(zoneId, "zone");
        return a0(Math.floorDiv(instantOfEpochMilli.f33153a + ((long) zoneId.z().d(instantOfEpochMilli).f33182b), 86400));
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final j$.time.temporal.u k(j$.time.temporal.q qVar) {
        if (!(qVar instanceof j$.time.temporal.a)) {
            return qVar.z(this);
        }
        j$.time.temporal.a aVar = (j$.time.temporal.a) qVar;
        if (!aVar.isDateBased()) {
            throw new j$.time.temporal.t(d.a("Unsupported field: ", qVar));
        }
        int i3 = h.f33339a[aVar.ordinal()];
        if (i3 == 1) {
            return j$.time.temporal.u.f(1L, lengthOfMonth());
        }
        if (i3 == 2) {
            return j$.time.temporal.u.f(1L, U());
        }
        if (i3 == 3) {
            return j$.time.temporal.u.f(1L, (getMonth() != Month.FEBRUARY || w()) ? 5L : 4L);
        }
        if (i3 != 4) {
            return aVar.f33369b;
        }
        return getYear() <= 0 ? j$.time.temporal.u.f(1L, 1000000000L) : j$.time.temporal.u.f(1L, 999999999L);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final int h(j$.time.temporal.q qVar) {
        if (qVar instanceof j$.time.temporal.a) {
            return I(qVar);
        }
        return super.h(qVar);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final long j(j$.time.temporal.q qVar) {
        if (qVar instanceof j$.time.temporal.a) {
            if (qVar == j$.time.temporal.a.EPOCH_DAY) {
                return K();
            }
            if (qVar != j$.time.temporal.a.PROLEPTIC_MONTH) {
                return I(qVar);
            }
            return ((((long) this.f33157a) * 12) + ((long) this.f33158b)) - 1;
        }
        return qVar.P(this);
    }

    public final int I(j$.time.temporal.q qVar) {
        switch (h.f33339a[((j$.time.temporal.a) qVar).ordinal()]) {
            case 1:
                return this.c;
            case 2:
                return P();
            case 3:
                return ((this.c - 1) / 7) + 1;
            case 4:
                int i3 = this.f33157a;
                return i3 >= 1 ? i3 : 1 - i3;
            case 5:
                return getDayOfWeek().getValue();
            case 6:
                return ((this.c - 1) % 7) + 1;
            case 7:
                return ((P() - 1) % 7) + 1;
            case 8:
                throw new j$.time.temporal.t("Invalid field 'EpochDay' for get() method, use getLong() instead");
            case 9:
                return ((P() - 1) / 7) + 1;
            case 10:
                return this.f33158b;
            case 11:
                throw new j$.time.temporal.t("Invalid field 'ProlepticMonth' for get() method, use getLong() instead");
            case 12:
                return this.f33157a;
            case 13:
                return this.f33157a >= 1 ? 1 : 0;
            default:
                throw new j$.time.temporal.t(d.a("Unsupported field: ", qVar));
        }
    }

    @Override // j$.time.chrono.InterfaceC1893b
    public final Chronology g() {
        return j$.time.chrono.q.f33224d;
    }

    @Override // j$.time.chrono.InterfaceC1893b
    public final j$.time.chrono.k N() {
        return getYear() >= 1 ? j$.time.chrono.r.CE : j$.time.chrono.r.BCE;
    }

    public int getYear() {
        return this.f33157a;
    }

    public int getMonthValue() {
        return this.f33158b;
    }

    public Month getMonth() {
        return Month.I(this.f33158b);
    }

    public int getDayOfMonth() {
        return this.c;
    }

    public final int P() {
        return (getMonth().r(w()) + this.c) - 1;
    }

    public DayOfWeek getDayOfWeek() {
        return DayOfWeek.r(((int) Math.floorMod(K() + 3, 7)) + 1);
    }

    @Override // j$.time.chrono.InterfaceC1893b
    public final boolean w() {
        return j$.time.chrono.q.f33224d.X(this.f33157a);
    }

    public int lengthOfMonth() {
        short s10 = this.f33158b;
        if (s10 != 2) {
            return (s10 == 4 || s10 == 6 || s10 == 9 || s10 == 11) ? 30 : 31;
        }
        return w() ? 29 : 28;
    }

    @Override // j$.time.chrono.InterfaceC1893b
    public final int U() {
        return w() ? 366 : 365;
    }

    @Override // j$.time.chrono.InterfaceC1893b
    /* JADX INFO: renamed from: i0, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public final LocalDate l(j$.time.temporal.n nVar) {
        if (nVar instanceof LocalDate) {
            return (LocalDate) nVar;
        }
        return (LocalDate) nVar.f(this);
    }

    @Override // j$.time.temporal.m
    /* JADX INFO: renamed from: h0, reason: merged with bridge method [inline-methods] */
    public final LocalDate a(long j, j$.time.temporal.q qVar) {
        if (!(qVar instanceof j$.time.temporal.a)) {
            return (LocalDate) qVar.W(this, j);
        }
        j$.time.temporal.a aVar = (j$.time.temporal.a) qVar;
        aVar.Y(j);
        switch (h.f33339a[aVar.ordinal()]) {
            case 1:
                int i3 = (int) j;
                if (this.c != i3) {
                    return of(this.f33157a, this.f33158b, i3);
                }
                return this;
            case 2:
                int i10 = (int) j;
                if (P() != i10) {
                    return b0(this.f33157a, i10);
                }
                return this;
            case 3:
                return e0(j - j(j$.time.temporal.a.ALIGNED_WEEK_OF_MONTH));
            case 4:
                if (this.f33157a < 1) {
                    j = 1 - j;
                }
                return j0((int) j);
            case 5:
                return d0(j - ((long) getDayOfWeek().getValue()));
            case 6:
                return d0(j - j(j$.time.temporal.a.ALIGNED_DAY_OF_WEEK_IN_MONTH));
            case 7:
                return d0(j - j(j$.time.temporal.a.ALIGNED_DAY_OF_WEEK_IN_YEAR));
            case 8:
                return a0(j);
            case 9:
                return e0(j - j(j$.time.temporal.a.ALIGNED_WEEK_OF_YEAR));
            case 10:
                int i11 = (int) j;
                if (this.f33158b != i11) {
                    j$.time.temporal.a.MONTH_OF_YEAR.Y(i11);
                    return g0(this.f33157a, i11, this.c);
                }
                return this;
            case 11:
                return plusMonths(j - (((((long) this.f33157a) * 12) + ((long) this.f33158b)) - 1));
            case 12:
                return j0((int) j);
            case 13:
                if (j(j$.time.temporal.a.ERA) != j) {
                    return j0(1 - this.f33157a);
                }
                return this;
            default:
                throw new j$.time.temporal.t(d.a("Unsupported field: ", qVar));
        }
    }

    public final LocalDate j0(int i3) {
        if (this.f33157a == i3) {
            return this;
        }
        j$.time.temporal.a.YEAR.Y(i3);
        return g0(i3, this.f33158b, this.c);
    }

    @Override // j$.time.chrono.InterfaceC1893b
    public final InterfaceC1893b R(j$.time.temporal.p pVar) {
        if (pVar != null) {
            Period period = (Period) pVar;
            return plusMonths((((long) period.f33175a) * 12) + ((long) period.f33176b)).d0(period.c);
        }
        Objects.requireNonNull(pVar, "amountToAdd");
        return (LocalDate) ((Period) pVar).r(this);
    }

    @Override // j$.time.temporal.m
    /* JADX INFO: renamed from: c0, reason: merged with bridge method [inline-methods] */
    public final LocalDate b(long j, j$.time.temporal.s sVar) {
        if (!(sVar instanceof j$.time.temporal.b)) {
            return (LocalDate) sVar.r(this, j);
        }
        switch (h.f33340b[((j$.time.temporal.b) sVar).ordinal()]) {
            case 1:
                return d0(j);
            case 2:
                return e0(j);
            case 3:
                return plusMonths(j);
            case 4:
                return f0(j);
            case 5:
                return f0(Math.multiplyExact(j, 10));
            case 6:
                return f0(Math.multiplyExact(j, 100));
            case 7:
                return f0(Math.multiplyExact(j, 1000));
            case 8:
                j$.time.temporal.a aVar = j$.time.temporal.a.ERA;
                return a(Math.addExact(j(aVar), j), aVar);
            default:
                throw new j$.time.temporal.t("Unsupported unit: " + sVar);
        }
    }

    public final LocalDate f0(long j) {
        if (j == 0) {
            return this;
        }
        j$.time.temporal.a aVar = j$.time.temporal.a.YEAR;
        return g0(aVar.f33369b.a(((long) this.f33157a) + j, aVar), this.f33158b, this.c);
    }

    public LocalDate plusMonths(long j) {
        if (j == 0) {
            return this;
        }
        long j2 = (((long) this.f33157a) * 12) + ((long) (this.f33158b - 1)) + j;
        j$.time.temporal.a aVar = j$.time.temporal.a.YEAR;
        long j3 = 12;
        return g0(aVar.f33369b.a(Math.floorDiv(j2, j3), aVar), ((int) Math.floorMod(j2, j3)) + 1, this.c);
    }

    public final LocalDate e0(long j) {
        return d0(Math.multiplyExact(j, 7));
    }

    public final LocalDate d0(long j) {
        if (j == 0) {
            return this;
        }
        long j2 = ((long) this.c) + j;
        if (j2 > 0) {
            if (j2 <= 28) {
                return new LocalDate(this.f33157a, this.f33158b, (int) j2);
            }
            if (j2 <= 59) {
                long jLengthOfMonth = lengthOfMonth();
                if (j2 <= jLengthOfMonth) {
                    return new LocalDate(this.f33157a, this.f33158b, (int) j2);
                }
                short s10 = this.f33158b;
                if (s10 < 12) {
                    return new LocalDate(this.f33157a, s10 + 1, (int) (j2 - jLengthOfMonth));
                }
                j$.time.temporal.a.YEAR.Y(this.f33157a + 1);
                return new LocalDate(this.f33157a + 1, 1, (int) (j2 - jLengthOfMonth));
            }
        }
        return a0(Math.addExact(K(), j));
    }

    @Override // j$.time.temporal.m
    /* JADX INFO: renamed from: Y, reason: merged with bridge method [inline-methods] */
    public final LocalDate c(long j, j$.time.temporal.s sVar) {
        return j == Long.MIN_VALUE ? b(Long.MAX_VALUE, sVar).b(1L, sVar) : b(-j, sVar);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final Object d(f fVar) {
        return fVar == j$.time.temporal.r.f33390f ? this : super.d(fVar);
    }

    public String format(DateTimeFormatter dateTimeFormatter) {
        Objects.requireNonNull(dateTimeFormatter, "formatter");
        return dateTimeFormatter.format(this);
    }

    @Override // j$.time.chrono.InterfaceC1893b
    /* JADX INFO: renamed from: atTime, reason: merged with bridge method [inline-methods] */
    public LocalDateTime L(LocalTime localTime) {
        return LocalDateTime.of(this, localTime);
    }

    public LocalDateTime atStartOfDay() {
        return LocalDateTime.of(this, LocalTime.MIDNIGHT);
    }

    @Override // j$.time.chrono.InterfaceC1893b
    public final long K() {
        long j;
        long j2 = this.f33157a;
        long j3 = this.f33158b;
        long j9 = 365 * j2;
        if (j2 >= 0) {
            j = ((j2 + 399) / 400) + (((3 + j2) / 4) - ((99 + j2) / 100)) + j9;
        } else {
            j = j9 - ((j2 / (-400)) + ((j2 / (-4)) - (j2 / (-100))));
        }
        long j10 = (((367 * j3) - 362) / 12) + j + ((long) (this.c - 1));
        if (j3 > 2) {
            j10 = !w() ? j10 - 2 : j10 - 1;
        }
        return j10 - 719528;
    }

    @Override // j$.time.chrono.InterfaceC1893b, java.lang.Comparable
    /* JADX INFO: renamed from: V, reason: merged with bridge method [inline-methods] */
    public final int compareTo(InterfaceC1893b interfaceC1893b) {
        if (interfaceC1893b instanceof LocalDate) {
            return r((LocalDate) interfaceC1893b);
        }
        return super.compareTo(interfaceC1893b);
    }

    public final int r(LocalDate localDate) {
        int i3 = this.f33157a - localDate.f33157a;
        if (i3 != 0) {
            return i3;
        }
        int i10 = this.f33158b - localDate.f33158b;
        return i10 == 0 ? this.c - localDate.c : i10;
    }

    public final boolean W(InterfaceC1893b interfaceC1893b) {
        if (interfaceC1893b instanceof LocalDate) {
            return r((LocalDate) interfaceC1893b) < 0;
        }
        return K() < interfaceC1893b.K();
    }

    @Override // j$.time.chrono.InterfaceC1893b
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof LocalDate) && r((LocalDate) obj) == 0;
    }

    @Override // j$.time.chrono.InterfaceC1893b
    public final int hashCode() {
        int i3 = this.f33157a;
        return (((i3 << 11) + (this.f33158b << 6)) + this.c) ^ (i3 & (-2048));
    }

    @Override // j$.time.chrono.InterfaceC1893b
    public final String toString() {
        int i3 = this.f33157a;
        short s10 = this.f33158b;
        short s11 = this.c;
        int iAbs = Math.abs(i3);
        StringBuilder sb2 = new StringBuilder(10);
        if (iAbs >= 1000) {
            if (i3 > 9999) {
                sb2.append('+');
            }
            sb2.append(i3);
        } else if (i3 < 0) {
            sb2.append(i3 - 10000);
            sb2.deleteCharAt(1);
        } else {
            sb2.append(i3 + LocationClientOption.MIN_AUTO_NOTIFY_INTERVAL);
            sb2.deleteCharAt(0);
        }
        sb2.append(s10 < 10 ? "-0" : "-");
        sb2.append((int) s10);
        sb2.append(s11 < 10 ? "-0" : "-");
        sb2.append((int) s11);
        return sb2.toString();
    }

    private Object writeReplace() {
        return new o((byte) 3, this);
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }
}
