package org.joda.time.field;

import org.joda.time.DateTimeFieldType;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class i extends c {
    public final int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ScaledDurationField f36785d;

    public i(org.joda.time.b bVar, DateTimeFieldType dateTimeFieldType) {
        super(bVar, dateTimeFieldType);
        org.joda.time.d durationField = bVar.getDurationField();
        if (durationField == null) {
            this.f36785d = null;
        } else {
            this.f36785d = new ScaledDurationField(durationField, dateTimeFieldType.getRangeDurationType(), 100);
        }
        this.c = 100;
    }

    @Override // org.joda.time.field.b, org.joda.time.b
    public final long addWrapField(long j, int i3) {
        return set(j, com.bumptech.glide.e.x(get(j), i3, 0, this.c - 1));
    }

    @Override // org.joda.time.b
    public final int get(long j) {
        int i3 = this.f36775b.get(j);
        int i10 = this.c;
        if (i3 >= 0) {
            return i3 % i10;
        }
        return ((i3 + 1) % i10) + (i10 - 1);
    }

    @Override // org.joda.time.field.c, org.joda.time.b
    public final int getMaximumValue() {
        return this.c - 1;
    }

    @Override // org.joda.time.field.c, org.joda.time.b
    public final int getMinimumValue() {
        return 0;
    }

    @Override // org.joda.time.field.c, org.joda.time.b
    public final org.joda.time.d getRangeDurationField() {
        return this.f36785d;
    }

    @Override // org.joda.time.field.b, org.joda.time.b
    public final long remainder(long j) {
        return this.f36775b.remainder(j);
    }

    @Override // org.joda.time.field.b, org.joda.time.b
    public final long roundCeiling(long j) {
        return this.f36775b.roundCeiling(j);
    }

    @Override // org.joda.time.b
    public final long roundFloor(long j) {
        return this.f36775b.roundFloor(j);
    }

    @Override // org.joda.time.field.b, org.joda.time.b
    public final long roundHalfCeiling(long j) {
        return this.f36775b.roundHalfCeiling(j);
    }

    @Override // org.joda.time.field.b, org.joda.time.b
    public final long roundHalfEven(long j) {
        return this.f36775b.roundHalfEven(j);
    }

    @Override // org.joda.time.field.b, org.joda.time.b
    public final long roundHalfFloor(long j) {
        return this.f36775b.roundHalfFloor(j);
    }

    @Override // org.joda.time.b
    public final long set(long j, int i3) {
        int i10 = this.c;
        com.bumptech.glide.e.S(this, i3, 0, i10 - 1);
        org.joda.time.b bVar = this.f36775b;
        int i11 = bVar.get(j);
        return bVar.set(j, ((i11 >= 0 ? i11 / i10 : ((i11 + 1) / i10) - 1) * i10) + i3);
    }

    public i(d dVar, DateTimeFieldType dateTimeFieldType) {
        super(dVar.f36775b, dateTimeFieldType);
        this.c = dVar.c;
        this.f36785d = dVar.f36776d;
    }
}
