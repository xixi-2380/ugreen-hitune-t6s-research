package org.joda.time.field;

import org.joda.time.DurationFieldType;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public class DecoratedDurationField extends BaseDurationField {
    private static final long serialVersionUID = 8019982251647420015L;
    private final org.joda.time.d iField;

    public DecoratedDurationField(org.joda.time.d dVar, DurationFieldType durationFieldType) {
        super(durationFieldType);
        if (dVar == null) {
            throw new IllegalArgumentException("The field must not be null");
        }
        if (!dVar.isSupported()) {
            throw new IllegalArgumentException("The field must be supported");
        }
        this.iField = dVar;
    }

    @Override // org.joda.time.d
    public long add(long j, int i3) {
        return this.iField.add(j, i3);
    }

    @Override // org.joda.time.d
    public long getDifferenceAsLong(long j, long j2) {
        return this.iField.getDifferenceAsLong(j, j2);
    }

    @Override // org.joda.time.d
    public long getMillis(int i3, long j) {
        return this.iField.getMillis(i3, j);
    }

    @Override // org.joda.time.d
    public long getUnitMillis() {
        return this.iField.getUnitMillis();
    }

    @Override // org.joda.time.d
    public long getValueAsLong(long j, long j2) {
        return this.iField.getValueAsLong(j, j2);
    }

    public final org.joda.time.d getWrappedField() {
        return this.iField;
    }

    @Override // org.joda.time.d
    public boolean isPrecise() {
        return this.iField.isPrecise();
    }

    @Override // org.joda.time.d
    public long add(long j, long j2) {
        return this.iField.add(j, j2);
    }

    @Override // org.joda.time.d
    public long getMillis(long j, long j2) {
        return this.iField.getMillis(j, j2);
    }
}
