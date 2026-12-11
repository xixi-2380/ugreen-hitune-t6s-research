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
public final class Years extends BaseSingleFieldPeriod {
    private static final long serialVersionUID = 87525275727380868L;
    public static final Years ZERO = new Years(0);
    public static final Years ONE = new Years(1);
    public static final Years TWO = new Years(2);
    public static final Years THREE = new Years(3);
    public static final Years MAX_VALUE = new Years(Integer.MAX_VALUE);
    public static final Years MIN_VALUE = new Years(Integer.MIN_VALUE);
    private static final x PARSER = w.e().d(PeriodType.years());

    private Years(int i3) {
        super(i3);
    }

    @FromString
    public static Years parseYears(String str) {
        return str == null ? ZERO : years(PARSER.b(str).getYears());
    }

    private Object readResolve() {
        return years(getValue());
    }

    public static Years years(int i3) {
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
            return i3 != 3 ? new Years(i3) : THREE;
        }
        return TWO;
    }

    public static Years yearsBetween(g gVar, g gVar2) {
        return years(BaseSingleFieldPeriod.between(gVar, gVar2, DurationFieldType.years()));
    }

    public static Years yearsIn(h hVar) {
        return hVar == null ? ZERO : years(BaseSingleFieldPeriod.between(hVar.getStart(), hVar.getEnd(), DurationFieldType.years()));
    }

    public Years dividedBy(int i3) {
        return i3 == 1 ? this : years(getValue() / i3);
    }

    @Override // org.joda.time.base.BaseSingleFieldPeriod
    public DurationFieldType getFieldType() {
        return DurationFieldType.years();
    }

    @Override // org.joda.time.base.BaseSingleFieldPeriod, org.joda.time.j
    public PeriodType getPeriodType() {
        return PeriodType.years();
    }

    public int getYears() {
        return getValue();
    }

    public boolean isGreaterThan(Years years) {
        if (years == null) {
            return getValue() > 0;
        }
        return getValue() > years.getValue();
    }

    public boolean isLessThan(Years years) {
        if (years == null) {
            return getValue() < 0;
        }
        return getValue() < years.getValue();
    }

    public Years minus(int i3) {
        return plus(com.bumptech.glide.e.L(i3));
    }

    public Years multipliedBy(int i3) {
        return years(com.bumptech.glide.e.I(getValue(), i3));
    }

    public Years negated() {
        return years(com.bumptech.glide.e.L(getValue()));
    }

    public Years plus(int i3) {
        return i3 == 0 ? this : years(com.bumptech.glide.e.G(getValue(), i3));
    }

    @ToString
    public String toString() {
        return "P" + String.valueOf(getValue()) + "Y";
    }

    public Years minus(Years years) {
        return years == null ? this : minus(years.getValue());
    }

    public Years plus(Years years) {
        return years == null ? this : plus(years.getValue());
    }

    public static Years yearsBetween(i iVar, i iVar2) {
        if ((iVar instanceof LocalDate) && (iVar2 instanceof LocalDate)) {
            a chronology = iVar.getChronology();
            Map map = c.f36703a;
            if (chronology == null) {
                chronology = ISOChronology.getInstance();
            }
            return years(chronology.years().getDifference(((LocalDate) iVar2).getLocalMillis(), ((LocalDate) iVar).getLocalMillis()));
        }
        return years(BaseSingleFieldPeriod.between(iVar, iVar2, ZERO));
    }
}
