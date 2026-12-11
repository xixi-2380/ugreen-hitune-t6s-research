package j$.time;

import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import j$.time.chrono.ChronoLocalDateTime;
import j$.time.format.DateTimeFormatter;
import j$.time.temporal.TemporalAccessor;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public final class LocalDateTime implements j$.time.temporal.m, j$.time.temporal.n, ChronoLocalDateTime<LocalDate>, Serializable {
    public static final LocalDateTime c = of(LocalDate.f33155d, LocalTime.MIN);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final LocalDateTime f33159d = of(LocalDate.f33156e, LocalTime.f33162e);
    private static final long serialVersionUID = 6207766400415563566L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LocalDate f33160a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LocalTime f33161b;

    public static LocalDateTime now() {
        a aVarB = b.b();
        Instant instantOfEpochMilli = Instant.ofEpochMilli(System.currentTimeMillis());
        return I(instantOfEpochMilli.f33153a, instantOfEpochMilli.f33154b, aVarB.f33186a.z().d(instantOfEpochMilli));
    }

    @Override // j$.time.chrono.ChronoLocalDateTime
    /* JADX INFO: renamed from: atZone, reason: merged with bridge method [inline-methods] */
    public ZonedDateTime E(ZoneId zoneId) {
        return ZonedDateTime.z(this, zoneId, null);
    }

    public static LocalDateTime of(int i3, int i10, int i11, int i12, int i13, int i14) {
        LocalTime localTime;
        LocalDate localDateOf = LocalDate.of(i3, i10, i11);
        LocalTime localTime2 = LocalTime.MIN;
        j$.time.temporal.a.HOUR_OF_DAY.Y(i12);
        if ((i13 | i14) == 0) {
            localTime = LocalTime.f33163f[i12];
        } else {
            j$.time.temporal.a.MINUTE_OF_HOUR.Y(i13);
            j$.time.temporal.a.SECOND_OF_MINUTE.Y(i14);
            localTime = new LocalTime(i12, i13, i14, 0);
        }
        return new LocalDateTime(localDateOf, localTime);
    }

    public static LocalDateTime of(LocalDate localDate, LocalTime localTime) {
        Objects.requireNonNull(localDate, TmpConstant.TYPE_VALUE_DATE);
        Objects.requireNonNull(localTime, "time");
        return new LocalDateTime(localDate, localTime);
    }

    public static LocalDateTime ofInstant(Instant instant, ZoneId zoneId) {
        Objects.requireNonNull(instant, "instant");
        Objects.requireNonNull(zoneId, "zone");
        return I(instant.f33153a, instant.f33154b, zoneId.z().d(instant));
    }

    public static LocalDateTime I(long j, int i3, ZoneOffset zoneOffset) {
        Objects.requireNonNull(zoneOffset, "offset");
        long j2 = i3;
        j$.time.temporal.a.NANO_OF_SECOND.Y(j2);
        long j3 = j + ((long) zoneOffset.f33182b);
        long j9 = 86400;
        return new LocalDateTime(LocalDate.a0(Math.floorDiv(j3, j9)), LocalTime.P((((long) ((int) Math.floorMod(j3, j9))) * 1000000000) + j2));
    }

    public static LocalDateTime z(TemporalAccessor temporalAccessor) {
        if (temporalAccessor instanceof LocalDateTime) {
            return (LocalDateTime) temporalAccessor;
        }
        if (!(temporalAccessor instanceof ZonedDateTime)) {
            if (!(temporalAccessor instanceof OffsetDateTime)) {
                try {
                    return new LocalDateTime(LocalDate.F(temporalAccessor), LocalTime.F(temporalAccessor));
                } catch (c e10) {
                    throw new c("Unable to obtain LocalDateTime from TemporalAccessor: " + temporalAccessor + " of type " + temporalAccessor.getClass().getName(), e10);
                }
            }
            return ((OffsetDateTime) temporalAccessor).f33169a;
        }
        return ((ZonedDateTime) temporalAccessor).f33183a;
    }

    public static LocalDateTime parse(CharSequence charSequence) {
        return parse(charSequence, DateTimeFormatter.ISO_LOCAL_DATE_TIME);
    }

    public static LocalDateTime parse(CharSequence charSequence, DateTimeFormatter dateTimeFormatter) {
        Objects.requireNonNull(dateTimeFormatter, "formatter");
        return (LocalDateTime) dateTimeFormatter.a(charSequence, new f(2));
    }

    public LocalDateTime(LocalDate localDate, LocalTime localTime) {
        this.f33160a = localDate;
        this.f33161b = localTime;
    }

    public final LocalDateTime a0(LocalDate localDate, LocalTime localTime) {
        return (this.f33160a == localDate && this.f33161b == localTime) ? this : new LocalDateTime(localDate, localTime);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final boolean i(j$.time.temporal.q qVar) {
        if (!(qVar instanceof j$.time.temporal.a)) {
            return qVar != null && qVar.r(this);
        }
        j$.time.temporal.a aVar = (j$.time.temporal.a) qVar;
        return aVar.isDateBased() || aVar.Z();
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final j$.time.temporal.u k(j$.time.temporal.q qVar) {
        if (qVar instanceof j$.time.temporal.a) {
            return ((j$.time.temporal.a) qVar).Z() ? this.f33161b.k(qVar) : this.f33160a.k(qVar);
        }
        return qVar.z(this);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final int h(j$.time.temporal.q qVar) {
        if (qVar instanceof j$.time.temporal.a) {
            return ((j$.time.temporal.a) qVar).Z() ? this.f33161b.h(qVar) : this.f33160a.h(qVar);
        }
        return super.h(qVar);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final long j(j$.time.temporal.q qVar) {
        if (qVar instanceof j$.time.temporal.a) {
            return ((j$.time.temporal.a) qVar).Z() ? this.f33161b.j(qVar) : this.f33160a.j(qVar);
        }
        return qVar.P(this);
    }

    @Override // j$.time.chrono.ChronoLocalDateTime
    /* JADX INFO: renamed from: toLocalDate, reason: merged with bridge method [inline-methods] */
    public LocalDate m() {
        return this.f33160a;
    }

    public int getYear() {
        return this.f33160a.getYear();
    }

    public int getMonthValue() {
        return this.f33160a.getMonthValue();
    }

    public int getDayOfMonth() {
        return this.f33160a.getDayOfMonth();
    }

    @Override // j$.time.chrono.ChronoLocalDateTime
    public LocalTime toLocalTime() {
        return this.f33161b;
    }

    public int getHour() {
        return this.f33161b.f33164a;
    }

    public int getMinute() {
        return this.f33161b.f33165b;
    }

    public int getSecond() {
        return this.f33161b.c;
    }

    public int getNano() {
        return this.f33161b.f33166d;
    }

    @Override // j$.time.temporal.m
    /* JADX INFO: renamed from: e */
    public final ChronoLocalDateTime l(LocalDate localDate) {
        return a0(localDate, this.f33161b);
    }

    @Override // j$.time.temporal.m
    /* JADX INFO: renamed from: e */
    public final j$.time.temporal.m l(LocalDate localDate) {
        return a0(localDate, this.f33161b);
    }

    @Override // j$.time.temporal.m
    /* JADX INFO: renamed from: Z, reason: merged with bridge method [inline-methods] */
    public final LocalDateTime a(long j, j$.time.temporal.q qVar) {
        if (qVar instanceof j$.time.temporal.a) {
            if (((j$.time.temporal.a) qVar).Z()) {
                return a0(this.f33160a, this.f33161b.a(j, qVar));
            }
            return a0(this.f33160a.a(j, qVar), this.f33161b);
        }
        return (LocalDateTime) qVar.W(this, j);
    }

    @Override // j$.time.temporal.m
    /* JADX INFO: renamed from: P, reason: merged with bridge method [inline-methods] */
    public final LocalDateTime b(long j, j$.time.temporal.s sVar) {
        if (!(sVar instanceof j$.time.temporal.b)) {
            return (LocalDateTime) sVar.r(this, j);
        }
        switch (i.f33341a[((j$.time.temporal.b) sVar).ordinal()]) {
            case 1:
                return Y(this.f33160a, 0L, 0L, 0L, j);
            case 2:
                LocalDateTime localDateTimeA0 = a0(this.f33160a.d0(j / 86400000000L), this.f33161b);
                return localDateTimeA0.Y(localDateTimeA0.f33160a, 0L, 0L, 0L, (j % 86400000000L) * 1000);
            case 3:
                LocalDateTime localDateTimeA1 = a0(this.f33160a.d0(j / 86400000), this.f33161b);
                return localDateTimeA1.Y(localDateTimeA1.f33160a, 0L, 0L, 0L, (j % 86400000) * 1000000);
            case 4:
                return W(j);
            case 5:
                return Y(this.f33160a, 0L, j, 0L, 0L);
            case 6:
                return Y(this.f33160a, j, 0L, 0L, 0L);
            case 7:
                LocalDateTime localDateTimeA2 = a0(this.f33160a.d0(j / 256), this.f33161b);
                return localDateTimeA2.Y(localDateTimeA2.f33160a, (j % 256) * 12, 0L, 0L, 0L);
            default:
                return a0(this.f33160a.b(j, sVar), this.f33161b);
        }
    }

    public final LocalDateTime W(long j) {
        return Y(this.f33160a, 0L, 0L, j, 0L);
    }

    @Override // j$.time.temporal.m
    public final ChronoLocalDateTime c(long j, j$.time.temporal.s sVar) {
        return j == Long.MIN_VALUE ? b(Long.MAX_VALUE, sVar).b(1L, sVar) : b(-j, sVar);
    }

    @Override // j$.time.temporal.m
    public final j$.time.temporal.m c(long j, j$.time.temporal.s sVar) {
        return j == Long.MIN_VALUE ? b(Long.MAX_VALUE, sVar).b(1L, sVar) : b(-j, sVar);
    }

    public final LocalDateTime Y(LocalDate localDate, long j, long j2, long j3, long j9) {
        if ((j | j2 | j3 | j9) == 0) {
            return a0(localDate, this.f33161b);
        }
        long j10 = 1;
        long jD0 = this.f33161b.d0();
        long j11 = ((((j % 24) * 3600000000000L) + ((j2 % 1440) * 60000000000L) + ((j3 % 86400) * 1000000000) + (j9 % 86400000000000L)) * j10) + jD0;
        long jFloorDiv = Math.floorDiv(j11, 86400000000000L) + (((j / 24) + (j2 / 1440) + (j3 / 86400) + (j9 / 86400000000000L)) * j10);
        long jFloorMod = Math.floorMod(j11, 86400000000000L);
        return a0(localDate.d0(jFloorDiv), jFloorMod == jD0 ? this.f33161b : LocalTime.P(jFloorMod));
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final Object d(f fVar) {
        if (fVar == j$.time.temporal.r.f33390f) {
            return this.f33160a;
        }
        return super.d(fVar);
    }

    public String format(DateTimeFormatter dateTimeFormatter) {
        Objects.requireNonNull(dateTimeFormatter, "formatter");
        return dateTimeFormatter.format(this);
    }

    @Override // j$.time.chrono.ChronoLocalDateTime, java.lang.Comparable
    /* JADX INFO: renamed from: O, reason: merged with bridge method [inline-methods] */
    public final int compareTo(ChronoLocalDateTime chronoLocalDateTime) {
        if (chronoLocalDateTime instanceof LocalDateTime) {
            return r((LocalDateTime) chronoLocalDateTime);
        }
        return super.compareTo(chronoLocalDateTime);
    }

    public final int r(LocalDateTime localDateTime) {
        int iR = this.f33160a.r(localDateTime.m());
        return iR == 0 ? this.f33161b.compareTo(localDateTime.toLocalTime()) : iR;
    }

    public final boolean F(ChronoLocalDateTime chronoLocalDateTime) {
        if (chronoLocalDateTime instanceof LocalDateTime) {
            return r((LocalDateTime) chronoLocalDateTime) < 0;
        }
        long jK = ((LocalDate) m()).K();
        long jK2 = chronoLocalDateTime.m().K();
        return jK < jK2 || (jK == jK2 && toLocalTime().d0() < chronoLocalDateTime.toLocalTime().d0());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof LocalDateTime) {
            LocalDateTime localDateTime = (LocalDateTime) obj;
            if (this.f33160a.equals(localDateTime.f33160a) && this.f33161b.equals(localDateTime.f33161b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f33160a.hashCode() ^ this.f33161b.hashCode();
    }

    public final String toString() {
        return this.f33160a.toString() + "T" + this.f33161b.toString();
    }

    private Object writeReplace() {
        return new o((byte) 5, this);
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }
}
