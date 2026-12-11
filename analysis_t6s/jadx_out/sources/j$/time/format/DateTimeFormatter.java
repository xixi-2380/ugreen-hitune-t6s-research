package j$.time.format;

import com.facebook.hermes.intl.Constants;
import j$.time.LocalTime;
import j$.time.Period;
import j$.time.ZoneId;
import j$.time.ZoneOffset;
import j$.time.chrono.ChronoLocalDateTime;
import j$.time.chrono.ChronoZonedDateTime;
import j$.time.chrono.Chronology;
import j$.time.chrono.InterfaceC1893b;
import j$.time.temporal.TemporalAccessor;
import java.io.IOException;
import java.text.ParsePosition;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import org.apache.commons.codec.language.Soundex;

/* JADX INFO: loaded from: classes2.dex */
public final class DateTimeFormatter {
    public static final DateTimeFormatter ISO_LOCAL_DATE_TIME;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final DateTimeFormatter f33256g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final DateTimeFormatter f33257h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final DateTimeFormatter f33258i;
    public static final DateTimeFormatter j;
    public static final DateTimeFormatter k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final DateTimeFormatter f33259l;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C1903d f33260a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Locale f33261b;
    public final DecimalStyle c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final B f33262d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Chronology f33263e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ZoneId f33264f;

    public static DateTimeFormatter ofPattern(String str) {
        DateTimeFormatterBuilder dateTimeFormatterBuilder = new DateTimeFormatterBuilder();
        dateTimeFormatterBuilder.h(str);
        return dateTimeFormatterBuilder.r(Locale.getDefault(), B.SMART, null);
    }

    public static DateTimeFormatter ofPattern(String str, Locale locale) {
        DateTimeFormatterBuilder dateTimeFormatterBuilder = new DateTimeFormatterBuilder();
        dateTimeFormatterBuilder.h(str);
        return dateTimeFormatterBuilder.r(locale, B.SMART, null);
    }

