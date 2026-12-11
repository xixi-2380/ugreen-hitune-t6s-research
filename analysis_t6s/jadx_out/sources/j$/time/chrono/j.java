package j$.time.chrono;

import j$.time.Duration;
import j$.time.Instant;
import j$.time.LocalDateTime;
import j$.time.ZoneId;
import j$.time.ZoneOffset;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public final class j implements ChronoZonedDateTime, Serializable {
    private static final long serialVersionUID = -5261813987200935591L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final transient C1897f f33208a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final transient ZoneOffset f33209b;
    public final transient ZoneId c;

    public static j z(ZoneId zoneId, ZoneOffset zoneOffset, C1897f c1897f) {
        Objects.requireNonNull(c1897f, "localDateTime");
        Objects.requireNonNull(zoneId, "zone");
        if (zoneId instanceof ZoneOffset) {
            return new j(zoneId, (ZoneOffset) zoneId, c1897f);
        }
        j$.time.zone.f fVarZ = zoneId.z();
        LocalDateTime localDateTimeZ = LocalDateTime.z(c1897f);
        List listF = fVarZ.f(localDateTimeZ);
        if (listF.size() == 1) {
            zoneOffset = (ZoneOffset) listF.get(0);
        } else if (listF.size() != 0) {
            if (zoneOffset == null || !listF.contains(zoneOffset)) {
                zoneOffset = (ZoneOffset) listF.get(0);
            }
            c1897f = c1897f;
        } else {
            Object objE = fVarZ.e(localDateTimeZ);
            j$.time.zone.b bVar = objE instanceof j$.time.zone.b ? (j$.time.zone.b) objE : null;
            c1897f = c1897f.F(c1897f.f33200a, 0L, 0L, Duration.z(bVar.f33409d.f33182b - bVar.c.f33182b, 0).f33151a, 0L);
            zoneOffset = bVar.f33409d;
        }
        Objects.requireNonNull(zoneOffset, "offset");
        return new j(zoneId, zoneOffset, c1897f);
    }

    public static j F(Chronology chronology, Instant instant, ZoneId zoneId) {
        ZoneOffset zoneOffsetD = zoneId.z().d(instant);
        Objects.requireNonNull(zoneOffsetD, "offset");
        return new j(zoneId, zoneOffsetD, (C1897f) chronology.H(LocalDateTime.I(instant.f33153a, instant.f33154b, zoneOffsetD)));
    }

    public static j r(Chronology chronology, j$.time.temporal.m mVar) {
        j jVar = (j) mVar;
        if (chronology.equals(jVar.g())) {
            return jVar;
        }
        throw new ClassCastException("Chronology mismatch, required: " + chronology.p() + ", actual: " + jVar.g().p());
    }

    public j(ZoneId zoneId, ZoneOffset zoneOffset, C1897f c1897f) {
        Objects.requireNonNull(c1897f, "dateTime");
        this.f33208a = c1897f;
        Objects.requireNonNull(zoneOffset, "offset");
        this.f33209b = zoneOffset;
        Objects.requireNonNull(zoneId, "zone");
        this.c = zoneId;
    }

    @Override // j$.time.chrono.ChronoZonedDateTime
    public final ZoneOffset n() {
        return this.f33209b;
    }

    public final int hashCode() {
        return (this.f33208a.hashCode() ^ this.f33209b.f33182b) ^ Integer.rotateLeft(this.c.hashCode(), 3);
    }

    public final String toString() {
        String str = this.f33208a.toString() + this.f33209b.c;
        ZoneOffset zoneOffset = this.f33209b;
        ZoneId zoneId = this.c;
        if (zoneOffset == zoneId) {
            return str;
        }
        return str + "[" + zoneId.toString() + "]";
    }

    @Override // j$.time.chrono.ChronoZonedDateTime
    public final ChronoLocalDateTime v() {
        return this.f33208a;
    }

    @Override // j$.time.chrono.ChronoZonedDateTime
    public final ZoneId J() {
        return this.c;
    }

    @Override // j$.time.chrono.ChronoZonedDateTime
    public final ChronoZonedDateTime D(ZoneId zoneId) {
        return z(zoneId, this.f33209b, this.f33208a);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final boolean i(j$.time.temporal.q qVar) {
        if (qVar instanceof j$.time.temporal.a) {
            return true;
        }
        return qVar != null && qVar.r(this);
    }

    @Override // j$.time.chrono.ChronoZonedDateTime, j$.time.temporal.m
    public final ChronoZonedDateTime a(long j, j$.time.temporal.q qVar) {
        if (qVar instanceof j$.time.temporal.a) {
            j$.time.temporal.a aVar = (j$.time.temporal.a) qVar;
            int i3 = i.f33207a[aVar.ordinal()];
            if (i3 == 1) {
                return b(j - toEpochSecond(), (j$.time.temporal.s) j$.time.temporal.b.SECONDS);
            }
            if (i3 == 2) {
                ZoneOffset zoneOffsetB0 = ZoneOffset.b0(aVar.f33369b.a(j, aVar));
                C1897f c1897f = this.f33208a;
                return F(g(), Instant.ofEpochSecond(c1897f.toEpochSecond(zoneOffsetB0), c1897f.f33201b.f33166d), this.c);
            }
            return z(this.c, this.f33209b, this.f33208a.a(j, qVar));
        }
        return r(g(), qVar.W(this, j));
    }

    @Override // j$.time.chrono.ChronoZonedDateTime, j$.time.temporal.m
    public final ChronoZonedDateTime b(long j, j$.time.temporal.s sVar) {
        if (sVar instanceof j$.time.temporal.b) {
            return l(this.f33208a.b(j, sVar));
        }
        return r(g(), sVar.r(this, j));
    }

    private Object writeReplace() {
        return new C((byte) 3, this);
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ChronoZonedDateTime) && compareTo((ChronoZonedDateTime) obj) == 0;
    }
}
