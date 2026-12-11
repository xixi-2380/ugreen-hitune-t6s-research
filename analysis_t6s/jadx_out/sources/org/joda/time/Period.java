package org.joda.time;

import androidx.compose.foundation.text.o;
import java.io.Serializable;
import java.util.Map;
import org.joda.convert.FromString;
import org.joda.time.base.BasePeriod;
import org.joda.time.chrono.ISOChronology;
import org.joda.time.format.w;
import org.joda.time.format.x;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class Period extends BasePeriod implements Serializable {
    public static final Period ZERO = new Period();
    private static final long serialVersionUID = 741052353876488155L;

    public Period() {
        super(0L, (PeriodType) null, (a) null);
    }

    private void checkYearsAndMonths(String str) {
        if (getMonths() != 0) {
            throw new UnsupportedOperationException(o.C("Cannot convert to ", str, " as this period contains months and months vary in length"));
        }
        if (getYears() != 0) {
            throw new UnsupportedOperationException(o.C("Cannot convert to ", str, " as this period contains years and years vary in length"));
        }
    }

    public static Period days(int i3) {
        return new Period(new int[]{0, 0, 0, i3, 0, 0, 0, 0}, PeriodType.standard());
    }

    public static Period fieldDifference(i iVar, i iVar2) {
        if (iVar == null || iVar2 == null) {
            throw new IllegalArgumentException("ReadablePartial objects must not be null");
        }
        if (iVar.size() != iVar2.size()) {
            throw new IllegalArgumentException("ReadablePartial objects must have the same set of fields");
        }
        DurationFieldType[] durationFieldTypeArr = new DurationFieldType[iVar.size()];
        int[] iArr = new int[iVar.size()];
        int size = iVar.size();
        for (int i3 = 0; i3 < size; i3++) {
            if (iVar.getFieldType(i3) != iVar2.getFieldType(i3)) {
                throw new IllegalArgumentException("ReadablePartial objects must have the same set of fields");
            }
            DurationFieldType durationType = iVar.getFieldType(i3).getDurationType();
            durationFieldTypeArr[i3] = durationType;
            if (i3 > 0 && durationFieldTypeArr[i3 - 1] == durationType) {
                throw new IllegalArgumentException("ReadablePartial objects must not have overlapping fields");
            }
            iArr[i3] = iVar2.getValue(i3) - iVar.getValue(i3);
        }
        return new Period(iArr, PeriodType.forFields(durationFieldTypeArr));
    }

    public static Period hours(int i3) {
        return new Period(new int[]{0, 0, 0, 0, i3, 0, 0, 0}, PeriodType.standard());
    }

    public static Period millis(int i3) {
        return new Period(new int[]{0, 0, 0, 0, 0, 0, 0, i3}, PeriodType.standard());
    }

    public static Period minutes(int i3) {
        return new Period(new int[]{0, 0, 0, 0, 0, i3, 0, 0}, PeriodType.standard());
    }

    public static Period months(int i3) {
        return new Period(new int[]{0, i3, 0, 0, 0, 0, 0, 0}, PeriodType.standard());
    }

    @FromString
    public static Period parse(String str) {
        return parse(str, w.e());
    }

    public static Period seconds(int i3) {
        return new Period(new int[]{0, 0, 0, 0, 0, 0, i3, 0}, PeriodType.standard());
    }

    public static Period weeks(int i3) {
        return new Period(new int[]{0, 0, i3, 0, 0, 0, 0, 0}, PeriodType.standard());
    }

    public static Period years(int i3) {
        return new Period(new int[]{i3, 0, 0, 0, 0, 0, 0, 0, 0}, PeriodType.standard());
    }

    public int getDays() {
        return getPeriodType().getIndexedField(this, PeriodType.DAY_INDEX);
    }

    public int getHours() {
        return getPeriodType().getIndexedField(this, PeriodType.HOUR_INDEX);
    }

    public int getMillis() {
        return getPeriodType().getIndexedField(this, PeriodType.MILLI_INDEX);
    }

    public int getMinutes() {
        return getPeriodType().getIndexedField(this, PeriodType.MINUTE_INDEX);
    }

    public int getMonths() {
        return getPeriodType().getIndexedField(this, PeriodType.MONTH_INDEX);
    }

    public int getSeconds() {
        return getPeriodType().getIndexedField(this, PeriodType.SECOND_INDEX);
    }

    public int getWeeks() {
        return getPeriodType().getIndexedField(this, PeriodType.WEEK_INDEX);
    }

    public int getYears() {
        return getPeriodType().getIndexedField(this, PeriodType.YEAR_INDEX);
    }

    public Period minus(j jVar) {
        if (jVar == null) {
            return this;
        }
        int[] values = getValues();
        getPeriodType().addIndexedField(this, PeriodType.YEAR_INDEX, values, -jVar.get(DurationFieldType.YEARS_TYPE));
        getPeriodType().addIndexedField(this, PeriodType.MONTH_INDEX, values, -jVar.get(DurationFieldType.MONTHS_TYPE));
        getPeriodType().addIndexedField(this, PeriodType.WEEK_INDEX, values, -jVar.get(DurationFieldType.WEEKS_TYPE));
        getPeriodType().addIndexedField(this, PeriodType.DAY_INDEX, values, -jVar.get(DurationFieldType.DAYS_TYPE));
        getPeriodType().addIndexedField(this, PeriodType.HOUR_INDEX, values, -jVar.get(DurationFieldType.HOURS_TYPE));
        getPeriodType().addIndexedField(this, PeriodType.MINUTE_INDEX, values, -jVar.get(DurationFieldType.MINUTES_TYPE));
        getPeriodType().addIndexedField(this, PeriodType.SECOND_INDEX, values, -jVar.get(DurationFieldType.SECONDS_TYPE));
        getPeriodType().addIndexedField(this, PeriodType.MILLI_INDEX, values, -jVar.get(DurationFieldType.MILLIS_TYPE));
        return new Period(values, getPeriodType());
    }

    public Period minusDays(int i3) {
        return plusDays(-i3);
    }

    public Period minusHours(int i3) {
        return plusHours(-i3);
    }

    public Period minusMillis(int i3) {
        return plusMillis(-i3);
    }

    public Period minusMinutes(int i3) {
        return plusMinutes(-i3);
    }

    public Period minusMonths(int i3) {
        return plusMonths(-i3);
    }

    public Period minusSeconds(int i3) {
        return plusSeconds(-i3);
    }

    public Period minusWeeks(int i3) {
        return plusWeeks(-i3);
    }

    public Period minusYears(int i3) {
        return plusYears(-i3);
    }

    public Period multipliedBy(int i3) {
        if (this == ZERO || i3 == 1) {
            return this;
        }
        int[] values = getValues();
        for (int i10 = 0; i10 < values.length; i10++) {
            values[i10] = com.bumptech.glide.e.I(values[i10], i3);
        }
        return new Period(values, getPeriodType());
    }

    public Period negated() {
        return multipliedBy(-1);
    }

    public Period normalizedStandard() {
        return normalizedStandard(PeriodType.standard());
    }

    public Period plus(j jVar) {
        if (jVar == null) {
            return this;
        }
        int[] values = getValues();
        getPeriodType().addIndexedField(this, PeriodType.YEAR_INDEX, values, jVar.get(DurationFieldType.YEARS_TYPE));
        getPeriodType().addIndexedField(this, PeriodType.MONTH_INDEX, values, jVar.get(DurationFieldType.MONTHS_TYPE));
        getPeriodType().addIndexedField(this, PeriodType.WEEK_INDEX, values, jVar.get(DurationFieldType.WEEKS_TYPE));
        getPeriodType().addIndexedField(this, PeriodType.DAY_INDEX, values, jVar.get(DurationFieldType.DAYS_TYPE));
        getPeriodType().addIndexedField(this, PeriodType.HOUR_INDEX, values, jVar.get(DurationFieldType.HOURS_TYPE));
        getPeriodType().addIndexedField(this, PeriodType.MINUTE_INDEX, values, jVar.get(DurationFieldType.MINUTES_TYPE));
        getPeriodType().addIndexedField(this, PeriodType.SECOND_INDEX, values, jVar.get(DurationFieldType.SECONDS_TYPE));
        getPeriodType().addIndexedField(this, PeriodType.MILLI_INDEX, values, jVar.get(DurationFieldType.MILLIS_TYPE));
        return new Period(values, getPeriodType());
    }

    public Period plusDays(int i3) {
        if (i3 == 0) {
            return this;
        }
        int[] values = getValues();
        getPeriodType().addIndexedField(this, PeriodType.DAY_INDEX, values, i3);
        return new Period(values, getPeriodType());
    }

    public Period plusHours(int i3) {
        if (i3 == 0) {
            return this;
        }
        int[] values = getValues();
        getPeriodType().addIndexedField(this, PeriodType.HOUR_INDEX, values, i3);
        return new Period(values, getPeriodType());
    }

    public Period plusMillis(int i3) {
        if (i3 == 0) {
            return this;
        }
        int[] values = getValues();
        getPeriodType().addIndexedField(this, PeriodType.MILLI_INDEX, values, i3);
        return new Period(values, getPeriodType());
    }

    public Period plusMinutes(int i3) {
        if (i3 == 0) {
            return this;
        }
        int[] values = getValues();
        getPeriodType().addIndexedField(this, PeriodType.MINUTE_INDEX, values, i3);
        return new Period(values, getPeriodType());
    }

    public Period plusMonths(int i3) {
        if (i3 == 0) {
            return this;
        }
        int[] values = getValues();
        getPeriodType().addIndexedField(this, PeriodType.MONTH_INDEX, values, i3);
        return new Period(values, getPeriodType());
    }

    public Period plusSeconds(int i3) {
        if (i3 == 0) {
            return this;
        }
        int[] values = getValues();
        getPeriodType().addIndexedField(this, PeriodType.SECOND_INDEX, values, i3);
        return new Period(values, getPeriodType());
    }

    public Period plusWeeks(int i3) {
        if (i3 == 0) {
            return this;
        }
        int[] values = getValues();
        getPeriodType().addIndexedField(this, PeriodType.WEEK_INDEX, values, i3);
        return new Period(values, getPeriodType());
    }

    public Period plusYears(int i3) {
        if (i3 == 0) {
            return this;
        }
        int[] values = getValues();
        getPeriodType().addIndexedField(this, PeriodType.YEAR_INDEX, values, i3);
        return new Period(values, getPeriodType());
    }

    public Days toStandardDays() {
        checkYearsAndMonths("Days");
        return Days.days(com.bumptech.glide.e.N(com.bumptech.glide.e.H(com.bumptech.glide.e.H(((((long) getHours()) * 3600000) + ((((long) getMinutes()) * 60000) + ((((long) getSeconds()) * 1000) + ((long) getMillis())))) / 86400000, getDays()), ((long) getWeeks()) * 7)));
    }

    public Duration toStandardDuration() {
        checkYearsAndMonths("Duration");
        return new Duration((((long) getWeeks()) * 604800000) + (((long) getDays()) * 86400000) + (((long) getHours()) * 3600000) + (((long) getMinutes()) * 60000) + (((long) getSeconds()) * 1000) + ((long) getMillis()));
    }

    public Hours toStandardHours() {
        checkYearsAndMonths("Hours");
        return Hours.hours(com.bumptech.glide.e.N(com.bumptech.glide.e.H(com.bumptech.glide.e.H(com.bumptech.glide.e.H(((((long) getMinutes()) * 60000) + ((((long) getSeconds()) * 1000) + ((long) getMillis()))) / 3600000, getHours()), ((long) getDays()) * 24), ((long) getWeeks()) * 168)));
    }

    public Minutes toStandardMinutes() {
        checkYearsAndMonths("Minutes");
        return Minutes.minutes(com.bumptech.glide.e.N(com.bumptech.glide.e.H(com.bumptech.glide.e.H(com.bumptech.glide.e.H(com.bumptech.glide.e.H(((((long) getSeconds()) * 1000) + ((long) getMillis())) / 60000, getMinutes()), ((long) getHours()) * 60), ((long) getDays()) * 1440), ((long) getWeeks()) * 10080)));
    }

    public Seconds toStandardSeconds() {
        checkYearsAndMonths("Seconds");
        return Seconds.seconds(com.bumptech.glide.e.N(com.bumptech.glide.e.H(com.bumptech.glide.e.H(com.bumptech.glide.e.H(com.bumptech.glide.e.H(com.bumptech.glide.e.H(getMillis() / 1000, getSeconds()), ((long) getMinutes()) * 60), ((long) getHours()) * 3600), ((long) getDays()) * 86400), ((long) getWeeks()) * 604800)));
    }

    public Weeks toStandardWeeks() {
        checkYearsAndMonths("Weeks");
        return Weeks.weeks(com.bumptech.glide.e.N((((((long) getDays()) * 86400000) + ((((long) getHours()) * 3600000) + ((((long) getMinutes()) * 60000) + ((((long) getSeconds()) * 1000) + ((long) getMillis()))))) / 604800000) + ((long) getWeeks())));
    }

    public Period withDays(int i3) {
        int[] values = getValues();
        getPeriodType().setIndexedField(this, PeriodType.DAY_INDEX, values, i3);
        return new Period(values, getPeriodType());
    }

    public Period withField(DurationFieldType durationFieldType, int i3) {
        if (durationFieldType == null) {
            throw new IllegalArgumentException("Field must not be null");
        }
        int[] values = getValues();
        super.setFieldInto(values, durationFieldType, i3);
        return new Period(values, getPeriodType());
    }

    public Period withFieldAdded(DurationFieldType durationFieldType, int i3) {
        if (durationFieldType == null) {
            throw new IllegalArgumentException("Field must not be null");
        }
        if (i3 == 0) {
            return this;
        }
        int[] values = getValues();
        super.addFieldInto(values, durationFieldType, i3);
        return new Period(values, getPeriodType());
    }

    public Period withFields(j jVar) {
        return jVar == null ? this : new Period(super.mergePeriodInto(getValues(), jVar), getPeriodType());
    }

    public Period withHours(int i3) {
        int[] values = getValues();
        getPeriodType().setIndexedField(this, PeriodType.HOUR_INDEX, values, i3);
        return new Period(values, getPeriodType());
    }

    public Period withMillis(int i3) {
        int[] values = getValues();
        getPeriodType().setIndexedField(this, PeriodType.MILLI_INDEX, values, i3);
        return new Period(values, getPeriodType());
    }

    public Period withMinutes(int i3) {
        int[] values = getValues();
        getPeriodType().setIndexedField(this, PeriodType.MINUTE_INDEX, values, i3);
        return new Period(values, getPeriodType());
    }

    public Period withMonths(int i3) {
        int[] values = getValues();
        getPeriodType().setIndexedField(this, PeriodType.MONTH_INDEX, values, i3);
        return new Period(values, getPeriodType());
    }

    public Period withPeriodType(PeriodType periodType) {
        Map map = c.f36703a;
        if (periodType == null) {
            periodType = PeriodType.standard();
        }
        return periodType.equals(getPeriodType()) ? this : new Period(this, periodType);
    }

    public Period withSeconds(int i3) {
        int[] values = getValues();
        getPeriodType().setIndexedField(this, PeriodType.SECOND_INDEX, values, i3);
        return new Period(values, getPeriodType());
    }

    public Period withWeeks(int i3) {
        int[] values = getValues();
        getPeriodType().setIndexedField(this, PeriodType.WEEK_INDEX, values, i3);
        return new Period(values, getPeriodType());
    }

    public Period withYears(int i3) {
        int[] values = getValues();
        getPeriodType().setIndexedField(this, PeriodType.YEAR_INDEX, values, i3);
        return new Period(values, getPeriodType());
    }

    public Period(int i3, int i10, int i11, int i12) {
        super(0, 0, 0, 0, i3, i10, i11, i12, PeriodType.standard());
    }

    public static Period parse(String str, x xVar) {
        return xVar.b(str);
    }

    public Period normalizedStandard(PeriodType periodType) {
        long weeks = (((long) getWeeks()) * 604800000) + (((long) getDays()) * 86400000) + (((long) getHours()) * 3600000) + (((long) getMinutes()) * 60000) + (((long) getSeconds()) * 1000) + ((long) getMillis());
        Map map = c.f36703a;
        if (periodType == null) {
            periodType = PeriodType.standard();
        }
        Period period = new Period(weeks, periodType, ISOChronology.getInstanceUTC());
        int years = getYears();
        int months = getMonths();
        if (years == 0 && months == 0) {
            return period;
        }
        int iG = com.bumptech.glide.e.G(years, months / 12);
        int i3 = months % 12;
        if (iG != 0) {
            period = period.withYears(iG);
        }
        return i3 != 0 ? period.withMonths(i3) : period;
    }

    public Period(int i3, int i10, int i11, int i12, int i13, int i14, int i15, int i16) {
        super(i3, i10, i11, i12, i13, i14, i15, i16, PeriodType.standard());
    }

    public Period(int i3, int i10, int i11, int i12, int i13, int i14, int i15, int i16, PeriodType periodType) {
        super(i3, i10, i11, i12, i13, i14, i15, i16, periodType);
    }

    public Period(long j) {
        super(j);
    }

    public Period(long j, PeriodType periodType) {
        super(j, periodType, (a) null);
    }

    public Period(long j, a aVar) {
        super(j, (PeriodType) null, aVar);
    }

    public Period(long j, PeriodType periodType, a aVar) {
        super(j, periodType, aVar);
    }

    public Period(long j, long j2) {
        super(j, j2, null, null);
    }

    public Period(long j, long j2, PeriodType periodType) {
        super(j, j2, periodType, null);
    }

    public Period(long j, long j2, a aVar) {
        super(j, j2, null, aVar);
    }

    public Period(long j, long j2, PeriodType periodType, a aVar) {
        super(j, j2, periodType, aVar);
    }

    public Period(g gVar, g gVar2) {
        super(gVar, gVar2, (PeriodType) null);
    }

    public Period(g gVar, g gVar2, PeriodType periodType) {
        super(gVar, gVar2, periodType);
    }

    public Period(i iVar, i iVar2) {
        super(iVar, iVar2, (PeriodType) null);
    }

    public Period(i iVar, i iVar2, PeriodType periodType) {
        super(iVar, iVar2, periodType);
    }

    public Period(g gVar, f fVar) {
        super(gVar, fVar, (PeriodType) null);
    }

    public Period(g gVar, f fVar, PeriodType periodType) {
        super(gVar, fVar, periodType);
    }

    public Period(f fVar, g gVar) {
        super(fVar, gVar, (PeriodType) null);
    }

    public Period(f fVar, g gVar, PeriodType periodType) {
        super(fVar, gVar, periodType);
    }

    @Override // ye.f
    public Period toPeriod() {
        return this;
    }

    public Period(Object obj) {
        super(obj, (PeriodType) null, (a) null);
    }

    public Period(Object obj, PeriodType periodType) {
        super(obj, periodType, (a) null);
    }

    public Period(Object obj, a aVar) {
        super(obj, (PeriodType) null, aVar);
    }

    public Period(Object obj, PeriodType periodType, a aVar) {
        super(obj, periodType, aVar);
    }

    private Period(int[] iArr, PeriodType periodType) {
        super(iArr, periodType);
    }
}