    static {
        DateTimeFormatterBuilder dateTimeFormatterBuilder = new DateTimeFormatterBuilder();
        j$.time.temporal.a aVar = j$.time.temporal.a.YEAR;
        C c = C.EXCEEDS_PAD;
        dateTimeFormatterBuilder.n(aVar, 4, 10, c);
        dateTimeFormatterBuilder.d(Soundex.SILENT_MARKER);
        j$.time.temporal.a aVar2 = j$.time.temporal.a.MONTH_OF_YEAR;
        dateTimeFormatterBuilder.m(aVar2, 2);
        dateTimeFormatterBuilder.d(Soundex.SILENT_MARKER);
        j$.time.temporal.a aVar3 = j$.time.temporal.a.DAY_OF_MONTH;
        dateTimeFormatterBuilder.m(aVar3, 2);
        B b10 = B.STRICT;
        j$.time.chrono.q qVar = j$.time.chrono.q.f33224d;
        DateTimeFormatter dateTimeFormatterQ = dateTimeFormatterBuilder.q(b10, qVar);
        f33256g = dateTimeFormatterQ;
        DateTimeFormatterBuilder dateTimeFormatterBuilder2 = new DateTimeFormatterBuilder();
        p pVar = p.INSENSITIVE;
        dateTimeFormatterBuilder2.c(pVar);
        dateTimeFormatterBuilder2.a(dateTimeFormatterQ);
        j jVar = j.f33294e;
        dateTimeFormatterBuilder2.c(jVar);
        dateTimeFormatterBuilder2.q(b10, qVar);
        DateTimeFormatterBuilder dateTimeFormatterBuilder3 = new DateTimeFormatterBuilder();
        dateTimeFormatterBuilder3.c(pVar);
        dateTimeFormatterBuilder3.a(dateTimeFormatterQ);
        dateTimeFormatterBuilder3.p();
        dateTimeFormatterBuilder3.c(jVar);
        dateTimeFormatterBuilder3.q(b10, qVar);
        DateTimeFormatterBuilder dateTimeFormatterBuilder4 = new DateTimeFormatterBuilder();
        j$.time.temporal.a aVar4 = j$.time.temporal.a.HOUR_OF_DAY;
        dateTimeFormatterBuilder4.m(aVar4, 2);
        dateTimeFormatterBuilder4.d(':');
        j$.time.temporal.a aVar5 = j$.time.temporal.a.MINUTE_OF_HOUR;
        dateTimeFormatterBuilder4.m(aVar5, 2);
        dateTimeFormatterBuilder4.p();
        dateTimeFormatterBuilder4.d(':');
        j$.time.temporal.a aVar6 = j$.time.temporal.a.SECOND_OF_MINUTE;
        dateTimeFormatterBuilder4.m(aVar6, 2);
        dateTimeFormatterBuilder4.p();
        dateTimeFormatterBuilder4.b(j$.time.temporal.a.NANO_OF_SECOND, 0, 9, true);
        DateTimeFormatter dateTimeFormatterQ2 = dateTimeFormatterBuilder4.q(b10, null);
        f33257h = dateTimeFormatterQ2;
        DateTimeFormatterBuilder dateTimeFormatterBuilder5 = new DateTimeFormatterBuilder();
        dateTimeFormatterBuilder5.c(pVar);
        dateTimeFormatterBuilder5.a(dateTimeFormatterQ2);
        dateTimeFormatterBuilder5.c(jVar);
        f33258i = dateTimeFormatterBuilder5.q(b10, null);
        DateTimeFormatterBuilder dateTimeFormatterBuilder6 = new DateTimeFormatterBuilder();
        dateTimeFormatterBuilder6.c(pVar);
        dateTimeFormatterBuilder6.a(dateTimeFormatterQ2);
        dateTimeFormatterBuilder6.p();
        dateTimeFormatterBuilder6.c(jVar);
        dateTimeFormatterBuilder6.q(b10, null);
        DateTimeFormatterBuilder dateTimeFormatterBuilder7 = new DateTimeFormatterBuilder();
        dateTimeFormatterBuilder7.c(pVar);
        dateTimeFormatterBuilder7.a(dateTimeFormatterQ);
        dateTimeFormatterBuilder7.d('T');
        dateTimeFormatterBuilder7.a(dateTimeFormatterQ2);
        DateTimeFormatter dateTimeFormatterQ3 = dateTimeFormatterBuilder7.q(b10, qVar);
        ISO_LOCAL_DATE_TIME = dateTimeFormatterQ3;
        DateTimeFormatterBuilder dateTimeFormatterBuilder8 = new DateTimeFormatterBuilder();
        dateTimeFormatterBuilder8.c(pVar);
        dateTimeFormatterBuilder8.a(dateTimeFormatterQ3);
        p pVar2 = p.LENIENT;
        dateTimeFormatterBuilder8.c(pVar2);
        dateTimeFormatterBuilder8.c(jVar);
        p pVar3 = p.STRICT;
        dateTimeFormatterBuilder8.c(pVar3);
        DateTimeFormatter dateTimeFormatterQ4 = dateTimeFormatterBuilder8.q(b10, qVar);
        j = dateTimeFormatterQ4;
        DateTimeFormatterBuilder dateTimeFormatterBuilder9 = new DateTimeFormatterBuilder();
        dateTimeFormatterBuilder9.a(dateTimeFormatterQ4);
        dateTimeFormatterBuilder9.p();
        dateTimeFormatterBuilder9.d('[');
        p pVar4 = p.SENSITIVE;
        dateTimeFormatterBuilder9.c(pVar4);
        j$.time.f fVar = DateTimeFormatterBuilder.f33265h;
        dateTimeFormatterBuilder9.c(new s(fVar, "ZoneRegionId()"));
        dateTimeFormatterBuilder9.d(']');
        k = dateTimeFormatterBuilder9.q(b10, qVar);
        DateTimeFormatterBuilder dateTimeFormatterBuilder10 = new DateTimeFormatterBuilder();
        dateTimeFormatterBuilder10.a(dateTimeFormatterQ3);
        dateTimeFormatterBuilder10.p();
        dateTimeFormatterBuilder10.c(jVar);
        dateTimeFormatterBuilder10.p();
        dateTimeFormatterBuilder10.d('[');
        dateTimeFormatterBuilder10.c(pVar4);
        dateTimeFormatterBuilder10.c(new s(fVar, "ZoneRegionId()"));
        dateTimeFormatterBuilder10.d(']');
        dateTimeFormatterBuilder10.q(b10, qVar);
        DateTimeFormatterBuilder dateTimeFormatterBuilder11 = new DateTimeFormatterBuilder();
        dateTimeFormatterBuilder11.c(pVar);
        dateTimeFormatterBuilder11.n(aVar, 4, 10, c);
        dateTimeFormatterBuilder11.d(Soundex.SILENT_MARKER);
        dateTimeFormatterBuilder11.m(j$.time.temporal.a.DAY_OF_YEAR, 3);
        dateTimeFormatterBuilder11.p();
        dateTimeFormatterBuilder11.c(jVar);
        dateTimeFormatterBuilder11.q(b10, qVar);
        DateTimeFormatterBuilder dateTimeFormatterBuilder12 = new DateTimeFormatterBuilder();
        dateTimeFormatterBuilder12.c(pVar);
        dateTimeFormatterBuilder12.n(j$.time.temporal.j.c, 4, 10, c);
        dateTimeFormatterBuilder12.e("-W");
        dateTimeFormatterBuilder12.m(j$.time.temporal.j.f33378b, 2);
        dateTimeFormatterBuilder12.d(Soundex.SILENT_MARKER);
        j$.time.temporal.a aVar7 = j$.time.temporal.a.DAY_OF_WEEK;
        dateTimeFormatterBuilder12.m(aVar7, 1);
        dateTimeFormatterBuilder12.p();
        dateTimeFormatterBuilder12.c(jVar);
        dateTimeFormatterBuilder12.q(b10, qVar);
        DateTimeFormatterBuilder dateTimeFormatterBuilder13 = new DateTimeFormatterBuilder();
        dateTimeFormatterBuilder13.c(pVar);
        dateTimeFormatterBuilder13.c(new g());
        f33259l = dateTimeFormatterBuilder13.q(b10, null);
        DateTimeFormatterBuilder dateTimeFormatterBuilder14 = new DateTimeFormatterBuilder();
        dateTimeFormatterBuilder14.c(pVar);
        dateTimeFormatterBuilder14.m(aVar, 4);
        dateTimeFormatterBuilder14.m(aVar2, 2);
        dateTimeFormatterBuilder14.m(aVar3, 2);
        dateTimeFormatterBuilder14.p();
        dateTimeFormatterBuilder14.c(pVar2);
        dateTimeFormatterBuilder14.g("+HHMMss", "Z");
        dateTimeFormatterBuilder14.c(pVar3);
        dateTimeFormatterBuilder14.q(b10, qVar);
        HashMap map = new HashMap();
        map.put(1L, "Mon");
        map.put(2L, "Tue");
        map.put(3L, "Wed");
        map.put(4L, "Thu");
        map.put(5L, "Fri");
        map.put(6L, "Sat");
        map.put(7L, "Sun");
        HashMap map2 = new HashMap();
        map2.put(1L, "Jan");
        map2.put(2L, "Feb");
        map2.put(3L, "Mar");
        map2.put(4L, "Apr");
        map2.put(5L, "May");
        map2.put(6L, "Jun");
        map2.put(7L, "Jul");
        map2.put(8L, "Aug");
        map2.put(9L, "Sep");
        map2.put(10L, "Oct");
        map2.put(11L, "Nov");
        map2.put(12L, "Dec");
        DateTimeFormatterBuilder dateTimeFormatterBuilder15 = new DateTimeFormatterBuilder();
        dateTimeFormatterBuilder15.c(pVar);
        dateTimeFormatterBuilder15.c(pVar2);
        dateTimeFormatterBuilder15.p();
        dateTimeFormatterBuilder15.i(aVar7, map);
        dateTimeFormatterBuilder15.e(", ");
        dateTimeFormatterBuilder15.o();
        dateTimeFormatterBuilder15.n(aVar3, 1, 2, C.NOT_NEGATIVE);
        dateTimeFormatterBuilder15.d(' ');
        dateTimeFormatterBuilder15.i(aVar2, map2);
        dateTimeFormatterBuilder15.d(' ');
        dateTimeFormatterBuilder15.m(aVar, 4);
        dateTimeFormatterBuilder15.d(' ');
        dateTimeFormatterBuilder15.m(aVar4, 2);
        dateTimeFormatterBuilder15.d(':');
        dateTimeFormatterBuilder15.m(aVar5, 2);
        dateTimeFormatterBuilder15.p();
        dateTimeFormatterBuilder15.d(':');
        dateTimeFormatterBuilder15.m(aVar6, 2);
        dateTimeFormatterBuilder15.o();
        dateTimeFormatterBuilder15.d(' ');
        dateTimeFormatterBuilder15.g("+HHMM", "GMT");
        dateTimeFormatterBuilder15.q(B.SMART, qVar);
    }

