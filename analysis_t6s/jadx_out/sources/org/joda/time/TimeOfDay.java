package org.joda.time;

import java.io.Serializable;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import java.util.Map;
import org.joda.time.base.BasePartial;
import org.joda.time.chrono.ISOChronology;
import org.joda.time.format.v;
import p167n.B;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
@Deprecated
public final class TimeOfDay extends BasePartial implements Serializable {
    public static final int HOUR_OF_DAY = 0;
    public static final int MILLIS_OF_SECOND = 3;
    public static final int MINUTE_OF_HOUR = 1;
    public static final int SECOND_OF_MINUTE = 2;
    private static final long serialVersionUID = 3633353405803318660L;
    private static final DateTimeFieldType[] FIELD_TYPES = {DateTimeFieldType.hourOfDay(), DateTimeFieldType.minuteOfHour(), DateTimeFieldType.secondOfMinute(), DateTimeFieldType.millisOfSecond()};
    public static final TimeOfDay MIDNIGHT = new TimeOfDay(0, 0, 0, 0);

    public TimeOfDay() {
    }

    public static TimeOfDay fromCalendarFields(Calendar calendar) {
        if (calendar != null) {
            return new TimeOfDay(calendar.get(11), calendar.get(12), calendar.get(13), calendar.get(14));
        }
        throw new IllegalArgumentException("The calendar must not be null");
    }

    public static TimeOfDay fromDateFields(Date date) {
        if (date != null) {
            return new TimeOfDay(date.getHours(), date.getMinutes(), date.getSeconds(), (((int) (date.getTime() % 1000)) + 1000) % 1000);
        }
        throw new IllegalArgumentException("The date must not be null");
    }

    public static TimeOfDay fromMillisOfDay(long j) {
        return fromMillisOfDay(j, null);
    }

