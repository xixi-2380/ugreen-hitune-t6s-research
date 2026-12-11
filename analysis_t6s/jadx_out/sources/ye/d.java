package ye;

import java.util.Map;
import org.joda.time.DateTime;
import org.joda.time.Duration;
import org.joda.time.Interval;
import org.joda.time.MutableInterval;
import org.joda.time.Period;
import org.joda.time.PeriodType;
import org.joda.time.format.C2163b;
import org.joda.time.format.v;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class d implements org.joda.time.h {
    public void checkInterval(long j, long j2) {
        if (j2 < j) {
            throw new IllegalArgumentException("The end instant must be greater or equal to the start");
        }
    }

    public boolean contains(long j) {
        return j >= getStartMillis() && j < getEndMillis();
    }

    public boolean containsNow() {
        Map map = org.joda.time.c.f36703a;
        return contains(System.currentTimeMillis());
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof org.joda.time.h)) {
            return false;
        }
        org.joda.time.h hVar = (org.joda.time.h) obj;
        return getStartMillis() == hVar.getStartMillis() && getEndMillis() == hVar.getEndMillis() && com.bumptech.glide.e.s(getChronology(), hVar.getChronology());
    }

    @Override // org.joda.time.h
    public DateTime getEnd() {
        return new DateTime(getEndMillis(), getChronology());
    }

    @Override // org.joda.time.h
    public DateTime getStart() {
        return new DateTime(getStartMillis(), getChronology());
    }

    public int hashCode() {
        long startMillis = getStartMillis();
        long endMillis = getEndMillis();
        return getChronology().hashCode() + ((((3007 + ((int) (startMillis ^ (startMillis >>> 32)))) * 31) + ((int) (endMillis ^ (endMillis >>> 32)))) * 31);
    }

    public boolean isAfter(long j) {
        return getStartMillis() > j;
    }

    public boolean isAfterNow() {
        Map map = org.joda.time.c.f36703a;
        return isAfter(System.currentTimeMillis());
    }

    public boolean isBefore(long j) {
        return getEndMillis() <= j;
    }

    public boolean isBeforeNow() {
        Map map = org.joda.time.c.f36703a;
        return isBefore(System.currentTimeMillis());
    }

    public boolean isEqual(org.joda.time.h hVar) {
        return getStartMillis() == hVar.getStartMillis() && getEndMillis() == hVar.getEndMillis();
    }

    public boolean overlaps(org.joda.time.h hVar) {
        long startMillis = getStartMillis();
        long endMillis = getEndMillis();
        if (hVar != null) {
            return startMillis < hVar.getEndMillis() && hVar.getStartMillis() < endMillis;
        }
        Map map = org.joda.time.c.f36703a;
        long jCurrentTimeMillis = System.currentTimeMillis();
        return startMillis < jCurrentTimeMillis && jCurrentTimeMillis < endMillis;
    }

    public Duration toDuration() {
        long durationMillis = toDurationMillis();
        return durationMillis == 0 ? Duration.ZERO : new Duration(durationMillis);
    }

    @Override // org.joda.time.h
    public long toDurationMillis() {
        return com.bumptech.glide.e.H(getEndMillis(), -getStartMillis());
    }

    public Interval toInterval() {
        return new Interval(getStartMillis(), getEndMillis(), getChronology());
    }

    public MutableInterval toMutableInterval() {
        return new MutableInterval(getStartMillis(), getEndMillis(), getChronology());
    }

    public Period toPeriod() {
        return new Period(getStartMillis(), getEndMillis(), getChronology());
    }

    public String toString() {
        C2163b c2163bH = v.f36842E.h(getChronology());
        StringBuffer stringBuffer = new StringBuffer(48);
        c2163bH.f(stringBuffer, getStartMillis(), null);
        stringBuffer.append('/');
        c2163bH.f(stringBuffer, getEndMillis(), null);
        return stringBuffer.toString();
    }

    public boolean isAfter(org.joda.time.g gVar) {
        return gVar == null ? isAfterNow() : isAfter(gVar.getMillis());
    }

    public boolean isBefore(org.joda.time.g gVar) {
        return gVar == null ? isBeforeNow() : isBefore(gVar.getMillis());
    }

    @Override // org.joda.time.h
    public Period toPeriod(PeriodType periodType) {
        return new Period(getStartMillis(), getEndMillis(), periodType, getChronology());
    }

    public boolean contains(org.joda.time.g gVar) {
        if (gVar == null) {
            return containsNow();
        }
        return contains(gVar.getMillis());
    }

    public boolean isAfter(org.joda.time.h hVar) {
        long endMillis;
        if (hVar == null) {
            Map map = org.joda.time.c.f36703a;
            endMillis = System.currentTimeMillis();
        } else {
            endMillis = hVar.getEndMillis();
        }
        return getStartMillis() >= endMillis;
    }

    public boolean isBefore(org.joda.time.h hVar) {
        if (hVar == null) {
            return isBeforeNow();
        }
        return isBefore(hVar.getStartMillis());
    }

    public boolean contains(org.joda.time.h hVar) {
        if (hVar == null) {
            return containsNow();
        }
        long startMillis = hVar.getStartMillis();
        long endMillis = hVar.getEndMillis();
        long startMillis2 = getStartMillis();
        long endMillis2 = getEndMillis();
        return startMillis2 <= startMillis && startMillis < endMillis2 && endMillis <= endMillis2;
    }
}
