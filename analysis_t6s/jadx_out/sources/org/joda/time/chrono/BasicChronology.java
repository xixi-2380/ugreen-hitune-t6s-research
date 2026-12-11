package org.joda.time.chrono;

import com.aliyun.alink.linksdk.alcs.api.utils.AlcsConstUtils;
import org.joda.time.DateTimeFieldType;
import org.joda.time.DateTimeZone;
import org.joda.time.DurationFieldType;
import org.joda.time.field.MillisDurationField;
import org.joda.time.field.PreciseDurationField;
import p167n.B;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
abstract class BasicChronology extends AssembledChronology {
    private static final int CACHE_MASK = 1023;
    private static final int CACHE_SIZE = 1024;
    private static final org.joda.time.b cClockhourOfDayField;
    private static final org.joda.time.b cClockhourOfHalfdayField;
    private static final org.joda.time.d cDaysField;
    private static final org.joda.time.b cHalfdayOfDayField;
    private static final org.joda.time.d cHalfdaysField;
    private static final org.joda.time.b cHourOfDayField;
    private static final org.joda.time.b cHourOfHalfdayField;
    private static final org.joda.time.d cHoursField;
    private static final org.joda.time.d cMillisField;
    private static final org.joda.time.b cMillisOfDayField;
    private static final org.joda.time.b cMillisOfSecondField;
    private static final org.joda.time.b cMinuteOfDayField;
    private static final org.joda.time.b cMinuteOfHourField;
    private static final org.joda.time.d cMinutesField;
    private static final org.joda.time.b cSecondOfDayField;
    private static final org.joda.time.b cSecondOfMinuteField;
    private static final org.joda.time.d cSecondsField;
    private static final org.joda.time.d cWeeksField;
    private static final long serialVersionUID = 8283225332206808863L;
    private final int iMinDaysInFirstWeek;
    private final transient c[] iYearInfoCache;

    static {
        org.joda.time.d dVar = MillisDurationField.INSTANCE;
        cMillisField = dVar;
        PreciseDurationField preciseDurationField = new PreciseDurationField(DurationFieldType.seconds(), 1000L);
        cSecondsField = preciseDurationField;
        PreciseDurationField preciseDurationField2 = new PreciseDurationField(DurationFieldType.minutes(), 60000L);
        cMinutesField = preciseDurationField2;
        PreciseDurationField preciseDurationField3 = new PreciseDurationField(DurationFieldType.hours(), 3600000L);
        cHoursField = preciseDurationField3;
        PreciseDurationField preciseDurationField4 = new PreciseDurationField(DurationFieldType.halfdays(), 43200000L);
        cHalfdaysField = preciseDurationField4;
        PreciseDurationField preciseDurationField5 = new PreciseDurationField(DurationFieldType.days(), 86400000L);
        cDaysField = preciseDurationField5;
        cWeeksField = new PreciseDurationField(DurationFieldType.weeks(), 604800000L);
        cMillisOfSecondField = new org.joda.time.field.g(DateTimeFieldType.millisOfSecond(), dVar, preciseDurationField);
        cMillisOfDayField = new org.joda.time.field.g(DateTimeFieldType.millisOfDay(), dVar, preciseDurationField5);
        cSecondOfMinuteField = new org.joda.time.field.g(DateTimeFieldType.secondOfMinute(), preciseDurationField, preciseDurationField2);
        cSecondOfDayField = new org.joda.time.field.g(DateTimeFieldType.secondOfDay(), preciseDurationField, preciseDurationField5);
        cMinuteOfHourField = new org.joda.time.field.g(DateTimeFieldType.minuteOfHour(), preciseDurationField2, preciseDurationField3);
        cMinuteOfDayField = new org.joda.time.field.g(DateTimeFieldType.minuteOfDay(), preciseDurationField2, preciseDurationField5);
        org.joda.time.field.g gVar = new org.joda.time.field.g(DateTimeFieldType.hourOfDay(), preciseDurationField3, preciseDurationField5);
        cHourOfDayField = gVar;
        org.joda.time.field.g gVar2 = new org.joda.time.field.g(DateTimeFieldType.hourOfHalfday(), preciseDurationField3, preciseDurationField4);
        cHourOfHalfdayField = gVar2;
        cClockhourOfDayField = new org.joda.time.field.j(gVar, DateTimeFieldType.clockhourOfDay());
        cClockhourOfHalfdayField = new org.joda.time.field.j(gVar2, DateTimeFieldType.clockhourOfHalfday());
        cHalfdayOfDayField = new b(DateTimeFieldType.halfdayOfDay(), cHalfdaysField, cDaysField);
    }

