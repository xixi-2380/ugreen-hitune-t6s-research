package j$.time.chrono;

import j$.time.Instant;
import j$.time.LocalDate;
import j$.time.LocalDateTime;
import j$.time.Month;
import j$.time.ZoneId;
import j$.time.ZonedDateTime;
import j$.time.temporal.TemporalAccessor;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class q extends AbstractC1892a implements Serializable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final q f33224d = new q();
    private static final long serialVersionUID = -1440403870442975015L;

    @Override // j$.time.chrono.Chronology
    public final k A(int i3) {
        if (i3 == 0) {
            return r.BCE;
        }
        if (i3 == 1) {
            return r.CE;
        }
        throw new j$.time.c("Invalid era: " + i3);
    }

    @Override // j$.time.chrono.Chronology
    public final String p() {
        return "ISO";
    }

    @Override // j$.time.chrono.Chronology
    public final String t() {
        return "iso8601";
    }

    @Override // j$.time.chrono.Chronology
    public final InterfaceC1893b Q(int i3, int i10, int i11) {
        return LocalDate.of(i3, i10, i11);
    }

    @Override // j$.time.chrono.Chronology
    public final InterfaceC1893b u(int i3, int i10) {
        return LocalDate.b0(i3, i10);
    }

    @Override // j$.time.chrono.Chronology
    public final InterfaceC1893b o(long j) {
        return LocalDate.a0(j);
    }

    @Override // j$.time.chrono.Chronology
    public final InterfaceC1893b G(TemporalAccessor temporalAccessor) {
        return LocalDate.F(temporalAccessor);
    }

    private q() {
    }

    @Override // j$.time.chrono.Chronology
    public final ChronoLocalDateTime H(LocalDateTime localDateTime) {
        return LocalDateTime.z(localDateTime);
    }

    @Override // j$.time.chrono.Chronology
    public final ChronoZonedDateTime T(Instant instant, ZoneId zoneId) {
        return ZonedDateTime.ofInstant(instant, zoneId);
    }

    @Override // j$.time.chrono.Chronology
    public final InterfaceC1893b M() {
        return LocalDate.F(LocalDate.Z(j$.time.b.b()));
    }

    @Override // j$.time.chrono.Chronology
    public final boolean X(long j) {
        if ((3 & j) == 0) {
            return j % 100 != 0 || j % 400 == 0;
        }
        return false;
    }

    @Override // j$.time.chrono.Chronology
    public final int C(k kVar, int i3) {
        if (kVar instanceof r) {
            return kVar == r.CE ? i3 : 1 - i3;
        }
        throw new ClassCastException("Era must be IsoEra");
    }

    @Override // j$.time.chrono.Chronology
    public final List y() {
        return j$.time.b.a(r.values());
    }

    @Override // j$.time.chrono.AbstractC1892a, j$.time.chrono.Chronology
    public final InterfaceC1893b S(Map map, j$.time.format.B b10) {
        return (LocalDate) super.S(map, b10);
    }

    @Override // j$.time.chrono.AbstractC1892a
    public final void P(Map map, j$.time.format.B b10) {
        j$.time.temporal.a aVar = j$.time.temporal.a.PROLEPTIC_MONTH;
        Long l3 = (Long) map.remove(aVar);
        if (l3 != null) {
            if (b10 != j$.time.format.B.LENIENT) {
                aVar.Y(l3.longValue());
            }
            long j = 12;
            AbstractC1892a.r(map, j$.time.temporal.a.MONTH_OF_YEAR, ((int) Math.floorMod(l3.longValue(), j)) + 1);
            AbstractC1892a.r(map, j$.time.temporal.a.YEAR, Math.floorDiv(l3.longValue(), j));
        }
    }

    @Override // j$.time.chrono.AbstractC1892a
    public final InterfaceC1893b Y(Map map, j$.time.format.B b10) {
        j$.time.temporal.a aVar = j$.time.temporal.a.YEAR_OF_ERA;
        Long l3 = (Long) map.remove(aVar);
        if (l3 != null) {
            if (b10 != j$.time.format.B.LENIENT) {
                aVar.Y(l3.longValue());
            }
            Long l10 = (Long) map.remove(j$.time.temporal.a.ERA);
            if (l10 != null) {
                if (l10.longValue() == 1) {
                    AbstractC1892a.r(map, j$.time.temporal.a.YEAR, l3.longValue());
                    return null;
                }
                if (l10.longValue() == 0) {
                    AbstractC1892a.r(map, j$.time.temporal.a.YEAR, Math.subtractExact(1L, l3.longValue()));
                    return null;
                }
                throw new j$.time.c("Invalid value for era: " + l10);
            }
            j$.time.temporal.a aVar2 = j$.time.temporal.a.YEAR;
            Long l11 = (Long) map.get(aVar2);
            if (b10 != j$.time.format.B.STRICT) {
                AbstractC1892a.r(map, aVar2, (l11 == null || l11.longValue() > 0) ? l3.longValue() : Math.subtractExact(1L, l3.longValue()));
                return null;
            }
            if (l11 != null) {
                long jLongValue = l11.longValue();
                long jLongValue2 = l3.longValue();
                if (jLongValue <= 0) {
                    jLongValue2 = Math.subtractExact(1L, jLongValue2);
                }
                AbstractC1892a.r(map, aVar2, jLongValue2);
                return null;
            }
            map.put(aVar, l3);
            return null;
        }
        j$.time.temporal.a aVar3 = j$.time.temporal.a.ERA;
        if (!map.containsKey(aVar3)) {
            return null;
        }
        aVar3.Y(((Long) map.get(aVar3)).longValue());
        return null;
    }

    @Override // j$.time.chrono.AbstractC1892a
    public final InterfaceC1893b W(Map map, j$.time.format.B b10) {
        j$.time.temporal.a aVar = j$.time.temporal.a.YEAR;
        int iA = aVar.f33369b.a(((Long) map.remove(aVar)).longValue(), aVar);
        boolean z10 = true;
        if (b10 == j$.time.format.B.LENIENT) {
            return LocalDate.of(iA, 1, 1).plusMonths(Math.subtractExact(((Long) map.remove(j$.time.temporal.a.MONTH_OF_YEAR)).longValue(), 1L)).d0(Math.subtractExact(((Long) map.remove(j$.time.temporal.a.DAY_OF_MONTH)).longValue(), 1L));
        }
        j$.time.temporal.a aVar2 = j$.time.temporal.a.MONTH_OF_YEAR;
        int iA2 = aVar2.f33369b.a(((Long) map.remove(aVar2)).longValue(), aVar2);
        j$.time.temporal.a aVar3 = j$.time.temporal.a.DAY_OF_MONTH;
        int iA3 = aVar3.f33369b.a(((Long) map.remove(aVar3)).longValue(), aVar3);
        if (b10 == j$.time.format.B.SMART) {
            if (iA2 == 4 || iA2 == 6 || iA2 == 9 || iA2 == 11) {
                iA3 = Math.min(iA3, 30);
            } else if (iA2 == 2) {
                Month month = Month.FEBRUARY;
                long j = iA;
                int i3 = j$.time.q.f33353b;
                if ((3 & j) != 0 || (j % 100 == 0 && j % 400 != 0)) {
                    z10 = false;
                }
                iA3 = Math.min(iA3, month.z(z10));
            }
        }
        return LocalDate.of(iA, iA2, iA3);
    }

    @Override // j$.time.chrono.Chronology
    public final j$.time.temporal.u x(j$.time.temporal.a aVar) {
        return aVar.f33369b;
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    public Object writeReplace() {
        return new C((byte) 1, this);
    }
}
