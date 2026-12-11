package j$.time.chrono;

import j$.time.Instant;
import j$.time.LocalDate;
import j$.time.ZoneId;
import j$.time.temporal.TemporalAccessor;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class t extends AbstractC1892a implements Serializable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final t f33227d = new t();
    private static final long serialVersionUID = 459996390165777884L;

    @Override // j$.time.chrono.Chronology
    public final String p() {
        return "Japanese";
    }

    @Override // j$.time.chrono.Chronology
    public final String t() {
        return "japanese";
    }

    @Override // j$.time.chrono.Chronology
    public final InterfaceC1893b Q(int i3, int i10, int i11) {
        return new v(LocalDate.of(i3, i10, i11));
    }

    @Override // j$.time.chrono.Chronology
    public final InterfaceC1893b u(int i3, int i10) {
        return new v(LocalDate.b0(i3, i10));
    }

    @Override // j$.time.chrono.Chronology
    public final InterfaceC1893b o(long j) {
        return new v(LocalDate.a0(j));
    }

    @Override // j$.time.chrono.Chronology
    public final InterfaceC1893b M() {
        return new v(LocalDate.F(LocalDate.Z(j$.time.b.b())));
    }

    @Override // j$.time.chrono.Chronology
    public final InterfaceC1893b G(TemporalAccessor temporalAccessor) {
        if (temporalAccessor instanceof v) {
            return (v) temporalAccessor;
        }
        return new v(LocalDate.F(temporalAccessor));
    }

    @Override // j$.time.chrono.Chronology
    public final List y() {
        w[] wVarArr = w.f33233e;
        return j$.time.b.a((w[]) Arrays.copyOf(wVarArr, wVarArr.length));
    }

    @Override // j$.time.chrono.Chronology
    public final boolean X(long j) {
        return q.f33224d.X(j);
    }

    private t() {
    }

    @Override // j$.time.chrono.Chronology
    public final int C(k kVar, int i3) {
        if (!(kVar instanceof w)) {
            throw new ClassCastException("Era must be JapaneseEra");
        }
        w wVar = (w) kVar;
        int year = (wVar.f33235b.getYear() + i3) - 1;
        if (i3 != 1 && (year < -999999999 || year > 999999999 || year < wVar.f33235b.getYear() || kVar != w.o(LocalDate.of(year, 1, 1)))) {
            throw new j$.time.c("Invalid yearOfEra value");
        }
        return year;
    }

    @Override // j$.time.chrono.Chronology
    public final k A(int i3) {
        return w.q(i3);
    }

    @Override // j$.time.chrono.Chronology
    public final j$.time.temporal.u x(j$.time.temporal.a aVar) {
        switch (s.f33226a[aVar.ordinal()]) {
            case 1:
            case 2:
            case 3:
            case 4:
                throw new j$.time.temporal.t("Unsupported field: " + aVar);
            case 5:
                w[] wVarArr = w.f33233e;
                int year = wVarArr[wVarArr.length - 1].f33235b.getYear();
                int year2 = 1000000000 - wVarArr[wVarArr.length - 1].f33235b.getYear();
                int year3 = wVarArr[0].f33235b.getYear();
                int i3 = 1;
                while (true) {
                    w[] wVarArr2 = w.f33233e;
                    if (i3 >= wVarArr2.length) {
                        return j$.time.temporal.u.g(1L, year2, 999999999 - year);
                    }
                    w wVar = wVarArr2[i3];
                    year2 = Math.min(year2, (wVar.f33235b.getYear() - year3) + 1);
                    year3 = wVar.f33235b.getYear();
                    i3++;
                }
                break;
            case 6:
                w wVar2 = w.f33232d;
                long j = j$.time.temporal.a.DAY_OF_YEAR.f33369b.c;
                long jMin = j;
                for (w wVar3 : w.f33233e) {
                    long jMin2 = Math.min(jMin, (wVar3.f33235b.U() - wVar3.f33235b.P()) + 1);
                    jMin = wVar3.p() != null ? Math.min(jMin2, wVar3.p().f33235b.P() - 1) : jMin2;
                }
                return j$.time.temporal.u.g(1L, jMin, j$.time.temporal.a.DAY_OF_YEAR.f33369b.f33394d);
            case 7:
                return j$.time.temporal.u.f(v.f33229d.getYear(), 999999999L);
            case 8:
                long j2 = w.f33232d.f33234a;
                w[] wVarArr3 = w.f33233e;
                return j$.time.temporal.u.f(j2, wVarArr3[wVarArr3.length - 1].f33234a);
            default:
                return aVar.f33369b;
        }
    }

    @Override // j$.time.chrono.AbstractC1892a, j$.time.chrono.Chronology
    public final InterfaceC1893b S(Map map, j$.time.format.B b10) {
        return (v) super.S(map, b10);
    }

    @Override // j$.time.chrono.AbstractC1892a
    public final InterfaceC1893b Y(Map map, j$.time.format.B b10) {
        v vVarY;
        j$.time.temporal.a aVar = j$.time.temporal.a.ERA;
        Long l3 = (Long) map.get(aVar);
        w wVarQ = l3 != null ? w.q(x(aVar).a(l3.longValue(), aVar)) : null;
        j$.time.temporal.a aVar2 = j$.time.temporal.a.YEAR_OF_ERA;
        Long l10 = (Long) map.get(aVar2);
        int iA = l10 != null ? x(aVar2).a(l10.longValue(), aVar2) : 0;
        if (wVarQ == null && l10 != null && !map.containsKey(j$.time.temporal.a.YEAR) && b10 != j$.time.format.B.STRICT) {
            w[] wVarArr = w.f33233e;
            wVarQ = ((w[]) Arrays.copyOf(wVarArr, wVarArr.length))[((w[]) Arrays.copyOf(wVarArr, wVarArr.length)).length - 1];
        }
        if (l10 != null && wVarQ != null) {
            j$.time.temporal.a aVar3 = j$.time.temporal.a.MONTH_OF_YEAR;
            if (map.containsKey(aVar3)) {
                j$.time.temporal.a aVar4 = j$.time.temporal.a.DAY_OF_MONTH;
                if (map.containsKey(aVar4)) {
                    map.remove(aVar);
                    map.remove(aVar2);
                    if (b10 == j$.time.format.B.LENIENT) {
                        return new v(LocalDate.of((wVarQ.f33235b.getYear() + iA) - 1, 1, 1)).P(Math.subtractExact(((Long) map.remove(aVar3)).longValue(), 1L), j$.time.temporal.b.MONTHS).P(Math.subtractExact(((Long) map.remove(aVar4)).longValue(), 1L), j$.time.temporal.b.DAYS);
                    }
                    int iA2 = x(aVar3).a(((Long) map.remove(aVar3)).longValue(), aVar3);
                    int iA3 = x(aVar4).a(((Long) map.remove(aVar4)).longValue(), aVar4);
                    if (b10 != j$.time.format.B.SMART) {
                        LocalDate localDate = v.f33229d;
                        LocalDate localDateOf = LocalDate.of((wVarQ.f33235b.getYear() + iA) - 1, iA2, iA3);
                        if (localDateOf.W(wVarQ.f33235b) || wVarQ != w.o(localDateOf)) {
                            throw new j$.time.c("year, month, and day not valid for Era");
                        }
                        return new v(wVarQ, iA, localDateOf);
                    }
                    if (iA < 1) {
                        throw new j$.time.c("Invalid YearOfEra: " + iA);
                    }
                    int year = (wVarQ.f33235b.getYear() + iA) - 1;
                    try {
                        vVarY = new v(LocalDate.of(year, iA2, iA3));
                    } catch (j$.time.c unused) {
                        vVarY = new v(LocalDate.of(year, iA2, 1)).Y(new j$.time.f(8));
                    }
                    if (vVarY.f33231b == wVarQ || vVarY.h(j$.time.temporal.a.YEAR_OF_ERA) <= 1 || iA <= 1) {
                        return vVarY;
                    }
                    throw new j$.time.c("Invalid YearOfEra for Era: " + wVarQ + " " + iA);
                }
            }
            j$.time.temporal.a aVar5 = j$.time.temporal.a.DAY_OF_YEAR;
            if (map.containsKey(aVar5)) {
                map.remove(aVar);
                map.remove(aVar2);
                if (b10 == j$.time.format.B.LENIENT) {
                    return new v(LocalDate.b0((wVarQ.f33235b.getYear() + iA) - 1, 1)).P(Math.subtractExact(((Long) map.remove(aVar5)).longValue(), 1L), j$.time.temporal.b.DAYS);
                }
                int iA4 = x(aVar5).a(((Long) map.remove(aVar5)).longValue(), aVar5);
                LocalDate localDate2 = v.f33229d;
                LocalDate localDateB0 = iA == 1 ? LocalDate.b0(wVarQ.f33235b.getYear(), (wVarQ.f33235b.P() + iA4) - 1) : LocalDate.b0((wVarQ.f33235b.getYear() + iA) - 1, iA4);
                if (localDateB0.W(wVarQ.f33235b) || wVarQ != w.o(localDateB0)) {
                    throw new j$.time.c("Invalid parameters");
                }
                return new v(wVarQ, iA, localDateB0);
            }
        }
        return null;
    }

    @Override // j$.time.chrono.Chronology
    public final ChronoZonedDateTime T(Instant instant, ZoneId zoneId) {
        return j.F(this, instant, zoneId);
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    public Object writeReplace() {
        return new C((byte) 1, this);
    }
}
