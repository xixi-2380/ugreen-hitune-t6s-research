package org.joda.time.chrono;

import org.joda.time.DateTimeFieldType;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class f extends org.joda.time.field.e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f36741d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final BasicChronology f36742e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(BasicChronology basicChronology, int i3) {
        super(DateTimeFieldType.weekyear(), basicChronology.getAverageMillisPerYear());
        this.f36741d = i3;
        switch (i3) {
            case 1:
                super(DateTimeFieldType.year(), basicChronology.getAverageMillisPerYear());
                this.f36742e = basicChronology;
                break;
            default:
                this.f36742e = basicChronology;
                break;
        }
    }

    @Override // org.joda.time.field.b, org.joda.time.b
    public final long add(long j, int i3) {
        switch (this.f36741d) {
            case 0:
                return i3 == 0 ? j : set(j, this.f36742e.getWeekyear(j) + i3);
            default:
                return i3 == 0 ? j : set(j, com.bumptech.glide.e.G(this.f36742e.getYear(j), i3));
        }
    }

    @Override // org.joda.time.field.b, org.joda.time.b
    public final long addWrapField(long j, int i3) {
        switch (this.f36741d) {
            case 0:
                return add(j, i3);
            default:
                if (i3 == 0) {
                    return j;
                }
                BasicChronology basicChronology = this.f36742e;
                return set(j, com.bumptech.glide.e.x(basicChronology.getYear(j), i3, basicChronology.getMinYear(), basicChronology.getMaxYear()));
        }
    }

    @Override // org.joda.time.b
    public final int get(long j) {
        switch (this.f36741d) {
            case 0:
                return this.f36742e.getWeekyear(j);
            default:
                return this.f36742e.getYear(j);
        }
    }

    @Override // org.joda.time.field.b, org.joda.time.b
    public final long getDifferenceAsLong(long j, long j2) {
        switch (this.f36741d) {
            case 0:
                if (j < j2) {
                    return -getDifference(j2, j);
                }
                BasicChronology basicChronology = this.f36742e;
                int weekyear = basicChronology.getWeekyear(j);
                int weekyear2 = basicChronology.getWeekyear(j2);
                long jRoundFloor = j - roundFloor(j);
                long jRoundFloor2 = j2 - roundFloor(j2);
                if (jRoundFloor2 >= 31449600000L && basicChronology.getWeeksInYear(weekyear) <= 52) {
                    jRoundFloor2 -= 604800000;
                }
                int i3 = weekyear - weekyear2;
                if (jRoundFloor < jRoundFloor2) {
                    i3--;
                }
                return i3;
            default:
                BasicChronology basicChronology2 = this.f36742e;
                return j < j2 ? -basicChronology2.getYearDifference(j2, j) : basicChronology2.getYearDifference(j, j2);
        }
    }

    @Override // org.joda.time.field.b, org.joda.time.b
    public final int getLeapAmount(long j) {
        switch (this.f36741d) {
            case 0:
                BasicChronology basicChronology = this.f36742e;
                return basicChronology.getWeeksInYear(basicChronology.getWeekyear(j)) - 52;
            default:
                BasicChronology basicChronology2 = this.f36742e;
                return basicChronology2.isLeapYear(basicChronology2.getYear(j)) ? 1 : 0;
        }
    }

    @Override // org.joda.time.field.b, org.joda.time.b
    public final org.joda.time.d getLeapDurationField() {
        switch (this.f36741d) {
            case 0:
                return this.f36742e.weeks();
            default:
                return this.f36742e.days();
        }
    }

    @Override // org.joda.time.b
    public final int getMaximumValue() {
        switch (this.f36741d) {
            case 0:
                break;
        }
        return this.f36742e.getMaxYear();
    }

    @Override // org.joda.time.b
    public final int getMinimumValue() {
        switch (this.f36741d) {
            case 0:
                break;
        }
        return this.f36742e.getMinYear();
    }

    @Override // org.joda.time.b
    public final org.joda.time.d getRangeDurationField() {
        switch (this.f36741d) {
        }
        return null;
    }

    @Override // org.joda.time.field.b, org.joda.time.b
    public final boolean isLeap(long j) {
        switch (this.f36741d) {
            case 0:
                BasicChronology basicChronology = this.f36742e;
                return basicChronology.getWeeksInYear(basicChronology.getWeekyear(j)) > 52;
            default:
                BasicChronology basicChronology2 = this.f36742e;
                return basicChronology2.isLeapYear(basicChronology2.getYear(j));
        }
    }

    @Override // org.joda.time.b
    public final boolean isLenient() {
        switch (this.f36741d) {
        }
        return false;
    }

    @Override // org.joda.time.field.b, org.joda.time.b
    public final long remainder(long j) {
        long jRoundFloor;
        switch (this.f36741d) {
            case 0:
                jRoundFloor = roundFloor(j);
                break;
            default:
                jRoundFloor = roundFloor(j);
                break;
        }
        return j - jRoundFloor;
    }

    @Override // org.joda.time.field.b, org.joda.time.b
    public long roundCeiling(long j) {
        switch (this.f36741d) {
            case 1:
                BasicChronology basicChronology = this.f36742e;
                int year = basicChronology.getYear(j);
                return j != basicChronology.getYearMillis(year) ? basicChronology.getYearMillis(year + 1) : j;
            default:
                return super.roundCeiling(j);
        }
    }

    @Override // org.joda.time.b
    public final long roundFloor(long j) {
        switch (this.f36741d) {
            case 0:
                BasicChronology basicChronology = this.f36742e;
                long jRoundFloor = basicChronology.weekOfWeekyear().roundFloor(j);
                int weekOfWeekyear = basicChronology.getWeekOfWeekyear(jRoundFloor);
                return weekOfWeekyear > 1 ? jRoundFloor - (((long) (weekOfWeekyear - 1)) * 604800000) : jRoundFloor;
            default:
                BasicChronology basicChronology2 = this.f36742e;
                return basicChronology2.getYearMillis(basicChronology2.getYear(j));
        }
    }

    @Override // org.joda.time.b
    public final long set(long j, int i3) {
        switch (this.f36741d) {
            case 0:
                int iAbs = Math.abs(i3);
                BasicChronology basicChronology = this.f36742e;
                com.bumptech.glide.e.S(this, iAbs, basicChronology.getMinYear(), basicChronology.getMaxYear());
                int weekyear = basicChronology.getWeekyear(j);
                if (weekyear == i3) {
                    return j;
                }
                int dayOfWeek = basicChronology.getDayOfWeek(j);
                int weeksInYear = basicChronology.getWeeksInYear(weekyear);
                int weeksInYear2 = basicChronology.getWeeksInYear(i3);
                if (weeksInYear2 < weeksInYear) {
                    weeksInYear = weeksInYear2;
                }
                int weekOfWeekyear = basicChronology.getWeekOfWeekyear(j);
                if (weekOfWeekyear <= weeksInYear) {
                    weeksInYear = weekOfWeekyear;
                }
                long year = basicChronology.setYear(j, i3);
                int weekyear2 = basicChronology.getWeekyear(year);
                if (weekyear2 < i3) {
                    year += 604800000;
                } else if (weekyear2 > i3) {
                    year -= 604800000;
                }
                return basicChronology.dayOfWeek().set((((long) (weeksInYear - basicChronology.getWeekOfWeekyear(year))) * 604800000) + year, dayOfWeek);
            default:
                BasicChronology basicChronology2 = this.f36742e;
                com.bumptech.glide.e.S(this, i3, basicChronology2.getMinYear(), basicChronology2.getMaxYear());
                return basicChronology2.setYear(j, i3);
        }
    }

    @Override // org.joda.time.field.b, org.joda.time.b
    public final long add(long j, long j2) {
        switch (this.f36741d) {
            case 0:
                break;
        }
        return add(j, com.bumptech.glide.e.N(j2));
    }
}
