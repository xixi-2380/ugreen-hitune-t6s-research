package j$.time.format;

import io.netty.util.internal.StringUtil;
import j$.time.Instant;
import j$.time.LocalDate;
import j$.time.LocalTime;
import j$.time.Period;
import j$.time.ZoneId;
import j$.time.ZoneOffset;
import j$.time.chrono.ChronoZonedDateTime;
import j$.time.chrono.Chronology;
import j$.time.chrono.InterfaceC1893b;
import j$.time.temporal.TemporalAccessor;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public final class A implements TemporalAccessor {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ZoneId f33242b;
    public Chronology c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f33243d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public B f33244e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public InterfaceC1893b f33245f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public LocalTime f33246g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Map f33241a = new HashMap();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Period f33247h = Period.f33173d;

    @Override // j$.time.temporal.TemporalAccessor
    public final boolean i(j$.time.temporal.q qVar) {
        if (((HashMap) this.f33241a).containsKey(qVar)) {
            return true;
        }
        InterfaceC1893b interfaceC1893b = this.f33245f;
        if (interfaceC1893b != null && interfaceC1893b.i(qVar)) {
            return true;
        }
        LocalTime localTime = this.f33246g;
        if (localTime == null || !localTime.i(qVar)) {
            return (qVar == null || (qVar instanceof j$.time.temporal.a) || !qVar.r(this)) ? false : true;
        }
        return true;
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final long j(j$.time.temporal.q qVar) {
        Objects.requireNonNull(qVar, "field");
        Long l3 = (Long) ((HashMap) this.f33241a).get(qVar);
        if (l3 != null) {
            return l3.longValue();
        }
        InterfaceC1893b interfaceC1893b = this.f33245f;
        if (interfaceC1893b != null && interfaceC1893b.i(qVar)) {
            return this.f33245f.j(qVar);
        }
        LocalTime localTime = this.f33246g;
        if (localTime != null && localTime.i(qVar)) {
            return this.f33246g.j(qVar);
        }
        if (qVar instanceof j$.time.temporal.a) {
            throw new j$.time.temporal.t(j$.time.d.a("Unsupported field: ", qVar));
        }
        return qVar.P(this);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final Object d(j$.time.f fVar) {
        if (fVar == j$.time.temporal.r.f33386a) {
            return this.f33242b;
        }
        if (fVar == j$.time.temporal.r.f33387b) {
            return this.c;
        }
        if (fVar == j$.time.temporal.r.f33390f) {
            InterfaceC1893b interfaceC1893b = this.f33245f;
            if (interfaceC1893b != null) {
                return LocalDate.F(interfaceC1893b);
            }
            return null;
        }
        if (fVar == j$.time.temporal.r.f33391g) {
            return this.f33246g;
        }
        if (fVar == j$.time.temporal.r.f33388d) {
            Long l3 = (Long) ((HashMap) this.f33241a).get(j$.time.temporal.a.OFFSET_SECONDS);
            if (l3 != null) {
                return ZoneOffset.b0(l3.intValue());
            }
            ZoneId zoneId = this.f33242b;
            return zoneId instanceof ZoneOffset ? zoneId : fVar.k(this);
        }
        if (fVar == j$.time.temporal.r.f33389e) {
            return fVar.k(this);
        }
        if (fVar == j$.time.temporal.r.c) {
            return null;
        }
        return fVar.k(this);
    }

    public final void y(j$.time.temporal.q qVar, j$.time.temporal.a aVar, Long l3) {
        Long l10 = (Long) ((HashMap) this.f33241a).put(aVar, l3);
        if (l10 == null || l10.longValue() == l3.longValue()) {
            return;
        }
        throw new j$.time.c("Conflict found: " + aVar + " " + l10 + " differs from " + aVar + " " + l3 + " while resolving  " + qVar);
    }

    public final void p() {
        if (((HashMap) this.f33241a).containsKey(j$.time.temporal.a.INSTANT_SECONDS)) {
            ZoneId zoneId = this.f33242b;
            if (zoneId != null) {
                q(zoneId);
                return;
            }
            Long l3 = (Long) ((HashMap) this.f33241a).get(j$.time.temporal.a.OFFSET_SECONDS);
            if (l3 != null) {
                q(ZoneOffset.b0(l3.intValue()));
            }
        }
    }

    public final void q(ZoneId zoneId) {
        Map map = this.f33241a;
        j$.time.temporal.a aVar = j$.time.temporal.a.INSTANT_SECONDS;
        ChronoZonedDateTime chronoZonedDateTimeT = this.c.T(Instant.ofEpochSecond(((Long) ((HashMap) map).remove(aVar)).longValue()), zoneId);
        x(chronoZonedDateTimeT.m());
        y(aVar, j$.time.temporal.a.SECOND_OF_DAY, Long.valueOf(chronoZonedDateTimeT.toLocalTime().e0()));
    }

    public final void x(InterfaceC1893b interfaceC1893b) {
        InterfaceC1893b interfaceC1893b2 = this.f33245f;
        if (interfaceC1893b2 != null) {
            if (interfaceC1893b == null || interfaceC1893b2.equals(interfaceC1893b)) {
                return;
            }
            throw new j$.time.c("Conflict found: Fields resolved to two different dates: " + this.f33245f + " " + interfaceC1893b);
        }
        if (interfaceC1893b != null) {
            if (!this.c.equals(interfaceC1893b.g())) {
                throw new j$.time.c("ChronoLocalDate must use the effective parsed chronology: " + this.c);
            }
            this.f33245f = interfaceC1893b;
        }
    }

    public final void t() {
        Map map = this.f33241a;
        j$.time.temporal.a aVar = j$.time.temporal.a.CLOCK_HOUR_OF_DAY;
        if (((HashMap) map).containsKey(aVar)) {
            long jLongValue = ((Long) ((HashMap) this.f33241a).remove(aVar)).longValue();
            B b10 = this.f33244e;
            if (b10 == B.STRICT || (b10 == B.SMART && jLongValue != 0)) {
                aVar.Y(jLongValue);
            }
            j$.time.temporal.a aVar2 = j$.time.temporal.a.HOUR_OF_DAY;
            if (jLongValue == 24) {
                jLongValue = 0;
            }
            y(aVar, aVar2, Long.valueOf(jLongValue));
        }
        Map map2 = this.f33241a;
        j$.time.temporal.a aVar3 = j$.time.temporal.a.CLOCK_HOUR_OF_AMPM;
        if (((HashMap) map2).containsKey(aVar3)) {
            long jLongValue2 = ((Long) ((HashMap) this.f33241a).remove(aVar3)).longValue();
            B b11 = this.f33244e;
            if (b11 == B.STRICT || (b11 == B.SMART && jLongValue2 != 0)) {
                aVar3.Y(jLongValue2);
            }
            y(aVar3, j$.time.temporal.a.HOUR_OF_AMPM, Long.valueOf(jLongValue2 != 12 ? jLongValue2 : 0L));
        }
        Map map3 = this.f33241a;
        j$.time.temporal.a aVar4 = j$.time.temporal.a.AMPM_OF_DAY;
        if (((HashMap) map3).containsKey(aVar4)) {
            Map map4 = this.f33241a;
            j$.time.temporal.a aVar5 = j$.time.temporal.a.HOUR_OF_AMPM;
            if (((HashMap) map4).containsKey(aVar5)) {
                long jLongValue3 = ((Long) ((HashMap) this.f33241a).remove(aVar4)).longValue();
                long jLongValue4 = ((Long) ((HashMap) this.f33241a).remove(aVar5)).longValue();
                if (this.f33244e == B.LENIENT) {
                    y(aVar4, j$.time.temporal.a.HOUR_OF_DAY, Long.valueOf(Math.addExact(Math.multiplyExact(jLongValue3, 12), jLongValue4)));
                } else {
                    aVar4.Y(jLongValue3);
                    aVar5.Y(jLongValue3);
                    y(aVar4, j$.time.temporal.a.HOUR_OF_DAY, Long.valueOf((jLongValue3 * 12) + jLongValue4));
                }
            }
        }
        Map map5 = this.f33241a;
        j$.time.temporal.a aVar6 = j$.time.temporal.a.NANO_OF_DAY;
        if (((HashMap) map5).containsKey(aVar6)) {
            long jLongValue5 = ((Long) ((HashMap) this.f33241a).remove(aVar6)).longValue();
            if (this.f33244e != B.LENIENT) {
                aVar6.Y(jLongValue5);
            }
            y(aVar6, j$.time.temporal.a.HOUR_OF_DAY, Long.valueOf(jLongValue5 / 3600000000000L));
            y(aVar6, j$.time.temporal.a.MINUTE_OF_HOUR, Long.valueOf((jLongValue5 / 60000000000L) % 60));
            y(aVar6, j$.time.temporal.a.SECOND_OF_MINUTE, Long.valueOf((jLongValue5 / 1000000000) % 60));
            y(aVar6, j$.time.temporal.a.NANO_OF_SECOND, Long.valueOf(jLongValue5 % 1000000000));
        }
        Map map6 = this.f33241a;
        j$.time.temporal.a aVar7 = j$.time.temporal.a.MICRO_OF_DAY;
        if (((HashMap) map6).containsKey(aVar7)) {
            long jLongValue6 = ((Long) ((HashMap) this.f33241a).remove(aVar7)).longValue();
            if (this.f33244e != B.LENIENT) {
                aVar7.Y(jLongValue6);
            }
            y(aVar7, j$.time.temporal.a.SECOND_OF_DAY, Long.valueOf(jLongValue6 / 1000000));
            y(aVar7, j$.time.temporal.a.MICRO_OF_SECOND, Long.valueOf(jLongValue6 % 1000000));
        }
        Map map7 = this.f33241a;
        j$.time.temporal.a aVar8 = j$.time.temporal.a.MILLI_OF_DAY;
        if (((HashMap) map7).containsKey(aVar8)) {
            long jLongValue7 = ((Long) ((HashMap) this.f33241a).remove(aVar8)).longValue();
            if (this.f33244e != B.LENIENT) {
                aVar8.Y(jLongValue7);
            }
            y(aVar8, j$.time.temporal.a.SECOND_OF_DAY, Long.valueOf(jLongValue7 / 1000));
            y(aVar8, j$.time.temporal.a.MILLI_OF_SECOND, Long.valueOf(jLongValue7 % 1000));
        }
        Map map8 = this.f33241a;
        j$.time.temporal.a aVar9 = j$.time.temporal.a.SECOND_OF_DAY;
        if (((HashMap) map8).containsKey(aVar9)) {
            long jLongValue8 = ((Long) ((HashMap) this.f33241a).remove(aVar9)).longValue();
            if (this.f33244e != B.LENIENT) {
                aVar9.Y(jLongValue8);
            }
            y(aVar9, j$.time.temporal.a.HOUR_OF_DAY, Long.valueOf(jLongValue8 / 3600));
            y(aVar9, j$.time.temporal.a.MINUTE_OF_HOUR, Long.valueOf((jLongValue8 / 60) % 60));
            y(aVar9, j$.time.temporal.a.SECOND_OF_MINUTE, Long.valueOf(jLongValue8 % 60));
        }
        Map map9 = this.f33241a;
        j$.time.temporal.a aVar10 = j$.time.temporal.a.MINUTE_OF_DAY;
        if (((HashMap) map9).containsKey(aVar10)) {
            long jLongValue9 = ((Long) ((HashMap) this.f33241a).remove(aVar10)).longValue();
            if (this.f33244e != B.LENIENT) {
                aVar10.Y(jLongValue9);
            }
            y(aVar10, j$.time.temporal.a.HOUR_OF_DAY, Long.valueOf(jLongValue9 / 60));
            y(aVar10, j$.time.temporal.a.MINUTE_OF_HOUR, Long.valueOf(jLongValue9 % 60));
        }
        Map map10 = this.f33241a;
        j$.time.temporal.a aVar11 = j$.time.temporal.a.NANO_OF_SECOND;
        if (((HashMap) map10).containsKey(aVar11)) {
            long jLongValue10 = ((Long) ((HashMap) this.f33241a).get(aVar11)).longValue();
            B b12 = this.f33244e;
            B b13 = B.LENIENT;
            if (b12 != b13) {
                aVar11.Y(jLongValue10);
            }
            Map map11 = this.f33241a;
            j$.time.temporal.a aVar12 = j$.time.temporal.a.MICRO_OF_SECOND;
            if (((HashMap) map11).containsKey(aVar12)) {
                long jLongValue11 = ((Long) ((HashMap) this.f33241a).remove(aVar12)).longValue();
                if (this.f33244e != b13) {
                    aVar12.Y(jLongValue11);
                }
                jLongValue10 = (jLongValue10 % 1000) + (jLongValue11 * 1000);
                y(aVar12, aVar11, Long.valueOf(jLongValue10));
            }
            Map map12 = this.f33241a;
            j$.time.temporal.a aVar13 = j$.time.temporal.a.MILLI_OF_SECOND;
            if (((HashMap) map12).containsKey(aVar13)) {
                long jLongValue12 = ((Long) ((HashMap) this.f33241a).remove(aVar13)).longValue();
                if (this.f33244e != b13) {
                    aVar13.Y(jLongValue12);
                }
                y(aVar13, aVar11, Long.valueOf((jLongValue10 % 1000000) + (jLongValue12 * 1000000)));
            }
        }
        Map map13 = this.f33241a;
        j$.time.temporal.a aVar14 = j$.time.temporal.a.HOUR_OF_DAY;
        if (((HashMap) map13).containsKey(aVar14)) {
            Map map14 = this.f33241a;
            j$.time.temporal.a aVar15 = j$.time.temporal.a.MINUTE_OF_HOUR;
            if (((HashMap) map14).containsKey(aVar15)) {
                Map map15 = this.f33241a;
                j$.time.temporal.a aVar16 = j$.time.temporal.a.SECOND_OF_MINUTE;
                if (((HashMap) map15).containsKey(aVar16) && ((HashMap) this.f33241a).containsKey(aVar11)) {
                    r(((Long) ((HashMap) this.f33241a).remove(aVar14)).longValue(), ((Long) ((HashMap) this.f33241a).remove(aVar15)).longValue(), ((Long) ((HashMap) this.f33241a).remove(aVar16)).longValue(), ((Long) ((HashMap) this.f33241a).remove(aVar11)).longValue());
                }
            }
        }
    }

    public final void r(long j, long j2, long j3, long j9) {
        if (this.f33244e == B.LENIENT) {
            long jAddExact = Math.addExact(Math.addExact(Math.addExact(Math.multiplyExact(j, 3600000000000L), Math.multiplyExact(j2, 60000000000L)), Math.multiplyExact(j3, 1000000000L)), j9);
            u(LocalTime.P(Math.floorMod(jAddExact, 86400000000000L)), Period.a(0, 0, (int) Math.floorDiv(jAddExact, 86400000000000L)));
            return;
        }
        j$.time.temporal.a aVar = j$.time.temporal.a.MINUTE_OF_HOUR;
        int iA = aVar.f33369b.a(j2, aVar);
        j$.time.temporal.a aVar2 = j$.time.temporal.a.NANO_OF_SECOND;
        int iA2 = aVar2.f33369b.a(j9, aVar2);
        if (this.f33244e == B.SMART && j == 24 && iA == 0 && j3 == 0 && iA2 == 0) {
            u(LocalTime.MIDNIGHT, Period.a(0, 0, 1));
            return;
        }
        j$.time.temporal.a aVar3 = j$.time.temporal.a.HOUR_OF_DAY;
        int iA3 = aVar3.f33369b.a(j, aVar3);
        j$.time.temporal.a aVar4 = j$.time.temporal.a.SECOND_OF_MINUTE;
        u(LocalTime.of(iA3, iA, aVar4.f33369b.a(j3, aVar4), iA2), Period.f33173d);
    }

    public final void u(LocalTime localTime, Period period) {
        LocalTime localTime2 = this.f33246g;
        if (localTime2 != null) {
            if (!localTime2.equals(localTime)) {
                throw new j$.time.c("Conflict found: Fields resolved to different times: " + this.f33246g + " " + localTime);
            }
            Period period2 = this.f33247h;
            period2.getClass();
            Period period3 = Period.f33173d;
            if (period2 != period3 && period != period3 && !this.f33247h.equals(period)) {
                throw new j$.time.c("Conflict found: Fields resolved to different excess periods: " + this.f33247h + " " + period);
            }
            this.f33247h = period;
            return;
        }
        this.f33246g = localTime;
        this.f33247h = period;
    }

    public final void o(TemporalAccessor temporalAccessor) {
        Iterator it = ((HashMap) this.f33241a).entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            j$.time.temporal.q qVar = (j$.time.temporal.q) entry.getKey();
            if (temporalAccessor.i(qVar)) {
                try {
                    long j = temporalAccessor.j(qVar);
                    long jLongValue = ((Long) entry.getValue()).longValue();
                    if (j != jLongValue) {
                        throw new j$.time.c("Conflict found: Field " + qVar + " " + j + " differs from " + qVar + " " + jLongValue + " derived from " + temporalAccessor);
                    }
                    it.remove();
                } catch (RuntimeException unused) {
                    continue;
                }
            }
        }
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder(64);
        sb2.append(this.f33241a);
        sb2.append(StringUtil.COMMA);
        sb2.append(this.c);
        if (this.f33242b != null) {
            sb2.append(StringUtil.COMMA);
            sb2.append(this.f33242b);
        }
        if (this.f33245f != null || this.f33246g != null) {
            sb2.append(" resolved to ");
            InterfaceC1893b interfaceC1893b = this.f33245f;
            if (interfaceC1893b != null) {
                sb2.append(interfaceC1893b);
                if (this.f33246g != null) {
                    sb2.append('T');
                    sb2.append(this.f33246g);
                }
            } else {
                sb2.append(this.f33246g);
            }
        }
        return sb2.toString();
    }
}
