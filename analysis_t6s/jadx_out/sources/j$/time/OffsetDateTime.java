package j$.time;

import j$.time.format.DateTimeFormatter;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public final class OffsetDateTime implements j$.time.temporal.m, j$.time.temporal.n, Comparable<OffsetDateTime>, Serializable {
    public static final /* synthetic */ int c = 0;
    private static final long serialVersionUID = 2287754244819255394L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LocalDateTime f33169a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ZoneOffset f33170b;

    @Override // java.lang.Comparable
    public final int compareTo(OffsetDateTime offsetDateTime) {
        int iCompare;
        OffsetDateTime offsetDateTime2 = offsetDateTime;
        if (this.f33170b.equals(offsetDateTime2.f33170b)) {
            iCompare = this.f33169a.compareTo(offsetDateTime2.f33169a);
        } else {
            iCompare = Long.compare(this.f33169a.toEpochSecond(this.f33170b), offsetDateTime2.f33169a.toEpochSecond(offsetDateTime2.f33170b));
            if (iCompare == 0) {
                iCompare = this.f33169a.toLocalTime().f33166d - offsetDateTime2.f33169a.toLocalTime().f33166d;
            }
        }
        return iCompare == 0 ? this.f33169a.compareTo(offsetDateTime2.f33169a) : iCompare;
    }

    static {
        LocalDateTime localDateTime = LocalDateTime.c;
        ZoneOffset zoneOffset = ZoneOffset.f33181g;
        localDateTime.getClass();
        new OffsetDateTime(localDateTime, zoneOffset);
        LocalDateTime localDateTime2 = LocalDateTime.f33159d;
        ZoneOffset zoneOffset2 = ZoneOffset.f33180f;
        localDateTime2.getClass();
        new OffsetDateTime(localDateTime2, zoneOffset2);
    }

    public static OffsetDateTime r(Instant instant, ZoneId zoneId) {
        Objects.requireNonNull(instant, "instant");
        Objects.requireNonNull(zoneId, "zone");
        ZoneOffset zoneOffsetD = zoneId.z().d(instant);
        return new OffsetDateTime(LocalDateTime.I(instant.f33153a, instant.f33154b, zoneOffsetD), zoneOffsetD);
    }

    public static OffsetDateTime parse(CharSequence charSequence) {
        DateTimeFormatter dateTimeFormatter = DateTimeFormatter.j;
        Objects.requireNonNull(dateTimeFormatter, "formatter");
        return (OffsetDateTime) dateTimeFormatter.a(charSequence, new f(4));
    }

    public OffsetDateTime(LocalDateTime localDateTime, ZoneOffset zoneOffset) {
        Objects.requireNonNull(localDateTime, "dateTime");
        this.f33169a = localDateTime;
        Objects.requireNonNull(zoneOffset, "offset");
        this.f33170b = zoneOffset;
    }

    public final OffsetDateTime F(LocalDateTime localDateTime, ZoneOffset zoneOffset) {
        return (this.f33169a == localDateTime && this.f33170b.equals(zoneOffset)) ? this : new OffsetDateTime(localDateTime, zoneOffset);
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
            if (qVar != j$.time.temporal.a.INSTANT_SECONDS && qVar != j$.time.temporal.a.OFFSET_SECONDS) {
                return this.f33169a.k(qVar);
            }
            return ((j$.time.temporal.a) qVar).f33369b;
        }
        return qVar.z(this);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final int h(j$.time.temporal.q qVar) {
        if (qVar instanceof j$.time.temporal.a) {
            int i3 = n.f33348a[((j$.time.temporal.a) qVar).ordinal()];
            if (i3 == 1) {
                throw new j$.time.temporal.t("Invalid field 'InstantSeconds' for get() method, use getLong() instead");
            }
            if (i3 == 2) {
                return this.f33170b.f33182b;
            }
            return this.f33169a.h(qVar);
        }
        return super.h(qVar);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final long j(j$.time.temporal.q qVar) {
        if (qVar instanceof j$.time.temporal.a) {
            int i3 = n.f33348a[((j$.time.temporal.a) qVar).ordinal()];
            if (i3 == 1) {
                return this.f33169a.toEpochSecond(this.f33170b);
            }
            if (i3 == 2) {
                return this.f33170b.f33182b;
            }
            return this.f33169a.j(qVar);
        }
        return qVar.P(this);
    }

    @Override // j$.time.temporal.m
    /* JADX INFO: renamed from: e */
    public final j$.time.temporal.m l(LocalDate localDate) {
        LocalDateTime localDateTime = this.f33169a;
        return F(localDateTime.a0(localDate, localDateTime.f33161b), this.f33170b);
    }

    @Override // j$.time.temporal.m
    public final j$.time.temporal.m a(long j, j$.time.temporal.q qVar) {
        if (qVar instanceof j$.time.temporal.a) {
            j$.time.temporal.a aVar = (j$.time.temporal.a) qVar;
            int i3 = n.f33348a[aVar.ordinal()];
            if (i3 == 1) {
                return r(Instant.ofEpochSecond(j, this.f33169a.getNano()), this.f33170b);
            }
            if (i3 == 2) {
                return F(this.f33169a, ZoneOffset.b0(aVar.f33369b.a(j, aVar)));
            }
            return F(this.f33169a.a(j, qVar), this.f33170b);
        }
        return (OffsetDateTime) qVar.W(this, j);
    }

    @Override // j$.time.temporal.m
    /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
    public final OffsetDateTime b(long j, j$.time.temporal.s sVar) {
        if (sVar instanceof j$.time.temporal.b) {
            return F(this.f33169a.b(j, sVar), this.f33170b);
        }
        return (OffsetDateTime) sVar.r(this, j);
    }

    @Override // j$.time.temporal.m
    public final j$.time.temporal.m c(long j, j$.time.temporal.s sVar) {
        return j == Long.MIN_VALUE ? b(Long.MAX_VALUE, sVar).b(1L, sVar) : b(-j, sVar);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final Object d(f fVar) {
        if (fVar == j$.time.temporal.r.f33388d || fVar == j$.time.temporal.r.f33389e) {
            return this.f33170b;
        }
        if (fVar == j$.time.temporal.r.f33386a) {
            return null;
        }
        if (fVar == j$.time.temporal.r.f33390f) {
            return this.f33169a.m();
        }
        if (fVar == j$.time.temporal.r.f33391g) {
            return this.f33169a.toLocalTime();
        }
        if (fVar == j$.time.temporal.r.f33387b) {
            return j$.time.chrono.q.f33224d;
        }
        if (fVar == j$.time.temporal.r.c) {
            return j$.time.temporal.b.NANOS;
        }
        return fVar.k(this);
    }

    @Override // j$.time.temporal.n
    public final j$.time.temporal.m f(j$.time.temporal.m mVar) {
        return mVar.a(this.f33169a.m().K(), j$.time.temporal.a.EPOCH_DAY).a(this.f33169a.toLocalTime().d0(), j$.time.temporal.a.NANO_OF_DAY).a(this.f33170b.f33182b, j$.time.temporal.a.OFFSET_SECONDS);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof OffsetDateTime) {
            OffsetDateTime offsetDateTime = (OffsetDateTime) obj;
            if (this.f33169a.equals(offsetDateTime.f33169a) && this.f33170b.equals(offsetDateTime.f33170b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f33169a.hashCode() ^ this.f33170b.f33182b;
    }

    public final String toString() {
        return this.f33169a.toString() + this.f33170b.c;
    }

    private Object writeReplace() {
        return new o((byte) 10, this);
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }
}
