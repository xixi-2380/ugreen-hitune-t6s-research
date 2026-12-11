package j$.time.chrono;

import j$.time.LocalDate;
import j$.time.LocalTime;
import j$.time.ZoneId;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Objects;

/* JADX INFO: renamed from: j$.time.chrono.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1897f implements ChronoLocalDateTime, j$.time.temporal.m, j$.time.temporal.n, Serializable {
    private static final long serialVersionUID = 4556003607393004514L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final transient InterfaceC1893b f33200a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final transient LocalTime f33201b;

    public static C1897f r(Chronology chronology, j$.time.temporal.m mVar) {
        C1897f c1897f = (C1897f) mVar;
        if (chronology.equals(c1897f.g())) {
            return c1897f;
        }
        throw new ClassCastException("Chronology mismatch, required: " + chronology.p() + ", actual: " + c1897f.g().p());
    }

    public C1897f(InterfaceC1893b interfaceC1893b, LocalTime localTime) {
        Objects.requireNonNull(localTime, "time");
        this.f33200a = interfaceC1893b;
        this.f33201b = localTime;
    }

    public final C1897f P(j$.time.temporal.m mVar, LocalTime localTime) {
        InterfaceC1893b interfaceC1893b = this.f33200a;
        return (interfaceC1893b == mVar && this.f33201b == localTime) ? this : new C1897f(AbstractC1895d.r(interfaceC1893b.g(), mVar), localTime);
    }

    public final int hashCode() {
        return this.f33200a.hashCode() ^ this.f33201b.hashCode();
    }

    @Override // j$.time.chrono.ChronoLocalDateTime
    public final InterfaceC1893b m() {
        return this.f33200a;
    }

    public final String toString() {
        return this.f33200a.toString() + "T" + this.f33201b.toString();
    }

    @Override // j$.time.chrono.ChronoLocalDateTime
    public final LocalTime toLocalTime() {
        return this.f33201b;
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
            return (((j$.time.temporal.a) qVar).Z() ? this.f33201b : this.f33200a).k(qVar);
        }
        return qVar.z(this);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final int h(j$.time.temporal.q qVar) {
        if (qVar instanceof j$.time.temporal.a) {
            return ((j$.time.temporal.a) qVar).Z() ? this.f33201b.h(qVar) : this.f33200a.h(qVar);
        }
        return k(qVar).a(j(qVar), qVar);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final long j(j$.time.temporal.q qVar) {
        if (qVar instanceof j$.time.temporal.a) {
            return ((j$.time.temporal.a) qVar).Z() ? this.f33201b.j(qVar) : this.f33200a.j(qVar);
        }
        return qVar.P(this);
    }

    @Override // j$.time.chrono.ChronoLocalDateTime, j$.time.temporal.m
    /* JADX INFO: renamed from: e */
    public final ChronoLocalDateTime l(LocalDate localDate) {
        return P(localDate, this.f33201b);
    }

    @Override // j$.time.chrono.ChronoLocalDateTime, j$.time.temporal.m
    /* JADX INFO: renamed from: e */
    public final j$.time.temporal.m l(LocalDate localDate) {
        return P(localDate, this.f33201b);
    }

    @Override // j$.time.chrono.ChronoLocalDateTime, j$.time.temporal.m
    /* JADX INFO: renamed from: I, reason: merged with bridge method [inline-methods] */
    public final C1897f a(long j, j$.time.temporal.q qVar) {
        if (qVar instanceof j$.time.temporal.a) {
            if (((j$.time.temporal.a) qVar).Z()) {
                return P(this.f33200a, this.f33201b.a(j, qVar));
            }
            return P(this.f33200a.a(j, qVar), this.f33201b);
        }
        return r(this.f33200a.g(), qVar.W(this, j));
    }

    @Override // j$.time.chrono.ChronoLocalDateTime, j$.time.temporal.m
    /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
    public final C1897f b(long j, j$.time.temporal.s sVar) {
        if (!(sVar instanceof j$.time.temporal.b)) {
            return r(this.f33200a.g(), sVar.r(this, j));
        }
        switch (AbstractC1896e.f33199a[((j$.time.temporal.b) sVar).ordinal()]) {
            case 1:
                return F(this.f33200a, 0L, 0L, 0L, j);
            case 2:
                C1897f c1897fP = P(this.f33200a.b(j / 86400000000L, (j$.time.temporal.s) j$.time.temporal.b.DAYS), this.f33201b);
                return c1897fP.F(c1897fP.f33200a, 0L, 0L, 0L, (j % 86400000000L) * 1000);
            case 3:
                C1897f c1897fP2 = P(this.f33200a.b(j / 86400000, (j$.time.temporal.s) j$.time.temporal.b.DAYS), this.f33201b);
                return c1897fP2.F(c1897fP2.f33200a, 0L, 0L, 0L, (j % 86400000) * 1000000);
            case 4:
                return F(this.f33200a, 0L, 0L, j, 0L);
            case 5:
                return F(this.f33200a, 0L, j, 0L, 0L);
            case 6:
                return F(this.f33200a, j, 0L, 0L, 0L);
            case 7:
                C1897f c1897fP3 = P(this.f33200a.b(j / 256, (j$.time.temporal.s) j$.time.temporal.b.DAYS), this.f33201b);
                return c1897fP3.F(c1897fP3.f33200a, (j % 256) * 12, 0L, 0L, 0L);
            default:
                return P(this.f33200a.b(j, sVar), this.f33201b);
        }
    }

    public final C1897f F(InterfaceC1893b interfaceC1893b, long j, long j2, long j3, long j9) {
        if ((j | j2 | j3 | j9) == 0) {
            return P(interfaceC1893b, this.f33201b);
        }
        long j10 = j / 24;
        long j11 = ((j % 24) * 3600000000000L) + ((j2 % 1440) * 60000000000L) + ((j3 % 86400) * 1000000000) + (j9 % 86400000000000L);
        long jD0 = this.f33201b.d0();
        long j12 = j11 + jD0;
        long jFloorDiv = Math.floorDiv(j12, 86400000000000L) + j10 + (j2 / 1440) + (j3 / 86400) + (j9 / 86400000000000L);
        long jFloorMod = Math.floorMod(j12, 86400000000000L);
        return P(interfaceC1893b.b(jFloorDiv, (j$.time.temporal.s) j$.time.temporal.b.DAYS), jFloorMod == jD0 ? this.f33201b : LocalTime.P(jFloorMod));
    }

    @Override // j$.time.chrono.ChronoLocalDateTime
    public final ChronoZonedDateTime E(ZoneId zoneId) {
        return j.z(zoneId, null, this);
    }

    private Object writeReplace() {
        return new C((byte) 2, this);
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ChronoLocalDateTime) && compareTo((ChronoLocalDateTime) obj) == 0;
    }
}
