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
public final class Months extends BaseSingleFieldPeriod {
    private static final long serialVersionUID = 87525275727380867L;
    public static final Months ZERO = new Months(0);
    public static final Months ONE = new Months(1);
    public static final Months TWO = new Months(2);
    public static final Months THREE = new Months(3);
    public static final Months FOUR = new Months(4);
    public static final Months FIVE = new Months(5);
    public static final Months SIX = new Months(6);
    public static final Months SEVEN = new Months(7);
    public static final Months EIGHT = new Months(8);
    public static final Months NINE = new Months(9);
    public static final Months TEN = new Months(10);
    public static final Months ELEVEN = new Months(11);
    public static final Months TWELVE = new Months(12);
    public static final Months MAX_VALUE = new Months(Integer.MAX_VALUE);
    public static final Months MIN_VALUE = new Months(Integer.MIN_VALUE);
    private static final x PARSER = w.e().d(PeriodType.months());

    private Months(int i3) {
        super(i3);
    }

    public static Months months(int i3) {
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
            case 9:
                return NINE;
            case 10:
                return TEN;
            case 11:
                return ELEVEN;
            case 12:
                return TWELVE;
            default:
                return new Months(i3);
        }
    }

    public static Months monthsBetween(g gVar, g gVar2) {
        return months(BaseSingleFieldPeriod.between(gVar, gVar2, DurationFieldType.months()));
    }

    public static Months monthsIn(h hVar) {
        return hVar == null ? ZERO : months(BaseSingleFieldPeriod.between(hVar.getStart(), hVar.getEnd(), DurationFieldType.months()));
    }

    @FromString
    public static Months parseMonths(String str) {
        return str == null ? ZERO : months(PARSER.b(str).getMonths());
    }

    private Object readResolve() {
        return months(getValue());
    }

    public Months dividedBy(int i3) {
        return i3 == 1 ? this : months(getValue() / i3);
    }

    @Override // org.joda.time.base.BaseSingleFieldPeriod
    public DurationFieldType getFieldType() {
        return DurationFieldType.months();
    }

    public int getMonths() {
        return getValue();
    }

    @Override // org.joda.time.base.BaseSingleFieldPeriod, org.joda.time.j
    public PeriodType getPeriodType() {
        return PeriodType.months();
    }

    public boolean isGreaterThan(Months months) {
        if (months == null) {
            return getValue() > 0;
        }
        return getValue() > months.getValue();
    }

    public boolean isLessThan(Months months) {
        if (months == null) {
            return getValue() < 0;
        }
        return getValue() < months.getValue();
    }

    public Months minus(int i3) {
        return plus(com.bumptech.glide.e.L(i3));
    }

    public Months multipliedBy(int i3) {
        return months(com.bumptech.glide.e.I(getValue(), i3));
    }

    public Months negated() {
        return months(com.bumptech.glide.e.L(getValue()));
    }

    public Months plus(int i3) {
        return i3 == 0 ? this : months(com.bumptech.glide.e.G(getValue(), i3));
    }

    @ToString
    public String toString() {
        return "P" + String.valueOf(getValue()) + "M";
    }

    public Months minus(Months months) {
        return months == null ? this : minus(months.getValue());
    }

    public Months plus(Months months) {
        return months == null ? this : plus(months.getValue());
    }

    public static Months monthsBetween(i iVar, i iVar2) {
        if ((iVar instanceof LocalDate) && (iVar2 instanceof LocalDate)) {
            a chronology = iVar.getChronology();
            Map map = c.f36703a;
            if (chronology == null) {
                chronology = ISOChronology.getInstance();
            }
            return months(chronology.months().getDifference(((LocalDate) iVar2).getLocalMillis(), ((LocalDate) iVar).getLocalMillis()));
        }
        return months(BaseSingleFieldPeriod.between(iVar, iVar2, ZERO));
    }
}