    public DateTimeFormatter(C1903d c1903d, Locale locale, DecimalStyle decimalStyle, B b10, Chronology chronology, ZoneId zoneId) {
        Objects.requireNonNull(c1903d, "printerParser");
        this.f33260a = c1903d;
        Objects.requireNonNull(locale, Constants.LOCALE);
        this.f33261b = locale;
        Objects.requireNonNull(decimalStyle, "decimalStyle");
        this.c = decimalStyle;
        Objects.requireNonNull(b10, "resolverStyle");
        this.f33262d = b10;
        this.f33263e = chronology;
        this.f33264f = zoneId;
    }

    public DateTimeFormatter withDecimalStyle(DecimalStyle decimalStyle) {
        if (this.c.equals(decimalStyle)) {
            return this;
        }
        return new DateTimeFormatter(this.f33260a, this.f33261b, decimalStyle, this.f33262d, this.f33263e, this.f33264f);
    }

    public DateTimeFormatter withZone(ZoneId zoneId) {
        if (Objects.equals(this.f33264f, zoneId)) {
            return this;
        }
        return new DateTimeFormatter(this.f33260a, this.f33261b, this.c, this.f33262d, this.f33263e, zoneId);
    }

    public String format(TemporalAccessor temporalAccessor) {
        StringBuilder sb2 = new StringBuilder(32);
        C1903d c1903d = this.f33260a;
        Objects.requireNonNull(temporalAccessor, "temporal");
        try {
            c1903d.r(new w(temporalAccessor, this), sb2);
            return sb2.toString();
        } catch (IOException e10) {
            throw new j$.time.c(e10.getMessage(), e10);
        }
    }

