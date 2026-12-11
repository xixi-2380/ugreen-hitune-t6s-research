package org.joda.time.field;

import java.io.Serializable;
import org.joda.time.DurationFieldType;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class MillisDurationField extends org.joda.time.d implements Serializable {
    public static final org.joda.time.d INSTANCE = new MillisDurationField();
    private static final long serialVersionUID = 2656707858124633367L;

    private MillisDurationField() {
    }

    private Object readResolve() {
        return INSTANCE;
    }

    @Override // org.joda.time.d
    public long add(long j, int i3) {
        return com.bumptech.glide.e.H(j, i3);
    }

    public boolean equals(Object obj) {
        return (obj instanceof MillisDurationField) && getUnitMillis() == ((MillisDurationField) obj).getUnitMillis();
    }

    @Override // org.joda.time.d
    public int getDifference(long j, long j2) {
        return com.bumptech.glide.e.N(com.bumptech.glide.e.M(j, j2));
    }

    @Override // org.joda.time.d
    public long getDifferenceAsLong(long j, long j2) {
        return com.bumptech.glide.e.M(j, j2);
    }

    @Override // org.joda.time.d
    public long getMillis(int i3) {
        return i3;
    }

    @Override // org.joda.time.d
    public String getName() {
        return "millis";
    }

    @Override // org.joda.time.d
    public DurationFieldType getType() {
        return DurationFieldType.millis();
    }

    @Override // org.joda.time.d
    public final long getUnitMillis() {
        return 1L;
    }

    @Override // org.joda.time.d
    public int getValue(long j) {
        return com.bumptech.glide.e.N(j);
    }

    @Override // org.joda.time.d
    public long getValueAsLong(long j) {
        return j;
    }

    public int hashCode() {
        return (int) getUnitMillis();
    }

    @Override // org.joda.time.d
    public final boolean isPrecise() {
        return true;
    }

    @Override // org.joda.time.d
    public boolean isSupported() {
        return true;
    }

    @Override // org.joda.time.d
    public String toString() {
        return "DurationField[millis]";
    }

    @Override // org.joda.time.d
    public long add(long j, long j2) {
        return com.bumptech.glide.e.H(j, j2);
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
    public long getMillis(int i3, long j) {
        return i3;
    }

    @Override // org.joda.time.d
    public int getValue(long j, long j2) {
        return com.bumptech.glide.e.N(j);
    }

    @Override // org.joda.time.d
    public long getValueAsLong(long j, long j2) {
        return j;
    }

    @Override // org.joda.time.d
    public long getMillis(long j) {
        return j;
    }

    @Override // org.joda.time.d
    public long getMillis(long j, long j2) {
        return j;
    }
}
