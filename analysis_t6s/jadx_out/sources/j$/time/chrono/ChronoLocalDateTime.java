package j$.time.chrono;

import j$.time.LocalDate;
import j$.time.LocalTime;
import j$.time.ZoneId;
import j$.time.ZoneOffset;
import j$.time.chrono.InterfaceC1893b;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public interface ChronoLocalDateTime<D extends InterfaceC1893b> extends j$.time.temporal.m, j$.time.temporal.n, Comparable<ChronoLocalDateTime<?>> {
    ChronoZonedDateTime E(ZoneId zoneId);

    @Override // j$.time.temporal.m
    ChronoLocalDateTime a(long j, j$.time.temporal.q qVar);

    @Override // j$.time.temporal.m
    ChronoLocalDateTime b(long j, j$.time.temporal.s sVar);

    InterfaceC1893b m();

    LocalTime toLocalTime();

    default Chronology g() {
        return m().g();
    }

    @Override // j$.time.temporal.m
    /* JADX INFO: renamed from: e */
    default ChronoLocalDateTime l(LocalDate localDate) {
        return C1897f.r(g(), localDate.f(this));
    }

    @Override // j$.time.temporal.m
    default ChronoLocalDateTime c(long j, j$.time.temporal.s sVar) {
        return C1897f.r(g(), super.c(j, sVar));
    }

    @Override // j$.time.temporal.TemporalAccessor
    default Object d(j$.time.f fVar) {
        if (fVar == j$.time.temporal.r.f33386a || fVar == j$.time.temporal.r.f33389e || fVar == j$.time.temporal.r.f33388d) {
            return null;
        }
        if (fVar == j$.time.temporal.r.f33391g) {
            return toLocalTime();
        }
        if (fVar == j$.time.temporal.r.f33387b) {
            return g();
        }
        if (fVar == j$.time.temporal.r.c) {
            return j$.time.temporal.b.NANOS;
        }
        return fVar.k(this);
    }

    @Override // j$.time.temporal.n
    default j$.time.temporal.m f(j$.time.temporal.m mVar) {
        return mVar.a(m().K(), j$.time.temporal.a.EPOCH_DAY).a(toLocalTime().d0(), j$.time.temporal.a.NANO_OF_DAY);
    }

    default long toEpochSecond(ZoneOffset zoneOffset) {
        Objects.requireNonNull(zoneOffset, "offset");
        return ((m().K() * 86400) + ((long) toLocalTime().e0())) - ((long) zoneOffset.f33182b);
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: O */
    default int compareTo(ChronoLocalDateTime chronoLocalDateTime) {
        int iCompareTo = m().compareTo(chronoLocalDateTime.m());
        return (iCompareTo == 0 && (iCompareTo = toLocalTime().compareTo(chronoLocalDateTime.toLocalTime())) == 0) ? g().compareTo(chronoLocalDateTime.g()) : iCompareTo;
    }
}
