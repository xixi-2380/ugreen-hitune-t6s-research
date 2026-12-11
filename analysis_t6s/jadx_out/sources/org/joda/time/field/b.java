package org.joda.time.field;

import java.util.Locale;
import org.joda.time.DateTimeFieldType;
import org.joda.time.IllegalFieldValueException;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class b extends org.joda.time.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final DateTimeFieldType f36774a;

    public b(DateTimeFieldType dateTimeFieldType) {
        if (dateTimeFieldType == null) {
            throw new IllegalArgumentException("The type must not be null");
        }
        this.f36774a = dateTimeFieldType;
    }

    @Override // org.joda.time.b
    public long add(long j, int i3) {
        return getDurationField().add(j, i3);
    }

    @Override // org.joda.time.b
    public long addWrapField(long j, int i3) {
        return set(j, com.bumptech.glide.e.x(get(j), i3, getMinimumValue(j), getMaximumValue(j)));
    }

    @Override // org.joda.time.b
    public final int[] addWrapPartial(org.joda.time.i iVar, int i3, int[] iArr, int i10) {
        if (i10 == 0) {
            return iArr;
        }
        org.joda.time.b field = null;
        while (i10 > 0) {
            int maximumValue = getMaximumValue(iVar, iArr);
            int i11 = iArr[i3];
            long j = i11 + i10;
            if (j <= maximumValue) {
                iArr[i3] = (int) j;
                break;
            }
            if (field == null) {
                if (i3 == 0) {
                    i10 -= (maximumValue + 1) - i11;
                    iArr[i3] = getMinimumValue(iVar, iArr);
                } else {
                    field = iVar.getField(i3 - 1);
                    if (getRangeDurationField().getType() != field.getDurationField().getType()) {
                        throw new IllegalArgumentException("Fields invalid for add");
                    }
                }
            }
            i10 -= (maximumValue + 1) - iArr[i3];
            iArr = field.addWrapPartial(iVar, i3 - 1, iArr, 1);
            iArr[i3] = getMinimumValue(iVar, iArr);
        }
        while (i10 < 0) {
            int minimumValue = getMinimumValue(iVar, iArr);
            int i12 = iArr[i3];
            long j2 = i12 + i10;
            if (j2 >= minimumValue) {
                iArr[i3] = (int) j2;
                break;
            }
            if (field == null) {
                if (i3 == 0) {
                    i10 -= (minimumValue - 1) - i12;
                    iArr[i3] = getMaximumValue(iVar, iArr);
                } else {
                    field = iVar.getField(i3 - 1);
                    if (getRangeDurationField().getType() != field.getDurationField().getType()) {
                        throw new IllegalArgumentException("Fields invalid for add");
                    }
                }
            }
            i10 -= (minimumValue - 1) - iArr[i3];
            iArr = field.addWrapPartial(iVar, i3 - 1, iArr, -1);
            iArr[i3] = getMaximumValue(iVar, iArr);
        }
        set(iVar, i3, iArr, iArr[i3]);
        return iArr;
    }

    public int b(String str, Locale locale) {
        try {
            return Integer.parseInt(str);
        } catch (NumberFormatException unused) {
            throw new IllegalFieldValueException(this.f36774a, str);
        }
    }

    @Override // org.joda.time.b
    public final String getAsShortText(org.joda.time.i iVar, Locale locale) {
        return getAsShortText(iVar.get(this.f36774a), locale);
    }

    @Override // org.joda.time.b
    public final String getAsText(org.joda.time.i iVar, Locale locale) {
        return getAsText(iVar.get(this.f36774a), locale);
    }

    @Override // org.joda.time.b
    public int getDifference(long j, long j2) {
        return getDurationField().getDifference(j, j2);
    }

    @Override // org.joda.time.b
    public long getDifferenceAsLong(long j, long j2) {
        return getDurationField().getDifferenceAsLong(j, j2);
    }

    @Override // org.joda.time.b
    public int getLeapAmount(long j) {
        return 0;
    }

    @Override // org.joda.time.b
    public org.joda.time.d getLeapDurationField() {
        return null;
    }

    @Override // org.joda.time.b
    public int getMaximumShortTextLength(Locale locale) {
        return getMaximumTextLength(locale);
    }

    @Override // org.joda.time.b
    public int getMaximumTextLength(Locale locale) {
        int maximumValue = getMaximumValue();
        if (maximumValue >= 0) {
            if (maximumValue < 10) {
                return 1;
            }
            if (maximumValue < 100) {
                return 2;
            }
            if (maximumValue < 1000) {
                return 3;
            }
        }
        return Integer.toString(maximumValue).length();
    }

    @Override // org.joda.time.b
    public int getMaximumValue(long j) {
        return getMaximumValue();
    }

    @Override // org.joda.time.b
    public int getMinimumValue(long j) {
        return getMinimumValue();
    }

    @Override // org.joda.time.b
    public final String getName() {
        return this.f36774a.getName();
    }

    @Override // org.joda.time.b
    public final DateTimeFieldType getType() {
        return this.f36774a;
    }

    @Override // org.joda.time.b
    public boolean isLeap(long j) {
        return false;
    }

    @Override // org.joda.time.b
    public final boolean isSupported() {
        return true;
    }

    @Override // org.joda.time.b
    public long remainder(long j) {
        return j - roundFloor(j);
    }

    @Override // org.joda.time.b
    public long roundCeiling(long j) {
        long jRoundFloor = roundFloor(j);
        return jRoundFloor != j ? add(jRoundFloor, 1) : j;
    }

    @Override // org.joda.time.b
    public long roundHalfCeiling(long j) {
        long jRoundFloor = roundFloor(j);
        long jRoundCeiling = roundCeiling(j);
        return jRoundCeiling - j <= j - jRoundFloor ? jRoundCeiling : jRoundFloor;
    }

    @Override // org.joda.time.b
    public long roundHalfEven(long j) {
        long jRoundFloor = roundFloor(j);
        long jRoundCeiling = roundCeiling(j);
        long j2 = j - jRoundFloor;
        long j3 = jRoundCeiling - j;
        return (j2 >= j3 && (j3 < j2 || (get(jRoundCeiling) & 1) == 0)) ? jRoundCeiling : jRoundFloor;
    }

    @Override // org.joda.time.b
    public long roundHalfFloor(long j) {
        long jRoundFloor = roundFloor(j);
        long jRoundCeiling = roundCeiling(j);
        return j - jRoundFloor <= jRoundCeiling - j ? jRoundFloor : jRoundCeiling;
    }

    @Override // org.joda.time.b
    public final int[] set(org.joda.time.i iVar, int i3, int[] iArr, int i10) {
        com.bumptech.glide.e.S(this, i10, getMinimumValue(iVar, iArr), getMaximumValue(iVar, iArr));
        iArr[i3] = i10;
        while (true) {
            i3++;
            if (i3 >= iVar.size()) {
                return iArr;
            }
            org.joda.time.b field = iVar.getField(i3);
            if (iArr[i3] > field.getMaximumValue(iVar, iArr)) {
                iArr[i3] = field.getMaximumValue(iVar, iArr);
            }
            if (iArr[i3] < field.getMinimumValue(iVar, iArr)) {
                iArr[i3] = field.getMinimumValue(iVar, iArr);
            }
        }
    }

    public final String toString() {
        return "DateTimeField[" + this.f36774a.getName() + ']';
    }

    @Override // org.joda.time.b
    public long add(long j, long j2) {
        return getDurationField().add(j, j2);
    }

    @Override // org.joda.time.b
    public int getMaximumValue(org.joda.time.i iVar) {
        return getMaximumValue();
    }

    @Override // org.joda.time.b
    public int getMinimumValue(org.joda.time.i iVar) {
        return getMinimumValue();
    }

    @Override // org.joda.time.b
    public int[] add(org.joda.time.i iVar, int i3, int[] iArr, int i10) {
        if (i10 == 0) {
            return iArr;
        }
        org.joda.time.b field = null;
        while (i10 > 0) {
            int maximumValue = getMaximumValue(iVar, iArr);
            long j = iArr[i3] + i10;
            if (j <= maximumValue) {
                iArr[i3] = (int) j;
                break;
            }
            if (field == null) {
                if (i3 != 0) {
                    field = iVar.getField(i3 - 1);
                    if (getRangeDurationField().getType() != field.getDurationField().getType()) {
                        throw new IllegalArgumentException("Fields invalid for add");
                    }
                } else {
                    throw new IllegalArgumentException("Maximum value exceeded for add");
                }
            }
            i10 -= (maximumValue + 1) - iArr[i3];
            iArr = field.add(iVar, i3 - 1, iArr, 1);
            iArr[i3] = getMinimumValue(iVar, iArr);
        }
        while (i10 < 0) {
            int minimumValue = getMinimumValue(iVar, iArr);
            long j2 = iArr[i3] + i10;
            if (j2 >= minimumValue) {
                iArr[i3] = (int) j2;
                break;
            }
            if (field == null) {
                if (i3 != 0) {
                    field = iVar.getField(i3 - 1);
                    if (getRangeDurationField().getType() != field.getDurationField().getType()) {
                        throw new IllegalArgumentException("Fields invalid for add");
                    }
                } else {
                    throw new IllegalArgumentException("Maximum value exceeded for add");
                }
            }
            i10 -= (minimumValue - 1) - iArr[i3];
            iArr = field.add(iVar, i3 - 1, iArr, -1);
            iArr[i3] = getMaximumValue(iVar, iArr);
        }
        set(iVar, i3, iArr, iArr[i3]);
        return iArr;
    }

    @Override // org.joda.time.b
    public int getMaximumValue(org.joda.time.i iVar, int[] iArr) {
        return getMaximumValue(iVar);
    }

    @Override // org.joda.time.b
    public int getMinimumValue(org.joda.time.i iVar, int[] iArr) {
        return getMinimumValue(iVar);
    }

    @Override // org.joda.time.b
    public int[] addWrapField(org.joda.time.i iVar, int i3, int[] iArr, int i10) {
        set(iVar, i3, iArr, com.bumptech.glide.e.x(iArr[i3], i10, getMinimumValue(iVar), getMaximumValue(iVar)));
        return iArr;
    }

    @Override // org.joda.time.b
    public String getAsShortText(long j, Locale locale) {
        return getAsShortText(get(j), locale);
    }

    @Override // org.joda.time.b
    public String getAsText(long j, Locale locale) {
        return getAsText(get(j), locale);
    }

    @Override // org.joda.time.b
    public final String getAsShortText(long j) {
        return getAsShortText(j, (Locale) null);
    }

    @Override // org.joda.time.b
    public final String getAsText(long j) {
        return getAsText(j, (Locale) null);
    }

    @Override // org.joda.time.b
    public final String getAsShortText(org.joda.time.i iVar, int i3, Locale locale) {
        return getAsShortText(i3, locale);
    }

    @Override // org.joda.time.b
    public final String getAsText(org.joda.time.i iVar, int i3, Locale locale) {
        return getAsText(i3, locale);
    }

    @Override // org.joda.time.b
    public String getAsShortText(int i3, Locale locale) {
        return getAsText(i3, locale);
    }

    @Override // org.joda.time.b
    public String getAsText(int i3, Locale locale) {
        return Integer.toString(i3);
    }

    @Override // org.joda.time.b
    public long set(long j, String str, Locale locale) {
        return set(j, b(str, locale));
    }

    @Override // org.joda.time.b
    public final long set(long j, String str) {
        return set(j, str, null);
    }

    @Override // org.joda.time.b
    public final int[] set(org.joda.time.i iVar, int i3, int[] iArr, String str, Locale locale) {
        set(iVar, i3, iArr, b(str, locale));
        return iArr;
    }
}
