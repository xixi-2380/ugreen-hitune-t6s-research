package org.joda.time.field;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Locale;
import org.joda.time.DateTimeFieldType;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class UnsupportedDateTimeField extends org.joda.time.b implements Serializable {
    private static HashMap<DateTimeFieldType, UnsupportedDateTimeField> cCache = null;
    private static final long serialVersionUID = -1934618396111902255L;
    private final org.joda.time.d iDurationField;
    private final DateTimeFieldType iType;

    private UnsupportedDateTimeField(DateTimeFieldType dateTimeFieldType, org.joda.time.d dVar) {
        if (dateTimeFieldType == null || dVar == null) {
            throw new IllegalArgumentException();
        }
        this.iType = dateTimeFieldType;
        this.iDurationField = dVar;
    }

    public static synchronized UnsupportedDateTimeField getInstance(DateTimeFieldType dateTimeFieldType, org.joda.time.d dVar) {
        UnsupportedDateTimeField unsupportedDateTimeField;
        try {
            HashMap<DateTimeFieldType, UnsupportedDateTimeField> map = cCache;
            unsupportedDateTimeField = null;
            if (map == null) {
                cCache = new HashMap<>(7);
            } else {
                UnsupportedDateTimeField unsupportedDateTimeField2 = map.get(dateTimeFieldType);
                if (unsupportedDateTimeField2 == null || unsupportedDateTimeField2.getDurationField() == dVar) {
                    unsupportedDateTimeField = unsupportedDateTimeField2;
                }
            }
            if (unsupportedDateTimeField == null) {
                unsupportedDateTimeField = new UnsupportedDateTimeField(dateTimeFieldType, dVar);
                cCache.put(dateTimeFieldType, unsupportedDateTimeField);
            }
        } catch (Throwable th) {
            throw th;
        }
        return unsupportedDateTimeField;
    }

    private Object readResolve() {
        return getInstance(this.iType, this.iDurationField);
    }

    private UnsupportedOperationException unsupported() {
        return new UnsupportedOperationException(this.iType + " field is unsupported");
    }

    @Override // org.joda.time.b
    public long add(long j, int i3) {
        return getDurationField().add(j, i3);
    }

    @Override // org.joda.time.b
    public long addWrapField(long j, int i3) {
        throw unsupported();
    }

    @Override // org.joda.time.b
    public int[] addWrapPartial(org.joda.time.i iVar, int i3, int[] iArr, int i10) {
        throw unsupported();
    }

    @Override // org.joda.time.b
    public int get(long j) {
        throw unsupported();
    }

    @Override // org.joda.time.b
    public String getAsShortText(long j, Locale locale) {
        throw unsupported();
    }

    @Override // org.joda.time.b
    public String getAsText(long j, Locale locale) {
        throw unsupported();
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
    public org.joda.time.d getDurationField() {
        return this.iDurationField;
    }

    @Override // org.joda.time.b
    public int getLeapAmount(long j) {
        throw unsupported();
    }

    @Override // org.joda.time.b
    public org.joda.time.d getLeapDurationField() {
        return null;
    }

    @Override // org.joda.time.b
    public int getMaximumShortTextLength(Locale locale) {
        throw unsupported();
    }

    @Override // org.joda.time.b
    public int getMaximumTextLength(Locale locale) {
        throw unsupported();
    }

    @Override // org.joda.time.b
    public int getMaximumValue() {
        throw unsupported();
    }

    @Override // org.joda.time.b
    public int getMinimumValue() {
        throw unsupported();
    }

    @Override // org.joda.time.b
    public String getName() {
        return this.iType.getName();
    }

    @Override // org.joda.time.b
    public org.joda.time.d getRangeDurationField() {
        return null;
    }

    @Override // org.joda.time.b
    public DateTimeFieldType getType() {
        return this.iType;
    }

    @Override // org.joda.time.b
    public boolean isLeap(long j) {
        throw unsupported();
    }

    @Override // org.joda.time.b
    public boolean isLenient() {
        return false;
    }

    @Override // org.joda.time.b
    public boolean isSupported() {
        return false;
    }

    @Override // org.joda.time.b
    public long remainder(long j) {
        throw unsupported();
    }

    @Override // org.joda.time.b
    public long roundCeiling(long j) {
        throw unsupported();
    }

    @Override // org.joda.time.b
    public long roundFloor(long j) {
        throw unsupported();
    }

    @Override // org.joda.time.b
    public long roundHalfCeiling(long j) {
        throw unsupported();
    }

    @Override // org.joda.time.b
    public long roundHalfEven(long j) {
        throw unsupported();
    }

    @Override // org.joda.time.b
    public long roundHalfFloor(long j) {
        throw unsupported();
    }

    @Override // org.joda.time.b
    public long set(long j, int i3) {
        throw unsupported();
    }

    public String toString() {
        return "UnsupportedDateTimeField";
    }

    @Override // org.joda.time.b
    public long add(long j, long j2) {
        return getDurationField().add(j, j2);
    }

    @Override // org.joda.time.b
    public int[] addWrapField(org.joda.time.i iVar, int i3, int[] iArr, int i10) {
        throw unsupported();
    }

    @Override // org.joda.time.b
    public String getAsShortText(long j) {
        throw unsupported();
    }

    @Override // org.joda.time.b
    public String getAsText(long j) {
        throw unsupported();
    }

    @Override // org.joda.time.b
    public int getMaximumValue(long j) {
        throw unsupported();
    }

    @Override // org.joda.time.b
    public int getMinimumValue(long j) {
        throw unsupported();
    }

    @Override // org.joda.time.b
    public int[] set(org.joda.time.i iVar, int i3, int[] iArr, int i10) {
        throw unsupported();
    }

    @Override // org.joda.time.b
    public int[] add(org.joda.time.i iVar, int i3, int[] iArr, int i10) {
        throw unsupported();
    }

    @Override // org.joda.time.b
    public String getAsShortText(org.joda.time.i iVar, int i3, Locale locale) {
        throw unsupported();
    }

    @Override // org.joda.time.b
    public String getAsText(org.joda.time.i iVar, int i3, Locale locale) {
        throw unsupported();
    }

    @Override // org.joda.time.b
    public int getMaximumValue(org.joda.time.i iVar) {
        throw unsupported();
    }

    @Override // org.joda.time.b
    public int getMinimumValue(org.joda.time.i iVar) {
        throw unsupported();
    }

    @Override // org.joda.time.b
    public long set(long j, String str, Locale locale) {
        throw unsupported();
    }

    @Override // org.joda.time.b
    public String getAsShortText(org.joda.time.i iVar, Locale locale) {
        throw unsupported();
    }

    @Override // org.joda.time.b
    public String getAsText(org.joda.time.i iVar, Locale locale) {
        throw unsupported();
    }

    @Override // org.joda.time.b
    public int getMaximumValue(org.joda.time.i iVar, int[] iArr) {
        throw unsupported();
    }

    @Override // org.joda.time.b
    public int getMinimumValue(org.joda.time.i iVar, int[] iArr) {
        throw unsupported();
    }

    @Override // org.joda.time.b
    public long set(long j, String str) {
        throw unsupported();
    }

    @Override // org.joda.time.b
    public String getAsShortText(int i3, Locale locale) {
        throw unsupported();
    }

    @Override // org.joda.time.b
    public String getAsText(int i3, Locale locale) {
        throw unsupported();
    }

    @Override // org.joda.time.b
    public int[] set(org.joda.time.i iVar, int i3, int[] iArr, String str, Locale locale) {
        throw unsupported();
    }
}
