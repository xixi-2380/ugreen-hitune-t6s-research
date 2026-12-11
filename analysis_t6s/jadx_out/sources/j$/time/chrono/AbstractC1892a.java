package j$.time.chrono;

import com.facebook.hermes.intl.Constants;
import j$.time.DayOfWeek;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.ServiceConfigurationError;
import java.util.ServiceLoader;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: j$.time.chrono.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC1892a implements Chronology {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ConcurrentHashMap f33196a = new ConcurrentHashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ConcurrentHashMap f33197b = new ConcurrentHashMap();
    public static final Locale c = new Locale("ja", "JP", "JP");

    public static Chronology F(Chronology chronology, String str) {
        String strT;
        Chronology chronology2 = (Chronology) f33196a.putIfAbsent(str, chronology);
        if (chronology2 == null && (strT = chronology.t()) != null) {
            f33197b.putIfAbsent(strT, chronology);
        }
        return chronology2;
    }

    public static boolean z() {
        if (f33196a.get("ISO") != null) {
            return false;
        }
        m mVar = m.f33211m;
        mVar.getClass();
        F(mVar, "Hijrah-umalqura");
        t tVar = t.f33227d;
        tVar.getClass();
        F(tVar, "Japanese");
        y yVar = y.f33237d;
        yVar.getClass();
        F(yVar, "Minguo");
        E e10 = E.f33192d;
        e10.getClass();
        F(e10, "ThaiBuddhist");
        try {
            for (AbstractC1892a abstractC1892a : Arrays.asList(new AbstractC1892a[0])) {
                if (!abstractC1892a.p().equals("ISO")) {
                    F(abstractC1892a, abstractC1892a.p());
                }
            }
            q qVar = q.f33224d;
            qVar.getClass();
            F(qVar, "ISO");
            return true;
        } catch (Throwable th) {
            throw new ServiceConfigurationError(th.getMessage(), th);
        }
    }

    public static Chronology ofLocale(Locale locale) {
        Objects.requireNonNull(locale, Constants.LOCALE);
        String unicodeLocaleType = locale.getUnicodeLocaleType("ca");
        if (unicodeLocaleType == null) {
            unicodeLocaleType = locale.equals(c) ? "japanese" : null;
        }
        if (unicodeLocaleType == null || "iso".equals(unicodeLocaleType) || "iso8601".equals(unicodeLocaleType)) {
            return q.f33224d;
        }
        do {
            Chronology chronology = (Chronology) f33197b.get(unicodeLocaleType);
            if (chronology != null) {
                return chronology;
            }
        } while (z());
        for (Chronology chronology2 : ServiceLoader.load(Chronology.class)) {
            if (unicodeLocaleType.equals(chronology2.t())) {
                return chronology2;
            }
        }
        throw new j$.time.c("Unknown calendar system: ".concat(unicodeLocaleType));
    }

    @Override // j$.time.chrono.Chronology
    public InterfaceC1893b S(Map map, j$.time.format.B b10) {
        j$.time.temporal.a aVar = j$.time.temporal.a.EPOCH_DAY;
        if (map.containsKey(aVar)) {
            return o(((Long) map.remove(aVar)).longValue());
        }
        P(map, b10);
        InterfaceC1893b interfaceC1893bY = Y(map, b10);
        if (interfaceC1893bY != null) {
            return interfaceC1893bY;
        }
        j$.time.temporal.a aVar2 = j$.time.temporal.a.YEAR;
        if (!map.containsKey(aVar2)) {
            return null;
        }
        j$.time.temporal.a aVar3 = j$.time.temporal.a.MONTH_OF_YEAR;
        if (map.containsKey(aVar3)) {
            if (map.containsKey(j$.time.temporal.a.DAY_OF_MONTH)) {
                return W(map, b10);
            }
            j$.time.temporal.a aVar4 = j$.time.temporal.a.ALIGNED_WEEK_OF_MONTH;
            if (map.containsKey(aVar4)) {
                j$.time.temporal.a aVar5 = j$.time.temporal.a.ALIGNED_DAY_OF_WEEK_IN_MONTH;
                if (map.containsKey(aVar5)) {
                    int iA = x(aVar2).a(((Long) map.remove(aVar2)).longValue(), aVar2);
                    if (b10 == j$.time.format.B.LENIENT) {
                        long jSubtractExact = Math.subtractExact(((Long) map.remove(aVar3)).longValue(), 1L);
                        return Q(iA, 1, 1).b(jSubtractExact, (j$.time.temporal.s) j$.time.temporal.b.MONTHS).b(Math.subtractExact(((Long) map.remove(aVar4)).longValue(), 1L), (j$.time.temporal.s) j$.time.temporal.b.WEEKS).b(Math.subtractExact(((Long) map.remove(aVar5)).longValue(), 1L), (j$.time.temporal.s) j$.time.temporal.b.DAYS);
                    }
                    int iA2 = x(aVar3).a(((Long) map.remove(aVar3)).longValue(), aVar3);
                    InterfaceC1893b interfaceC1893bB = Q(iA, iA2, 1).b((x(aVar5).a(((Long) map.remove(aVar5)).longValue(), aVar5) - 1) + ((x(aVar4).a(((Long) map.remove(aVar4)).longValue(), aVar4) - 1) * 7), (j$.time.temporal.s) j$.time.temporal.b.DAYS);
                    if (b10 != j$.time.format.B.STRICT || interfaceC1893bB.h(aVar3) == iA2) {
                        return interfaceC1893bB;
                    }
                    throw new j$.time.c("Strict mode rejected resolved date as it is in a different month");
                }
                j$.time.temporal.a aVar6 = j$.time.temporal.a.DAY_OF_WEEK;
                if (map.containsKey(aVar6)) {
                    int iA3 = x(aVar2).a(((Long) map.remove(aVar2)).longValue(), aVar2);
                    if (b10 == j$.time.format.B.LENIENT) {
                        return I(Q(iA3, 1, 1), Math.subtractExact(((Long) map.remove(aVar3)).longValue(), 1L), Math.subtractExact(((Long) map.remove(aVar4)).longValue(), 1L), Math.subtractExact(((Long) map.remove(aVar6)).longValue(), 1L));
                    }
                    int iA4 = x(aVar3).a(((Long) map.remove(aVar3)).longValue(), aVar3);
                    InterfaceC1893b interfaceC1893bL = Q(iA3, iA4, 1).b((x(aVar4).a(((Long) map.remove(aVar4)).longValue(), aVar4) - 1) * 7, (j$.time.temporal.s) j$.time.temporal.b.DAYS).l(new j$.time.temporal.o(DayOfWeek.r(x(aVar6).a(((Long) map.remove(aVar6)).longValue(), aVar6)).getValue(), 0));
                    if (b10 != j$.time.format.B.STRICT || interfaceC1893bL.h(aVar3) == iA4) {
                        return interfaceC1893bL;
                    }
                    throw new j$.time.c("Strict mode rejected resolved date as it is in a different month");
                }
            }
        }
        j$.time.temporal.a aVar7 = j$.time.temporal.a.DAY_OF_YEAR;
        if (map.containsKey(aVar7)) {
            int iA5 = x(aVar2).a(((Long) map.remove(aVar2)).longValue(), aVar2);
            if (b10 != j$.time.format.B.LENIENT) {
                return u(iA5, x(aVar7).a(((Long) map.remove(aVar7)).longValue(), aVar7));
            }
            return u(iA5, 1).b(Math.subtractExact(((Long) map.remove(aVar7)).longValue(), 1L), (j$.time.temporal.s) j$.time.temporal.b.DAYS);
        }
        j$.time.temporal.a aVar8 = j$.time.temporal.a.ALIGNED_WEEK_OF_YEAR;
        if (!map.containsKey(aVar8)) {
            return null;
        }
        j$.time.temporal.a aVar9 = j$.time.temporal.a.ALIGNED_DAY_OF_WEEK_IN_YEAR;
        if (map.containsKey(aVar9)) {
            int iA6 = x(aVar2).a(((Long) map.remove(aVar2)).longValue(), aVar2);
            if (b10 == j$.time.format.B.LENIENT) {
                return u(iA6, 1).b(Math.subtractExact(((Long) map.remove(aVar8)).longValue(), 1L), (j$.time.temporal.s) j$.time.temporal.b.WEEKS).b(Math.subtractExact(((Long) map.remove(aVar9)).longValue(), 1L), (j$.time.temporal.s) j$.time.temporal.b.DAYS);
            }
            InterfaceC1893b interfaceC1893bB2 = u(iA6, 1).b((x(aVar9).a(((Long) map.remove(aVar9)).longValue(), aVar9) - 1) + ((x(aVar8).a(((Long) map.remove(aVar8)).longValue(), aVar8) - 1) * 7), (j$.time.temporal.s) j$.time.temporal.b.DAYS);
            if (b10 != j$.time.format.B.STRICT || interfaceC1893bB2.h(aVar2) == iA6) {
                return interfaceC1893bB2;
            }
            throw new j$.time.c("Strict mode rejected resolved date as it is in a different year");
        }
        j$.time.temporal.a aVar10 = j$.time.temporal.a.DAY_OF_WEEK;
        if (!map.containsKey(aVar10)) {
            return null;
        }
        int iA7 = x(aVar2).a(((Long) map.remove(aVar2)).longValue(), aVar2);
        if (b10 == j$.time.format.B.LENIENT) {
            return I(u(iA7, 1), 0L, Math.subtractExact(((Long) map.remove(aVar8)).longValue(), 1L), Math.subtractExact(((Long) map.remove(aVar10)).longValue(), 1L));
        }
        InterfaceC1893b interfaceC1893bL2 = u(iA7, 1).b((x(aVar8).a(((Long) map.remove(aVar8)).longValue(), aVar8) - 1) * 7, (j$.time.temporal.s) j$.time.temporal.b.DAYS).l(new j$.time.temporal.o(DayOfWeek.r(x(aVar10).a(((Long) map.remove(aVar10)).longValue(), aVar10)).getValue(), 0));
        if (b10 != j$.time.format.B.STRICT || interfaceC1893bL2.h(aVar2) == iA7) {
            return interfaceC1893bL2;
        }
        throw new j$.time.c("Strict mode rejected resolved date as it is in a different year");
    }

    public void P(Map map, j$.time.format.B b10) {
        j$.time.temporal.a aVar = j$.time.temporal.a.PROLEPTIC_MONTH;
        Long l3 = (Long) map.remove(aVar);
        if (l3 != null) {
            if (b10 != j$.time.format.B.LENIENT) {
                aVar.Y(l3.longValue());
            }
            InterfaceC1893b interfaceC1893bA = M().a(1L, (j$.time.temporal.q) j$.time.temporal.a.DAY_OF_MONTH).a(l3.longValue(), (j$.time.temporal.q) aVar);
            j$.time.temporal.a aVar2 = j$.time.temporal.a.MONTH_OF_YEAR;
            r(map, aVar2, interfaceC1893bA.h(aVar2));
            j$.time.temporal.a aVar3 = j$.time.temporal.a.YEAR;
            r(map, aVar3, interfaceC1893bA.h(aVar3));
        }
    }

    public InterfaceC1893b Y(Map map, j$.time.format.B b10) {
        int intExact;
        j$.time.temporal.a aVar = j$.time.temporal.a.YEAR_OF_ERA;
        Long l3 = (Long) map.remove(aVar);
        if (l3 != null) {
            j$.time.temporal.a aVar2 = j$.time.temporal.a.ERA;
            Long l10 = (Long) map.remove(aVar2);
            if (b10 != j$.time.format.B.LENIENT) {
                intExact = x(aVar).a(l3.longValue(), aVar);
            } else {
                intExact = Math.toIntExact(l3.longValue());
            }
            if (l10 != null) {
                r(map, j$.time.temporal.a.YEAR, C(A(x(aVar2).a(l10.longValue(), aVar2)), intExact));
                return null;
            }
            j$.time.temporal.a aVar3 = j$.time.temporal.a.YEAR;
            if (map.containsKey(aVar3)) {
                r(map, aVar3, C(u(x(aVar3).a(((Long) map.get(aVar3)).longValue(), aVar3), 1).N(), intExact));
                return null;
            }
            if (b10 == j$.time.format.B.STRICT) {
                map.put(aVar, l3);
                return null;
            }
            List listY = y();
            if (listY.isEmpty()) {
                r(map, aVar3, intExact);
                return null;
            }
            r(map, aVar3, C((k) listY.get(listY.size() - 1), intExact));
            return null;
        }
        j$.time.temporal.a aVar4 = j$.time.temporal.a.ERA;
        if (!map.containsKey(aVar4)) {
            return null;
        }
        x(aVar4).b(((Long) map.get(aVar4)).longValue(), aVar4);
        return null;
    }

    public InterfaceC1893b W(Map map, j$.time.format.B b10) {
        j$.time.temporal.a aVar = j$.time.temporal.a.YEAR;
        int iA = x(aVar).a(((Long) map.remove(aVar)).longValue(), aVar);
        if (b10 == j$.time.format.B.LENIENT) {
            long jSubtractExact = Math.subtractExact(((Long) map.remove(j$.time.temporal.a.MONTH_OF_YEAR)).longValue(), 1L);
            return Q(iA, 1, 1).b(jSubtractExact, (j$.time.temporal.s) j$.time.temporal.b.MONTHS).b(Math.subtractExact(((Long) map.remove(j$.time.temporal.a.DAY_OF_MONTH)).longValue(), 1L), (j$.time.temporal.s) j$.time.temporal.b.DAYS);
        }
        j$.time.temporal.a aVar2 = j$.time.temporal.a.MONTH_OF_YEAR;
        int iA2 = x(aVar2).a(((Long) map.remove(aVar2)).longValue(), aVar2);
        j$.time.temporal.a aVar3 = j$.time.temporal.a.DAY_OF_MONTH;
        int iA3 = x(aVar3).a(((Long) map.remove(aVar3)).longValue(), aVar3);
        if (b10 != j$.time.format.B.SMART) {
            return Q(iA, iA2, iA3);
        }
        try {
            return Q(iA, iA2, iA3);
        } catch (j$.time.c unused) {
            return Q(iA, iA2, 1).l(new j$.time.f(8));
        }
    }

    public static InterfaceC1893b I(InterfaceC1893b interfaceC1893b, long j, long j2, long j3) {
        long j9;
        InterfaceC1893b interfaceC1893bB = interfaceC1893b.b(j, (j$.time.temporal.s) j$.time.temporal.b.MONTHS);
        j$.time.temporal.b bVar = j$.time.temporal.b.WEEKS;
        InterfaceC1893b interfaceC1893bB2 = interfaceC1893bB.b(j2, (j$.time.temporal.s) bVar);
        if (j3 > 7) {
            long j10 = j3 - 1;
            interfaceC1893bB2 = interfaceC1893bB2.b(j10 / 7, (j$.time.temporal.s) bVar);
            j9 = j10 % 7;
        } else {
            if (j3 < 1) {
                interfaceC1893bB2 = interfaceC1893bB2.b(Math.subtractExact(j3, 7L) / 7, (j$.time.temporal.s) bVar);
                j9 = (j3 + 6) % 7;
            }
            return interfaceC1893bB2.l(new j$.time.temporal.o(DayOfWeek.r((int) j3).getValue(), 0));
        }
        j3 = j9 + 1;
        return interfaceC1893bB2.l(new j$.time.temporal.o(DayOfWeek.r((int) j3).getValue(), 0));
    }

    public static void r(Map map, j$.time.temporal.a aVar, long j) {
        Long l3 = (Long) map.get(aVar);
        if (l3 != null && l3.longValue() != j) {
            throw new j$.time.c("Conflict found: " + aVar + " " + l3 + " differs from " + aVar + " " + j);
        }
        map.put(aVar, Long.valueOf(j));
    }

    @Override // j$.time.chrono.Chronology, java.lang.Comparable
    /* JADX INFO: renamed from: B */
    public final int compareTo(Chronology chronology) {
        return p().compareTo(chronology.p());
    }

    @Override // j$.time.chrono.Chronology
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof AbstractC1892a) && compareTo((AbstractC1892a) obj) == 0;
    }

    @Override // j$.time.chrono.Chronology
    public final int hashCode() {
        return getClass().hashCode() ^ p().hashCode();
    }

    @Override // j$.time.chrono.Chronology
    public final String toString() {
        return p();
    }
}
