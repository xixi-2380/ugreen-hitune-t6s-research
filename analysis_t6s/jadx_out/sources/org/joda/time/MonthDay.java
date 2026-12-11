package org.joda.time;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import java.util.Map;
import kotlin.reflect.jvm.internal.impl.load.java.z;
import org.joda.convert.FromString;
import org.joda.convert.ToString;
import org.joda.time.base.BasePartial;
import org.joda.time.chrono.ISOChronology;
import org.joda.time.format.AbstractC2162a;
import org.joda.time.format.C2163b;
import org.joda.time.format.v;
import org.joda.time.format.w;
import p167n.B;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class MonthDay extends BasePartial implements Serializable {
    public static final int DAY_OF_MONTH = 1;
    private static final DateTimeFieldType[] FIELD_TYPES = {DateTimeFieldType.monthOfYear(), DateTimeFieldType.dayOfMonth()};
    public static final int MONTH_OF_YEAR = 0;
    private static final C2163b PARSER;
    private static final long serialVersionUID = 2954560699050434609L;

    static {
        z zVar = new z(10);
        zVar.K(v.f36866b0.f36796b);
        zVar.K(AbstractC2162a.a("--MM-dd").f36796b);
        PARSER = zVar.p0();
    }

    public MonthDay() {
    }

    public static MonthDay fromCalendarFields(Calendar calendar) {
        if (calendar != null) {
            return new MonthDay(calendar.get(2) + 1, calendar.get(5));
        }
        throw new IllegalArgumentException("The calendar must not be null");
    }

    public static MonthDay fromDateFields(Date date) {
        if (date != null) {
            return new MonthDay(date.getMonth() + 1, date.getDate());
        }
        throw new IllegalArgumentException("The date must not be null");
    }

    public static MonthDay now() {
        return new MonthDay();
    }

    @FromString
    public static MonthDay parse(String str) {
        return parse(str, PARSER);
    }

    private Object readResolve() {
        return !DateTimeZone.UTC.equals(getChronology().getZone()) ? new MonthDay(this, getChronology().withUTC()) : this;
    }

    public Property dayOfMonth() {
        return new Property(this, 1);
    }

    public int getDayOfMonth() {
        return getValue(1);
    }

    @Override // ye.e
    public b getField(int i3, a aVar) {
        if (i3 == 0) {
            return aVar.monthOfYear();
        }
        if (i3 == 1) {
            return aVar.dayOfMonth();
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
        return getValue(0);
    }

    public MonthDay minus(j jVar) {
        return withPeriodAdded(jVar, -1);
    }

    public MonthDay minusDays(int i3) {
        return withFieldAdded(DurationFieldType.days(), com.bumptech.glide.e.L(i3));
    }

    public MonthDay minusMonths(int i3) {
        return withFieldAdded(DurationFieldType.months(), com.bumptech.glide.e.L(i3));
    }

    public Property monthOfYear() {
        return new Property(this, 0);
    }

    public MonthDay plus(j jVar) {
        return withPeriodAdded(jVar, 1);
    }

    public MonthDay plusDays(int i3) {
        return withFieldAdded(DurationFieldType.days(), i3);
    }

    public MonthDay plusMonths(int i3) {
        return withFieldAdded(DurationFieldType.months(), i3);
    }

    public Property property(DateTimeFieldType dateTimeFieldType) {
        return new Property(this, indexOfSupported(dateTimeFieldType));
    }

    @Override // org.joda.time.base.BasePartial, org.joda.time.i
    public int size() {
        return 2;
    }

    public LocalDate toLocalDate(int i3) {
        return new LocalDate(i3, getMonthOfYear(), getDayOfMonth(), getChronology());
    }

    @ToString
    public String toString() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(DateTimeFieldType.monthOfYear());
        arrayList.add(DateTimeFieldType.dayOfMonth());
        return w.d(arrayList, true).d(this);
    }

    public MonthDay withChronologyRetainFields(a aVar) {
        Map map = c.f36703a;
        if (aVar == null) {
            aVar = ISOChronology.getInstance();
        }
        a aVarWithUTC = aVar.withUTC();
        if (aVarWithUTC == getChronology()) {
            return this;
        }
        MonthDay monthDay = new MonthDay(this, aVarWithUTC);
        aVarWithUTC.validate(monthDay, getValues());
        return monthDay;
    }

    public MonthDay withDayOfMonth(int i3) {
        return new MonthDay(this, getChronology().dayOfMonth().set(this, 1, getValues(), i3));
    }

    public MonthDay withField(DateTimeFieldType dateTimeFieldType, int i3) {
        int iIndexOfSupported = indexOfSupported(dateTimeFieldType);
        if (i3 == getValue(iIndexOfSupported)) {
            return this;
        }
        return new MonthDay(this, getField(iIndexOfSupported).set(this, iIndexOfSupported, getValues(), i3));
    }

    public MonthDay withFieldAdded(DurationFieldType durationFieldType, int i3) {
        int iIndexOfSupported = indexOfSupported(durationFieldType);
        if (i3 == 0) {
            return this;
        }
        return new MonthDay(this, getField(iIndexOfSupported).add(this, iIndexOfSupported, getValues(), i3));
    }

    public MonthDay withMonthOfYear(int i3) {
        return new MonthDay(this, getChronology().monthOfYear().set(this, 0, getValues(), i3));
    }

    public MonthDay withPeriodAdded(j jVar, int i3) {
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
        return new MonthDay(this, values);
    }

    public MonthDay(DateTimeZone dateTimeZone) {
        super(ISOChronology.getInstance(dateTimeZone));
    }

    public static MonthDay now(DateTimeZone dateTimeZone) {
        if (dateTimeZone != null) {
            return new MonthDay(dateTimeZone);
        }
        throw new NullPointerException("Zone must not be null");
    }

    public static MonthDay parse(String str, C2163b c2163b) {
        LocalDate localDate = c2163b.b(str).toLocalDate();
        return new MonthDay(localDate.getMonthOfYear(), localDate.getDayOfMonth());
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class Property extends org.joda.time.field.a implements Serializable {
        private static final long serialVersionUID = 5727734012190224363L;
        private final MonthDay iBase;
        private final int iFieldIndex;

        public Property(MonthDay monthDay, int i3) {
            this.iBase = monthDay;
            this.iFieldIndex = i3;
        }

        public MonthDay addToCopy(int i3) {
            return new MonthDay(this.iBase, getField().add(this.iBase, this.iFieldIndex, this.iBase.getValues(), i3));
        }

        public MonthDay addWrapFieldToCopy(int i3) {
            return new MonthDay(this.iBase, getField().addWrapField(this.iBase, this.iFieldIndex, this.iBase.getValues(), i3));
        }

        @Override // org.joda.time.field.a
        public int get() {
            return this.iBase.getValue(this.iFieldIndex);
        }

        @Override // org.joda.time.field.a
        public b getField() {
            return this.iBase.getField(this.iFieldIndex);
        }

        public MonthDay getMonthDay() {
            return this.iBase;
        }

        @Override // org.joda.time.field.a
        public i getReadablePartial() {
            return this.iBase;
        }

        public MonthDay setCopy(int i3) {
            return new MonthDay(this.iBase, getField().set(this.iBase, this.iFieldIndex, this.iBase.getValues(), i3));
        }

        public MonthDay setCopy(String str, Locale locale) {
            return new MonthDay(this.iBase, getField().set(this.iBase, this.iFieldIndex, this.iBase.getValues(), str, locale));
        }

        public MonthDay setCopy(String str) {
            return setCopy(str, null);
        }
    }

    public MonthDay(a aVar) {
        super(aVar);
    }

    public MonthDay(long j) {
        super(j);
    }

    public static MonthDay now(a aVar) {
        if (aVar != null) {
            return new MonthDay(aVar);
        }
        throw new NullPointerException("Chronology must not be null");
    }

    public MonthDay(long j, a aVar) {
        super(j, aVar);
    }

    @Override // org.joda.time.base.BasePartial
    public String toString(String str) {
        if (str == null) {
            return toString();
        }
        return AbstractC2162a.a(str).d(this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MonthDay(Object obj, a aVar) {
        super(obj, aVar == null ? ISOChronology.getInstance() : aVar, v.f36866b0);
        Map map = c.f36703a;
    }

    @Override // org.joda.time.base.BasePartial
    public String toString(String str, Locale locale) throws IllegalArgumentException {
        if (str == null) {
            return toString();
        }
        return AbstractC2162a.a(str).i(locale).d(this);
    }

    public MonthDay(int i3, int i10) {
        this(i3, i10, null);
    }

    public MonthDay(int i3, int i10, a aVar) {
        super(new int[]{i3, i10}, aVar);
    }

    public MonthDay(MonthDay monthDay, int[] iArr) {
        super(monthDay, iArr);
    }

    public MonthDay(MonthDay monthDay, a aVar) {
        super((BasePartial) monthDay, aVar);
    }

    public MonthDay(Object obj) {
        super(obj, null, v.f36866b0);
    }
}