    public BasicChronology(org.joda.time.a aVar, Object obj, int i3) {
        super(aVar, obj);
        this.iYearInfoCache = new c[1024];
        if (i3 < 1 || i3 > 7) {
            throw new IllegalArgumentException(B.b(i3, "Invalid min days in first week: "));
        }
        this.iMinDaysInFirstWeek = i3;
    }

    private c getYearInfo(int i3) {
        c[] cVarArr = this.iYearInfoCache;
        int i10 = i3 & CACHE_MASK;
        c cVar = cVarArr[i10];
        if (cVar != null && cVar.f36734a == i3) {
            return cVar;
        }
        c cVar2 = new c(i3, calculateFirstDayOfYearMillis(i3));
        this.iYearInfoCache[i10] = cVar2;
        return cVar2;
    }

    @Override // org.joda.time.chrono.AssembledChronology
    public void assemble(a aVar) {
        aVar.f36713a = cMillisField;
        aVar.f36714b = cSecondsField;
        aVar.c = cMinutesField;
        aVar.f36715d = cHoursField;
        aVar.f36716e = cHalfdaysField;
        aVar.f36717f = cDaysField;
        aVar.f36718g = cWeeksField;
        aVar.f36722m = cMillisOfSecondField;
        aVar.f36723n = cMillisOfDayField;
        aVar.f36724o = cSecondOfMinuteField;
        aVar.f36725p = cSecondOfDayField;
        aVar.f36726q = cMinuteOfHourField;
        aVar.f36727r = cMinuteOfDayField;
        aVar.f36728s = cHourOfDayField;
        aVar.f36730u = cHourOfHalfdayField;
        aVar.f36729t = cClockhourOfDayField;
        aVar.f36731v = cClockhourOfHalfdayField;
        aVar.w = cHalfdayOfDayField;
        f fVar = new f(this, 1);
        aVar.f36708E = fVar;
        l lVar = new l(fVar, this);
        aVar.f36709F = lVar;
        org.joda.time.field.f fVar2 = new org.joda.time.field.f(lVar, 99);
        DateTimeFieldType dateTimeFieldTypeCenturyOfEra = DateTimeFieldType.centuryOfEra();
        org.joda.time.field.d dVar = new org.joda.time.field.d(fVar2, dateTimeFieldTypeCenturyOfEra);
        aVar.f36711H = dVar;
        aVar.f36710G = new org.joda.time.field.f(new org.joda.time.field.i(dVar, dateTimeFieldTypeCenturyOfEra), DateTimeFieldType.yearOfCentury(), 1);
        aVar.f36712I = new i(this);
        aVar.x = new d(this, aVar.f36717f, 3);
        aVar.f36732y = new d(this, aVar.f36717f, 0);
        aVar.f36733z = new d(this, aVar.f36717f, 1);
        aVar.f36707D = new k(this, 2);
        aVar.f36705B = new f(this, 0);
        aVar.f36704A = new d(this, aVar.f36718g, 2);
        aVar.f36706C = new org.joda.time.field.f(new org.joda.time.field.i(aVar.f36705B, DateTimeFieldType.weekyearOfCentury()), DateTimeFieldType.weekyearOfCentury(), 1);
        aVar.j = aVar.f36708E.getDurationField();
        aVar.k = aVar.f36711H.getDurationField();
        aVar.f36720i = aVar.f36707D.getDurationField();
        aVar.f36719h = aVar.f36705B.getDurationField();
    }

