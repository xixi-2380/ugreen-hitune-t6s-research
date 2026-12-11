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
public final class Weeks extends BaseSingleFieldPeriod {
    private static final long serialVersionUID = 87525275727380866L;
    public static final Weeks ZERO = new Weeks(0);
    public static final Weeks ONE = new Weeks(1);
    public static final Weeks TWO = new Weeks(2);
    public static final Weeks THREE = new Weeks(3);
    public static final Weeks MAX_VALUE = new Weeks(Integer.MAX_VALUE);
    public static final Weeks MIN_VALUE = new Weeks(Integer.MIN_VALUE);
    private static final x PARSER = w.e().d(PeriodType.weeks());

    private Weeks(int i3) {
        super(i3);
    }

    @FromString
    public static Weeks parseWeeks(String str) {
        return str == null ? ZERO : weeks(PARSER.b(str).getWeeks());
    }

    private Object readResolve() {
        return weeks(getValue());
    }

    public static Weeks standardWeeksIn(j jVar) {
        return weeks(BaseSingleFieldPeriod.standardPeriodIn(jVar, 604800000L));
    }

    public static Weeks weeks(int i3) {
        if (i3 == Integer.MIN_VALUE) {
            return MIN_VALUE;
        }
        if (i3 == Integer.MAX_VALUE) {
            return MAX_VALUE;
        }
        if (i3 == 0) {
            return ZERO;
        }
        if (i3 == 1) {
            return ONE;
        }
        if (i3 != 2) {
            return i3 != 3 ? new Weeks(i3) : THREE;
        }
        return TWO;
    }

    public static Weeks weeksBetween(g gVar, g gVar2) {
        return weeks(BaseSingleFieldPeriod.between(gVar, gVar2, DurationFieldType.weeks()));
    }

    public static Weeks weeksIn(h hVar) {
        return hVar == null ? ZERO : weeks(BaseSingleFieldPeriod.between(hVar.getStart(), hVar.getEnd(), DurationFieldType.weeks()));
    }

    public Weeks dividedBy(int i3) {
        return i3 == 1 ? this : weeks(getValue() / i3);
    }

    @Override // org.joda.time.base.BaseSingleFieldPeriod
    public DurationFieldType getFieldType() {
        return DurationFieldType.weeks();
    }

    @Override // org.joda.time.base.BaseSingleFieldPeriod, org.joda.time.j
    public PeriodType getPeriodType() {
        return PeriodType.weeks();
    }

    public int getWeeks() {
        return getValue();
    }

    public boolean isGreaterThan(Weeks weeks) {
        if (weeks == null) {
            return getValue() > 0;
        }
        return getValue() > weeks.getValue();
    }

    public boolean isLessThan(Weeks weeks) {
        if (weeks == null) {
            return getValue() < 0;
        }
        return getValue() < weeks.getValue();
    }

    public Weeks minus(int i3) {
        return plus(com.bumptech.glide.e.L(i3));
    }

    public Weeks multipliedBy(int i3) {
        return weeks(com.bumptech.glide.e.I(getValue(), i3));
    }

    public Weeks negated() {
        return weeks(com.bumptech.glide.e.L(getValue()));
    }

    public Weeks plus(int i3) {
        return i3 == 0 ? this : weeks(com.bumptech.glide.e.G(getValue(), i3));
    }

    public Days toStandardDays() {
        return Days.days(com.bumptech.glide.e.I(getValue(), 7));
    }

    public Duration toStandardDuration() {
        return new Duration(((long) getValue()) * 604800000);
    }

    public Hours toStandardHours() {
        return Hours.hours(com.bumptech.glide.e.I(getValue(), 168));
    }

    public Minutes toStandardMinutes() {
        return Minutes.minutes(com.bumptech.glide.e.I(getValue(), 10080));
    }

    public Seconds toStandardSeconds() {
        return Seconds.seconds(com.bumptech.glide.e.I(getValue(), 604800));
    }

    @ToString
    public String toString() {
        return "P" + String.valueOf(getValue()) + "W";
    }

    public Weeks minus(Weeks weeks) {
        return weeks == null ? this : minus(weeks.getValue());
    }

    public Weeks plus(Weeks weeks) {
        return weeks == null ? this : plus(weeks.getValue());
    }

    public static Weeks weeksBetween(i iVar, i iVar2) {
        if ((iVar instanceof LocalDate) && (iVar2 instanceof LocalDate)) {
            a chronology = iVar.getChronology();
            Map map = c.f36703a;
            if (chronology == null) {
                chronology = ISOChronology.getInstance();
            }
            return weeks(chronology.weeks().getDifference(((LocalDate) iVar2).getLocalMillis(), ((LocalDate) iVar).getLocalMillis()));
        }
        return weeks(BaseSingleFieldPeriod.between(iVar, iVar2, ZERO));
    }
}
