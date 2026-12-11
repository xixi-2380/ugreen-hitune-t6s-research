package j$.time;

import j$.time.format.DateTimeFormatter;
import j$.time.temporal.TemporalAccessor;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public final class Instant implements j$.time.temporal.m, j$.time.temporal.n, Comparable<Instant>, Serializable {
    public static final Instant c = new Instant(0, 0);
    private static final long serialVersionUID = -665713676816604388L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f33153a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f33154b;

    @Override // java.lang.Comparable
    public final int compareTo(Instant instant) {
        Instant instant2 = instant;
        int iCompare = Long.compare(this.f33153a, instant2.f33153a);
        return iCompare != 0 ? iCompare : this.f33154b - instant2.f33154b;
    }

    static {
        ofEpochSecond(-31557014167219200L, 0L);
        ofEpochSecond(31556889864403199L, 999999999L);
    }

    public static Instant ofEpochSecond(long j) {
        return r(j, 0);
    }

    public static Instant ofEpochSecond(long j, long j2) {
        return r(Math.addExact(j, Math.floorDiv(j2, 1000000000L)), (int) Math.floorMod(j2, 1000000000L));
    }

    public static Instant ofEpochMilli(long j) {
        long j2 = 1000;
        return r(Math.floorDiv(j, j2), ((int) Math.floorMod(j, j2)) * 1000000);
    }

    public static Instant z(TemporalAccessor temporalAccessor) {
        if (temporalAccessor instanceof Instant) {
            return (Instant) temporalAccessor;
        }
        Objects.requireNonNull(temporalAccessor, "temporal");
        try {
            return ofEpochSecond(temporalAccessor.j(j$.time.temporal.a.INSTANT_SECONDS), temporalAccessor.h(j$.time.temporal.a.NANO_OF_SECOND));
        } catch (c e10) {
            throw new c("Unable to obtain Instant from TemporalAccessor: " + temporalAccessor + " of type " + temporalAccessor.getClass().getName(), e10);
        }
    }

    public static Instant parse(CharSequence charSequence) {
        return (Instant) DateTimeFormatter.f33259l.a(charSequence, new f(0));
    }

    public static Instant r(long j, int i3) {
        if ((((long) i3) | j) == 0) {
            return c;
        }
        if (j < -31557014167219200L || j > 31556889864403199L) {
            throw new c("Instant exceeds minimum or maximum instant");
        }
        return new Instant(j, i3);
    }

    public Instant(long j, int i3) {
        this.f33153a = j;
        this.f33154b = i3;
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final boolean i(j$.time.temporal.q qVar) {
        if (qVar instanceof j$.time.temporal.a) {
            return qVar == j$.time.temporal.a.INSTANT_SECONDS || qVar == j$.time.temporal.a.NANO_OF_SECOND || qVar == j$.time.temporal.a.MICRO_OF_SECOND || qVar == j$.time.temporal.a.MILLI_OF_SECOND;
        }
        return qVar != null && qVar.r(this);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final int h(j$.time.temporal.q qVar) {
        if (!(qVar instanceof j$.time.temporal.a)) {
            return super.k(qVar).a(qVar.P(this), qVar);
        }
        int i3 = g.f33337a[((j$.time.temporal.a) qVar).ordinal()];
        if (i3 == 1) {
            return this.f33154b;
        }
        if (i3 == 2) {
            return this.f33154b / 1000;
        }
        if (i3 == 3) {
            return this.f33154b / 1000000;
        }
        if (i3 == 4) {
            j$.time.temporal.a aVar = j$.time.temporal.a.INSTANT_SECONDS;
            aVar.f33369b.a(this.f33153a, aVar);
        }
        throw new j$.time.temporal.t(d.a("Unsupported field: ", qVar));
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final long j(j$.time.temporal.q qVar) {
        int i3;
        if (!(qVar instanceof j$.time.temporal.a)) {
            return qVar.P(this);
        }
        int i10 = g.f33337a[((j$.time.temporal.a) qVar).ordinal()];
        if (i10 == 1) {
            i3 = this.f33154b;
        } else if (i10 == 2) {
            i3 = this.f33154b / 1000;
        } else {
            if (i10 != 3) {
                if (i10 == 4) {
                    return this.f33153a;
                }
                throw new j$.time.temporal.t(d.a("Unsupported field: ", qVar));
            }
            i3 = this.f33154b / 1000000;
        }
        return i3;
    }

    @Override // j$.time.temporal.m
    /* JADX INFO: renamed from: e */
    public final j$.time.temporal.m l(LocalDate localDate) {
        return (Instant) localDate.f(this);
    }

    @Override // j$.time.temporal.m
    public final j$.time.temporal.m a(long j, j$.time.temporal.q qVar) {
        if (!(qVar instanceof j$.time.temporal.a)) {
            return (Instant) qVar.W(this, j);
        }
        j$.time.temporal.a aVar = (j$.time.temporal.a) qVar;
        aVar.Y(j);
        int i3 = g.f33337a[aVar.ordinal()];
        if (i3 != 1) {
            if (i3 == 2) {
                int i10 = ((int) j) * 1000;
                if (i10 != this.f33154b) {
                    return r(this.f33153a, i10);
                }
            } else if (i3 == 3) {
                int i11 = ((int) j) * 1000000;
                if (i11 != this.f33154b) {
                    return r(this.f33153a, i11);
                }
            } else {
                if (i3 != 4) {
                    throw new j$.time.temporal.t(d.a("Unsupported field: ", qVar));
                }
                if (j != this.f33153a) {
                    return r(j, this.f33154b);
                }
            }
        } else if (j != this.f33154b) {
            return r(this.f33153a, (int) j);
        }
        return this;
    }

    @Override // j$.time.temporal.m
    /* JADX INFO: renamed from: I, reason: merged with bridge method [inline-methods] */
    public final Instant b(long j, j$.time.temporal.s sVar) {
        if (!(sVar instanceof j$.time.temporal.b)) {
            return (Instant) sVar.r(this, j);
        }
        switch (g.f33338b[((j$.time.temporal.b) sVar).ordinal()]) {
            case 1:
                return F(0L, j);
            case 2:
                return F(j / 1000000, (j % 1000000) * 1000);
            case 3:
                return F(j / 1000, (j % 1000) * 1000000);
            case 4:
                return F(j, 0L);
            case 5:
                return F(Math.multiplyExact(j, 60), 0L);
            case 6:
                return F(Math.multiplyExact(j, 3600), 0L);
            case 7:
                return F(Math.multiplyExact(j, 43200), 0L);
            case 8:
                return F(Math.multiplyExact(j, 86400), 0L);
            default:
                throw new j$.time.temporal.t("Unsupported unit: " + sVar);
        }
    }

    public final Instant F(long j, long j2) {
        if ((j | j2) == 0) {
            return this;
        }
        return ofEpochSecond(Math.addExact(Math.addExact(this.f33153a, j), j2 / 1000000000), ((long) this.f33154b) + (j2 % 1000000000));
    }

    @Override // j$.time.temporal.m
    public final j$.time.temporal.m c(long j, j$.time.temporal.s sVar) {
        return j == Long.MIN_VALUE ? b(Long.MAX_VALUE, sVar).b(1L, sVar) : b(-j, sVar);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final Object d(f fVar) {
        if (fVar == j$.time.temporal.r.c) {
            return j$.time.temporal.b.NANOS;
        }
        if (fVar == j$.time.temporal.r.f33387b || fVar == j$.time.temporal.r.f33386a || fVar == j$.time.temporal.r.f33389e || fVar == j$.time.temporal.r.f33388d || fVar == j$.time.temporal.r.f33390f || fVar == j$.time.temporal.r.f33391g) {
            return null;
        }
        return fVar.k(this);
    }

    @Override // j$.time.temporal.n
    public final j$.time.temporal.m f(j$.time.temporal.m mVar) {
        return mVar.a(this.f33153a, j$.time.temporal.a.INSTANT_SECONDS).a(this.f33154b, j$.time.temporal.a.NANO_OF_SECOND);
    }

    public ZonedDateTime atZone(ZoneId zoneId) {
        return ZonedDateTime.ofInstant(this, zoneId);
    }

    public long toEpochMilli() {
        long j = this.f33153a;
        return (j >= 0 || this.f33154b <= 0) ? Math.addExact(Math.multiplyExact(j, 1000), this.f33154b / 1000000) : Math.addExact(Math.multiplyExact(j + 1, 1000), (this.f33154b / 1000000) - 1000);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Instant) {
            Instant instant = (Instant) obj;
            if (this.f33153a == instant.f33153a && this.f33154b == instant.f33154b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        long j = this.f33153a;
        return (this.f33154b * 51) + ((int) (j ^ (j >>> 32)));
    }

    public final String toString() {
        return DateTimeFormatter.f33259l.format(this);
    }

    private Object writeReplace() {
        return new o((byte) 2, this);
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }
}
