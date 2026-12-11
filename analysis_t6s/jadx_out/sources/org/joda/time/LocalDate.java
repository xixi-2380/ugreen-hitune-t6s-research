package org.joda.time;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.HashSet;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TimeZone;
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
public final class LocalDate extends ye.g implements Serializable {
    private static final Set<DurationFieldType> DATE_DURATION_TYPES;
    private static final int DAY_OF_MONTH = 2;
    private static final int MONTH_OF_YEAR = 1;
    private static final int YEAR = 0;
    private static final long serialVersionUID = -8775358157899L;
    private final a iChronology;
    private volatile transient int iHash;
    private final long iLocalMillis;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static final class Property extends AbstractReadableInstantFieldProperty {
        private static final long serialVersionUID = -3193829732634L;
        private transient b iField;
        private transient LocalDate iInstant;

        public Property(LocalDate localDate, b bVar) {
            this.iInstant = localDate;
            this.iField = bVar;
        }

        private void readObject(ObjectInputStream objectInputStream) throws IOException, ClassNotFoundException {
            this.iInstant = (LocalDate) objectInputStream.readObject();
            this.iField = ((DateTimeFieldType) objectInputStream.readObject()).getField(this.iInstant.getChronology());
        }

        private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
            objectOutputStream.writeObject(this.iInstant);
            objectOutputStream.writeObject(this.iField.getType());
        }

        public LocalDate addToCopy(int i3) {
            LocalDate localDate = this.iInstant;
            return localDate.withLocalMillis(this.iField.add(localDate.getLocalMillis(), i3));
        }

        public LocalDate addWrapFieldToCopy(int i3) {
            LocalDate localDate = this.iInstant;
            return localDate.withLocalMillis(this.iField.addWrapField(localDate.getLocalMillis(), i3));
        }

        @Override // org.joda.time.field.AbstractReadableInstantFieldProperty
        public a getChronology() {
            return this.iInstant.getChronology();
        }

        @Override // org.joda.time.field.AbstractReadableInstantFieldProperty
        public b getField() {
            return this.iField;
        }

        public LocalDate getLocalDate() {
            return this.iInstant;
        }

        @Override // org.joda.time.field.AbstractReadableInstantFieldProperty
        public long getMillis() {
            return this.iInstant.getLocalMillis();
        }

        public LocalDate roundCeilingCopy() {
            LocalDate localDate = this.iInstant;
            return localDate.withLocalMillis(this.iField.roundCeiling(localDate.getLocalMillis()));
        }

        public LocalDate roundFloorCopy() {
            LocalDate localDate = this.iInstant;
            return localDate.withLocalMillis(this.iField.roundFloor(localDate.getLocalMillis()));
        }

        public LocalDate roundHalfCeilingCopy() {
            LocalDate localDate = this.iInstant;
            return localDate.withLocalMillis(this.iField.roundHalfCeiling(localDate.getLocalMillis()));
        }

        public LocalDate roundHalfEvenCopy() {
            LocalDate localDate = this.iInstant;
            return localDate.withLocalMillis(this.iField.roundHalfEven(localDate.getLocalMillis()));
        }

        public LocalDate roundHalfFloorCopy() {
            LocalDate localDate = this.iInstant;
            return localDate.withLocalMillis(this.iField.roundHalfFloor(localDate.getLocalMillis()));
        }

        public LocalDate setCopy(int i3) {
            LocalDate localDate = this.iInstant;
            return localDate.withLocalMillis(this.iField.set(localDate.getLocalMillis(), i3));
        }

        public LocalDate withMaximumValue() {
            return setCopy(getMaximumValue());
        }

        public LocalDate withMinimumValue() {
            return setCopy(getMinimumValue());
        }

        public LocalDate setCopy(String str, Locale locale) {
            LocalDate localDate = this.iInstant;
            return localDate.withLocalMillis(this.iField.set(localDate.getLocalMillis(), str, locale));
        }

