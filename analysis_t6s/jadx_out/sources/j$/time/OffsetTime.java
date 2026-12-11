package j$.time;

import j$.time.format.DateTimeFormatter;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public final class OffsetTime implements j$.time.temporal.m, j$.time.temporal.n, Comparable<OffsetTime>, Serializable {
    public static final /* synthetic */ int c = 0;
    private static final long serialVersionUID = 7264499704384272492L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LocalTime f33171a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ZoneOffset f33172b;

    @Override // java.lang.Comparable
    public final int compareTo(OffsetTime offsetTime) {
        OffsetTime offsetTime2 = offsetTime;
        if (this.f33172b.equals(offsetTime2.f33172b)) {
            return this.f33171a.compareTo(offsetTime2.f33171a);
        }
        int iCompare = Long.compare(this.f33171a.d0() - (((long) this.f33172b.f33182b) * 1000000000), offsetTime2.f33171a.d0() - (((long) offsetTime2.f33172b.f33182b) * 1000000000));
        return iCompare == 0 ? this.f33171a.compareTo(offsetTime2.f33171a) : iCompare;
    }

    static {
        LocalTime localTime = LocalTime.MIN;
        ZoneOffset zoneOffset = ZoneOffset.f33181g;
        localTime.getClass();
        new OffsetTime(localTime, zoneOffset);
        LocalTime localTime2 = LocalTime.f33162e;
        ZoneOffset zoneOffset2 = ZoneOffset.f33180f;
        localTime2.getClass();
        new OffsetTime(localTime2, zoneOffset2);
    }

    public static OffsetTime parse(CharSequence charSequence) {
        DateTimeFormatter dateTimeFormatter = DateTimeFormatter.f33258i;
        Objects.requireNonNull(dateTimeFormatter, "formatter");
        return (OffsetTime) dateTimeFormatter.a(charSequence, new f(5));
    }

    public OffsetTime(LocalTime localTime, ZoneOffset zoneOffset) {
        Objects.requireNonNull(localTime, "time");
        this.f33171a = localTime;
        Objects.requireNonNull(zoneOffset, "offset");
        this.f33172b = zoneOffset;
    }

    public final OffsetTime z(LocalTime localTime, ZoneOffset zoneOffset) {
        return (this.f33171a == localTime && this.f33172b.equals(zoneOffset)) ? this : new OffsetTime(localTime, zoneOffset);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final boolean i(j$.time.temporal.q qVar) {
        if (qVar instanceof j$.time.temporal.a) {
            return ((j$.time.temporal.a) qVar).Z() || qVar == j$.time.temporal.a.OFFSET_SECONDS;
        }
        return qVar != null && qVar.r(this);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final j$.time.temporal.u k(j$.time.temporal.q qVar) {
        if (qVar instanceof j$.time.temporal.a) {
            if (qVar != j$.time.temporal.a.OFFSET_SECONDS) {
                return this.f33171a.k(qVar);
            }
            return ((j$.time.temporal.a) qVar).f33369b;
        }
        return qVar.z(this);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final long j(j$.time.temporal.q qVar) {
        if (qVar instanceof j$.time.temporal.a) {
            if (qVar == j$.time.temporal.a.OFFSET_SECONDS) {
                return this.f33172b.f33182b;
            }
            return this.f33171a.j(qVar);
        }
        return qVar.P(this);
    }

    @Override // j$.time.temporal.m
    /* JADX INFO: renamed from: e */
    public final j$.time.temporal.m l(LocalDate localDate) {
        return (OffsetTime) localDate.f(this);
    }

    @Override // j$.time.temporal.m
    public final j$.time.temporal.m a(long j, j$.time.temporal.q qVar) {
        if (qVar instanceof j$.time.temporal.a) {
            if (qVar == j$.time.temporal.a.OFFSET_SECONDS) {
                j$.time.temporal.a aVar = (j$.time.temporal.a) qVar;
                return z(this.f33171a, ZoneOffset.b0(aVar.f33369b.a(j, aVar)));
            }
            return z(this.f33171a.a(j, qVar), this.f33172b);
        }
        return (OffsetTime) qVar.W(this, j);
    }

    @Override // j$.time.temporal.m
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public final OffsetTime b(long j, j$.time.temporal.s sVar) {
        if (sVar instanceof j$.time.temporal.b) {
            return z(this.f33171a.b(j, sVar), this.f33172b);
        }
        return (OffsetTime) sVar.r(this, j);
    }

    @Override // j$.time.temporal.m
    public final j$.time.temporal.m c(long j, j$.time.temporal.s sVar) {
        return j == Long.MIN_VALUE ? b(Long.MAX_VALUE, sVar).b(1L, sVar) : b(-j, sVar);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final Object d(f fVar) {
        if (fVar == j$.time.temporal.r.f33388d || fVar == j$.time.temporal.r.f33389e) {
            return this.f33172b;
        }
        if (((fVar == j$.time.temporal.r.f33386a) || (fVar == j$.time.temporal.r.f33387b)) || fVar == j$.time.temporal.r.f33390f) {
            return null;
        }
        if (fVar == j$.time.temporal.r.f33391g) {
            return this.f33171a;
        }
        if (fVar == j$.time.temporal.r.c) {
            return j$.time.temporal.b.NANOS;
        }
        return fVar.k(this);
    }

    @Override // j$.time.temporal.n
    public final j$.time.temporal.m f(j$.time.temporal.m mVar) {
        return mVar.a(this.f33171a.d0(), j$.time.temporal.a.NANO_OF_DAY).a(this.f33172b.f33182b, j$.time.temporal.a.OFFSET_SECONDS);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof OffsetTime) {
            OffsetTime offsetTime = (OffsetTime) obj;
            if (this.f33171a.equals(offsetTime.f33171a) && this.f33172b.equals(offsetTime.f33172b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f33171a.hashCode() ^ this.f33172b.f33182b;
    }

    public final String toString() {
        return this.f33171a.toString() + this.f33172b.c;
    }

    private Object writeReplace() {
        return new o((byte) 9, this);
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }
}