    public abstract long calculateFirstDayOfYearMillis(int i3);

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            BasicChronology basicChronology = (BasicChronology) obj;
            if (getMinimumDaysInFirstWeek() == basicChronology.getMinimumDaysInFirstWeek() && getZone().equals(basicChronology.getZone())) {
                return true;
            }
        }
        return false;
    }

    public abstract long getApproxMillisAtEpochDividedByTwo();

    public abstract long getAverageMillisPerMonth();

    public abstract long getAverageMillisPerYear();

    public abstract long getAverageMillisPerYearDividedByTwo();

    public long getDateMidnightMillis(int i3, int i10, int i11) {
        com.bumptech.glide.e.T(DateTimeFieldType.year(), i3, getMinYear(), getMaxYear());
        com.bumptech.glide.e.T(DateTimeFieldType.monthOfYear(), i10, 1, getMaxMonth(i3));
        com.bumptech.glide.e.T(DateTimeFieldType.dayOfMonth(), i11, 1, getDaysInYearMonth(i3, i10));
        return getYearMonthDayMillis(i3, i10, i11);
    }

    @Override // org.joda.time.chrono.AssembledChronology, org.joda.time.chrono.BaseChronology, org.joda.time.a
    public long getDateTimeMillis(int i3, int i10, int i11, int i12) throws IllegalArgumentException {
        org.joda.time.a base = getBase();
        if (base != null) {
            return base.getDateTimeMillis(i3, i10, i11, i12);
        }
        com.bumptech.glide.e.T(DateTimeFieldType.millisOfDay(), i12, 0, 86399999);
        return getDateMidnightMillis(i3, i10, i11) + ((long) i12);
    }

    public int getDayOfMonth(long j) {
        int year = getYear(j);
        return getDayOfMonth(j, year, getMonthOfYear(j, year));
    }

    public int getDayOfWeek(long j) {
        long j2;
        if (j >= 0) {
            j2 = j / 86400000;
        } else {
            j2 = (j - 86399999) / 86400000;
            if (j2 < -3) {
                return ((int) ((j2 + 4) % 7)) + 7;
            }
        }
        return ((int) ((j2 + 3) % 7)) + 1;
    }

    public int getDayOfYear(long j) {
        return getDayOfYear(j, getYear(j));
    }

    public int getDaysInMonthMax() {
        return 31;
    }

    public abstract int getDaysInMonthMax(int i3);

    public int getDaysInMonthMaxForSet(long j, int i3) {
        return getDaysInMonthMax(j);
    }

    public int getDaysInYear(int i3) {
        return isLeapYear(i3) ? 366 : 365;
    }

    public int getDaysInYearMax() {
        return 366;
    }

    public abstract int getDaysInYearMonth(int i3, int i10);

    public long getFirstWeekOfYearMillis(int i3) {
        long yearMillis = getYearMillis(i3);
        int dayOfWeek = getDayOfWeek(yearMillis);
        return dayOfWeek > 8 - this.iMinDaysInFirstWeek ? (((long) (8 - dayOfWeek)) * 86400000) + yearMillis : yearMillis - (((long) (dayOfWeek - 1)) * 86400000);
    }

    public int getMaxMonth() {
        return 12;
    }

    public abstract int getMaxYear();

    public int getMillisOfDay(long j) {
        return j >= 0 ? (int) (j % 86400000) : ((int) ((j + 1) % 86400000)) + 86399999;
    }

    public abstract int getMinYear();

    public int getMinimumDaysInFirstWeek() {
        return this.iMinDaysInFirstWeek;
    }

    public int getMonthOfYear(long j) {
        return getMonthOfYear(j, getYear(j));
    }

    public abstract int getMonthOfYear(long j, int i3);

    public abstract long getTotalMillisByYearMonth(int i3, int i10);

    public int getWeekOfWeekyear(long j) {
        return getWeekOfWeekyear(j, getYear(j));
    }

    public int getWeeksInYear(int i3) {
        return (int) ((getFirstWeekOfYearMillis(i3 + 1) - getFirstWeekOfYearMillis(i3)) / 604800000);
    }

    public int getWeekyear(long j) {
        int year = getYear(j);
        int weekOfWeekyear = getWeekOfWeekyear(j, year);
        if (weekOfWeekyear == 1) {
            return getYear(j + 604800000);
        }
        return weekOfWeekyear > 51 ? getYear(j - 1209600000) : year;
    }

    public int getYear(long j) {
        long averageMillisPerYearDividedByTwo = getAverageMillisPerYearDividedByTwo();
        long approxMillisAtEpochDividedByTwo = (j >> 1) + getApproxMillisAtEpochDividedByTwo();
        if (approxMillisAtEpochDividedByTwo < 0) {
            approxMillisAtEpochDividedByTwo = (approxMillisAtEpochDividedByTwo - averageMillisPerYearDividedByTwo) + 1;
        }
        int i3 = (int) (approxMillisAtEpochDividedByTwo / averageMillisPerYearDividedByTwo);
        long yearMillis = getYearMillis(i3);
        long j2 = j - yearMillis;
        if (j2 < 0) {
            return i3 - 1;
        }
        if (j2 >= 31536000000L) {
            return yearMillis + (isLeapYear(i3) ? 31622400000L : 31536000000L) <= j ? i3 + 1 : i3;
        }
        return i3;
    }

    public abstract long getYearDifference(long j, long j2);

    public long getYearMillis(int i3) {
        return getYearInfo(i3).f36735b;
    }

    public long getYearMonthDayMillis(int i3, int i10, int i11) {
        return (((long) (i11 - 1)) * 86400000) + getYearMillis(i3) + getTotalMillisByYearMonth(i3, i10);
    }

    public long getYearMonthMillis(int i3, int i10) {
        return getYearMillis(i3) + getTotalMillisByYearMonth(i3, i10);
    }

    @Override // org.joda.time.chrono.AssembledChronology, org.joda.time.chrono.BaseChronology, org.joda.time.a
    public DateTimeZone getZone() {
        org.joda.time.a base = getBase();
        return base != null ? base.getZone() : DateTimeZone.UTC;
    }

    public int hashCode() {
        return getZone().hashCode() + (getClass().getName().hashCode() * 11) + getMinimumDaysInFirstWeek();
    }

    public abstract boolean isLeapYear(int i3);

    public abstract long setYear(long j, int i3);

    @Override // org.joda.time.chrono.BaseChronology, org.joda.time.a
    public String toString() {
        StringBuilder sb2 = new StringBuilder(60);
        String name = getClass().getName();
        int iLastIndexOf = name.lastIndexOf(46);
        if (iLastIndexOf >= 0) {
            name = name.substring(iLastIndexOf + 1);
        }
        sb2.append(name);
        sb2.append('[');
        DateTimeZone zone = getZone();
        if (zone != null) {
            sb2.append(zone.getID());
        }
        if (getMinimumDaysInFirstWeek() != 4) {
            sb2.append(",mdfw=");
            sb2.append(getMinimumDaysInFirstWeek());
        }
        sb2.append(']');
        return sb2.toString();
    }

    public int getDayOfYear(long j, int i3) {
        return ((int) ((j - getYearMillis(i3)) / 86400000)) + 1;
    }

    public int getDaysInMonthMax(long j) {
        int year = getYear(j);
        return getDaysInYearMonth(year, getMonthOfYear(j, year));
    }

    public int getMaxMonth(int i3) {
        return getMaxMonth();
    }

    public int getWeekOfWeekyear(long j, int i3) {
        long firstWeekOfYearMillis = getFirstWeekOfYearMillis(i3);
        if (j < firstWeekOfYearMillis) {
            return getWeeksInYear(i3 - 1);
        }
        if (j >= getFirstWeekOfYearMillis(i3 + 1)) {
            return 1;
        }
        return ((int) ((j - firstWeekOfYearMillis) / 604800000)) + 1;
    }

    public int getDayOfMonth(long j, int i3) {
        return getDayOfMonth(j, i3, getMonthOfYear(j, i3));
    }

    @Override // org.joda.time.chrono.AssembledChronology, org.joda.time.chrono.BaseChronology, org.joda.time.a
    public long getDateTimeMillis(int i3, int i10, int i11, int i12, int i13, int i14, int i15) throws IllegalArgumentException {
        org.joda.time.a base = getBase();
        if (base != null) {
            return base.getDateTimeMillis(i3, i10, i11, i12, i13, i14, i15);
        }
        com.bumptech.glide.e.T(DateTimeFieldType.hourOfDay(), i12, 0, 23);
        com.bumptech.glide.e.T(DateTimeFieldType.minuteOfHour(), i13, 0, 59);
        com.bumptech.glide.e.T(DateTimeFieldType.secondOfMinute(), i14, 0, 59);
        com.bumptech.glide.e.T(DateTimeFieldType.millisOfSecond(), i15, 0, 999);
        return getDateMidnightMillis(i3, i10, i11) + ((long) (i12 * 3600000)) + ((long) (i13 * AlcsConstUtils.HEARTBEAT_DEFAULT_TIME)) + ((long) (i14 * 1000)) + ((long) i15);
    }

    public int getDayOfMonth(long j, int i3, int i10) {
        return ((int) ((j - (getYearMillis(i3) + getTotalMillisByYearMonth(i3, i10))) / 86400000)) + 1;
    }
}
