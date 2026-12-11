package org.joda.time.field;

import org.joda.time.DateTimeFieldType;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class d extends c {
    public final int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ScaledDurationField f36776d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f36777e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f36778f;

    public d(org.joda.time.b bVar, DateTimeFieldType dateTimeFieldType) {
        super(bVar, dateTimeFieldType);
        org.joda.time.d durationField = bVar.getDurationField();
        if (durationField == null) {
            this.f36776d = null;
        } else {
            this.f36776d = new ScaledDurationField(durationField, dateTimeFieldType.getDurationType(), 100);
        }
        this.c = 100;
        int minimumValue = bVar.getMinimumValue();
        int i3 = minimumValue >= 0 ? minimumValue / 100 : ((minimumValue + 1) / 100) - 1;
        int maximumValue = bVar.getMaximumValue();
        int i10 = maximumValue >= 0 ? maximumValue / 100 : ((maximumValue + 1) / 100) - 1;
        this.f36777e = i3;
        this.f36778f = i10;
    }

    @Override // org.joda.time.field.b, org.joda.time.b
    public final long add(long j, int i3) {
        return this.f36775b.add(j, i3 * this.c);
    }

    @Override // org.joda.time.field.b, org.joda.time.b
    public final long addWrapField(long j, int i3) {
        return set(j, com.bumptech.glide.e.x(get(j), i3, this.f36777e, this.f36778f));
    }

    @Override // org.joda.time.b
    public final int get(long j) {
        int i3 = this.f36775b.get(j);
        int i10 = this.c;
        return i3 >= 0 ? i3 / i10 : ((i3 + 1) / i10) - 1;
    }

    @Override // org.joda.time.field.b, org.joda.time.b
    public final int getDifference(long j, long j2) {
        return this.f36775b.getDifference(j, j2) / this.c;
    }

    @Override // org.joda.time.field.b, org.joda.time.b
    public final long getDifferenceAsLong(long j, long j2) {
        return this.f36775b.getDifferenceAsLong(j, j2) / ((long) this.c);
    }

    @Override // org.joda.time.field.c, org.joda.time.b
    public final org.joda.time.d getDurationField() {
        return this.f36776d;
    }

    @Override // org.joda.time.field.c, org.joda.time.b
    public final int getMaximumValue() {
        return this.f36778f;
    }

    @Override // org.joda.time.field.c, org.joda.time.b
    public final int getMinimumValue() {
        return this.f36777e;
    }

    @Override // org.joda.time.field.b, org.joda.time.b
    public final long remainder(long j) {
        return set(j, get(this.f36775b.remainder(j)));
    }

    @Override // org.joda.time.b
    public final long roundFloor(long j) {
        int i3 = get(j) * this.c;
        org.joda.time.b bVar = this.f36775b;
        return bVar.roundFloor(bVar.set(j, i3));
    }

    @Override // org.joda.time.b
    public final long set(long j, int i3) {
        int i10;
        com.bumptech.glide.e.S(this, i3, this.f36777e, this.f36778f);
        org.joda.time.b bVar = this.f36775b;
        int i11 = bVar.get(j);
        int i12 = this.c;
        if (i11 >= 0) {
            i10 = i11 % i12;
        } else {
            i10 = ((i11 + 1) % i12) + (i12 - 1);
        }
        return bVar.set(j, (i3 * i12) + i10);
    }

    @Override // org.joda.time.field.b, org.joda.time.b
    public final long add(long j, long j2) {
        return this.f36775b.add(j, j2 * ((long) this.c));
    }
}
