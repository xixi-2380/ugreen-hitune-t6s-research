package org.joda.time.chrono;

import org.joda.time.DateTimeFieldType;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public class e extends org.joda.time.field.e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final BasicChronology f36738d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f36739e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f36740f;

    public e(BasicChronology basicChronology, int i3) {
        super(DateTimeFieldType.monthOfYear(), basicChronology.getAverageMillisPerMonth());
        this.f36738d = basicChronology;
        this.f36739e = basicChronology.getMaxMonth();
        this.f36740f = i3;
    }

    @Override // org.joda.time.field.b, org.joda.time.b
    public final long add(long j, int i3) {
        int i10;
        int i11;
        if (i3 == 0) {
            return j;
        }
        BasicChronology basicChronology = this.f36738d;
        long millisOfDay = basicChronology.getMillisOfDay(j);
        int year = basicChronology.getYear(j);
        int monthOfYear = basicChronology.getMonthOfYear(j, year);
        int i12 = (monthOfYear - 1) + i3;
        int i13 = this.f36739e;
        if (i12 >= 0) {
            i10 = (i12 / i13) + year;
            i11 = (i12 % i13) + 1;
        } else {
            i10 = (i12 / i13) + year;
            int i14 = i10 - 1;
            int iAbs = Math.abs(i12) % i13;
            if (iAbs == 0) {
                iAbs = i13;
            }
            i11 = (i13 - iAbs) + 1;
            if (i11 != 1) {
                i10 = i14;
            }
        }
        int dayOfMonth = basicChronology.getDayOfMonth(j, year, monthOfYear);
        int daysInYearMonth = basicChronology.getDaysInYearMonth(i10, i11);
        if (dayOfMonth > daysInYearMonth) {
            dayOfMonth = daysInYearMonth;
        }
        return basicChronology.getYearMonthDayMillis(i10, i11, dayOfMonth) + millisOfDay;
    }

    @Override // org.joda.time.field.b, org.joda.time.b
    public final long addWrapField(long j, int i3) {
        return set(j, com.bumptech.glide.e.x(this.f36738d.getMonthOfYear(j), i3, 1, this.f36739e));
    }

    @Override // org.joda.time.b
    public final int get(long j) {
        return this.f36738d.getMonthOfYear(j);
    }

    @Override // org.joda.time.field.b, org.joda.time.b
    public final long getDifferenceAsLong(long j, long j2) {
        if (j < j2) {
            return -getDifference(j2, j);
        }
        BasicChronology basicChronology = this.f36738d;
        int year = basicChronology.getYear(j);
        int monthOfYear = basicChronology.getMonthOfYear(j, year);
        int year2 = basicChronology.getYear(j2);
        int monthOfYear2 = basicChronology.getMonthOfYear(j2, year2);
        long j3 = ((((long) (year - year2)) * ((long) this.f36739e)) + ((long) monthOfYear)) - ((long) monthOfYear2);
        int dayOfMonth = basicChronology.getDayOfMonth(j, year, monthOfYear);
        if (dayOfMonth == basicChronology.getDaysInYearMonth(year, monthOfYear) && basicChronology.getDayOfMonth(j2, year2, monthOfYear2) > dayOfMonth) {
            j2 = basicChronology.dayOfMonth().set(j2, dayOfMonth);
        }
        return j - basicChronology.getYearMonthMillis(year, monthOfYear) < j2 - basicChronology.getYearMonthMillis(year2, monthOfYear2) ? j3 - 1 : j3;
    }

    @Override // org.joda.time.field.b, org.joda.time.b
    public final int getLeapAmount(long j) {
        return isLeap(j) ? 1 : 0;
    }

    @Override // org.joda.time.field.b, org.joda.time.b
    public final org.joda.time.d getLeapDurationField() {
        return this.f36738d.days();
    }

    @Override // org.joda.time.b
    public final int getMaximumValue() {
        return this.f36739e;
    }

    @Override // org.joda.time.b
    public final int getMinimumValue() {
        return 1;
    }

    @Override // org.joda.time.b
    public final org.joda.time.d getRangeDurationField() {
        return this.f36738d.years();
    }

    @Override // org.joda.time.field.b, org.joda.time.b
    public final boolean isLeap(long j) {
        BasicChronology basicChronology = this.f36738d;
        int year = basicChronology.getYear(j);
        return basicChronology.isLeapYear(year) && basicChronology.getMonthOfYear(j, year) == this.f36740f;
    }

    @Override // org.joda.time.b
    public final boolean isLenient() {
        return false;
    }

    @Override // org.joda.time.field.b, org.joda.time.b
    public final long remainder(long j) {
        return j - roundFloor(j);
    }

    @Override // org.joda.time.b
    public final long roundFloor(long j) {
        BasicChronology basicChronology = this.f36738d;
        int year = basicChronology.getYear(j);
        return basicChronology.getYearMonthMillis(year, basicChronology.getMonthOfYear(j, year));
    }

    @Override // org.joda.time.b
    public final long set(long j, int i3) {
        com.bumptech.glide.e.S(this, i3, 1, this.f36739e);
        BasicChronology basicChronology = this.f36738d;
        int year = basicChronology.getYear(j);
        int dayOfMonth = basicChronology.getDayOfMonth(j, year);
        int daysInYearMonth = basicChronology.getDaysInYearMonth(year, i3);
        if (dayOfMonth > daysInYearMonth) {
            dayOfMonth = daysInYearMonth;
        }
        return basicChronology.getYearMonthDayMillis(year, i3, dayOfMonth) + ((long) basicChronology.getMillisOfDay(j));
    }

    @Override // org.joda.time.field.b, org.joda.time.b
    public final long add(long j, long j2) {
        long j3;
        long j9;
        long j10;
        int i3 = (int) j2;
        if (i3 == j2) {
            return add(j, i3);
        }
        BasicChronology basicChronology = this.f36738d;
        long millisOfDay = basicChronology.getMillisOfDay(j);
        int year = basicChronology.getYear(j);
        int monthOfYear = basicChronology.getMonthOfYear(j, year);
        long j11 = ((long) (monthOfYear - 1)) + j2;
        int i10 = this.f36739e;
        if (j11 >= 0) {
            j3 = millisOfDay;
            j10 = (j11 / ((long) i10)) + ((long) year);
            j9 = (j11 % ((long) i10)) + 1;
        } else {
            j3 = millisOfDay;
            long j12 = ((long) year) + (j11 / ((long) i10));
            long j13 = j12 - 1;
            int iAbs = (int) (Math.abs(j11) % ((long) i10));
            if (iAbs == 0) {
                iAbs = i10;
            }
            j9 = (i10 - iAbs) + 1;
            j10 = j9 == 1 ? j12 : j13;
        }
        if (j10 >= basicChronology.getMinYear() && j10 <= basicChronology.getMaxYear()) {
            int i11 = (int) j10;
            int i12 = (int) j9;
            int dayOfMonth = basicChronology.getDayOfMonth(j, year, monthOfYear);
            int daysInYearMonth = basicChronology.getDaysInYearMonth(i11, i12);
            if (dayOfMonth > daysInYearMonth) {
                dayOfMonth = daysInYearMonth;
            }
            return basicChronology.getYearMonthDayMillis(i11, i12, dayOfMonth) + j3;
        }
        throw new IllegalArgumentException(androidx.compose.foundation.text.o.i(j2, "Magnitude of add amount is too large: "));
    }

    @Override // org.joda.time.field.b, org.joda.time.b
    public final int[] add(org.joda.time.i iVar, int i3, int[] iArr, int i10) {
        if (i10 == 0) {
            return iArr;
        }
        int i11 = 0;
        if (iVar.size() > 0 && iVar.getFieldType(0).equals(DateTimeFieldType.monthOfYear()) && i3 == 0) {
            set(iVar, 0, iArr, ((((i10 % 12) + (iVar.getValue(0) - 1)) + 12) % 12) + 1);
            return iArr;
        }
        if (org.joda.time.c.e(iVar)) {
            int size = iVar.size();
            long j = 0;
            while (true) {
                BasicChronology basicChronology = this.f36738d;
                if (i11 < size) {
                    j = iVar.getFieldType(i11).getField(basicChronology).set(j, iArr[i11]);
                    i11++;
                } else {
                    return basicChronology.get(iVar, add(j, i10));
                }
            }
        } else {
            return super.add(iVar, i3, iArr, i10);
        }
    }
}
