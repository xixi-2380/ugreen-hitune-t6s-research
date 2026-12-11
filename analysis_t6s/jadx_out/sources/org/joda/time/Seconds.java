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
public final class Seconds extends BaseSingleFieldPeriod {
    private static final long serialVersionUID = 87525275727380862L;
    public static final Seconds ZERO = new Seconds(0);
    public static final Seconds ONE = new Seconds(1);
    public static final Seconds TWO = new Seconds(2);
    public static final Seconds THREE = new Seconds(3);
    public static final Seconds MAX_VALUE = new Seconds(Integer.MAX_VALUE);
    public static final Seconds MIN_VALUE = new Seconds(Integer.MIN_VALUE);
    private static final x PARSER = w.e().d(PeriodType.seconds());

    private Seconds(int i3) {
        super(i3);
    }

    @FromString
    public static Seconds parseSeconds(String str) {
        return str == null ? ZERO : seconds(PARSER.b(str).getSeconds());
    }

    private Object readResolve() {
        return seconds(getValue());
    }

    public static Seconds seconds(int i3) {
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
            return i3 != 3 ? new Seconds(i3) : THREE;
        }
        return TWO;
    }

    public static Seconds secondsBetween(g gVar, g gVar2) {
        return seconds(BaseSingleFieldPeriod.between(gVar, gVar2, DurationFieldType.seconds()));
    }

    public static Seconds secondsIn(h hVar) {
        return hVar == null ? ZERO : seconds(BaseSingleFieldPeriod.between(hVar.getStart(), hVar.getEnd(), DurationFieldType.seconds()));
    }

    public static Seconds standardSecondsIn(j jVar) {
        return seconds(BaseSingleFieldPeriod.standardPeriodIn(jVar, 1000L));
    }

    public Seconds dividedBy(int i3) {
        return i3 == 1 ? this : seconds(getValue() / i3);
    }

    @Override // org.joda.time.base.BaseSingleFieldPeriod
    public DurationFieldType getFieldType() {
        return DurationFieldType.seconds();
    }

    @Override // org.joda.time.base.BaseSingleFieldPeriod, org.joda.time.j
    public PeriodType getPeriodType() {
        return PeriodType.seconds();
    }

    public int getSeconds() {
        return getValue();
    }

    public boolean isGreaterThan(Seconds seconds) {
        if (seconds == null) {
            return getValue() > 0;
        }
        return getValue() > seconds.getValue();
    }

    public boolean isLessThan(Seconds seconds) {
        if (seconds == null) {
            return getValue() < 0;
        }
        return getValue() < seconds.getValue();
    }

    public Seconds minus(int i3) {
        return plus(com.bumptech.glide.e.L(i3));
    }

    public Seconds multipliedBy(int i3) {
        return seconds(com.bumptech.glide.e.I(getValue(), i3));
    }

    public Seconds negated() {
        return seconds(com.bumptech.glide.e.L(getValue()));
    }

    public Seconds plus(int i3) {
        return i3 == 0 ? this : seconds(com.bumptech.glide.e.G(getValue(), i3));
    }

    public Days toStandardDays() {
        return Days.days(getValue() / 86400);
    }

    public Duration toStandardDuration() {
        return new Duration(((long) getValue()) * 1000);
    }

    public Hours toStandardHours() {
        return Hours.hours(getValue() / 3600);
    }

    public Minutes toStandardMinutes() {
        return Minutes.minutes(getValue() / 60);
    }

    public Weeks toStandardWeeks() {
        return Weeks.weeks(getValue() / 604800);
    }

    @ToString
    public String toString() {
        return "PT" + String.valueOf(getValue()) + "S";
    }

    public Seconds minus(Seconds seconds) {
        return seconds == null ? this : minus(seconds.getValue());
    }

    public Seconds plus(Seconds seconds) {
        return seconds == null ? this : plus(seconds.getValue());
    }

    public static Seconds secondsBetween(i iVar, i iVar2) {
        if ((iVar instanceof LocalTime) && (iVar2 instanceof LocalTime)) {
            a chronology = iVar.getChronology();
            Map map = c.f36703a;
            if (chronology == null) {
                chronology = ISOChronology.getInstance();
            }
            return seconds(chronology.seconds().getDifference(((LocalTime) iVar2).getLocalMillis(), ((LocalTime) iVar).getLocalMillis()));
        }
        return seconds(BaseSingleFieldPeriod.between(iVar, iVar2, ZERO));
    }
}
