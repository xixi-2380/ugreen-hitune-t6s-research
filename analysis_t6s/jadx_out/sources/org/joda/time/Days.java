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
public final class Days extends BaseSingleFieldPeriod {
    private static final long serialVersionUID = 87525275727380865L;
    public static final Days ZERO = new Days(0);
    public static final Days ONE = new Days(1);
    public static final Days TWO = new Days(2);
    public static final Days THREE = new Days(3);
    public static final Days FOUR = new Days(4);
    public static final Days FIVE = new Days(5);
    public static final Days SIX = new Days(6);
    public static final Days SEVEN = new Days(7);
    public static final Days MAX_VALUE = new Days(Integer.MAX_VALUE);
    public static final Days MIN_VALUE = new Days(Integer.MIN_VALUE);
    private static final x PARSER = w.e().d(PeriodType.days());

    private Days(int i3) {
        super(i3);
    }

    public static Days days(int i3) {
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
            default:
                return new Days(i3);
        }
    }

    public static Days daysBetween(g gVar, g gVar2) {
        return days(BaseSingleFieldPeriod.between(gVar, gVar2, DurationFieldType.days()));
    }

    public static Days daysIn(h hVar) {
        return hVar == null ? ZERO : days(BaseSingleFieldPeriod.between(hVar.getStart(), hVar.getEnd(), DurationFieldType.days()));
    }

    @FromString
    public static Days parseDays(String str) {
        return str == null ? ZERO : days(PARSER.b(str).getDays());
    }

    private Object readResolve() {
        return days(getValue());
    }

    public static Days standardDaysIn(j jVar) {
        return days(BaseSingleFieldPeriod.standardPeriodIn(jVar, 86400000L));
    }

    public Days dividedBy(int i3) {
        return i3 == 1 ? this : days(getValue() / i3);
    }

    public int getDays() {
        return getValue();
    }

    @Override // org.joda.time.base.BaseSingleFieldPeriod
    public DurationFieldType getFieldType() {
        return DurationFieldType.days();
    }

    @Override // org.joda.time.base.BaseSingleFieldPeriod, org.joda.time.j
    public PeriodType getPeriodType() {
        return PeriodType.days();
    }

    public boolean isGreaterThan(Days days) {
        if (days == null) {
            return getValue() > 0;
        }
        return getValue() > days.getValue();
    }

    public boolean isLessThan(Days days) {
        if (days == null) {
            return getValue() < 0;
        }
        return getValue() < days.getValue();
    }

    public Days minus(int i3) {
        return plus(com.bumptech.glide.e.L(i3));
    }

    public Days multipliedBy(int i3) {
        return days(com.bumptech.glide.e.I(getValue(), i3));
    }

    public Days negated() {
        return days(com.bumptech.glide.e.L(getValue()));
    }

    public Days plus(int i3) {
        return i3 == 0 ? this : days(com.bumptech.glide.e.G(getValue(), i3));
    }

    public Duration toStandardDuration() {
        return new Duration(((long) getValue()) * 86400000);
    }

    public Hours toStandardHours() {
        return Hours.hours(com.bumptech.glide.e.I(getValue(), 24));
    }

    public Minutes toStandardMinutes() {
        return Minutes.minutes(com.bumptech.glide.e.I(getValue(), 1440));
    }

    public Seconds toStandardSeconds() {
        return Seconds.seconds(com.bumptech.glide.e.I(getValue(), 86400));
    }

    public Weeks toStandardWeeks() {
        return Weeks.weeks(getValue() / 7);
    }

    @ToString
    public String toString() {
        return "P" + String.valueOf(getValue()) + "D";
    }

    public Days minus(Days days) {
        return days == null ? this : minus(days.getValue());
    }

    public Days plus(Days days) {
        return days == null ? this : plus(days.getValue());
    }

    public static Days daysBetween(i iVar, i iVar2) {
        if ((iVar instanceof LocalDate) && (iVar2 instanceof LocalDate)) {
            a chronology = iVar.getChronology();
            Map map = c.f36703a;
            if (chronology == null) {
                chronology = ISOChronology.getInstance();
            }
            return days(chronology.days().getDifference(((LocalDate) iVar2).getLocalMillis(), ((LocalDate) iVar).getLocalMillis()));
        }
        return days(BaseSingleFieldPeriod.between(iVar, iVar2, ZERO));
    }
}
