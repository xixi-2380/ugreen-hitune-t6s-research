package org.joda.time;

import java.io.Serializable;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import java.util.Map;
import org.joda.convert.FromString;
import org.joda.convert.ToString;
import org.joda.time.base.BasePartial;
import org.joda.time.chrono.ISOChronology;
import org.joda.time.format.AbstractC2162a;
import org.joda.time.format.C2163b;
import org.joda.time.format.v;
import p167n.B;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class YearMonth extends BasePartial implements Serializable {
    private static final DateTimeFieldType[] FIELD_TYPES = {DateTimeFieldType.year(), DateTimeFieldType.monthOfYear()};
    public static final int MONTH_OF_YEAR = 1;
    public static final int YEAR = 0;
    private static final long serialVersionUID = 797544782896179L;

    public YearMonth() {
    }

    public static YearMonth fromCalendarFields(Calendar calendar) {
        if (calendar != null) {
            return new YearMonth(calendar.get(1), calendar.get(2) + 1);
        }
        throw new IllegalArgumentException("The calendar must not be null");
    }

    public static YearMonth fromDateFields(Date date) {
        if (date != null) {
            return new YearMonth(date.getYear() + 1900, date.getMonth() + 1);
        }
        throw new IllegalArgumentException("The date must not be null");
    }

    public static YearMonth now() {
        return new YearMonth();
    }

    public static YearMonth parse(String str, C2163b c2163b) {
        LocalDate localDate = c2163b.b(str).toLocalDate();
        return new YearMonth(localDate.getYear(), localDate.getMonthOfYear());
    }

    private Object readResolve() {
        return !DateTimeZone.UTC.equals(getChronology().getZone()) ? new YearMonth(this, getChronology().withUTC()) : this;
    }

    @Override // ye.e
    public b getField(int i3, a aVar) {
        if (i3 == 0) {
            return aVar.year();
        }
        if (i3 == 1) {
            return aVar.monthOfYear();
        }
        throw new IndexOutOfBoundsException(B.b(i3, "Invalid index: "));
    }

    @Override // ye.e, org.joda.time.i
    public DateTimeFieldType getFieldType(int i3) {
        return FIELD_TYPES[i3];
    }

    @Override // ye.e
    public DateTimeFieldType[] getFieldTypes() {
        return (DateTimeFieldType[]) FIELD_TYPES.clone();
    }

    public int getMonthOfYear() {
        return getValue(1);
    }

    public int getYear() {
        return getValue(0);
    }

    public YearMonth minus(j jVar) {
        return withPeriodAdded(jVar, -1);
    }

    public YearMonth minusMonths(int i3) {
        return withFieldAdded(DurationFieldType.months(), com.bumptech.glide.e.L(i3));
    }

    public YearMonth minusYears(int i3) {
        return withFieldAdded(DurationFieldType.years(), com.bumptech.glide.e.L(i3));
    }

    public Property monthOfYear() {
        return new Property(this, 1);
    }

    public YearMonth plus(j jVar) {
        return withPeriodAdded(jVar, 1);
    }

    public YearMonth plusMonths(int i3) {
        return withFieldAdded(DurationFieldType.months(), i3);
    }

    public YearMonth plusYears(int i3) {
        return withFieldAdded(DurationFieldType.years(), i3);
    }

    public Property property(DateTimeFieldType dateTimeFieldType) {
        return new Property(this, indexOfSupported(dateTimeFieldType));
    }

    @Override // org.joda.time.base.BasePartial, org.joda.time.i
    public int size() {
        return 2;
    }

    public Interval toInterval() {
        return toInterval(null);
    }

    public LocalDate toLocalDate(int i3) {
        return new LocalDate(getYear(), getMonthOfYear(), i3, getChronology());
    }

    @Override // org.joda.time.base.BasePartial
    public String toString(String str) {
        return str == null ? toString() : AbstractC2162a.a(str).d(this);
    }

    public YearMonth withChronologyRetainFields(a aVar) {
        Map map = c.f36703a;
        if (aVar == null) {
            aVar = ISOChronology.getInstance();
        }
        a aVarWithUTC = aVar.withUTC();
        if (aVarWithUTC == getChronology()) {
            return this;
        }
        YearMonth yearMonth = new YearMonth(this, aVarWithUTC);
        aVarWithUTC.validate(yearMonth, getValues());
        return yearMonth;
    }

    public YearMonth withField(DateTimeFieldType dateTimeFieldType, int i3) {
        int iIndexOfSupported = indexOfSupported(dateTimeFieldType);
        if (i3 == getValue(iIndexOfSupported)) {
            return this;
        }
        return new YearMonth(this, getField(iIndexOfSupported).set(this, iIndexOfSupported, getValues(), i3));
    }

    public YearMonth withFieldAdded(DurationFieldType durationFieldType, int i3) {
        int iIndexOfSupported = indexOfSupported(durationFieldType);
        if (i3 == 0) {
            return this;
        }
        return new YearMonth(this, getField(iIndexOfSupported).add(this, iIndexOfSupported, getValues(), i3));
    }

    public YearMonth withMonthOfYear(int i3) {
        return new YearMonth(this, getChronology().monthOfYear().set(this, 1, getValues(), i3));
    }

    public YearMonth withPeriodAdded(j jVar, int i3) {
        if (jVar == null || i3 == 0) {
            return this;
        }
        int[] values = getValues();
        for (int i10 = 0; i10 < jVar.size(); i10++) {
            int iIndexOf = indexOf(jVar.getFieldType(i10));
            if (iIndexOf >= 0) {
                values = getField(iIndexOf).add(this, iIndexOf, values, com.bumptech.glide.e.I(jVar.getValue(i10), i3));
            }
        }
        return new YearMonth(this, values);
    }

    public YearMonth withYear(int i3) {
        return new YearMonth(this, getChronology().year().set(this, 0, getValues(), i3));
    }

    public Property year() {
        return new Property(this, 0);
    }

    public YearMonth(DateTimeZone dateTimeZone) {
        super(ISOChronology.getInstance(dateTimeZone));
    }

    public static YearMonth now(DateTimeZone dateTimeZone) {
        if (dateTimeZone != null) {
            return new YearMonth(dateTimeZone);
        }
        throw new NullPointerException("Zone must not be null");
    }

    public Interval toInterval(DateTimeZone dateTimeZone) {
        Map map = c.f36703a;
        if (dateTimeZone == null) {
            dateTimeZone = DateTimeZone.getDefault();
        }
        return new Interval(toLocalDate(1).toDateTimeAtStartOfDay(dateTimeZone), plusMonths(1).toLocalDate(1).toDateTimeAtStartOfDay(dateTimeZone));
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class Property extends org.joda.time.field.a implements Serializable {
        private static final long serialVersionUID = 5727734012190224363L;
        private final YearMonth iBase;
        private final int iFieldIndex;

        public Property(YearMonth yearMonth, int i3) {
            this.iBase = yearMonth;
            this.iFieldIndex = i3;
        }

        public YearMonth addToCopy(int i3) {
            return new YearMonth(this.iBase, getField().add(this.iBase, this.iFieldIndex, this.iBase.getValues(), i3));
        }

        public YearMonth addWrapFieldToCopy(int i3) {
            return new YearMonth(this.iBase, getField().addWrapField(this.iBase, this.iFieldIndex, this.iBase.getValues(), i3));
        }

        @Override // org.joda.time.field.a
        public int get() {
            return this.iBase.getValue(this.iFieldIndex);
        }

        @Override // org.joda.time.field.a
        public b getField() {
            return this.iBase.getField(this.iFieldIndex);
        }

        @Override // org.joda.time.field.a
        public i getReadablePartial() {
            return this.iBase;
        }

        public YearMonth getYearMonth() {
            return this.iBase;
        }

        public YearMonth setCopy(int i3) {
            return new YearMonth(this.iBase, getField().set(this.iBase, this.iFieldIndex, this.iBase.getValues(), i3));
        }

        public YearMonth setCopy(String str, Locale locale) {
            return new YearMonth(this.iBase, getField().set(this.iBase, this.iFieldIndex, this.iBase.getValues(), str, locale));
        }

        public YearMonth setCopy(String str) {
            return setCopy(str, null);
        }
    }

    public YearMonth(a aVar) {
        super(aVar);
    }

    @Override // org.joda.time.base.BasePartial
    public String toString(String str, Locale locale) throws IllegalArgumentException {
        if (str == null) {
            return toString();
        }
        return AbstractC2162a.a(str).i(locale).d(this);
    }

    public YearMonth(long j) {
        super(j);
    }

    public static YearMonth now(a aVar) {
        if (aVar != null) {
            return new YearMonth(aVar);
        }
        throw new NullPointerException("Chronology must not be null");
    }

    @FromString
    public static YearMonth parse(String str) {
        return parse(str, v.f36866b0);
    }

    public YearMonth(long j, a aVar) {
        super(j, aVar);
    }

    @ToString
    public String toString() {
        return v.f36880n.d(this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public YearMonth(Object obj, a aVar) {
        super(obj, aVar == null ? ISOChronology.getInstance() : aVar, v.f36866b0);
        Map map = c.f36703a;
    }

    public YearMonth(int i3, int i10) {
        this(i3, i10, null);
    }

    public YearMonth(int i3, int i10, a aVar) {
        super(new int[]{i3, i10}, aVar);
    }

    public YearMonth(YearMonth yearMonth, int[] iArr) {
        super(yearMonth, iArr);
    }

    public YearMonth(YearMonth yearMonth, a aVar) {
        super((BasePartial) yearMonth, aVar);
    }

    public YearMonth(Object obj) {
        super(obj, null, v.f36866b0);
    }
}
