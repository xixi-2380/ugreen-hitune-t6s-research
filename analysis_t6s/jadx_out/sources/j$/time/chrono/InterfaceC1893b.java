package j$.time.chrono;

import j$.time.LocalTime;

/* JADX INFO: renamed from: j$.time.chrono.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public interface InterfaceC1893b extends j$.time.temporal.m, j$.time.temporal.n, Comparable {
    InterfaceC1893b R(j$.time.temporal.p pVar);

    @Override // j$.time.temporal.m
    InterfaceC1893b a(long j, j$.time.temporal.q qVar);

    @Override // j$.time.temporal.m
    InterfaceC1893b b(long j, j$.time.temporal.s sVar);

    boolean equals(Object obj);

    Chronology g();

    int hashCode();

    InterfaceC1893b l(j$.time.temporal.n nVar);

    String toString();

    default ChronoLocalDateTime L(LocalTime localTime) {
        return new C1897f(this, localTime);
    }

    default k N() {
        return g().A(h(j$.time.temporal.a.ERA));
    }

    default boolean w() {
        return g().X(j(j$.time.temporal.a.YEAR));
    }

    default int U() {
        return w() ? 366 : 365;
    }

    @Override // j$.time.temporal.TemporalAccessor
    default boolean i(j$.time.temporal.q qVar) {
        if (qVar instanceof j$.time.temporal.a) {
            return ((j$.time.temporal.a) qVar).isDateBased();
        }
        return qVar != null && qVar.r(this);
    }

    @Override // j$.time.temporal.m
    default InterfaceC1893b c(long j, j$.time.temporal.s sVar) {
        return AbstractC1895d.r(g(), super.c(j, sVar));
    }

    @Override // j$.time.temporal.TemporalAccessor
    default Object d(j$.time.f fVar) {
        if (fVar == j$.time.temporal.r.f33386a || fVar == j$.time.temporal.r.f33389e || fVar == j$.time.temporal.r.f33388d || fVar == j$.time.temporal.r.f33391g) {
            return null;
        }
        if (fVar == j$.time.temporal.r.f33387b) {
            return g();
        }
        if (fVar == j$.time.temporal.r.c) {
            return j$.time.temporal.b.DAYS;
        }
        return fVar.k(this);
    }

    @Override // j$.time.temporal.n
    default j$.time.temporal.m f(j$.time.temporal.m mVar) {
        return mVar.a(K(), j$.time.temporal.a.EPOCH_DAY);
    }

    default long K() {
        return j(j$.time.temporal.a.EPOCH_DAY);
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: V */
    default int compareTo(InterfaceC1893b interfaceC1893b) {
        int iCompare = Long.compare(K(), interfaceC1893b.K());
        if (iCompare != 0) {
            return iCompare;
        }
        return ((AbstractC1892a) g()).compareTo(interfaceC1893b.g());
    }
}
