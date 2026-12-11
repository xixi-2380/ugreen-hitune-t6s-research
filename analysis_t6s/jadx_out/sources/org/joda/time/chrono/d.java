package org.joda.time.chrono;

import java.util.Locale;
import org.joda.time.DateTimeFieldType;
import org.joda.time.IllegalFieldValueException;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class d extends org.joda.time.field.h {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f36736d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final BasicChronology f36737e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(BasicChronology basicChronology, org.joda.time.d dVar, int i3) {
        super(DateTimeFieldType.dayOfMonth(), dVar);
        this.f36736d = i3;
        switch (i3) {
            case 1:
                super(DateTimeFieldType.dayOfYear(), dVar);
                this.f36737e = basicChronology;
                break;
            case 2:
                super(DateTimeFieldType.weekOfWeekyear(), dVar);
                this.f36737e = basicChronology;
                break;
            case 3:
                super(DateTimeFieldType.dayOfWeek(), dVar);
                this.f36737e = basicChronology;
                break;
            default:
                this.f36737e = basicChronology;
                break;
        }
    }

    @Override // org.joda.time.b
    public int a(long j, int i3) {
        switch (this.f36736d) {
            case 0:
                return this.f36737e.getDaysInMonthMaxForSet(j, i3);
            case 1:
                int daysInYearMax = this.f36737e.getDaysInYearMax() - 1;
                return (i3 > daysInYearMax || i3 < 1) ? getMaximumValue(j) : daysInYearMax;
            case 2:
                if (i3 > 52) {
                    return getMaximumValue(j);
                }
                return 52;
            default:
                return super.a(j, i3);
        }
    }

    @Override // org.joda.time.field.b
    public int b(String str, Locale locale) {
        switch (this.f36736d) {
            case 3:
                Integer num = (Integer) j.b(locale).f36760i.get(str);
                if (num != null) {
                    return num.intValue();
                }
                throw new IllegalFieldValueException(DateTimeFieldType.dayOfWeek(), str);
            default:
                return super.b(str, locale);
        }
    }

    @Override // org.joda.time.b
    public final int get(long j) {
        switch (this.f36736d) {
            case 0:
                return this.f36737e.getDayOfMonth(j);
            case 1:
                return this.f36737e.getDayOfYear(j);
            case 2:
                return this.f36737e.getWeekOfWeekyear(j);
            default:
                return this.f36737e.getDayOfWeek(j);
        }
    }

    @Override // org.joda.time.field.b, org.joda.time.b
    public String getAsShortText(int i3, Locale locale) {
        switch (this.f36736d) {
            case 3:
                return j.b(locale).f36755d[i3];
            default:
                return super.getAsShortText(i3, locale);
        }
    }

    @Override // org.joda.time.field.b, org.joda.time.b
    public String getAsText(int i3, Locale locale) {
        switch (this.f36736d) {
            case 3:
                return j.b(locale).c[i3];
            default:
                return super.getAsText(i3, locale);
        }
    }

    @Override // org.joda.time.field.b, org.joda.time.b
    public int getMaximumShortTextLength(Locale locale) {
        switch (this.f36736d) {
            case 3:
                return j.b(locale).f36762m;
            default:
                return super.getMaximumShortTextLength(locale);
        }
    }

    @Override // org.joda.time.field.b, org.joda.time.b
    public int getMaximumTextLength(Locale locale) {
        switch (this.f36736d) {
            case 3:
                return j.b(locale).f36761l;
            default:
                return super.getMaximumTextLength(locale);
        }
    }

    @Override // org.joda.time.b
    public final int getMaximumValue() {
        switch (this.f36736d) {
            case 0:
                return this.f36737e.getDaysInMonthMax();
            case 1:
                return this.f36737e.getDaysInYearMax();
            case 2:
                return 53;
            default:
                return 7;
        }
    }

    @Override // org.joda.time.field.h, org.joda.time.b
    public final int getMinimumValue() {
        switch (this.f36736d) {
        }
        return 1;
    }

    @Override // org.joda.time.b
    public final org.joda.time.d getRangeDurationField() {
        switch (this.f36736d) {
            case 0:
                return this.f36737e.months();
            case 1:
                return this.f36737e.years();
            case 2:
                return this.f36737e.weekyears();
            default:
                return this.f36737e.weeks();
        }
    }

    @Override // org.joda.time.field.h, org.joda.time.field.b, org.joda.time.b
    public long remainder(long j) {
        switch (this.f36736d) {
            case 2:
                return super.remainder(j + 259200000);
            default:
                return super.remainder(j);
        }
    }

    @Override // org.joda.time.field.h, org.joda.time.field.b, org.joda.time.b
    public long roundCeiling(long j) {
        switch (this.f36736d) {
            case 2:
                return super.roundCeiling(j + 259200000) - 259200000;
            default:
                return super.roundCeiling(j);
        }
    }

    @Override // org.joda.time.field.h, org.joda.time.b
    public long roundFloor(long j) {
        switch (this.f36736d) {
            case 2:
                return super.roundFloor(j + 259200000) - 259200000;
            default:
                return super.roundFloor(j);
        }
    }

    @Override // org.joda.time.field.b, org.joda.time.b
    public int getMaximumValue(long j) {
        switch (this.f36736d) {
            case 0:
                return this.f36737e.getDaysInMonthMax(j);
            case 1:
                BasicChronology basicChronology = this.f36737e;
                return basicChronology.getDaysInYear(basicChronology.getYear(j));
            case 2:
                BasicChronology basicChronology2 = this.f36737e;
                return basicChronology2.getWeeksInYear(basicChronology2.getWeekyear(j));
            default:
                return super.getMaximumValue(j);
        }
    }

    @Override // org.joda.time.field.b, org.joda.time.b
    public int getMaximumValue(org.joda.time.i iVar) {
        switch (this.f36736d) {
            case 0:
                boolean zIsSupported = iVar.isSupported(DateTimeFieldType.monthOfYear());
                BasicChronology basicChronology = this.f36737e;
                if (zIsSupported) {
                    int i3 = iVar.get(DateTimeFieldType.monthOfYear());
                    if (iVar.isSupported(DateTimeFieldType.year())) {
                        return basicChronology.getDaysInYearMonth(iVar.get(DateTimeFieldType.year()), i3);
                    }
                    return basicChronology.getDaysInMonthMax(i3);
                }
                return basicChronology.getDaysInMonthMax();
            case 1:
                boolean zIsSupported2 = iVar.isSupported(DateTimeFieldType.year());
                BasicChronology basicChronology2 = this.f36737e;
                if (zIsSupported2) {
                    return basicChronology2.getDaysInYear(iVar.get(DateTimeFieldType.year()));
                }
                return basicChronology2.getDaysInYearMax();
            case 2:
                if (!iVar.isSupported(DateTimeFieldType.weekyear())) {
                    return 53;
                }
                return this.f36737e.getWeeksInYear(iVar.get(DateTimeFieldType.weekyear()));
            default:
                return super.getMaximumValue(iVar);
        }
    }

    @Override // org.joda.time.field.b, org.joda.time.b
    public int getMaximumValue(org.joda.time.i iVar, int[] iArr) {
        switch (this.f36736d) {
            case 0:
                int size = iVar.size();
                int i3 = 0;
                while (true) {
                    BasicChronology basicChronology = this.f36737e;
                    if (i3 < size) {
                        if (iVar.getFieldType(i3) == DateTimeFieldType.monthOfYear()) {
                            int i10 = iArr[i3];
                            for (int i11 = 0; i11 < size; i11++) {
                                if (iVar.getFieldType(i11) == DateTimeFieldType.year()) {
                                    return basicChronology.getDaysInYearMonth(iArr[i11], i10);
                                }
                            }
                            return basicChronology.getDaysInMonthMax(i10);
                        }
                        i3++;
                    } else {
                        return basicChronology.getDaysInMonthMax();
                    }
                }
                break;
            case 1:
                int size2 = iVar.size();
                int i12 = 0;
                while (true) {
                    BasicChronology basicChronology2 = this.f36737e;
                    if (i12 < size2) {
                        if (iVar.getFieldType(i12) == DateTimeFieldType.year()) {
                            return basicChronology2.getDaysInYear(iArr[i12]);
                        }
                        i12++;
                    } else {
                        return basicChronology2.getDaysInYearMax();
                    }
                }
                break;
            case 2:
                int size3 = iVar.size();
                for (int i13 = 0; i13 < size3; i13++) {
                    if (iVar.getFieldType(i13) == DateTimeFieldType.weekyear()) {
                        return this.f36737e.getWeeksInYear(iArr[i13]);
                    }
                }
                return 53;
            default:
                return super.getMaximumValue(iVar, iArr);
        }
    }
}
