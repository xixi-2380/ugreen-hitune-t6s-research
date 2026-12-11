package ye;

import java.util.Date;
import java.util.Map;
import org.joda.convert.ToString;
import org.joda.time.DateTime;
import org.joda.time.DateTimeFieldType;
import org.joda.time.DateTimeZone;
import org.joda.time.Instant;
import org.joda.time.MutableDateTime;
import org.joda.time.chrono.ISOChronology;
import org.joda.time.format.C2163b;
import org.joda.time.format.v;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class c implements org.joda.time.g {
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof org.joda.time.g)) {
            return false;
        }
        org.joda.time.g gVar = (org.joda.time.g) obj;
        return getMillis() == gVar.getMillis() && com.bumptech.glide.e.s(getChronology(), gVar.getChronology());
    }

    @Override // org.joda.time.g
    public int get(DateTimeFieldType dateTimeFieldType) {
        if (dateTimeFieldType != null) {
            return dateTimeFieldType.getField(getChronology()).get(getMillis());
        }
        throw new IllegalArgumentException("The DateTimeFieldType must not be null");
    }

    public DateTimeZone getZone() {
        return getChronology().getZone();
    }

    public int hashCode() {
        return getChronology().hashCode() + ((int) (getMillis() ^ (getMillis() >>> 32)));
    }

    public boolean isAfter(long j) {
        return getMillis() > j;
    }

    public boolean isAfterNow() {
        Map map = org.joda.time.c.f36703a;
        return isAfter(System.currentTimeMillis());
    }

    public boolean isBefore(long j) {
        return getMillis() < j;
    }

    public boolean isBeforeNow() {
        Map map = org.joda.time.c.f36703a;
        return isBefore(System.currentTimeMillis());
    }

    public boolean isEqual(long j) {
        return getMillis() == j;
    }

    public boolean isEqualNow() {
        Map map = org.joda.time.c.f36703a;
        return isEqual(System.currentTimeMillis());
    }

    public boolean isSupported(DateTimeFieldType dateTimeFieldType) {
        if (dateTimeFieldType == null) {
            return false;
        }
        return dateTimeFieldType.getField(getChronology()).isSupported();
    }

    public Date toDate() {
        return new Date(getMillis());
    }

    public DateTime toDateTime() {
        return new DateTime(getMillis(), getZone());
    }

    public DateTime toDateTimeISO() {
        return new DateTime(getMillis(), ISOChronology.getInstance(getZone()));
    }

    @Override // org.joda.time.g
    public Instant toInstant() {
        return new Instant(getMillis());
    }

    public MutableDateTime toMutableDateTime() {
        return new MutableDateTime(getMillis(), getZone());
    }

    public MutableDateTime toMutableDateTimeISO() {
        return new MutableDateTime(getMillis(), ISOChronology.getInstance(getZone()));
    }

    public String toString(C2163b c2163b) {
        return c2163b == null ? toString() : c2163b.e(this);
    }

    @Override // java.lang.Comparable
    public int compareTo(org.joda.time.g gVar) {
        if (this == gVar) {
            return 0;
        }
        long millis = gVar.getMillis();
        long millis2 = getMillis();
        if (millis2 == millis) {
            return 0;
        }
        return millis2 < millis ? -1 : 1;
    }

    public boolean isAfter(org.joda.time.g gVar) {
        return isAfter(org.joda.time.c.d(gVar));
    }

    @Override // org.joda.time.g
    public boolean isBefore(org.joda.time.g gVar) {
        return isBefore(org.joda.time.c.d(gVar));
    }

    public boolean isEqual(org.joda.time.g gVar) {
        return isEqual(org.joda.time.c.d(gVar));
    }

    public DateTime toDateTime(DateTimeZone dateTimeZone) {
        org.joda.time.a chronology = getChronology();
        Map map = org.joda.time.c.f36703a;
        if (chronology == null) {
            chronology = ISOChronology.getInstance();
        }
        return new DateTime(getMillis(), chronology.withZone(dateTimeZone));
    }

    public MutableDateTime toMutableDateTime(DateTimeZone dateTimeZone) {
        org.joda.time.a chronology = getChronology();
        Map map = org.joda.time.c.f36703a;
        if (chronology == null) {
            chronology = ISOChronology.getInstance();
        }
        return new MutableDateTime(getMillis(), chronology.withZone(dateTimeZone));
    }

    public int get(org.joda.time.b bVar) {
        if (bVar != null) {
            return bVar.get(getMillis());
        }
        throw new IllegalArgumentException("The DateTimeField must not be null");
    }

    @ToString
    public String toString() {
        return v.f36842E.e(this);
    }

    public DateTime toDateTime(org.joda.time.a aVar) {
        return new DateTime(getMillis(), aVar);
    }

    public MutableDateTime toMutableDateTime(org.joda.time.a aVar) {
        return new MutableDateTime(getMillis(), aVar);
    }
}
