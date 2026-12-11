package org.joda.time.field;

import org.joda.time.DurationFieldType;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public class PreciseDurationField extends BaseDurationField {
    private static final long serialVersionUID = -8346152187724495365L;
    private final long iUnitMillis;

    public PreciseDurationField(DurationFieldType durationFieldType, long j) {
        super(durationFieldType);
        this.iUnitMillis = j;
    }

    @Override // org.joda.time.d
    public long add(long j, int i3) {
        return com.bumptech.glide.e.H(j, ((long) i3) * this.iUnitMillis);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof PreciseDurationField) {
            PreciseDurationField preciseDurationField = (PreciseDurationField) obj;
            if (getType() == preciseDurationField.getType() && this.iUnitMillis == preciseDurationField.iUnitMillis) {
                return true;
            }
        }
        return false;
    }

    @Override // org.joda.time.d
    public long getDifferenceAsLong(long j, long j2) {
        return com.bumptech.glide.e.M(j, j2) / this.iUnitMillis;
    }

    @Override // org.joda.time.d
    public long getMillis(int i3, long j) {
        return ((long) i3) * this.iUnitMillis;
    }

    @Override // org.joda.time.d
    public final long getUnitMillis() {
        return this.iUnitMillis;
    }

    @Override // org.joda.time.d
    public long getValueAsLong(long j, long j2) {
        return j / this.iUnitMillis;
    }

    public int hashCode() {
        long j = this.iUnitMillis;
        return getType().hashCode() + ((int) (j ^ (j >>> 32)));
    }

    @Override // org.joda.time.d
    public final boolean isPrecise() {
        return true;
    }

    @Override // org.joda.time.d
    public long getMillis(long j, long j2) {
        return com.bumptech.glide.e.K(j, this.iUnitMillis);
    }

    @Override // org.joda.time.d
    public long add(long j, long j2) {
        return com.bumptech.glide.e.H(j, com.bumptech.glide.e.K(j2, this.iUnitMillis));
    }
}
