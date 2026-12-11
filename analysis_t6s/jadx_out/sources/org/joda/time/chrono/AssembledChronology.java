package org.joda.time.chrono;

import java.io.IOException;
import java.io.ObjectInputStream;
import org.joda.time.DateTimeZone;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AssembledChronology extends BaseChronology {
    private static final long serialVersionUID = -6728465968995518215L;
    private final org.joda.time.a iBase;
    private transient int iBaseFlags;
    private transient org.joda.time.d iCenturies;
    private transient org.joda.time.b iCenturyOfEra;
    private transient org.joda.time.b iClockhourOfDay;
    private transient org.joda.time.b iClockhourOfHalfday;
    private transient org.joda.time.b iDayOfMonth;
    private transient org.joda.time.b iDayOfWeek;
    private transient org.joda.time.b iDayOfYear;
    private transient org.joda.time.d iDays;
    private transient org.joda.time.b iEra;
    private transient org.joda.time.d iEras;
    private transient org.joda.time.b iHalfdayOfDay;
    private transient org.joda.time.d iHalfdays;
    private transient org.joda.time.b iHourOfDay;
    private transient org.joda.time.b iHourOfHalfday;
    private transient org.joda.time.d iHours;
    private transient org.joda.time.d iMillis;
    private transient org.joda.time.b iMillisOfDay;
    private transient org.joda.time.b iMillisOfSecond;
    private transient org.joda.time.b iMinuteOfDay;
    private transient org.joda.time.b iMinuteOfHour;
    private transient org.joda.time.d iMinutes;
    private transient org.joda.time.b iMonthOfYear;
    private transient org.joda.time.d iMonths;
    private final Object iParam;
    private transient org.joda.time.b iSecondOfDay;
    private transient org.joda.time.b iSecondOfMinute;
    private transient org.joda.time.d iSeconds;
    private transient org.joda.time.b iWeekOfWeekyear;
    private transient org.joda.time.d iWeeks;
    private transient org.joda.time.b iWeekyear;
    private transient org.joda.time.b iWeekyearOfCentury;
    private transient org.joda.time.d iWeekyears;
    private transient org.joda.time.b iYear;
    private transient org.joda.time.b iYearOfCentury;
    private transient org.joda.time.b iYearOfEra;
    private transient org.joda.time.d iYears;

    public AssembledChronology(org.joda.time.a aVar, Object obj) {
        this.iBase = aVar;
        this.iParam = obj;
        setFields();
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        setFields();
    }

    private void setFields() {
        a aVar = new a();
        org.joda.time.a aVar2 = this.iBase;
        if (aVar2 != null) {
            aVar.a(aVar2);
        }
        assemble(aVar);
        org.joda.time.d dVarMillis = aVar.f36713a;
        if (dVarMillis == null) {
            dVarMillis = super.millis();
        }
        this.iMillis = dVarMillis;
        org.joda.time.d dVarSeconds = aVar.f36714b;
        if (dVarSeconds == null) {
            dVarSeconds = super.seconds();
        }
        this.iSeconds = dVarSeconds;
        org.joda.time.d dVarMinutes = aVar.c;
        if (dVarMinutes == null) {
            dVarMinutes = super.minutes();
        }
        this.iMinutes = dVarMinutes;
        org.joda.time.d dVarHours = aVar.f36715d;
        if (dVarHours == null) {
            dVarHours = super.hours();
        }
        this.iHours = dVarHours;
        org.joda.time.d dVarHalfdays = aVar.f36716e;
        if (dVarHalfdays == null) {
            dVarHalfdays = super.halfdays();
        }
        this.iHalfdays = dVarHalfdays;
        org.joda.time.d dVarDays = aVar.f36717f;
        if (dVarDays == null) {
            dVarDays = super.days();
        }
        this.iDays = dVarDays;
        org.joda.time.d dVarWeeks = aVar.f36718g;
        if (dVarWeeks == null) {
            dVarWeeks = super.weeks();
        }
        this.iWeeks = dVarWeeks;
        org.joda.time.d dVarWeekyears = aVar.f36719h;
        if (dVarWeekyears == null) {
            dVarWeekyears = super.weekyears();
        }
        this.iWeekyears = dVarWeekyears;
        org.joda.time.d dVarMonths = aVar.f36720i;
        if (dVarMonths == null) {
            dVarMonths = super.months();
        }
        this.iMonths = dVarMonths;
        org.joda.time.d dVarYears = aVar.j;
        if (dVarYears == null) {
            dVarYears = super.years();
        }
        this.iYears = dVarYears;
        org.joda.time.d dVarCenturies = aVar.k;
        if (dVarCenturies == null) {
            dVarCenturies = super.centuries();
        }
        this.iCenturies = dVarCenturies;
        org.joda.time.d dVarEras = aVar.f36721l;
        if (dVarEras == null) {
            dVarEras = super.eras();
        }
        this.iEras = dVarEras;
        org.joda.time.b bVarMillisOfSecond = aVar.f36722m;
        if (bVarMillisOfSecond == null) {
            bVarMillisOfSecond = super.millisOfSecond();
        }
        this.iMillisOfSecond = bVarMillisOfSecond;
        org.joda.time.b bVarMillisOfDay = aVar.f36723n;
        if (bVarMillisOfDay == null) {
            bVarMillisOfDay = super.millisOfDay();
        }
        this.iMillisOfDay = bVarMillisOfDay;
        org.joda.time.b bVarSecondOfMinute = aVar.f36724o;
        if (bVarSecondOfMinute == null) {
            bVarSecondOfMinute = super.secondOfMinute();
        }
        this.iSecondOfMinute = bVarSecondOfMinute;
        org.joda.time.b bVarSecondOfDay = aVar.f36725p;
        if (bVarSecondOfDay == null) {
            bVarSecondOfDay = super.secondOfDay();
        }
        this.iSecondOfDay = bVarSecondOfDay;
        org.joda.time.b bVarMinuteOfHour = aVar.f36726q;
        if (bVarMinuteOfHour == null) {
            bVarMinuteOfHour = super.minuteOfHour();
        }
        this.iMinuteOfHour = bVarMinuteOfHour;
        org.joda.time.b bVarMinuteOfDay = aVar.f36727r;
        if (bVarMinuteOfDay == null) {
            bVarMinuteOfDay = super.minuteOfDay();
        }
        this.iMinuteOfDay = bVarMinuteOfDay;
        org.joda.time.b bVarHourOfDay = aVar.f36728s;
        if (bVarHourOfDay == null) {
            bVarHourOfDay = super.hourOfDay();
        }
        this.iHourOfDay = bVarHourOfDay;
        org.joda.time.b bVarClockhourOfDay = aVar.f36729t;
        if (bVarClockhourOfDay == null) {
            bVarClockhourOfDay = super.clockhourOfDay();
        }
        this.iClockhourOfDay = bVarClockhourOfDay;
        org.joda.time.b bVarHourOfHalfday = aVar.f36730u;
        if (bVarHourOfHalfday == null) {
            bVarHourOfHalfday = super.hourOfHalfday();
        }
        this.iHourOfHalfday = bVarHourOfHalfday;
        org.joda.time.b bVarClockhourOfHalfday = aVar.f36731v;
        if (bVarClockhourOfHalfday == null) {
            bVarClockhourOfHalfday = super.clockhourOfHalfday();
        }
        this.iClockhourOfHalfday = bVarClockhourOfHalfday;
        org.joda.time.b bVarHalfdayOfDay = aVar.w;
        if (bVarHalfdayOfDay == null) {
            bVarHalfdayOfDay = super.halfdayOfDay();
        }
        this.iHalfdayOfDay = bVarHalfdayOfDay;
        org.joda.time.b bVarDayOfWeek = aVar.x;
        if (bVarDayOfWeek == null) {
            bVarDayOfWeek = super.dayOfWeek();
        }
        this.iDayOfWeek = bVarDayOfWeek;
        org.joda.time.b bVarDayOfMonth = aVar.f36732y;
        if (bVarDayOfMonth == null) {
            bVarDayOfMonth = super.dayOfMonth();
        }
        this.iDayOfMonth = bVarDayOfMonth;
        org.joda.time.b bVarDayOfYear = aVar.f36733z;
        if (bVarDayOfYear == null) {
            bVarDayOfYear = super.dayOfYear();
        }
        this.iDayOfYear = bVarDayOfYear;
        org.joda.time.b bVarWeekOfWeekyear = aVar.f36704A;
        if (bVarWeekOfWeekyear == null) {
            bVarWeekOfWeekyear = super.weekOfWeekyear();
        }
        this.iWeekOfWeekyear = bVarWeekOfWeekyear;
        org.joda.time.b bVarWeekyear = aVar.f36705B;
        if (bVarWeekyear == null) {
            bVarWeekyear = super.weekyear();
        }
        this.iWeekyear = bVarWeekyear;
        org.joda.time.b bVarWeekyearOfCentury = aVar.f36706C;
        if (bVarWeekyearOfCentury == null) {
            bVarWeekyearOfCentury = super.weekyearOfCentury();
        }
        this.iWeekyearOfCentury = bVarWeekyearOfCentury;
        org.joda.time.b bVarMonthOfYear = aVar.f36707D;
        if (bVarMonthOfYear == null) {
            bVarMonthOfYear = super.monthOfYear();
        }
        this.iMonthOfYear = bVarMonthOfYear;
        org.joda.time.b bVarYear = aVar.f36708E;
        if (bVarYear == null) {
            bVarYear = super.year();
        }
        this.iYear = bVarYear;
        org.joda.time.b bVarYearOfEra = aVar.f36709F;
        if (bVarYearOfEra == null) {
            bVarYearOfEra = super.yearOfEra();
        }
        this.iYearOfEra = bVarYearOfEra;
        org.joda.time.b bVarYearOfCentury = aVar.f36710G;
        if (bVarYearOfCentury == null) {
            bVarYearOfCentury = super.yearOfCentury();
        }
        this.iYearOfCentury = bVarYearOfCentury;
        org.joda.time.b bVarCenturyOfEra = aVar.f36711H;
        if (bVarCenturyOfEra == null) {
            bVarCenturyOfEra = super.centuryOfEra();
        }
        this.iCenturyOfEra = bVarCenturyOfEra;
        org.joda.time.b bVarEra = aVar.f36712I;
        if (bVarEra == null) {
            bVarEra = super.era();
        }
        this.iEra = bVarEra;
        org.joda.time.a aVar3 = this.iBase;
        int i3 = 0;
        if (aVar3 != null) {
            int i10 = ((this.iHourOfDay == aVar3.hourOfDay() && this.iMinuteOfHour == this.iBase.minuteOfHour() && this.iSecondOfMinute == this.iBase.secondOfMinute() && this.iMillisOfSecond == this.iBase.millisOfSecond()) ? 1 : 0) | (this.iMillisOfDay == this.iBase.millisOfDay() ? 2 : 0);
            if (this.iYear == this.iBase.year() && this.iMonthOfYear == this.iBase.monthOfYear() && this.iDayOfMonth == this.iBase.dayOfMonth()) {
                i3 = 4;
            }
            i3 |= i10;
        }
        this.iBaseFlags = i3;
    }

    public abstract void assemble(a aVar);

    @Override // org.joda.time.chrono.BaseChronology, org.joda.time.a
    public final org.joda.time.d centuries() {
        return this.iCenturies;
    }

    @Override // org.joda.time.chrono.BaseChronology, org.joda.time.a
    public final org.joda.time.b centuryOfEra() {
        return this.iCenturyOfEra;
    }

    @Override // org.joda.time.chrono.BaseChronology, org.joda.time.a
    public final org.joda.time.b clockhourOfDay() {
        return this.iClockhourOfDay;
    }

    @Override // org.joda.time.chrono.BaseChronology, org.joda.time.a
    public final org.joda.time.b clockhourOfHalfday() {
        return this.iClockhourOfHalfday;
    }

    @Override // org.joda.time.chrono.BaseChronology, org.joda.time.a
    public final org.joda.time.b dayOfMonth() {
        return this.iDayOfMonth;
    }

    @Override // org.joda.time.chrono.BaseChronology, org.joda.time.a
    public final org.joda.time.b dayOfWeek() {
        return this.iDayOfWeek;
    }

    @Override // org.joda.time.chrono.BaseChronology, org.joda.time.a
    public final org.joda.time.b dayOfYear() {
        return this.iDayOfYear;
    }

    @Override // org.joda.time.chrono.BaseChronology, org.joda.time.a
    public final org.joda.time.d days() {
        return this.iDays;
    }

    @Override // org.joda.time.chrono.BaseChronology, org.joda.time.a
    public final org.joda.time.b era() {
        return this.iEra;
    }

    @Override // org.joda.time.chrono.BaseChronology, org.joda.time.a
    public final org.joda.time.d eras() {
        return this.iEras;
    }

    public final org.joda.time.a getBase() {
        return this.iBase;
    }

    @Override // org.joda.time.chrono.BaseChronology, org.joda.time.a
    public long getDateTimeMillis(int i3, int i10, int i11, int i12) throws IllegalArgumentException {
        org.joda.time.a aVar = this.iBase;
        return (aVar == null || (this.iBaseFlags & 6) != 6) ? super.getDateTimeMillis(i3, i10, i11, i12) : aVar.getDateTimeMillis(i3, i10, i11, i12);
    }

    public final Object getParam() {
        return this.iParam;
    }

    @Override // org.joda.time.chrono.BaseChronology, org.joda.time.a
    public DateTimeZone getZone() {
        org.joda.time.a aVar = this.iBase;
        if (aVar != null) {
            return aVar.getZone();
        }
        return null;
    }

    @Override // org.joda.time.chrono.BaseChronology, org.joda.time.a
    public final org.joda.time.b halfdayOfDay() {
        return this.iHalfdayOfDay;
    }

    @Override // org.joda.time.chrono.BaseChronology, org.joda.time.a
    public final org.joda.time.d halfdays() {
        return this.iHalfdays;
    }

    @Override // org.joda.time.chrono.BaseChronology, org.joda.time.a
    public final org.joda.time.b hourOfDay() {
        return this.iHourOfDay;
    }

    @Override // org.joda.time.chrono.BaseChronology, org.joda.time.a
    public final org.joda.time.b hourOfHalfday() {
        return this.iHourOfHalfday;
    }

    @Override // org.joda.time.chrono.BaseChronology, org.joda.time.a
    public final org.joda.time.d hours() {
        return this.iHours;
    }

    @Override // org.joda.time.chrono.BaseChronology, org.joda.time.a
    public final org.joda.time.d millis() {
        return this.iMillis;
    }

    @Override // org.joda.time.chrono.BaseChronology, org.joda.time.a
    public final org.joda.time.b millisOfDay() {
        return this.iMillisOfDay;
    }

    @Override // org.joda.time.chrono.BaseChronology, org.joda.time.a
    public final org.joda.time.b millisOfSecond() {
        return this.iMillisOfSecond;
    }

    @Override // org.joda.time.chrono.BaseChronology, org.joda.time.a
    public final org.joda.time.b minuteOfDay() {
        return this.iMinuteOfDay;
    }

    @Override // org.joda.time.chrono.BaseChronology, org.joda.time.a
    public final org.joda.time.b minuteOfHour() {
        return this.iMinuteOfHour;
    }

    @Override // org.joda.time.chrono.BaseChronology, org.joda.time.a
    public final org.joda.time.d minutes() {
        return this.iMinutes;
    }

    @Override // org.joda.time.chrono.BaseChronology, org.joda.time.a
    public final org.joda.time.b monthOfYear() {
        return this.iMonthOfYear;
    }

    @Override // org.joda.time.chrono.BaseChronology, org.joda.time.a
    public final org.joda.time.d months() {
        return this.iMonths;
    }

    @Override // org.joda.time.chrono.BaseChronology, org.joda.time.a
    public final org.joda.time.b secondOfDay() {
        return this.iSecondOfDay;
    }

    @Override // org.joda.time.chrono.BaseChronology, org.joda.time.a
    public final org.joda.time.b secondOfMinute() {
        return this.iSecondOfMinute;
    }

    @Override // org.joda.time.chrono.BaseChronology, org.joda.time.a
    public final org.joda.time.d seconds() {
        return this.iSeconds;
    }

    @Override // org.joda.time.chrono.BaseChronology, org.joda.time.a
    public final org.joda.time.b weekOfWeekyear() {
        return this.iWeekOfWeekyear;
    }

    @Override // org.joda.time.chrono.BaseChronology, org.joda.time.a
    public final org.joda.time.d weeks() {
        return this.iWeeks;
    }

    @Override // org.joda.time.chrono.BaseChronology, org.joda.time.a
    public final org.joda.time.b weekyear() {
        return this.iWeekyear;
    }

    @Override // org.joda.time.chrono.BaseChronology, org.joda.time.a
    public final org.joda.time.b weekyearOfCentury() {
        return this.iWeekyearOfCentury;
    }

    @Override // org.joda.time.chrono.BaseChronology, org.joda.time.a
    public final org.joda.time.d weekyears() {
        return this.iWeekyears;
    }

    @Override // org.joda.time.chrono.BaseChronology, org.joda.time.a
    public final org.joda.time.b year() {
        return this.iYear;
    }

    @Override // org.joda.time.chrono.BaseChronology, org.joda.time.a
    public final org.joda.time.b yearOfCentury() {
        return this.iYearOfCentury;
    }

    @Override // org.joda.time.chrono.BaseChronology, org.joda.time.a
    public final org.joda.time.b yearOfEra() {
        return this.iYearOfEra;
    }

    @Override // org.joda.time.chrono.BaseChronology, org.joda.time.a
    public final org.joda.time.d years() {
        return this.iYears;
    }

    @Override // org.joda.time.chrono.BaseChronology, org.joda.time.a
    public long getDateTimeMillis(int i3, int i10, int i11, int i12, int i13, int i14, int i15) throws IllegalArgumentException {
        org.joda.time.a aVar = this.iBase;
        if (aVar != null && (this.iBaseFlags & 5) == 5) {
            return aVar.getDateTimeMillis(i3, i10, i11, i12, i13, i14, i15);
        }
        return super.getDateTimeMillis(i3, i10, i11, i12, i13, i14, i15);
    }

    @Override // org.joda.time.chrono.BaseChronology, org.joda.time.a
    public long getDateTimeMillis(long j, int i3, int i10, int i11, int i12) throws IllegalArgumentException {
        org.joda.time.a aVar = this.iBase;
        if (aVar != null && (this.iBaseFlags & 1) == 1) {
            return aVar.getDateTimeMillis(j, i3, i10, i11, i12);
        }
        return super.getDateTimeMillis(j, i3, i10, i11, i12);
    }
}
