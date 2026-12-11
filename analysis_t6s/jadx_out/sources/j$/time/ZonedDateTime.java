package j$.time;

import j$.time.chrono.ChronoLocalDateTime;
import j$.time.chrono.ChronoZonedDateTime;
import j$.time.format.DateTimeFormatter;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public final class ZonedDateTime implements j$.time.temporal.m, ChronoZonedDateTime<LocalDate>, Serializable {
    private static final long serialVersionUID = -6260982410461394882L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LocalDateTime f33183a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ZoneOffset f33184b;
    public final ZoneId c;

    public static ZonedDateTime z(LocalDateTime localDateTime, ZoneId zoneId, ZoneOffset zoneOffset) {
        Objects.requireNonNull(localDateTime, "localDateTime");
        Objects.requireNonNull(zoneId, "zone");
        if (zoneId instanceof ZoneOffset) {
            return new ZonedDateTime(localDateTime, zoneId, (ZoneOffset) zoneId);
        }
        j$.time.zone.f fVarZ = zoneId.z();
        List listF = fVarZ.f(localDateTime);
        if (listF.size() == 1) {
            zoneOffset = (ZoneOffset) listF.get(0);
        } else if (listF.size() != 0) {
            if (zoneOffset == null || !listF.contains(zoneOffset)) {
                zoneOffset = (ZoneOffset) listF.get(0);
                Objects.requireNonNull(zoneOffset, "offset");
            }
        } else {
            Object objE = fVarZ.e(localDateTime);
            j$.time.zone.b bVar = objE instanceof j$.time.zone.b ? (j$.time.zone.b) objE : null;
            localDateTime = localDateTime.W(Duration.z(bVar.f33409d.f33182b - bVar.c.f33182b, 0).f33151a);
            zoneOffset = bVar.f33409d;
        }
        return new ZonedDateTime(localDateTime, zoneId, zoneOffset);
    }

    public static ZonedDateTime ofInstant(Instant instant, ZoneId zoneId) {
        Objects.requireNonNull(instant, "instant");
        Objects.requireNonNull(zoneId, "zone");
        return r(instant.f33153a, instant.f33154b, zoneId);
    }

    public static ZonedDateTime r(long j, int i3, ZoneId zoneId) {
        ZoneOffset zoneOffsetD = zoneId.z().d(Instant.ofEpochSecond(j, i3));
        return new ZonedDateTime(LocalDateTime.I(j, i3, zoneOffsetD), zoneId, zoneOffsetD);
    }

    public static ZonedDateTime parse(CharSequence charSequence) {
        return parse(charSequence, DateTimeFormatter.k);
    }

    public static ZonedDateTime parse(CharSequence charSequence, DateTimeFormatter dateTimeFormatter) {
        Objects.requireNonNull(dateTimeFormatter, "formatter");
        return (ZonedDateTime) dateTimeFormatter.a(charSequence, new f(6));
    }

    public ZonedDateTime(LocalDateTime localDateTime, ZoneId zoneId, ZoneOffset zoneOffset) {
        this.f33183a = localDateTime;
        this.f33184b = zoneOffset;
        this.c = zoneId;
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final boolean i(j$.time.temporal.q qVar) {
        if (qVar instanceof j$.time.temporal.a) {
            return true;
        }
        return qVar != null && qVar.r(this);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final j$.time.temporal.u k(j$.time.temporal.q qVar) {
        if (qVar instanceof j$.time.temporal.a) {
            if (qVar == j$.time.temporal.a.INSTANT_SECONDS || qVar == j$.time.temporal.a.OFFSET_SECONDS) {
                return ((j$.time.temporal.a) qVar).f33369b;
            }
            return this.f33183a.k(qVar);
        }
        return qVar.z(this);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final int h(j$.time.temporal.q qVar) {
        if (qVar instanceof j$.time.temporal.a) {
            int i3 = u.f33403a[((j$.time.temporal.a) qVar).ordinal()];
            if (i3 == 1) {
                throw new j$.time.temporal.t("Invalid field 'InstantSeconds' for get() method, use getLong() instead");
            }
            if (i3 == 2) {
                return this.f33184b.f33182b;
            }
            return this.f33183a.h(qVar);
        }
        return super.h(qVar);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final long j(j$.time.temporal.q qVar) {
        if (qVar instanceof j$.time.temporal.a) {
            int i3 = u.f33403a[((j$.time.temporal.a) qVar).ordinal()];
            if (i3 == 1) {
                return toEpochSecond();
            }
            if (i3 == 2) {
                return this.f33184b.f33182b;
            }
            return this.f33183a.j(qVar);
        }
        return qVar.P(this);
    }

    @Override // j$.time.chrono.ChronoZonedDateTime
    public final ZoneOffset n() {
        return this.f33184b;
    }

    @Override // j$.time.chrono.ChronoZonedDateTime
    public final ZoneId J() {
        return this.c;
    }

    @Override // j$.time.chrono.ChronoZonedDateTime
    public final ChronoZonedDateTime D(ZoneId zoneId) {
        Objects.requireNonNull(zoneId, "zone");
        return this.c.equals(zoneId) ? this : z(this.f33183a, zoneId, this.f33184b);
    }

    @Override // j$.time.chrono.ChronoZonedDateTime
    public final ChronoLocalDateTime v() {
        return this.f33183a;
    }

    @Override // j$.time.chrono.ChronoZonedDateTime
    /* JADX INFO: renamed from: toLocalDate, reason: merged with bridge method [inline-methods] */
    public LocalDate m() {
        return this.f33183a.m();
    }

    @Override // j$.time.chrono.ChronoZonedDateTime
    public final LocalTime toLocalTime() {
        return this.f33183a.toLocalTime();
    }

    @Override // j$.time.chrono.ChronoZonedDateTime
    /* JADX INFO: renamed from: P, reason: merged with bridge method [inline-methods] */
    public final ZonedDateTime l(LocalDate localDate) {
        return z(LocalDateTime.of(localDate, this.f33183a.toLocalTime()), this.c, this.f33184b);
    }

    @Override // j$.time.temporal.m
    /* JADX INFO: renamed from: I, reason: merged with bridge method [inline-methods] */
    public final ZonedDateTime a(long j, j$.time.temporal.q qVar) {
        if (qVar instanceof j$.time.temporal.a) {
            j$.time.temporal.a aVar = (j$.time.temporal.a) qVar;
            int i3 = u.f33403a[aVar.ordinal()];
            if (i3 == 1) {
                return r(j, this.f33183a.getNano(), this.c);
            }
            if (i3 != 2) {
                return z(this.f33183a.a(j, qVar), this.c, this.f33184b);
            }
            ZoneOffset zoneOffsetB0 = ZoneOffset.b0(aVar.f33369b.a(j, aVar));
            return (zoneOffsetB0.equals(this.f33184b) || !this.c.z().f(this.f33183a).contains(zoneOffsetB0)) ? this : new ZonedDateTime(this.f33183a, this.c, zoneOffsetB0);
        }
        return (ZonedDateTime) qVar.W(this, j);
    }

    public ZonedDateTime withDayOfMonth(int i3) {
        LocalDateTime localDateTime = this.f33183a;
        LocalDate localDateOf = localDateTime.f33160a;
        if (localDateOf.c != i3) {
            localDateOf = LocalDate.of(localDateOf.f33157a, localDateOf.f33158b, i3);
        }
        return z(localDateTime.a0(localDateOf, localDateTime.f33161b), this.c, this.f33184b);
    }

    @Override // j$.time.temporal.m
    /* JADX INFO: renamed from: F, reason: merged with bridge method [inline-methods] */
    public final ZonedDateTime b(long j, j$.time.temporal.s sVar) {
        if (sVar instanceof j$.time.temporal.b) {
            j$.time.temporal.b bVar = (j$.time.temporal.b) sVar;
            if (bVar.compareTo(j$.time.temporal.b.DAYS) >= 0 && bVar != j$.time.temporal.b.FOREVER) {
                return z(this.f33183a.b(j, sVar), this.c, this.f33184b);
            }
            LocalDateTime localDateTimeP = this.f33183a.b(j, sVar);
            ZoneOffset zoneOffset = this.f33184b;
            ZoneId zoneId = this.c;
            Objects.requireNonNull(localDateTimeP, "localDateTime");
            Objects.requireNonNull(zoneOffset, "offset");
            Objects.requireNonNull(zoneId, "zone");
            if (zoneId.z().f(localDateTimeP).contains(zoneOffset)) {
                return new ZonedDateTime(localDateTimeP, zoneId, zoneOffset);
            }
            return r(localDateTimeP.toEpochSecond(zoneOffset), localDateTimeP.getNano(), zoneId);
        }
        return (ZonedDateTime) sVar.r(this, j);
    }

    @Override // j$.time.temporal.m
    public final ChronoZonedDateTime c(long j, j$.time.temporal.s sVar) {
        return j == Long.MIN_VALUE ? b(Long.MAX_VALUE, sVar).b(1L, sVar) : b(-j, sVar);
    }

    @Override // j$.time.temporal.m
    public final j$.time.temporal.m c(long j, j$.time.temporal.s sVar) {
        return j == Long.MIN_VALUE ? b(Long.MAX_VALUE, sVar).b(1L, sVar) : b(-j, sVar);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final Object d(f fVar) {
        if (fVar == j$.time.temporal.r.f33390f) {
            return m();
        }
        return super.d(fVar);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ZonedDateTime) {
            ZonedDateTime zonedDateTime = (ZonedDateTime) obj;
            if (this.f33183a.equals(zonedDateTime.f33183a) && this.f33184b.equals(zonedDateTime.f33184b) && this.c.equals(zonedDateTime.c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (this.f33183a.hashCode() ^ this.f33184b.f33182b) ^ Integer.rotateLeft(this.c.hashCode(), 3);
    }

    public final String toString() {
        String str = this.f33183a.toString() + this.f33184b.c;
        ZoneOffset zoneOffset = this.f33184b;
        ZoneId zoneId = this.c;
        if (zoneOffset == zoneId) {
            return str;
        }
        return str + "[" + zoneId.toString() + "]";
    }

    private Object writeReplace() {
        return new o((byte) 6, this);
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }
}
