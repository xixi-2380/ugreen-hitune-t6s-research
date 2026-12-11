package org.joda.time;

import java.util.Map;
import org.joda.convert.FromString;
import org.joda.convert.ToString;
import org.joda.time.base.BaseSingleFieldPeriod;
import org.joda.time.chrono.ISOChronology;
import org.joda.time.format.w;
import org.joda.time.format.x;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class Hours extends BaseSingleFieldPeriod {
    private static final long serialVersionUID = 87525275727380864L;
    public static final Hours ZERO = new Hours(0);
    public static final Hours ONE = new Hours(1);
    public static final Hours TWO = new Hours(2);
    public static final Hours THREE = new Hours(3);
    public static final Hours FOUR = new Hours(4);
    public static final Hours FIVE = new Hours(5);
    public static final Hours SIX = new Hours(6);
    public static final Hours SEVEN = new Hours(7);
    public static final Hours EIGHT = new Hours(8);
    public static final Hours MAX_VALUE = new Hours(Integer.MAX_VALUE);
    public static final Hours MIN_VALUE = new Hours(Integer.MIN_VALUE);
    private static final x PARSER = w.e().d(PeriodType.hours());

    private Hours(int i3) {
        super(i3);
    }

    public static Hours hours(int i3) {
        if (i3 == Integer.MIN_VALUE) {
            return MIN_VALUE;
        }
        if (i3 == Integer.MAX_VALUE) {
            return MAX_VALUE;
        }
        switch (i3) {
            case 0:
                return ZERO;
            case 1:
                return ONE;
            case 2:
                return TWO;
            case 3:
                return THREE;
            case 4:
                return FOUR;
            case 5:
                return FIVE;
            case 6:
                return SIX;
            case 7:
                return SEVEN;
            case 8:
                return EIGHT;
            default:
                return new Hours(i3);
        }
    }

    public static Hours hoursBetween(g gVar, g gVar2) {
        return hours(BaseSingleFieldPeriod.between(gVar, gVar2, DurationFieldType.hours()));
    }

    public static Hours hoursIn(h hVar) {
        return hVar == null ? ZERO : hours(BaseSingleFieldPeriod.between(hVar.getStart(), hVar.getEnd(), DurationFieldType.hours()));
    }

    @FromString
    public static Hours parseHours(String str) {
        return str == null ? ZERO : hours(PARSER.b(str).getHours());
    }

    private Object readResolve() {
        return hours(getValue());
    }

    public static Hours standardHoursIn(j jVar) {
        return hours(BaseSingleFieldPeriod.standardPeriodIn(jVar, 3600000L));
    }

    public Hours dividedBy(int i3) {
        return i3 == 1 ? this : hours(getValue() / i3);
    }

    @Override // org.joda.time.base.BaseSingleFieldPeriod
    public DurationFieldType getFieldType() {
        return DurationFieldType.hours();
    }

    public int getHours() {
        return getValue();
    }

    @Override // org.joda.time.base.BaseSingleFieldPeriod, org.joda.time.j
    public PeriodType getPeriodType() {
        return PeriodType.hours();
    }

    public boolean isGreaterThan(Hours hours) {
        if (hours == null) {
            return getValue() > 0;
        }
        return getValue() > hours.getValue();
    }

    public boolean isLessThan(Hours hours) {
        if (hours == null) {
            return getValue() < 0;
        }
        return getValue() < hours.getValue();
    }

    public Hours minus(int i3) {
        return plus(com.bumptech.glide.e.L(i3));
    }

    public Hours multipliedBy(int i3) {
        return hours(com.bumptech.glide.e.I(getValue(), i3));
    }

    public Hours negated() {
        return hours(com.bumptech.glide.e.L(getValue()));
    }

    public Hours plus(int i3) {
        return i3 == 0 ? this : hours(com.bumptech.glide.e.G(getValue(), i3));
    }

    public Days toStandardDays() {
        return Days.days(getValue() / 24);
    }

    public Duration toStandardDuration() {
        return new Duration(((long) getValue()) * 3600000);
    }

    public Minutes toStandardMinutes() {
        return Minutes.minutes(com.bumptech.glide.e.I(getValue(), 60));
    }

    public Seconds toStandardSeconds() {
        return Seconds.seconds(com.bumptech.glide.e.I(getValue(), 3600));
    }

    public Weeks toStandardWeeks() {
        return Weeks.weeks(getValue() / 168);
    }

    @ToString
    public String toString() {
        return "PT" + String.valueOf(getValue()) + "H";
    }

    public Hours minus(Hours hours) {
        return hours == null ? this : minus(hours.getValue());
    }

    public Hours plus(Hours hours) {
        return hours == null ? this : plus(hours.getValue());
    }

    public static Hours hoursBetween(i iVar, i iVar2) {
        if ((iVar instanceof LocalTime) && (iVar2 instanceof LocalTime)) {
            a chronology = iVar.getChronology();
            Map map = c.f36703a;
            if (chronology == null) {
                chronology = ISOChronology.getInstance();
            }
            return hours(chronology.hours().getDifference(((LocalTime) iVar2).getLocalMillis(), ((LocalTime) iVar).getLocalMillis()));
        }
        return hours(BaseSingleFieldPeriod.between(iVar, iVar2, ZERO));
    }
}
