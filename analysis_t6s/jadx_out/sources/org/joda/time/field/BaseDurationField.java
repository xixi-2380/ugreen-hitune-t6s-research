package org.joda.time.field;

import java.io.Serializable;
import org.joda.time.DurationFieldType;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class BaseDurationField extends org.joda.time.d implements Serializable {
    private static final long serialVersionUID = -2554245107589433218L;
    private final DurationFieldType iType;

    public BaseDurationField(DurationFieldType durationFieldType) {
        if (durationFieldType == null) {
            throw new IllegalArgumentException("The type must not be null");
        }
        this.iType = durationFieldType;
    }

    @Override // org.joda.time.d
    public int getDifference(long j, long j2) {
        return com.bumptech.glide.e.N(getDifferenceAsLong(j, j2));
    }

    @Override // org.joda.time.d
    public long getMillis(int i3) {
        return getUnitMillis() * ((long) i3);
    }

    @Override // org.joda.time.d
    public final String getName() {
        return this.iType.getName();
    }

    @Override // org.joda.time.d
    public final DurationFieldType getType() {
        return this.iType;
    }

    @Override // org.joda.time.d
    public int getValue(long j) {
        return com.bumptech.glide.e.N(getValueAsLong(j));
    }

    @Override // org.joda.time.d
    public long getValueAsLong(long j) {
        return j / getUnitMillis();
    }

    @Override // org.joda.time.d
    public final boolean isSupported() {
        return true;
    }

    @Override // org.joda.time.d
    public String toString() {
        return "DurationField[" + getName() + ']';
    }

    @Override // java.lang.Comparable
    public int compareTo(org.joda.time.d dVar) {
        long unitMillis = dVar.getUnitMillis();
        long unitMillis2 = getUnitMillis();
        if (unitMillis2 == unitMillis) {
            return 0;
        }
        return unitMillis2 < unitMillis ? -1 : 1;
    }

    @Override // org.joda.time.d
    public long getMillis(long j) {
        return com.bumptech.glide.e.K(j, getUnitMillis());
    }

    @Override // org.joda.time.d
    public int getValue(long j, long j2) {
        return com.bumptech.glide.e.N(getValueAsLong(j, j2));
    }
}
