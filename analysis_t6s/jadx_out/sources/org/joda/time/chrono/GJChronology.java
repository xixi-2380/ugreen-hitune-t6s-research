package org.joda.time.chrono;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import org.joda.time.DateTimeZone;
import org.joda.time.IllegalFieldValueException;
import org.joda.time.Instant;
import org.joda.time.LocalDate;
import org.joda.time.field.DecoratedDurationField;
import org.joda.time.format.v;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class GJChronology extends AssembledChronology {
    static final Instant DEFAULT_CUTOVER = new Instant(-12219292800000L);
    private static final Map<DateTimeZone, ArrayList<GJChronology>> cCache = new HashMap();
    private static final long serialVersionUID = -2545574827706931671L;
    private Instant iCutoverInstant;
    private long iCutoverMillis;
    private long iGapDuration;
    private GregorianChronology iGregorianChronology;
    private JulianChronology iJulianChronology;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class LinkedDurationField extends DecoratedDurationField {
        private static final long serialVersionUID = 4097975388007713084L;
        private final h iField;

        public LinkedDurationField(org.joda.time.d dVar, h hVar) {
            super(dVar, dVar.getType());
            this.iField = hVar;
        }

        @Override // org.joda.time.field.DecoratedDurationField, org.joda.time.d
        public long add(long j, int i3) {
            return this.iField.add(j, i3);
        }

        @Override // org.joda.time.field.BaseDurationField, org.joda.time.d
        public int getDifference(long j, long j2) {
            return this.iField.getDifference(j, j2);
        }

        @Override // org.joda.time.field.DecoratedDurationField, org.joda.time.d
        public long getDifferenceAsLong(long j, long j2) {
            return this.iField.getDifferenceAsLong(j, j2);
        }

        @Override // org.joda.time.field.DecoratedDurationField, org.joda.time.d
        public long add(long j, long j2) {
            return this.iField.add(j, j2);
        }
    }

    private GJChronology(JulianChronology julianChronology, GregorianChronology gregorianChronology, Instant instant) {
        super(null, new Object[]{julianChronology, gregorianChronology, instant});
    }

    private static long convertByWeekyear(long j, org.joda.time.a aVar, org.joda.time.a aVar2) {
        return aVar2.millisOfDay().set(aVar2.dayOfWeek().set(aVar2.weekOfWeekyear().set(aVar2.weekyear().set(0L, aVar.weekyear().get(j)), aVar.weekOfWeekyear().get(j)), aVar.dayOfWeek().get(j)), aVar.millisOfDay().get(j));
    }

    private static long convertByYear(long j, org.joda.time.a aVar, org.joda.time.a aVar2) {
        return aVar2.getDateTimeMillis(aVar.year().get(j), aVar.monthOfYear().get(j), aVar.dayOfMonth().get(j), aVar.millisOfDay().get(j));
    }

    public static GJChronology getInstance() {
        return getInstance(DateTimeZone.getDefault(), DEFAULT_CUTOVER, 4);
    }

    public static GJChronology getInstanceUTC() {
        return getInstance(DateTimeZone.UTC, DEFAULT_CUTOVER, 4);
    }

    private Object readResolve() {
        return getInstance(getZone(), this.iCutoverInstant, getMinimumDaysInFirstWeek());
    }

    @Override // org.joda.time.chrono.AssembledChronology
    public void assemble(a aVar) {
        Object[] objArr = (Object[]) getParam();
        JulianChronology julianChronology = (JulianChronology) objArr[0];
        GregorianChronology gregorianChronology = (GregorianChronology) objArr[1];
        Instant instant = (Instant) objArr[2];
        this.iCutoverMillis = instant.getMillis();
        this.iJulianChronology = julianChronology;
        this.iGregorianChronology = gregorianChronology;
        this.iCutoverInstant = instant;
        if (getBase() != null) {
            return;
        }
        if (julianChronology.getMinimumDaysInFirstWeek() != gregorianChronology.getMinimumDaysInFirstWeek()) {
            throw new IllegalArgumentException();
        }
        long j = this.iCutoverMillis;
        this.iGapDuration = j - julianToGregorianByYear(j);
        aVar.a(gregorianChronology);
        if (gregorianChronology.millisOfDay().get(this.iCutoverMillis) == 0) {
            aVar.f36722m = new g(this, julianChronology.millisOfSecond(), aVar.f36722m, this.iCutoverMillis, false);
            aVar.f36723n = new g(this, julianChronology.millisOfDay(), aVar.f36723n, this.iCutoverMillis, false);
            aVar.f36724o = new g(this, julianChronology.secondOfMinute(), aVar.f36724o, this.iCutoverMillis, false);
            aVar.f36725p = new g(this, julianChronology.secondOfDay(), aVar.f36725p, this.iCutoverMillis, false);
            aVar.f36726q = new g(this, julianChronology.minuteOfHour(), aVar.f36726q, this.iCutoverMillis, false);
            aVar.f36727r = new g(this, julianChronology.minuteOfDay(), aVar.f36727r, this.iCutoverMillis, false);
            aVar.f36728s = new g(this, julianChronology.hourOfDay(), aVar.f36728s, this.iCutoverMillis, false);
            aVar.f36730u = new g(this, julianChronology.hourOfHalfday(), aVar.f36730u, this.iCutoverMillis, false);
            aVar.f36729t = new g(this, julianChronology.clockhourOfDay(), aVar.f36729t, this.iCutoverMillis, false);
            aVar.f36731v = new g(this, julianChronology.clockhourOfHalfday(), aVar.f36731v, this.iCutoverMillis, false);
            aVar.w = new g(this, julianChronology.halfdayOfDay(), aVar.w, this.iCutoverMillis, false);
        }
        aVar.f36712I = new g(this, julianChronology.era(), aVar.f36712I, this.iCutoverMillis, false);
        aVar.f36733z = new g(this, julianChronology.dayOfYear(), aVar.f36733z, gregorianChronology.year().roundCeiling(this.iCutoverMillis), false);
        aVar.f36704A = new g(this, julianChronology.weekOfWeekyear(), aVar.f36704A, gregorianChronology.weekyear().roundCeiling(this.iCutoverMillis), true);
        h hVar = new h(this, julianChronology.year(), aVar.f36708E, this.iCutoverMillis);
        aVar.f36708E = hVar;
        aVar.j = hVar.f36746f;
        aVar.f36709F = new h(this, julianChronology.yearOfEra(), aVar.f36709F, aVar.j, this.iCutoverMillis, false);
        aVar.f36710G = new h(this, julianChronology.yearOfCentury(), aVar.f36710G, aVar.j, this.iCutoverMillis, false);
        h hVar2 = new h(this, julianChronology.centuryOfEra(), aVar.f36711H, this.iCutoverMillis);
        aVar.f36711H = hVar2;
        aVar.k = hVar2.f36746f;
        h hVar3 = new h(this, julianChronology.monthOfYear(), aVar.f36707D, this.iCutoverMillis);
        aVar.f36707D = hVar3;
        aVar.f36720i = hVar3.f36746f;
        aVar.f36705B = new h(this, julianChronology.weekyear(), aVar.f36705B, null, this.iCutoverMillis, true);
        aVar.f36706C = new h(this, julianChronology.weekyearOfCentury(), aVar.f36706C, aVar.f36719h, this.iCutoverMillis, false);
        aVar.f36719h = aVar.f36705B.getDurationField();
        g gVar = new g(this, julianChronology.dayOfMonth(), aVar.f36732y, this.iCutoverMillis, false);
        gVar.f36747g = aVar.f36720i;
        aVar.f36732y = gVar;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof GJChronology) {
            GJChronology gJChronology = (GJChronology) obj;
            if (this.iCutoverMillis == gJChronology.iCutoverMillis && getMinimumDaysInFirstWeek() == gJChronology.getMinimumDaysInFirstWeek() && getZone().equals(gJChronology.getZone())) {
                return true;
            }
        }
        return false;
    }

    @Override // org.joda.time.chrono.AssembledChronology, org.joda.time.chrono.BaseChronology, org.joda.time.a
    public long getDateTimeMillis(int i3, int i10, int i11, int i12) throws IllegalArgumentException {
        org.joda.time.a base = getBase();
        if (base != null) {
            return base.getDateTimeMillis(i3, i10, i11, i12);
        }
        long dateTimeMillis = this.iGregorianChronology.getDateTimeMillis(i3, i10, i11, i12);
        if (dateTimeMillis >= this.iCutoverMillis) {
            return dateTimeMillis;
        }
        long dateTimeMillis2 = this.iJulianChronology.getDateTimeMillis(i3, i10, i11, i12);
        if (dateTimeMillis2 < this.iCutoverMillis) {
            return dateTimeMillis2;
        }
        throw new IllegalArgumentException("Specified date does not exist");
    }

    public Instant getGregorianCutover() {
        return this.iCutoverInstant;
    }

    public int getMinimumDaysInFirstWeek() {
        return this.iGregorianChronology.getMinimumDaysInFirstWeek();
    }

    @Override // org.joda.time.chrono.AssembledChronology, org.joda.time.chrono.BaseChronology, org.joda.time.a
    public DateTimeZone getZone() {
        org.joda.time.a base = getBase();
        return base != null ? base.getZone() : DateTimeZone.UTC;
    }

    public long gregorianToJulianByWeekyear(long j) {
        return convertByWeekyear(j, this.iGregorianChronology, this.iJulianChronology);
    }

    public long gregorianToJulianByYear(long j) {
        return convertByYear(j, this.iGregorianChronology, this.iJulianChronology);
    }

    public int hashCode() {
        return this.iCutoverInstant.hashCode() + getMinimumDaysInFirstWeek() + getZone().hashCode() + 25025;
    }

    public long julianToGregorianByWeekyear(long j) {
        return convertByWeekyear(j, this.iJulianChronology, this.iGregorianChronology);
    }

    public long julianToGregorianByYear(long j) {
        return convertByYear(j, this.iJulianChronology, this.iGregorianChronology);
    }

    @Override // org.joda.time.chrono.BaseChronology, org.joda.time.a
    public String toString() {
        StringBuffer stringBuffer = new StringBuffer(60);
        stringBuffer.append("GJChronology[");
        stringBuffer.append(getZone().getID());
        if (this.iCutoverMillis != DEFAULT_CUTOVER.getMillis()) {
            stringBuffer.append(",cutover=");
            (withUTC().dayOfYear().remainder(this.iCutoverMillis) == 0 ? v.f36881o : v.f36842E).h(withUTC()).f(stringBuffer, this.iCutoverMillis, null);
        }
        if (getMinimumDaysInFirstWeek() != 4) {
            stringBuffer.append(",mdfw=");
            stringBuffer.append(getMinimumDaysInFirstWeek());
        }
        stringBuffer.append(']');
        return stringBuffer.toString();
    }

    @Override // org.joda.time.chrono.BaseChronology, org.joda.time.a
    public org.joda.time.a withUTC() {
        return withZone(DateTimeZone.UTC);
    }

    @Override // org.joda.time.chrono.BaseChronology, org.joda.time.a
    public org.joda.time.a withZone(DateTimeZone dateTimeZone) {
        if (dateTimeZone == null) {
            dateTimeZone = DateTimeZone.getDefault();
        }
        return dateTimeZone == getZone() ? this : getInstance(dateTimeZone, this.iCutoverInstant, getMinimumDaysInFirstWeek());
    }

    private GJChronology(org.joda.time.a aVar, JulianChronology julianChronology, GregorianChronology gregorianChronology, Instant instant) {
        super(aVar, new Object[]{julianChronology, gregorianChronology, instant});
    }

    public static GJChronology getInstance(DateTimeZone dateTimeZone) {
        return getInstance(dateTimeZone, DEFAULT_CUTOVER, 4);
    }

    public static GJChronology getInstance(DateTimeZone dateTimeZone, org.joda.time.g gVar) {
        return getInstance(dateTimeZone, gVar, 4);
    }

    public static synchronized GJChronology getInstance(DateTimeZone dateTimeZone, org.joda.time.g gVar, int i3) {
        Instant instant;
        GJChronology gJChronology;
        try {
            Map map = org.joda.time.c.f36703a;
            if (dateTimeZone == null) {
                dateTimeZone = DateTimeZone.getDefault();
            }
            if (gVar == null) {
                instant = DEFAULT_CUTOVER;
            } else {
                instant = gVar.toInstant();
                if (new LocalDate(instant.getMillis(), GregorianChronology.getInstance(dateTimeZone)).getYear() <= 0) {
                    throw new IllegalArgumentException("Cutover too early. Must be on or after 0001-01-01.");
                }
            }
            Map<DateTimeZone, ArrayList<GJChronology>> map2 = cCache;
            synchronized (map2) {
                try {
                    ArrayList<GJChronology> arrayList = map2.get(dateTimeZone);
                    if (arrayList == null) {
                        arrayList = new ArrayList<>(2);
                        map2.put(dateTimeZone, arrayList);
                    } else {
                        int size = arrayList.size();
                        while (true) {
                            size--;
                            if (size < 0) {
                                break;
                            }
                            GJChronology gJChronology2 = arrayList.get(size);
                            if (i3 == gJChronology2.getMinimumDaysInFirstWeek() && instant.equals(gJChronology2.getGregorianCutover())) {
                                return gJChronology2;
                            }
                        }
                    }
                    DateTimeZone dateTimeZone2 = DateTimeZone.UTC;
                    if (dateTimeZone == dateTimeZone2) {
                        gJChronology = new GJChronology(JulianChronology.getInstance(dateTimeZone, i3), GregorianChronology.getInstance(dateTimeZone, i3), instant);
                    } else {
                        GJChronology gJChronology3 = getInstance(dateTimeZone2, instant, i3);
                        gJChronology = new GJChronology(ZonedChronology.getInstance(gJChronology3, dateTimeZone), gJChronology3.iJulianChronology, gJChronology3.iGregorianChronology, gJChronology3.iCutoverInstant);
                    }
                    arrayList.add(gJChronology);
                    return gJChronology;
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // org.joda.time.chrono.AssembledChronology, org.joda.time.chrono.BaseChronology, org.joda.time.a
    public long getDateTimeMillis(int i3, int i10, int i11, int i12, int i13, int i14, int i15) throws IllegalArgumentException {
        int i16;
        long dateTimeMillis;
        org.joda.time.a base = getBase();
        if (base != null) {
            return base.getDateTimeMillis(i3, i10, i11, i12, i13, i14, i15);
        }
        try {
            dateTimeMillis = this.iGregorianChronology.getDateTimeMillis(i3, i10, i11, i12, i13, i14, i15);
            i16 = i11;
        } catch (IllegalFieldValueException e10) {
            i16 = i11;
            if (i10 == 2 && i16 == 29) {
                long dateTimeMillis2 = this.iGregorianChronology.getDateTimeMillis(i3, i10, 28, i12, i13, i14, i15);
                if (dateTimeMillis2 >= this.iCutoverMillis) {
                    throw e10;
                }
                dateTimeMillis = dateTimeMillis2;
            } else {
                throw e10;
            }
        }
        if (dateTimeMillis < this.iCutoverMillis) {
            dateTimeMillis = this.iJulianChronology.getDateTimeMillis(i3, i10, i16, i12, i13, i14, i15);
            if (dateTimeMillis >= this.iCutoverMillis) {
                throw new IllegalArgumentException("Specified date does not exist");
            }
        }
        return dateTimeMillis;
    }

    public static GJChronology getInstance(DateTimeZone dateTimeZone, long j, int i3) {
        return getInstance(dateTimeZone, j == DEFAULT_CUTOVER.getMillis() ? null : new Instant(j), i3);
    }
}
