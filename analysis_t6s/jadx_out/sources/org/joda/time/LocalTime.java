package org.joda.time;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.Calendar;
import java.util.Date;
import java.util.HashSet;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import org.joda.convert.FromString;
import org.joda.convert.ToString;
import org.joda.time.chrono.ISOChronology;
import org.joda.time.field.AbstractReadableInstantFieldProperty;
import org.joda.time.format.AbstractC2162a;
import org.joda.time.format.C2163b;
import org.joda.time.format.v;
import p167n.B;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class LocalTime extends ye.g implements Serializable {
    private static final int HOUR_OF_DAY = 0;
    public static final LocalTime MIDNIGHT = new LocalTime(0, 0, 0, 0);
    private static final int MILLIS_OF_SECOND = 3;
    private static final int MINUTE_OF_HOUR = 1;
    private static final int SECOND_OF_MINUTE = 2;
    private static final Set<DurationFieldType> TIME_DURATION_TYPES;
    private static final long serialVersionUID = -12873158713873L;
    private final a iChronology;
    private final long iLocalMillis;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static final class Property extends AbstractReadableInstantFieldProperty {
        private static final long serialVersionUID = -325842547277223L;
        private transient b iField;
        private transient LocalTime iInstant;

        public Property(LocalTime localTime, b bVar) {
            this.iInstant = localTime;
            this.iField = bVar;
        }

        private void readObject(ObjectInputStream objectInputStream) throws IOException, ClassNotFoundException {
            this.iInstant = (LocalTime) objectInputStream.readObject();
            this.iField = ((DateTimeFieldType) objectInputStream.readObject()).getField(this.iInstant.getChronology());
        }

        private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
            objectOutputStream.writeObject(this.iInstant);
            objectOutputStream.writeObject(this.iField.getType());
        }

        public LocalTime addCopy(int i3) {
            LocalTime localTime = this.iInstant;
            return localTime.withLocalMillis(this.iField.add(localTime.getLocalMillis(), i3));
        }

        public LocalTime addNoWrapToCopy(int i3) {
            long jAdd = this.iField.add(this.iInstant.getLocalMillis(), i3);
            if (this.iInstant.getChronology().millisOfDay().get(jAdd) == jAdd) {
                return this.iInstant.withLocalMillis(jAdd);
            }
            throw new IllegalArgumentException("The addition exceeded the boundaries of LocalTime");
        }

        public LocalTime addWrapFieldToCopy(int i3) {
            LocalTime localTime = this.iInstant;
            return localTime.withLocalMillis(this.iField.addWrapField(localTime.getLocalMillis(), i3));
        }

        @Override // org.joda.time.field.AbstractReadableInstantFieldProperty
        public a getChronology() {
            return this.iInstant.getChronology();
        }

        @Override // org.joda.time.field.AbstractReadableInstantFieldProperty
        public b getField() {
            return this.iField;
        }

        public LocalTime getLocalTime() {
            return this.iInstant;
        }

        @Override // org.joda.time.field.AbstractReadableInstantFieldProperty
        public long getMillis() {
            return this.iInstant.getLocalMillis();
        }

        public LocalTime roundCeilingCopy() {
            LocalTime localTime = this.iInstant;
            return localTime.withLocalMillis(this.iField.roundCeiling(localTime.getLocalMillis()));
        }

        public LocalTime roundFloorCopy() {
            LocalTime localTime = this.iInstant;
            return localTime.withLocalMillis(this.iField.roundFloor(localTime.getLocalMillis()));
        }

        public LocalTime roundHalfCeilingCopy() {
            LocalTime localTime = this.iInstant;
            return localTime.withLocalMillis(this.iField.roundHalfCeiling(localTime.getLocalMillis()));
        }

        public LocalTime roundHalfEvenCopy() {
            LocalTime localTime = this.iInstant;
            return localTime.withLocalMillis(this.iField.roundHalfEven(localTime.getLocalMillis()));
        }

        public LocalTime roundHalfFloorCopy() {
            LocalTime localTime = this.iInstant;
            return localTime.withLocalMillis(this.iField.roundHalfFloor(localTime.getLocalMillis()));
        }

        public LocalTime setCopy(int i3) {
            LocalTime localTime = this.iInstant;
            return localTime.withLocalMillis(this.iField.set(localTime.getLocalMillis(), i3));
        }

        public LocalTime withMaximumValue() {
            return setCopy(getMaximumValue());
        }

        public LocalTime withMinimumValue() {
            return setCopy(getMinimumValue());
        }

        public LocalTime addCopy(long j) {
            LocalTime localTime = this.iInstant;
            return localTime.withLocalMillis(this.iField.add(localTime.getLocalMillis(), j));
        }

        public LocalTime setCopy(String str, Locale locale) {
            LocalTime localTime = this.iInstant;
            return localTime.withLocalMillis(this.iField.set(localTime.getLocalMillis(), str, locale));
        }

        public LocalTime setCopy(String str) {
            return setCopy(str, null);
        }
    }

    static {
        HashSet hashSet = new HashSet();
        TIME_DURATION_TYPES = hashSet;
        hashSet.add(DurationFieldType.millis());
        hashSet.add(DurationFieldType.seconds());
        hashSet.add(DurationFieldType.minutes());
        hashSet.add(DurationFieldType.hours());
    }

    public LocalTime(int i3, int i10, int i11, int i12, a aVar) {
        Map map = c.f36703a;
        a aVarWithUTC = (aVar == null ? ISOChronology.getInstance() : aVar).withUTC();
        long dateTimeMillis = aVarWithUTC.getDateTimeMillis(0L, i3, i10, i11, i12);
        this.iChronology = aVarWithUTC;
        this.iLocalMillis = dateTimeMillis;
    }

    public static LocalTime fromCalendarFields(Calendar calendar) {
        if (calendar != null) {
            return new LocalTime(calendar.get(11), calendar.get(12), calendar.get(13), calendar.get(14));
        }
        throw new IllegalArgumentException("The calendar must not be null");
    }

    public static LocalTime fromDateFields(Date date) {
        if (date != null) {
            return new LocalTime(date.getHours(), date.getMinutes(), date.getSeconds(), (((int) (date.getTime() % 1000)) + 1000) % 1000);
        }
        throw new IllegalArgumentException("The date must not be null");
    }

    public static LocalTime fromMillisOfDay(long j) {
        return fromMillisOfDay(j, null);
    }

    public static LocalTime now() {
        return new LocalTime();
    }

    public static LocalTime parse(String str, C2163b c2163b) {
        return c2163b.b(str).toLocalTime();
    }

    private Object readResolve() {
        a aVar = this.iChronology;
        if (aVar == null) {
            return new LocalTime(this.iLocalMillis, ISOChronology.getInstanceUTC());
        }
        return !DateTimeZone.UTC.equals(aVar.getZone()) ? new LocalTime(this.iLocalMillis, this.iChronology.withUTC()) : this;
    }

    @Override // ye.e
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof LocalTime) {
            LocalTime localTime = (LocalTime) obj;
            if (this.iChronology.equals(localTime.iChronology)) {
                return this.iLocalMillis == localTime.iLocalMillis;
            }
        }
        return super.equals(obj);
    }

    @Override // ye.e, org.joda.time.i
    public int get(DateTimeFieldType dateTimeFieldType) {
        if (dateTimeFieldType == null) {
            throw new IllegalArgumentException("The DateTimeFieldType must not be null");
        }
        if (isSupported(dateTimeFieldType)) {
            return dateTimeFieldType.getField(getChronology()).get(getLocalMillis());
        }
        throw new IllegalArgumentException("Field '" + dateTimeFieldType + "' is not supported");
    }

    @Override // org.joda.time.i
    public a getChronology() {
        return this.iChronology;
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

    public int getHourOfDay() {
        return getChronology().hourOfDay().get(getLocalMillis());
    }

    @Override // ye.g
    public long getLocalMillis() {
        return this.iLocalMillis;
    }

    public int getMillisOfDay() {
        return getChronology().millisOfDay().get(getLocalMillis());
    }

    public int getMillisOfSecond() {
        return getChronology().millisOfSecond().get(getLocalMillis());
    }

    public int getMinuteOfHour() {
        return getChronology().minuteOfHour().get(getLocalMillis());
    }

    public int getSecondOfMinute() {
        return getChronology().secondOfMinute().get(getLocalMillis());
    }

    @Override // org.joda.time.i
    public int getValue(int i3) {
        if (i3 == 0) {
            return getChronology().hourOfDay().get(getLocalMillis());
        }
        if (i3 == 1) {
            return getChronology().minuteOfHour().get(getLocalMillis());
        }
        if (i3 == 2) {
            return getChronology().secondOfMinute().get(getLocalMillis());
        }
        if (i3 == 3) {
            return getChronology().millisOfSecond().get(getLocalMillis());
        }
        throw new IndexOutOfBoundsException(B.b(i3, "Invalid index: "));
    }

    public Property hourOfDay() {
        return new Property(this, getChronology().hourOfDay());
    }

    @Override // ye.e, org.joda.time.i
    public boolean isSupported(DateTimeFieldType dateTimeFieldType) {
        if (dateTimeFieldType == null || !isSupported(dateTimeFieldType.getDurationType())) {
            return false;
        }
        DurationFieldType rangeDurationType = dateTimeFieldType.getRangeDurationType();
        return isSupported(rangeDurationType) || rangeDurationType == DurationFieldType.days();
    }

    public Property millisOfDay() {
        return new Property(this, getChronology().millisOfDay());
    }

    public Property millisOfSecond() {
        return new Property(this, getChronology().millisOfSecond());
    }

    public LocalTime minus(j jVar) {
        return withPeriodAdded(jVar, -1);
    }

    public LocalTime minusHours(int i3) {
        return i3 == 0 ? this : withLocalMillis(getChronology().hours().subtract(getLocalMillis(), i3));
    }

    public LocalTime minusMillis(int i3) {
        return i3 == 0 ? this : withLocalMillis(getChronology().millis().subtract(getLocalMillis(), i3));
    }

    public LocalTime minusMinutes(int i3) {
        return i3 == 0 ? this : withLocalMillis(getChronology().minutes().subtract(getLocalMillis(), i3));
    }

    public LocalTime minusSeconds(int i3) {
        return i3 == 0 ? this : withLocalMillis(getChronology().seconds().subtract(getLocalMillis(), i3));
    }

    public Property minuteOfHour() {
        return new Property(this, getChronology().minuteOfHour());
    }

    public LocalTime plus(j jVar) {
        return withPeriodAdded(jVar, 1);
    }

    public LocalTime plusHours(int i3) {
        return i3 == 0 ? this : withLocalMillis(getChronology().hours().add(getLocalMillis(), i3));
    }

    public LocalTime plusMillis(int i3) {
        return i3 == 0 ? this : withLocalMillis(getChronology().millis().add(getLocalMillis(), i3));
    }

    public LocalTime plusMinutes(int i3) {
        return i3 == 0 ? this : withLocalMillis(getChronology().minutes().add(getLocalMillis(), i3));
    }

    public LocalTime plusSeconds(int i3) {
        return i3 == 0 ? this : withLocalMillis(getChronology().seconds().add(getLocalMillis(), i3));
    }

    public Property property(DateTimeFieldType dateTimeFieldType) {
        if (dateTimeFieldType == null) {
            throw new IllegalArgumentException("The DateTimeFieldType must not be null");
        }
        if (isSupported(dateTimeFieldType)) {
            return new Property(this, dateTimeFieldType.getField(getChronology()));
        }
        throw new IllegalArgumentException("Field '" + dateTimeFieldType + "' is not supported");
    }

    public Property secondOfMinute() {
        return new Property(this, getChronology().secondOfMinute());
    }

    @Override // org.joda.time.i
    public int size() {
        return 4;
    }

    public DateTime toDateTimeToday() {
        return toDateTimeToday(null);
    }

    @ToString
    public String toString() {
        return v.f36838A.d(this);
    }

    public LocalTime withField(DateTimeFieldType dateTimeFieldType, int i3) {
        if (dateTimeFieldType == null) {
            throw new IllegalArgumentException("Field must not be null");
        }
        if (isSupported(dateTimeFieldType)) {
            return withLocalMillis(dateTimeFieldType.getField(getChronology()).set(getLocalMillis(), i3));
        }
        throw new IllegalArgumentException("Field '" + dateTimeFieldType + "' is not supported");
    }

    public LocalTime withFieldAdded(DurationFieldType durationFieldType, int i3) {
        if (durationFieldType == null) {
            throw new IllegalArgumentException("Field must not be null");
        }
        if (isSupported(durationFieldType)) {
            return i3 == 0 ? this : withLocalMillis(durationFieldType.getField(getChronology()).add(getLocalMillis(), i3));
        }
        throw new IllegalArgumentException("Field '" + durationFieldType + "' is not supported");
    }

    public LocalTime withFields(i iVar) {
        return iVar == null ? this : withLocalMillis(getChronology().set(iVar, getLocalMillis()));
    }

    public LocalTime withHourOfDay(int i3) {
        return withLocalMillis(getChronology().hourOfDay().set(getLocalMillis(), i3));
    }

    public LocalTime withLocalMillis(long j) {
        return j == getLocalMillis() ? this : new LocalTime(j, getChronology());
    }

    public LocalTime withMillisOfDay(int i3) {
        return withLocalMillis(getChronology().millisOfDay().set(getLocalMillis(), i3));
    }

    public LocalTime withMillisOfSecond(int i3) {
        return withLocalMillis(getChronology().millisOfSecond().set(getLocalMillis(), i3));
    }

    public LocalTime withMinuteOfHour(int i3) {
        return withLocalMillis(getChronology().minuteOfHour().set(getLocalMillis(), i3));
    }

    public LocalTime withPeriodAdded(j jVar, int i3) {
        return (jVar == null || i3 == 0) ? this : withLocalMillis(getChronology().add(jVar, getLocalMillis(), i3));
    }

    public LocalTime withSecondOfMinute(int i3) {
        return withLocalMillis(getChronology().secondOfMinute().set(getLocalMillis(), i3));
    }

    public static LocalTime fromMillisOfDay(long j, a aVar) {
        Map map = c.f36703a;
        if (aVar == null) {
            aVar = ISOChronology.getInstance();
        }
        return new LocalTime(j, aVar.withUTC());
    }

    public static LocalTime now(DateTimeZone dateTimeZone) {
        if (dateTimeZone != null) {
            return new LocalTime(dateTimeZone);
        }
        throw new NullPointerException("Zone must not be null");
    }

    @Override // ye.e, java.lang.Comparable
    public int compareTo(i iVar) {
        if (this == iVar) {
            return 0;
        }
        if (iVar instanceof LocalTime) {
            LocalTime localTime = (LocalTime) iVar;
            if (this.iChronology.equals(localTime.iChronology)) {
                long j = this.iLocalMillis;
                long j2 = localTime.iLocalMillis;
                if (j < j2) {
                    return -1;
                }
                return j == j2 ? 0 : 1;
            }
        }
        return super.compareTo(iVar);
    }

    public DateTime toDateTimeToday(DateTimeZone dateTimeZone) {
        a aVarWithZone = getChronology().withZone(dateTimeZone);
        Map map = c.f36703a;
        return new DateTime(aVarWithZone.set(this, System.currentTimeMillis()), aVarWithZone);
    }

    @FromString
    public static LocalTime parse(String str) {
        return parse(str, v.f36869d0);
    }

    public String toString(String str) {
        if (str == null) {
            return toString();
        }
        return AbstractC2162a.a(str).d(this);
    }

    public static LocalTime now(a aVar) {
        if (aVar != null) {
            return new LocalTime(aVar);
        }
        throw new NullPointerException("Chronology must not be null");
    }

    public boolean isSupported(DurationFieldType durationFieldType) {
        if (durationFieldType == null) {
            return false;
        }
        d field = durationFieldType.getField(getChronology());
        if (TIME_DURATION_TYPES.contains(durationFieldType) || field.getUnitMillis() < getChronology().days().getUnitMillis()) {
            return field.isSupported();
        }
        return false;
    }

    public String toString(String str, Locale locale) throws IllegalArgumentException {
        if (str == null) {
            return toString();
        }
        return AbstractC2162a.a(str).i(locale).d(this);
    }

    public LocalTime(long j, a aVar) {
        Map map = c.f36703a;
        aVar = aVar == null ? ISOChronology.getInstance() : aVar;
        long millisKeepLocal = aVar.getZone().getMillisKeepLocal(DateTimeZone.UTC, j);
        a aVarWithUTC = aVar.withUTC();
        this.iLocalMillis = aVarWithUTC.millisOfDay().get(millisKeepLocal);
        this.iChronology = aVarWithUTC;
    }

    public LocalTime(Object obj, a aVar) {
        ze.i iVarG = U2.a.e().g(obj);
        a aVarA = iVarG.a(obj, aVar);
        Map map = c.f36703a;
        aVarA = aVarA == null ? ISOChronology.getInstance() : aVarA;
        a aVarWithUTC = aVarA.withUTC();
        this.iChronology = aVarWithUTC;
        int[] iArrG = iVarG.g(this, obj, aVarA, v.f36869d0);
        this.iLocalMillis = aVarWithUTC.getDateTimeMillis(0L, iArrG[0], iArrG[1], iArrG[2], iArrG[3]);
    }

    public LocalTime(Object obj, DateTimeZone dateTimeZone) {
        ze.i iVarG = U2.a.e().g(obj);
        a aVarB = iVarG.b(obj, dateTimeZone);
        Map map = c.f36703a;
        aVarB = aVarB == null ? ISOChronology.getInstance() : aVarB;
        a aVarWithUTC = aVarB.withUTC();
        this.iChronology = aVarWithUTC;
        int[] iArrG = iVarG.g(this, obj, aVarB, v.f36869d0);
        this.iLocalMillis = aVarWithUTC.getDateTimeMillis(0L, iArrG[0], iArrG[1], iArrG[2], iArrG[3]);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LocalTime() {
        this(System.currentTimeMillis(), ISOChronology.getInstance());
        Map map = c.f36703a;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LocalTime(DateTimeZone dateTimeZone) {
        this(System.currentTimeMillis(), ISOChronology.getInstance(dateTimeZone));
        Map map = c.f36703a;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LocalTime(a aVar) {
        this(System.currentTimeMillis(), aVar);
        Map map = c.f36703a;
    }

    public LocalTime(long j) {
        this(j, ISOChronology.getInstance());
    }

    public LocalTime(long j, DateTimeZone dateTimeZone) {
        this(j, ISOChronology.getInstance(dateTimeZone));
    }

    public LocalTime(Object obj) {
        this(obj, (a) null);
    }

    public LocalTime(int i3, int i10) {
        this(i3, i10, 0, 0, ISOChronology.getInstanceUTC());
    }

    public LocalTime(int i3, int i10, int i11) {
        this(i3, i10, i11, 0, ISOChronology.getInstanceUTC());
    }

    public LocalTime(int i3, int i10, int i11, int i12) {
        this(i3, i10, i11, i12, ISOChronology.getInstanceUTC());
    }
}
