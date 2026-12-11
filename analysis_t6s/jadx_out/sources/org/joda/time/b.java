package org.joda.time;

import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class b {
    public int a(long j, int i3) {
        return getMaximumValue(j);
    }

    public abstract long add(long j, int i3);

    public abstract long add(long j, long j2);

    public abstract int[] add(i iVar, int i3, int[] iArr, int i10);

    public abstract long addWrapField(long j, int i3);

    public abstract int[] addWrapField(i iVar, int i3, int[] iArr, int i10);

    public abstract int[] addWrapPartial(i iVar, int i3, int[] iArr, int i10);

    public abstract int get(long j);

    public abstract String getAsShortText(int i3, Locale locale);

    public abstract String getAsShortText(long j);

    public abstract String getAsShortText(long j, Locale locale);

    public abstract String getAsShortText(i iVar, int i3, Locale locale);

    public abstract String getAsShortText(i iVar, Locale locale);

    public abstract String getAsText(int i3, Locale locale);

    public abstract String getAsText(long j);

    public abstract String getAsText(long j, Locale locale);

    public abstract String getAsText(i iVar, int i3, Locale locale);

    public abstract String getAsText(i iVar, Locale locale);

    public abstract int getDifference(long j, long j2);

    public abstract long getDifferenceAsLong(long j, long j2);

    public abstract d getDurationField();

    public abstract int getLeapAmount(long j);

    public abstract d getLeapDurationField();

    public abstract int getMaximumShortTextLength(Locale locale);

    public abstract int getMaximumTextLength(Locale locale);

    public abstract int getMaximumValue();

    public abstract int getMaximumValue(long j);

    public abstract int getMaximumValue(i iVar);

    public abstract int getMaximumValue(i iVar, int[] iArr);

    public abstract int getMinimumValue();

    public abstract int getMinimumValue(long j);

    public abstract int getMinimumValue(i iVar);

    public abstract int getMinimumValue(i iVar, int[] iArr);

    public abstract String getName();

    public abstract d getRangeDurationField();

    public abstract DateTimeFieldType getType();

    public abstract boolean isLeap(long j);

    public abstract boolean isLenient();

    public abstract boolean isSupported();

    public abstract long remainder(long j);

    public abstract long roundCeiling(long j);

    public abstract long roundFloor(long j);

    public abstract long roundHalfCeiling(long j);

    public abstract long roundHalfEven(long j);

    public abstract long roundHalfFloor(long j);

    public abstract long set(long j, int i3);

    public abstract long set(long j, String str);

    public abstract long set(long j, String str, Locale locale);

    public abstract int[] set(i iVar, int i3, int[] iArr, int i10);

    public abstract int[] set(i iVar, int i3, int[] iArr, String str, Locale locale);
}