    @Override // ye.e
    public b getField(int i3, a aVar) {
        if (i3 == 0) {
            return aVar.hourOfDay();
        }
        if (i3 == 1) {
            return aVar.minuteOfHour();
        }
        if (i3 == 2) {
            return aVar.secondOfMinute();
        }
        if (i3 == 3) {
            return aVar.millisOfSecond();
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

    public int getHourOfDay() {
        return getValue(0);
    }

    public int getMillisOfSecond() {
        return getValue(3);
    }

    public int getMinuteOfHour() {
        return getValue(1);
    }

    public int getSecondOfMinute() {
        return getValue(2);
    }

    public Property hourOfDay() {
        return new Property(this, 0);
    }

    public Property millisOfSecond() {
        return new Property(this, 3);
    }

    public TimeOfDay minus(j jVar) {
        return withPeriodAdded(jVar, -1);
    }

    public TimeOfDay minusHours(int i3) {
        return withFieldAdded(DurationFieldType.hours(), com.bumptech.glide.e.L(i3));
    }

    public TimeOfDay minusMillis(int i3) {
        return withFieldAdded(DurationFieldType.millis(), com.bumptech.glide.e.L(i3));
    }

    public TimeOfDay minusMinutes(int i3) {
        return withFieldAdded(DurationFieldType.minutes(), com.bumptech.glide.e.L(i3));
    }

    public TimeOfDay minusSeconds(int i3) {
        return withFieldAdded(DurationFieldType.seconds(), com.bumptech.glide.e.L(i3));
    }

    public Property minuteOfHour() {
        return new Property(this, 1);
    }

    public TimeOfDay plus(j jVar) {
        return withPeriodAdded(jVar, 1);
    }

    public TimeOfDay plusHours(int i3) {
        return withFieldAdded(DurationFieldType.hours(), i3);
    }

    public TimeOfDay plusMillis(int i3) {
        return withFieldAdded(DurationFieldType.millis(), i3);
    }

    public TimeOfDay plusMinutes(int i3) {
        return withFieldAdded(DurationFieldType.minutes(), i3);
    }

    public TimeOfDay plusSeconds(int i3) {
        return withFieldAdded(DurationFieldType.seconds(), i3);
    }

    public Property property(DateTimeFieldType dateTimeFieldType) {
        return new Property(this, indexOfSupported(dateTimeFieldType));
    }

    public Property secondOfMinute() {
        return new Property(this, 2);
    }

    @Override // org.joda.time.base.BasePartial, org.joda.time.i
    public int size() {
        return 4;
    }

    public DateTime toDateTimeToday() {
        return toDateTimeToday(null);
    }

    public LocalTime toLocalTime() {
        return new LocalTime(getHourOfDay(), getMinuteOfHour(), getSecondOfMinute(), getMillisOfSecond(), getChronology());
    }

    public String toString() {
        return v.f36840C.d(this);
    }

    public TimeOfDay withChronologyRetainFields(a aVar) {
        Map map = c.f36703a;
        if (aVar == null) {
            aVar = ISOChronology.getInstance();
        }
        a aVarWithUTC = aVar.withUTC();
        if (aVarWithUTC == getChronology()) {
            return this;
        }
        TimeOfDay timeOfDay = new TimeOfDay(this, aVarWithUTC);
        aVarWithUTC.validate(timeOfDay, getValues());
        return timeOfDay;
    }

    public TimeOfDay withField(DateTimeFieldType dateTimeFieldType, int i3) {
        int iIndexOfSupported = indexOfSupported(dateTimeFieldType);
        if (i3 == getValue(iIndexOfSupported)) {
            return this;
        }
        return new TimeOfDay(this, getField(iIndexOfSupported).set(this, iIndexOfSupported, getValues(), i3));
    }

    public TimeOfDay withFieldAdded(DurationFieldType durationFieldType, int i3) {
        int iIndexOfSupported = indexOfSupported(durationFieldType);
        if (i3 == 0) {
            return this;
        }
        return new TimeOfDay(this, getField(iIndexOfSupported).addWrapPartial(this, iIndexOfSupported, getValues(), i3));
    }

    public TimeOfDay withHourOfDay(int i3) {
        return new TimeOfDay(this, getChronology().hourOfDay().set(this, 0, getValues(), i3));
    }

    public TimeOfDay withMillisOfSecond(int i3) {
        return new TimeOfDay(this, getChronology().millisOfSecond().set(this, 3, getValues(), i3));
    }

    public TimeOfDay withMinuteOfHour(int i3) {
        return new TimeOfDay(this, getChronology().minuteOfHour().set(this, 1, getValues(), i3));
    }

    public TimeOfDay withPeriodAdded(j jVar, int i3) {
        if (jVar == null || i3 == 0) {
            return this;
        }
        int[] values = getValues();
        for (int i10 = 0; i10 < jVar.size(); i10++) {
            int iIndexOf = indexOf(jVar.getFieldType(i10));
            if (iIndexOf >= 0) {
                values = getField(iIndexOf).addWrapPartial(this, iIndexOf, values, com.bumptech.glide.e.I(jVar.getValue(i10), i3));
            }
        }
        return new TimeOfDay(this, values);
    }

    public TimeOfDay withSecondOfMinute(int i3) {
        return new TimeOfDay(this, getChronology().secondOfMinute().set(this, 2, getValues(), i3));
    }

    public TimeOfDay(DateTimeZone dateTimeZone) {
        super(ISOChronology.getInstance(dateTimeZone));
    }

    public static TimeOfDay fromMillisOfDay(long j, a aVar) {
        Map map = c.f36703a;
        if (aVar == null) {
            aVar = ISOChronology.getInstance();
        }
        return new TimeOfDay(j, aVar.withUTC());
    }

    public DateTime toDateTimeToday(DateTimeZone dateTimeZone) {
        a aVarWithZone = getChronology().withZone(dateTimeZone);
        Map map = c.f36703a;
        return new DateTime(aVarWithZone.set(this, System.currentTimeMillis()), aVarWithZone);
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Deprecated
    public static class Property extends org.joda.time.field.a implements Serializable {
        private static final long serialVersionUID = 5598459141741063833L;
        private final int iFieldIndex;
        private final TimeOfDay iTimeOfDay;

        public Property(TimeOfDay timeOfDay, int i3) {
            this.iTimeOfDay = timeOfDay;
            this.iFieldIndex = i3;
        }

        public TimeOfDay addNoWrapToCopy(int i3) {
            return new TimeOfDay(this.iTimeOfDay, getField().add(this.iTimeOfDay, this.iFieldIndex, this.iTimeOfDay.getValues(), i3));
        }

        public TimeOfDay addToCopy(int i3) {
            return new TimeOfDay(this.iTimeOfDay, getField().addWrapPartial(this.iTimeOfDay, this.iFieldIndex, this.iTimeOfDay.getValues(), i3));
        }

        public TimeOfDay addWrapFieldToCopy(int i3) {
            return new TimeOfDay(this.iTimeOfDay, getField().addWrapField(this.iTimeOfDay, this.iFieldIndex, this.iTimeOfDay.getValues(), i3));
        }

        @Override // org.joda.time.field.a
        public int get() {
            return this.iTimeOfDay.getValue(this.iFieldIndex);
        }

        @Override // org.joda.time.field.a
        public b getField() {
            return this.iTimeOfDay.getField(this.iFieldIndex);
        }

        @Override // org.joda.time.field.a
        public i getReadablePartial() {
            return this.iTimeOfDay;
        }

        public TimeOfDay getTimeOfDay() {
            return this.iTimeOfDay;
        }

        public TimeOfDay setCopy(int i3) {
            return new TimeOfDay(this.iTimeOfDay, getField().set(this.iTimeOfDay, this.iFieldIndex, this.iTimeOfDay.getValues(), i3));
        }

        public TimeOfDay withMaximumValue() {
            return setCopy(getMaximumValue());
        }

        public TimeOfDay withMinimumValue() {
            return setCopy(getMinimumValue());
        }

        public TimeOfDay setCopy(String str, Locale locale) {
            return new TimeOfDay(this.iTimeOfDay, getField().set(this.iTimeOfDay, this.iFieldIndex, this.iTimeOfDay.getValues(), str, locale));
        }

        public TimeOfDay setCopy(String str) {
            return setCopy(str, null);
        }
    }

    public TimeOfDay(a aVar) {
        super(aVar);
    }

    public TimeOfDay(long j) {
        super(j);
    }

    public TimeOfDay(long j, a aVar) {
        super(j, aVar);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TimeOfDay(Object obj, a aVar) {
        super(obj, aVar == null ? ISOChronology.getInstance() : aVar, v.f36867c0);
        Map map = c.f36703a;
    }

    public TimeOfDay(int i3, int i10) {
        this(i3, i10, 0, 0, null);
    }

    public TimeOfDay(int i3, int i10, a aVar) {
        this(i3, i10, 0, 0, aVar);
    }

    public TimeOfDay(int i3, int i10, int i11) {
        this(i3, i10, i11, 0, null);
    }

    public TimeOfDay(int i3, int i10, int i11, a aVar) {
        this(i3, i10, i11, 0, aVar);
    }

    public TimeOfDay(int i3, int i10, int i11, int i12) {
        this(i3, i10, i11, i12, null);
    }

    public TimeOfDay(int i3, int i10, int i11, int i12, a aVar) {
        super(new int[]{i3, i10, i11, i12}, aVar);
    }

    public TimeOfDay(TimeOfDay timeOfDay, int[] iArr) {
        super(timeOfDay, iArr);
    }

    public TimeOfDay(TimeOfDay timeOfDay, a aVar) {
        super((BasePartial) timeOfDay, aVar);
    }

    public TimeOfDay(Object obj) {
        super(obj, null, v.f36867c0);
    }
}