        public LocalDate setCopy(String str) {
            return setCopy(str, null);
        }
    }

    static {
        HashSet hashSet = new HashSet();
        DATE_DURATION_TYPES = hashSet;
        hashSet.add(DurationFieldType.days());
        hashSet.add(DurationFieldType.weeks());
        hashSet.add(DurationFieldType.months());
        hashSet.add(DurationFieldType.weekyears());
        hashSet.add(DurationFieldType.years());
        hashSet.add(DurationFieldType.centuries());
        hashSet.add(DurationFieldType.eras());
    }

    public LocalDate(int i3, int i10, int i11, a aVar) {
        Map map = c.f36703a;
        a aVarWithUTC = (aVar == null ? ISOChronology.getInstance() : aVar).withUTC();
        long dateTimeMillis = aVarWithUTC.getDateTimeMillis(i3, i10, i11, 0);
        this.iChronology = aVarWithUTC;
        this.iLocalMillis = dateTimeMillis;
    }

    public static LocalDate fromCalendarFields(Calendar calendar) {
        if (calendar == null) {
            throw new IllegalArgumentException("The calendar must not be null");
        }
        int i3 = calendar.get(0);
        int i10 = calendar.get(1);
        if (i3 != 1) {
            i10 = 1 - i10;
        }
        return new LocalDate(i10, calendar.get(2) + 1, calendar.get(5));
    }

    public static LocalDate fromDateFields(Date date) {
        if (date == null) {
            throw new IllegalArgumentException("The date must not be null");
        }
        if (date.getTime() >= 0) {
            return new LocalDate(date.getYear() + 1900, date.getMonth() + 1, date.getDate());
        }
        GregorianCalendar gregorianCalendar = new GregorianCalendar();
        gregorianCalendar.setTime(date);
        return fromCalendarFields(gregorianCalendar);
    }

    public static LocalDate now() {
        return new LocalDate();
    }

    public static LocalDate parse(String str, C2163b c2163b) {
        return c2163b.b(str).toLocalDate();
    }

    private Object readResolve() {
        a aVar = this.iChronology;
        if (aVar == null) {
            return new LocalDate(this.iLocalMillis, ISOChronology.getInstanceUTC());
        }
        return !DateTimeZone.UTC.equals(aVar.getZone()) ? new LocalDate(this.iLocalMillis, this.iChronology.withUTC()) : this;
    }

    public Property centuryOfEra() {
        return new Property(this, getChronology().centuryOfEra());
    }

    public Property dayOfMonth() {
        return new Property(this, getChronology().dayOfMonth());
    }

    public Property dayOfWeek() {
        return new Property(this, getChronology().dayOfWeek());
    }

    public Property dayOfYear() {
        return new Property(this, getChronology().dayOfYear());
    }

    @Override // ye.e
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof LocalDate) {
            LocalDate localDate = (LocalDate) obj;
            if (this.iChronology.equals(localDate.iChronology)) {
                return this.iLocalMillis == localDate.iLocalMillis;
            }
        }
        return super.equals(obj);
    }

    public Property era() {
        return new Property(this, getChronology().era());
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

    public int getCenturyOfEra() {
        return getChronology().centuryOfEra().get(getLocalMillis());
    }

    @Override // org.joda.time.i
    public a getChronology() {
        return this.iChronology;
    }

    public int getDayOfMonth() {
        return getChronology().dayOfMonth().get(getLocalMillis());
    }

    public int getDayOfWeek() {
        return getChronology().dayOfWeek().get(getLocalMillis());
    }

    public int getDayOfYear() {
        return getChronology().dayOfYear().get(getLocalMillis());
    }

    public int getEra() {
        return getChronology().era().get(getLocalMillis());
    }

    @Override // ye.e
    public b getField(int i3, a aVar) {
        if (i3 == 0) {
            return aVar.year();
        }
        if (i3 == 1) {
            return aVar.monthOfYear();
        }
        if (i3 == 2) {
            return aVar.dayOfMonth();
        }
        throw new IndexOutOfBoundsException(B.b(i3, "Invalid index: "));
    }

    @Override // ye.g
    public long getLocalMillis() {
        return this.iLocalMillis;
    }

    public int getMonthOfYear() {
        return getChronology().monthOfYear().get(getLocalMillis());
    }

    @Override // org.joda.time.i
    public int getValue(int i3) {
        if (i3 == 0) {
            return getChronology().year().get(getLocalMillis());
        }
        if (i3 == 1) {
            return getChronology().monthOfYear().get(getLocalMillis());
        }
        if (i3 == 2) {
            return getChronology().dayOfMonth().get(getLocalMillis());
        }
        throw new IndexOutOfBoundsException(B.b(i3, "Invalid index: "));
    }

    public int getWeekOfWeekyear() {
        return getChronology().weekOfWeekyear().get(getLocalMillis());
    }

    public int getWeekyear() {
        return getChronology().weekyear().get(getLocalMillis());
    }

    public int getYear() {
        return getChronology().year().get(getLocalMillis());
    }

    public int getYearOfCentury() {
        return getChronology().yearOfCentury().get(getLocalMillis());
    }

    public int getYearOfEra() {
        return getChronology().yearOfEra().get(getLocalMillis());
    }

    @Override // ye.e
    public int hashCode() {
        int i3 = this.iHash;
        if (i3 != 0) {
            return i3;
        }
        int iHashCode = super.hashCode();
        this.iHash = iHashCode;
        return iHashCode;
    }

    @Override // ye.e, org.joda.time.i
    public boolean isSupported(DateTimeFieldType dateTimeFieldType) {
        if (dateTimeFieldType == null) {
            return false;
        }
        DurationFieldType durationType = dateTimeFieldType.getDurationType();
        if (DATE_DURATION_TYPES.contains(durationType) || durationType.getField(getChronology()).getUnitMillis() >= getChronology().days().getUnitMillis()) {
            return dateTimeFieldType.getField(getChronology()).isSupported();
        }
        return false;
    }

    public LocalDate minus(j jVar) {
        return withPeriodAdded(jVar, -1);
    }

    public LocalDate minusDays(int i3) {
        return i3 == 0 ? this : withLocalMillis(getChronology().days().subtract(getLocalMillis(), i3));
    }

    public LocalDate minusMonths(int i3) {
        return i3 == 0 ? this : withLocalMillis(getChronology().months().subtract(getLocalMillis(), i3));
    }

    public LocalDate minusWeeks(int i3) {
        return i3 == 0 ? this : withLocalMillis(getChronology().weeks().subtract(getLocalMillis(), i3));
    }

    public LocalDate minusYears(int i3) {
        return i3 == 0 ? this : withLocalMillis(getChronology().years().subtract(getLocalMillis(), i3));
    }

    public Property monthOfYear() {
        return new Property(this, getChronology().monthOfYear());
    }

    public LocalDate plus(j jVar) {
        return withPeriodAdded(jVar, 1);
    }

    public LocalDate plusDays(int i3) {
        return i3 == 0 ? this : withLocalMillis(getChronology().days().add(getLocalMillis(), i3));
    }

    public LocalDate plusMonths(int i3) {
        return i3 == 0 ? this : withLocalMillis(getChronology().months().add(getLocalMillis(), i3));
    }

    public LocalDate plusWeeks(int i3) {
        return i3 == 0 ? this : withLocalMillis(getChronology().weeks().add(getLocalMillis(), i3));
    }

    public LocalDate plusYears(int i3) {
        return i3 == 0 ? this : withLocalMillis(getChronology().years().add(getLocalMillis(), i3));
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

    @Override // org.joda.time.i
    public int size() {
        return 3;
    }

    public Date toDate() {
        int dayOfMonth = getDayOfMonth();
        Date date = new Date(getYear() - 1900, getMonthOfYear() - 1, dayOfMonth);
        LocalDate localDateFromDateFields = fromDateFields(date);
        if (!localDateFromDateFields.isBefore(this)) {
            if (localDateFromDateFields.equals(this)) {
                Date date2 = new Date(date.getTime() - ((long) TimeZone.getDefault().getDSTSavings()));
                if (date2.getDate() == dayOfMonth) {
                    return date2;
                }
            }
            return date;
        }
        while (!localDateFromDateFields.equals(this)) {
            date.setTime(date.getTime() + 3600000);
            localDateFromDateFields = fromDateFields(date);
        }
        while (date.getDate() == dayOfMonth) {
            date.setTime(date.getTime() - 1000);
        }
        date.setTime(date.getTime() + 1000);
        return date;
    }

    @Deprecated
    public DateMidnight toDateMidnight() {
        return toDateMidnight(null);
    }

    public DateTime toDateTime(LocalTime localTime) {
        return toDateTime(localTime, null);
    }

    public DateTime toDateTimeAtCurrentTime() {
        return toDateTimeAtCurrentTime(null);
    }

    @Deprecated
    public DateTime toDateTimeAtMidnight() {
        return toDateTimeAtMidnight(null);
    }

    public DateTime toDateTimeAtStartOfDay() {
        return toDateTimeAtStartOfDay(null);
    }

    public Interval toInterval() {
        return toInterval(null);
    }

    public LocalDateTime toLocalDateTime(LocalTime localTime) {
        if (localTime == null) {
            throw new IllegalArgumentException("The time must not be null");
        }
        if (getChronology() != localTime.getChronology()) {
            throw new IllegalArgumentException("The chronology of the time does not match");
        }
        return new LocalDateTime(localTime.getLocalMillis() + getLocalMillis(), getChronology());
    }

    @ToString
    public String toString() {
        return v.f36881o.d(this);
    }

    public Property weekOfWeekyear() {
        return new Property(this, getChronology().weekOfWeekyear());
    }

    public Property weekyear() {
        return new Property(this, getChronology().weekyear());
    }

    public LocalDate withCenturyOfEra(int i3) {
        return withLocalMillis(getChronology().centuryOfEra().set(getLocalMillis(), i3));
    }

    public LocalDate withDayOfMonth(int i3) {
        return withLocalMillis(getChronology().dayOfMonth().set(getLocalMillis(), i3));
    }

    public LocalDate withDayOfWeek(int i3) {
        return withLocalMillis(getChronology().dayOfWeek().set(getLocalMillis(), i3));
    }

    public LocalDate withDayOfYear(int i3) {
        return withLocalMillis(getChronology().dayOfYear().set(getLocalMillis(), i3));
    }

    public LocalDate withEra(int i3) {
        return withLocalMillis(getChronology().era().set(getLocalMillis(), i3));
    }

    public LocalDate withField(DateTimeFieldType dateTimeFieldType, int i3) {
        if (dateTimeFieldType == null) {
            throw new IllegalArgumentException("Field must not be null");
        }
        if (isSupported(dateTimeFieldType)) {
            return withLocalMillis(dateTimeFieldType.getField(getChronology()).set(getLocalMillis(), i3));
        }
        throw new IllegalArgumentException("Field '" + dateTimeFieldType + "' is not supported");
    }

    public LocalDate withFieldAdded(DurationFieldType durationFieldType, int i3) {
        if (durationFieldType == null) {
            throw new IllegalArgumentException("Field must not be null");
        }
        if (isSupported(durationFieldType)) {
            return i3 == 0 ? this : withLocalMillis(durationFieldType.getField(getChronology()).add(getLocalMillis(), i3));
        }
        throw new IllegalArgumentException("Field '" + durationFieldType + "' is not supported");
    }

    public LocalDate withFields(i iVar) {
        return iVar == null ? this : withLocalMillis(getChronology().set(iVar, getLocalMillis()));
    }

    public LocalDate withLocalMillis(long j) {
        long jRoundFloor = this.iChronology.dayOfMonth().roundFloor(j);
        return jRoundFloor == getLocalMillis() ? this : new LocalDate(jRoundFloor, getChronology());
    }

    public LocalDate withMonthOfYear(int i3) {
        return withLocalMillis(getChronology().monthOfYear().set(getLocalMillis(), i3));
    }

    public LocalDate withPeriodAdded(j jVar, int i3) {
        if (jVar == null || i3 == 0) {
            return this;
        }
        long localMillis = getLocalMillis();
        a chronology = getChronology();
        for (int i10 = 0; i10 < jVar.size(); i10++) {
            long jI = com.bumptech.glide.e.I(jVar.getValue(i10), i3);
            DurationFieldType fieldType = jVar.getFieldType(i10);
            if (isSupported(fieldType)) {
                localMillis = fieldType.getField(chronology).add(localMillis, jI);
            }
        }
        return withLocalMillis(localMillis);
    }

    public LocalDate withWeekOfWeekyear(int i3) {
        return withLocalMillis(getChronology().weekOfWeekyear().set(getLocalMillis(), i3));
    }

    public LocalDate withWeekyear(int i3) {
        return withLocalMillis(getChronology().weekyear().set(getLocalMillis(), i3));
    }

    public LocalDate withYear(int i3) {
        return withLocalMillis(getChronology().year().set(getLocalMillis(), i3));
    }

    public LocalDate withYearOfCentury(int i3) {
        return withLocalMillis(getChronology().yearOfCentury().set(getLocalMillis(), i3));
    }

    public LocalDate withYearOfEra(int i3) {
        return withLocalMillis(getChronology().yearOfEra().set(getLocalMillis(), i3));
    }

    public Property year() {
        return new Property(this, getChronology().year());
    }

    public Property yearOfCentury() {
        return new Property(this, getChronology().yearOfCentury());
    }

    public Property yearOfEra() {
        return new Property(this, getChronology().yearOfEra());
    }

    public static LocalDate now(DateTimeZone dateTimeZone) {
        if (dateTimeZone != null) {
            return new LocalDate(dateTimeZone);
        }
        throw new NullPointerException("Zone must not be null");
    }

    @Override // ye.e, java.lang.Comparable
    public int compareTo(i iVar) {
        if (this == iVar) {
            return 0;
        }
        if (iVar instanceof LocalDate) {
            LocalDate localDate = (LocalDate) iVar;
            if (this.iChronology.equals(localDate.iChronology)) {
                long j = this.iLocalMillis;
                long j2 = localDate.iLocalMillis;
                if (j < j2) {
                    return -1;
                }
                return j == j2 ? 0 : 1;
            }
        }
        return super.compareTo(iVar);
    }

    @Deprecated
    public DateMidnight toDateMidnight(DateTimeZone dateTimeZone) {
        Map map = c.f36703a;
        if (dateTimeZone == null) {
            dateTimeZone = DateTimeZone.getDefault();
        }
        return new DateMidnight(getYear(), getMonthOfYear(), getDayOfMonth(), getChronology().withZone(dateTimeZone));
    }

    public DateTime toDateTime(LocalTime localTime, DateTimeZone dateTimeZone) {
        if (localTime != null && getChronology() != localTime.getChronology()) {
            throw new IllegalArgumentException("The chronology of the time does not match");
        }
        a aVarWithZone = getChronology().withZone(dateTimeZone);
        Map map = c.f36703a;
        long j = aVarWithZone.set(this, System.currentTimeMillis());
        if (localTime != null) {
            j = aVarWithZone.set(localTime, j);
        }
        return new DateTime(j, aVarWithZone);
    }

    public DateTime toDateTimeAtCurrentTime(DateTimeZone dateTimeZone) {
        Map map = c.f36703a;
        if (dateTimeZone == null) {
            dateTimeZone = DateTimeZone.getDefault();
        }
        a aVarWithZone = getChronology().withZone(dateTimeZone);
        return new DateTime(aVarWithZone.set(this, System.currentTimeMillis()), aVarWithZone);
    }

    @Deprecated
    public DateTime toDateTimeAtMidnight(DateTimeZone dateTimeZone) {
        Map map = c.f36703a;
        if (dateTimeZone == null) {
            dateTimeZone = DateTimeZone.getDefault();
        }
        return new DateTime(getYear(), getMonthOfYear(), getDayOfMonth(), 0, 0, 0, 0, getChronology().withZone(dateTimeZone));
    }

    public DateTime toDateTimeAtStartOfDay(DateTimeZone dateTimeZone) {
        Map map = c.f36703a;
        if (dateTimeZone == null) {
            dateTimeZone = DateTimeZone.getDefault();
        }
        a aVarWithZone = getChronology().withZone(dateTimeZone);
        return new DateTime(aVarWithZone.dayOfMonth().roundFloor(dateTimeZone.convertLocalToUTC(getLocalMillis() + 21600000, false)), aVarWithZone);
    }

    public Interval toInterval(DateTimeZone dateTimeZone) {
        Map map = c.f36703a;
        if (dateTimeZone == null) {
            dateTimeZone = DateTimeZone.getDefault();
        }
        return new Interval(toDateTimeAtStartOfDay(dateTimeZone), plusDays(1).toDateTimeAtStartOfDay(dateTimeZone));
    }

    @FromString
    public static LocalDate parse(String str) {
        return parse(str, v.f36866b0);
    }

    public String toString(String str) {
        if (str == null) {
            return toString();
        }
        return AbstractC2162a.a(str).d(this);
    }

    public static LocalDate now(a aVar) {
        if (aVar != null) {
            return new LocalDate(aVar);
        }
        throw new NullPointerException("Chronology must not be null");
    }

    public boolean isSupported(DurationFieldType durationFieldType) {
        if (durationFieldType == null) {
            return false;
        }
        d field = durationFieldType.getField(getChronology());
        if (DATE_DURATION_TYPES.contains(durationFieldType) || field.getUnitMillis() >= getChronology().days().getUnitMillis()) {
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

    public LocalDate(long j, a aVar) {
        Map map = c.f36703a;
        aVar = aVar == null ? ISOChronology.getInstance() : aVar;
        long millisKeepLocal = aVar.getZone().getMillisKeepLocal(DateTimeZone.UTC, j);
        a aVarWithUTC = aVar.withUTC();
        this.iLocalMillis = aVarWithUTC.dayOfMonth().roundFloor(millisKeepLocal);
        this.iChronology = aVarWithUTC;
    }

    public LocalDate(Object obj, a aVar) {
        ze.i iVarG = U2.a.e().g(obj);
        a aVarA = iVarG.a(obj, aVar);
        Map map = c.f36703a;
        aVarA = aVarA == null ? ISOChronology.getInstance() : aVarA;
        a aVarWithUTC = aVarA.withUTC();
        this.iChronology = aVarWithUTC;
        int[] iArrG = iVarG.g(this, obj, aVarA, v.f36866b0);
        this.iLocalMillis = aVarWithUTC.getDateTimeMillis(iArrG[0], iArrG[1], iArrG[2], 0);
    }

    public LocalDate(Object obj, DateTimeZone dateTimeZone) {
        ze.i iVarG = U2.a.e().g(obj);
        a aVarB = iVarG.b(obj, dateTimeZone);
        Map map = c.f36703a;
        aVarB = aVarB == null ? ISOChronology.getInstance() : aVarB;
        a aVarWithUTC = aVarB.withUTC();
        this.iChronology = aVarWithUTC;
        int[] iArrG = iVarG.g(this, obj, aVarB, v.f36866b0);
        this.iLocalMillis = aVarWithUTC.getDateTimeMillis(iArrG[0], iArrG[1], iArrG[2], 0);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LocalDate() {
        this(System.currentTimeMillis(), ISOChronology.getInstance());
        Map map = c.f36703a;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LocalDate(DateTimeZone dateTimeZone) {
        this(System.currentTimeMillis(), ISOChronology.getInstance(dateTimeZone));
        Map map = c.f36703a;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LocalDate(a aVar) {
        this(System.currentTimeMillis(), aVar);
        Map map = c.f36703a;
    }

    public LocalDate(long j) {
        this(j, ISOChronology.getInstance());
    }

    public LocalDate(long j, DateTimeZone dateTimeZone) {
        this(j, ISOChronology.getInstance(dateTimeZone));
    }

    public LocalDate(Object obj) {
        this(obj, (a) null);
    }

    public LocalDate(int i3, int i10, int i11) {
        this(i3, i10, i11, ISOChronology.getInstanceUTC());
    }
}
