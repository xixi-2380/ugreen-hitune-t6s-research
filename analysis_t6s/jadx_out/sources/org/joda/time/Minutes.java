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
public final class Minutes extends BaseSingleFieldPeriod {
    private static final long serialVersionUID = 87525275727380863L;
    public static final Minutes ZERO = new Minutes(0);
    public static final Minutes ONE = new Minutes(1);
    public static final Minutes TWO = new Minutes(2);
    public static final Minutes THREE = new Minutes(3);
    public static final Minutes MAX_VALUE = new Minutes(Integer.MAX_VALUE);
    public static final Minutes MIN_VALUE = new Minutes(Integer.MIN_VALUE);
    private static final x PARSER = w.e().d(PeriodType.minutes());

    private Minutes(int i3) {
        super(i3);
    }

    public static Minutes minutes(int i3) {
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
            return i3 != 3 ? new Minutes(i3) : THREE;
        }
        return TWO;
    }

    public static Minutes minutesBetween(g gVar, g gVar2) {
        return minutes(BaseSingleFieldPeriod.between(gVar, gVar2, DurationFieldType.minutes()));
    }

    public static Minutes minutesIn(h hVar) {
        return hVar == null ? ZERO : minutes(BaseSingleFieldPeriod.between(hVar.getStart(), hVar.getEnd(), DurationFieldType.minutes()));
    }

    @FromString
    public static Minutes parseMinutes(String str) {
        return str == null ? ZERO : minutes(PARSER.b(str).getMinutes());
    }

    private Object readResolve() {
        return minutes(getValue());
    }

    public static Minutes standardMinutesIn(j jVar) {
        return minutes(BaseSingleFieldPeriod.standardPeriodIn(jVar, 60000L));
    }

    public Minutes dividedBy(int i3) {
        return i3 == 1 ? this : minutes(getValue() / i3);
    }

    @Override // org.joda.time.base.BaseSingleFieldPeriod
    public DurationFieldType getFieldType() {
        return DurationFieldType.minutes();
    }

    public int getMinutes() {
        return getValue();
    }

    @Override // org.joda.time.base.BaseSingleFieldPeriod, org.joda.time.j
    public PeriodType getPeriodType() {
        return PeriodType.minutes();
    }

    public boolean isGreaterThan(Minutes minutes) {
        if (minutes == null) {
            return getValue() > 0;
        }
        return getValue() > minutes.getValue();
    }

    public boolean isLessThan(Minutes minutes) {
        if (minutes == null) {
            return getValue() < 0;
        }
        return getValue() < minutes.getValue();
    }

    public Minutes minus(int i3) {
        return plus(com.bumptech.glide.e.L(i3));
    }

    public Minutes multipliedBy(int i3) {
        return minutes(com.bumptech.glide.e.I(getValue(), i3));
    }

    public Minutes negated() {
        return minutes(com.bumptech.glide.e.L(getValue()));
    }

    public Minutes plus(int i3) {
        return i3 == 0 ? this : minutes(com.bumptech.glide.e.G(getValue(), i3));
    }

    public Days toStandardDays() {
        return Days.days(getValue() / 1440);
    }

    public Duration toStandardDuration() {
        return new Duration(((long) getValue()) * 60000);
    }

    public Hours toStandardHours() {
        return Hours.hours(getValue() / 60);
    }

    public Seconds toStandardSeconds() {
        return Seconds.seconds(com.bumptech.glide.e.I(getValue(), 60));
    }

    public Weeks toStandardWeeks() {
        return Weeks.weeks(getValue() / 10080);
    }

    @ToString
    public String toString() {
        return "PT" + String.valueOf(getValue()) + "M";
    }

    public Minutes minus(Minutes minutes) {
        return minutes == null ? this : minus(minutes.getValue());
    }

    public Minutes plus(Minutes minutes) {
        return minutes == null ? this : plus(minutes.getValue());
    }

    public static Minutes minutesBetween(i iVar, i iVar2) {
        if ((iVar instanceof LocalTime) && (iVar2 instanceof LocalTime)) {
            a chronology = iVar.getChronology();
            Map map = c.f36703a;
            if (chronology == null) {
                chronology = ISOChronology.getInstance();
            }
            return minutes(chronology.minutes().getDifference(((LocalTime) iVar2).getLocalMillis(), ((LocalTime) iVar).getLocalMillis()));
        }
        return minutes(BaseSingleFieldPeriod.between(iVar, iVar2, ZERO));
    }
}