    public final Object a(CharSequence charSequence, j$.time.f fVar) {
        String string;
        Objects.requireNonNull(charSequence, "text");
        try {
            return b(charSequence).d(fVar);
        } catch (DateTimeParseException e10) {
            throw e10;
        } catch (RuntimeException e11) {
            if (charSequence.length() > 64) {
                string = charSequence.subSequence(0, 64).toString() + "...";
            } else {
                string = charSequence.toString();
            }
            throw new DateTimeParseException("Text '" + string + "' could not be parsed: " + e11.getMessage(), charSequence, e11);
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0296  */
    /* JADX WARN: Code duplicated, block: B:132:0x032d  */
    /* JADX WARN: Code duplicated, block: B:134:0x0339  */
    /* JADX WARN: Code duplicated, block: B:135:0x0366  */
    /* JADX WARN: Code duplicated, block: B:169:0x02a6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:170:0x02ae A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:172:0x0290 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:173:0x0290 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:93:0x0270  */
    public final A b(CharSequence charSequence) {
        String string;
        long j2;
        long j3;
        j$.time.temporal.q qVar;
        j$.time.temporal.a aVar;
        Map map;
        j$.time.temporal.a aVar2;
        j$.time.temporal.q qVar2;
        int i3 = 0;
        ParsePosition parsePosition = new ParsePosition(0);
        Objects.requireNonNull(charSequence, "text");
        u uVar = new u(this);
        int iZ = this.f33260a.z(uVar, charSequence, parsePosition.getIndex());
        if (iZ < 0) {
            parsePosition.setErrorIndex(~iZ);
            uVar = null;
        } else {
            parsePosition.setIndex(iZ);
        }
        if (uVar != null) {
            DateTimeFormatter dateTimeFormatter = uVar.f33324a;
            if (parsePosition.getErrorIndex() < 0 && parsePosition.getIndex() >= charSequence.length()) {
                A aC = uVar.c();
                Chronology chronology = uVar.c().c;
                if (chronology == null && (chronology = dateTimeFormatter.f33263e) == null) {
                    chronology = j$.time.chrono.q.f33224d;
                }
                aC.c = chronology;
                ZoneId zoneId = aC.f33242b;
                if (zoneId == null) {
                    zoneId = dateTimeFormatter.f33264f;
                }
                aC.f33242b = zoneId;
                aC.f33244e = this.f33262d;
                aC.p();
                aC.x(aC.c.S(aC.f33241a, aC.f33244e));
                aC.t();
                if (((HashMap) aC.f33241a).size() > 0) {
                    loop0: while (i3 < 50) {
                        Iterator it = ((HashMap) aC.f33241a).entrySet().iterator();
                        do {
                            if (!it.hasNext()) {
                                break loop0;
                            }
                            qVar2 = (j$.time.temporal.q) ((Map.Entry) it.next()).getKey();
                            TemporalAccessor temporalAccessorF = qVar2.F(aC.f33241a, aC, aC.f33244e);
                            if (temporalAccessorF != null) {
                                if (temporalAccessorF instanceof ChronoZonedDateTime) {
                                    ChronoZonedDateTime chronoZonedDateTime = (ChronoZonedDateTime) temporalAccessorF;
                                    ZoneId zoneId2 = aC.f33242b;
                                    if (zoneId2 == null) {
                                        aC.f33242b = chronoZonedDateTime.J();
                                    } else if (!zoneId2.equals(chronoZonedDateTime.J())) {
                                        throw new j$.time.c("ChronoZonedDateTime must use the effective parsed zone: " + aC.f33242b);
                                    }
                                    temporalAccessorF = chronoZonedDateTime.v();
                                }
                                if (temporalAccessorF instanceof ChronoLocalDateTime) {
                                    ChronoLocalDateTime chronoLocalDateTime = (ChronoLocalDateTime) temporalAccessorF;
                                    aC.u(chronoLocalDateTime.toLocalTime(), Period.f33173d);
                                    aC.x(chronoLocalDateTime.m());
                                    break;
                                }
                                if (temporalAccessorF instanceof InterfaceC1893b) {
                                    aC.x((InterfaceC1893b) temporalAccessorF);
                                    break;
                                }
                                if (temporalAccessorF instanceof LocalTime) {
                                    aC.u((LocalTime) temporalAccessorF, Period.f33173d);
                                    break;
                                }
                                throw new j$.time.c("Method resolve() can only return ChronoZonedDateTime, ChronoLocalDateTime, ChronoLocalDate or LocalTime");
                            }
                        } while (((HashMap) aC.f33241a).containsKey(qVar2));
                        i3++;
                    }
                    if (i3 == 50) {
                        throw new j$.time.c("One of the parsed fields has an incorrectly implemented resolve method");
                    }
                    if (i3 > 0) {
                        aC.p();
                        aC.x(aC.c.S(aC.f33241a, aC.f33244e));
                        aC.t();
                    }
                }
                if (aC.f33246g == null) {
                    Map map2 = aC.f33241a;
                    j$.time.temporal.a aVar3 = j$.time.temporal.a.MILLI_OF_SECOND;
                    if (((HashMap) map2).containsKey(aVar3)) {
                        long jLongValue = ((Long) ((HashMap) aC.f33241a).remove(aVar3)).longValue();
                        Map map3 = aC.f33241a;
                        j$.time.temporal.a aVar4 = j$.time.temporal.a.MICRO_OF_SECOND;
                        if (((HashMap) map3).containsKey(aVar4)) {
                            long jLongValue2 = (((Long) ((HashMap) aC.f33241a).get(aVar4)).longValue() % 1000) + (jLongValue * 1000);
                            aC.y(aVar3, aVar4, Long.valueOf(jLongValue2));
                            ((HashMap) aC.f33241a).remove(aVar4);
                            ((HashMap) aC.f33241a).put(j$.time.temporal.a.NANO_OF_SECOND, Long.valueOf(jLongValue2 * 1000));
                        } else {
                            ((HashMap) aC.f33241a).put(j$.time.temporal.a.NANO_OF_SECOND, Long.valueOf(jLongValue * 1000000));
                        }
                    } else {
                        Map map4 = aC.f33241a;
                        j$.time.temporal.a aVar5 = j$.time.temporal.a.MICRO_OF_SECOND;
                        if (((HashMap) map4).containsKey(aVar5)) {
                            ((HashMap) aC.f33241a).put(j$.time.temporal.a.NANO_OF_SECOND, Long.valueOf(((Long) ((HashMap) aC.f33241a).remove(aVar5)).longValue() * 1000));
                        }
                    }
                    Map map5 = aC.f33241a;
                    j$.time.temporal.a aVar6 = j$.time.temporal.a.HOUR_OF_DAY;
                    Long l3 = (Long) ((HashMap) map5).get(aVar6);
                    if (l3 != null) {
                        Map map6 = aC.f33241a;
                        j$.time.temporal.a aVar7 = j$.time.temporal.a.MINUTE_OF_HOUR;
                        Long l10 = (Long) ((HashMap) map6).get(aVar7);
                        Map map7 = aC.f33241a;
                        j$.time.temporal.a aVar8 = j$.time.temporal.a.SECOND_OF_MINUTE;
                        Long l11 = (Long) ((HashMap) map7).get(aVar8);
                        Map map8 = aC.f33241a;
                        j$.time.temporal.a aVar9 = j$.time.temporal.a.NANO_OF_SECOND;
                        Long l12 = (Long) ((HashMap) map8).get(aVar9);
                        if ((l10 != null || (l11 == null && l12 == null)) && (l10 == null || l11 != null || l12 == null)) {
                            j2 = 1000000;
                            j3 = 1000;
                            aC.r(l3.longValue(), l10 != null ? l10.longValue() : 0L, l11 != null ? l11.longValue() : 0L, l12 != null ? l12.longValue() : 0L);
                            ((HashMap) aC.f33241a).remove(aVar6);
                            ((HashMap) aC.f33241a).remove(aVar7);
                            ((HashMap) aC.f33241a).remove(aVar8);
                            ((HashMap) aC.f33241a).remove(aVar9);
                        } else {
                            j2 = 1000000;
                            j3 = 1000;
                        }
                    } else {
                        j2 = 1000000;
                        j3 = 1000;
                    }
                    if (aC.f33244e != B.LENIENT && ((HashMap) aC.f33241a).size() > 0) {
                        for (Map.Entry entry : ((HashMap) aC.f33241a).entrySet()) {
                            qVar = (j$.time.temporal.q) entry.getKey();
                            if (qVar instanceof j$.time.temporal.a) {
                                aVar = (j$.time.temporal.a) qVar;
                                if (aVar.Z()) {
                                    aVar.Y(((Long) entry.getValue()).longValue());
                                }
                            }
                        }
                    }
                } else {
                    j2 = 1000000;
                    j3 = 1000;
                    if (aC.f33244e != B.LENIENT) {
                        while (r1.hasNext()) {
                            qVar = (j$.time.temporal.q) entry.getKey();
                            if (qVar instanceof j$.time.temporal.a) {
                                aVar = (j$.time.temporal.a) qVar;
                                if (aVar.Z()) {
                                    aVar.Y(((Long) entry.getValue()).longValue());
                                }
                            }
                        }
                    }
                }
                InterfaceC1893b interfaceC1893b = aC.f33245f;
                if (interfaceC1893b != null) {
                    aC.o(interfaceC1893b);
                }
                LocalTime localTime = aC.f33246g;
                if (localTime != null) {
                    aC.o(localTime);
                    if (aC.f33245f != null && ((HashMap) aC.f33241a).size() > 0) {
                        aC.o(aC.f33245f.L(aC.f33246g));
                    }
                }
                if (aC.f33245f != null && aC.f33246g != null) {
                    Period period = aC.f33247h;
                    period.getClass();
                    Period period2 = Period.f33173d;
                    if (period != period2) {
                        aC.f33245f = aC.f33245f.R(aC.f33247h);
                        aC.f33247h = period2;
                    }
                }
                if (aC.f33246g == null) {
                    if (((HashMap) aC.f33241a).containsKey(j$.time.temporal.a.INSTANT_SECONDS)) {
                        map = aC.f33241a;
                        aVar2 = j$.time.temporal.a.NANO_OF_SECOND;
                        if (((HashMap) map).containsKey(aVar2)) {
                            long jLongValue3 = ((Long) ((HashMap) aC.f33241a).get(aVar2)).longValue();
                            ((HashMap) aC.f33241a).put(j$.time.temporal.a.MICRO_OF_SECOND, Long.valueOf(jLongValue3 / j3));
                            ((HashMap) aC.f33241a).put(j$.time.temporal.a.MILLI_OF_SECOND, Long.valueOf(jLongValue3 / j2));
                        } else {
                            ((HashMap) aC.f33241a).put(aVar2, 0L);
                            ((HashMap) aC.f33241a).put(j$.time.temporal.a.MICRO_OF_SECOND, 0L);
                            ((HashMap) aC.f33241a).put(j$.time.temporal.a.MILLI_OF_SECOND, 0L);
                        }
                    } else if (((HashMap) aC.f33241a).containsKey(j$.time.temporal.a.SECOND_OF_DAY)) {
                        map = aC.f33241a;
                        aVar2 = j$.time.temporal.a.NANO_OF_SECOND;
                        if (((HashMap) map).containsKey(aVar2)) {
                            long jLongValue4 = ((Long) ((HashMap) aC.f33241a).get(aVar2)).longValue();
                            ((HashMap) aC.f33241a).put(j$.time.temporal.a.MICRO_OF_SECOND, Long.valueOf(jLongValue4 / j3));
                            ((HashMap) aC.f33241a).put(j$.time.temporal.a.MILLI_OF_SECOND, Long.valueOf(jLongValue4 / j2));
                        } else {
                            ((HashMap) aC.f33241a).put(aVar2, 0L);
                            ((HashMap) aC.f33241a).put(j$.time.temporal.a.MICRO_OF_SECOND, 0L);
                            ((HashMap) aC.f33241a).put(j$.time.temporal.a.MILLI_OF_SECOND, 0L);
                        }
                    } else if (((HashMap) aC.f33241a).containsKey(j$.time.temporal.a.SECOND_OF_MINUTE)) {
                        map = aC.f33241a;
                        aVar2 = j$.time.temporal.a.NANO_OF_SECOND;
                        if (((HashMap) map).containsKey(aVar2)) {
                            long jLongValue5 = ((Long) ((HashMap) aC.f33241a).get(aVar2)).longValue();
                            ((HashMap) aC.f33241a).put(j$.time.temporal.a.MICRO_OF_SECOND, Long.valueOf(jLongValue5 / j3));
                            ((HashMap) aC.f33241a).put(j$.time.temporal.a.MILLI_OF_SECOND, Long.valueOf(jLongValue5 / j2));
                        } else {
                            ((HashMap) aC.f33241a).put(aVar2, 0L);
                            ((HashMap) aC.f33241a).put(j$.time.temporal.a.MICRO_OF_SECOND, 0L);
                            ((HashMap) aC.f33241a).put(j$.time.temporal.a.MILLI_OF_SECOND, 0L);
                        }
                    }
                }
                if (aC.f33245f != null && aC.f33246g != null) {
                    Long l13 = (Long) ((HashMap) aC.f33241a).get(j$.time.temporal.a.OFFSET_SECONDS);
                    if (l13 != null) {
                        ((HashMap) aC.f33241a).put(j$.time.temporal.a.INSTANT_SECONDS, Long.valueOf(aC.f33245f.L(aC.f33246g).E(ZoneOffset.b0(l13.intValue())).toEpochSecond()));
                        return aC;
                    }
                    if (aC.f33242b != null) {
                        ((HashMap) aC.f33241a).put(j$.time.temporal.a.INSTANT_SECONDS, Long.valueOf(aC.f33245f.L(aC.f33246g).E(aC.f33242b).toEpochSecond()));
                    }
                }
                return aC;
            }
        }
        if (charSequence.length() > 64) {
            string = charSequence.subSequence(0, 64).toString() + "...";
        } else {
            string = charSequence.toString();
        }
        if (parsePosition.getErrorIndex() >= 0) {
            String str = "Text '" + string + "' could not be parsed at index " + parsePosition.getErrorIndex();
            parsePosition.getErrorIndex();
            throw new DateTimeParseException(str, charSequence);
        }
        String str2 = "Text '" + string + "' could not be parsed, unparsed text found at index " + parsePosition.getIndex();
        parsePosition.getIndex();
        throw new DateTimeParseException(str2, charSequence);
    }

    public final String toString() {
        String string = this.f33260a.toString();
        return string.startsWith("[") ? string : string.substring(1, string.length() - 1);
    }
}
