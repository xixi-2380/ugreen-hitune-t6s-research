package j$.time.chrono;

import j$.time.Instant;
import j$.time.LocalTime;
import j$.time.ZoneId;
import j$.time.ZoneOffset;
import j$.time.chrono.InterfaceC1893b;

/* JADX INFO: loaded from: classes2.dex */
public interface ChronoZonedDateTime<D extends InterfaceC1893b> extends j$.time.temporal.m, Comparable<ChronoZonedDateTime<?>> {
    ChronoZonedDateTime D(ZoneId zoneId);

    ZoneId J();

    @Override // j$.time.temporal.m
    ChronoZonedDateTime a(long j, j$.time.temporal.q qVar);

    @Override // j$.time.temporal.m
    ChronoZonedDateTime b(long j, j$.time.temporal.s sVar);

    ZoneOffset n();

    ChronoLocalDateTime v();

    @Override // j$.time.temporal.TemporalAccessor
    default j$.time.temporal.u k(j$.time.temporal.q qVar) {
        if (qVar instanceof j$.time.temporal.a) {
            if (qVar != j$.time.temporal.a.INSTANT_SECONDS && qVar != j$.time.temporal.a.OFFSET_SECONDS) {
                return v().k(qVar);
            }
            return ((j$.time.temporal.a) qVar).f33369b;
        }
        return qVar.z(this);
    }

    @Override // j$.time.temporal.TemporalAccessor
    default int h(j$.time.temporal.q qVar) {
        if (qVar instanceof j$.time.temporal.a) {
            int i3 = AbstractC1899h.f33206a[((j$.time.temporal.a) qVar).ordinal()];
            if (i3 == 1) {
                throw new j$.time.temporal.t("Invalid field 'InstantSeconds' for get() method, use getLong() instead");
            }
            if (i3 != 2) {
                return v().h(qVar);
            }
            return n().f33182b;
        }
        return super.h(qVar);
    }

    @Override // j$.time.temporal.TemporalAccessor
    default long j(j$.time.temporal.q qVar) {
        if (qVar instanceof j$.time.temporal.a) {
            int i3 = AbstractC1899h.f33206a[((j$.time.temporal.a) qVar).ordinal()];
            if (i3 == 1) {
                return toEpochSecond();
            }
            if (i3 != 2) {
                return v().j(qVar);
            }
            return n().f33182b;
        }
        return qVar.P(this);
    }

    default InterfaceC1893b m() {
        return v().m();
    }

    default LocalTime toLocalTime() {
        return v().toLocalTime();
    }

    default Chronology g() {
        return m().g();
    }

    @Override // j$.time.temporal.m
    default ChronoZonedDateTime l(j$.time.temporal.n nVar) {
        return j.r(g(), nVar.f(this));
    }

    @Override // j$.time.temporal.m
    default ChronoZonedDateTime c(long j, j$.time.temporal.s sVar) {
        return j.r(g(), super.c(j, sVar));
    }

    @Override // j$.time.temporal.TemporalAccessor
    default Object d(j$.time.f fVar) {
        if (fVar == j$.time.temporal.r.f33389e || fVar == j$.time.temporal.r.f33386a) {
            return J();
        }
        if (fVar == j$.time.temporal.r.f33388d) {
            return n();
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

    default Instant toInstant() {
        return Instant.ofEpochSecond(toEpochSecond(), toLocalTime().f33166d);
    }

    default long toEpochSecond() {
        return ((m().K() * 86400) + ((long) toLocalTime().e0())) - ((long) n().f33182b);
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    default int compareTo(ChronoZonedDateTime chronoZonedDateTime) {
        int iCompare = Long.compare(toEpochSecond(), chronoZonedDateTime.toEpochSecond());
        return (iCompare == 0 && (iCompare = toLocalTime().f33166d - chronoZonedDateTime.toLocalTime().f33166d) == 0 && (iCompare = v().compareTo(chronoZonedDateTime.v())) == 0 && (iCompare = J().p().compareTo(chronoZonedDateTime.J().p())) == 0) ? g().compareTo(chronoZonedDateTime.g()) : iCompare;
    }
}
