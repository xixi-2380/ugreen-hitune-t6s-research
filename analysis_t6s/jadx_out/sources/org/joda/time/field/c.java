package org.joda.time.field;

import org.joda.time.DateTimeFieldType;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class c extends b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final org.joda.time.b f36775b;

    public c(org.joda.time.b bVar, DateTimeFieldType dateTimeFieldType) {
        super(dateTimeFieldType);
        if (bVar == null) {
            throw new IllegalArgumentException("The field must not be null");
        }
        if (!bVar.isSupported()) {
            throw new IllegalArgumentException("The field must be supported");
        }
        this.f36775b = bVar;
    }

    @Override // org.joda.time.b
    public org.joda.time.d getDurationField() {
        return this.f36775b.getDurationField();
    }

    @Override // org.joda.time.b
    public int getMaximumValue() {
        return this.f36775b.getMaximumValue();
    }

    @Override // org.joda.time.b
    public int getMinimumValue() {
        return this.f36775b.getMinimumValue();
    }

    @Override // org.joda.time.b
    public org.joda.time.d getRangeDurationField() {
        return this.f36775b.getRangeDurationField();
    }

    @Override // org.joda.time.b
    public final boolean isLenient() {
        return this.f36775b.isLenient();
    }
}
