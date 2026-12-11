package org.joda.time.field;

import org.joda.time.DateTimeFieldType;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class f extends c {
    public final int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f36780d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f36781e;

    public f(org.joda.time.b bVar, int i3) {
        this(bVar, bVar == null ? null : bVar.getType(), i3);
    }

    @Override // org.joda.time.field.b, org.joda.time.b
    public final long add(long j, int i3) {
        long jAdd = super.add(j, i3);
        com.bumptech.glide.e.S(this, get(jAdd), this.f36780d, this.f36781e);
        return jAdd;
    }

    @Override // org.joda.time.field.b, org.joda.time.b
    public final long addWrapField(long j, int i3) {
        return set(j, com.bumptech.glide.e.x(get(j), i3, this.f36780d, this.f36781e));
    }

    @Override // org.joda.time.b
    public final int get(long j) {
        return this.f36775b.get(j) + this.c;
    }

    @Override // org.joda.time.field.b, org.joda.time.b
    public final int getLeapAmount(long j) {
        return this.f36775b.getLeapAmount(j);
    }

    @Override // org.joda.time.field.b, org.joda.time.b
    public final org.joda.time.d getLeapDurationField() {
        return this.f36775b.getLeapDurationField();
    }

    @Override // org.joda.time.field.c, org.joda.time.b
    public final int getMaximumValue() {
        return this.f36781e;
    }

    @Override // org.joda.time.field.c, org.joda.time.b
    public final int getMinimumValue() {
        return this.f36780d;
    }

    @Override // org.joda.time.field.b, org.joda.time.b
    public final boolean isLeap(long j) {
        return this.f36775b.isLeap(j);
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
        com.bumptech.glide.e.S(this, i3, this.f36780d, this.f36781e);
        return this.f36775b.set(j, i3 - this.c);
    }

    public f(org.joda.time.b bVar, DateTimeFieldType dateTimeFieldType, int i3) {
        super(bVar, dateTimeFieldType);
        if (i3 == 0) {
            throw new IllegalArgumentException("The offset cannot be zero");
        }
        this.c = i3;
        if (Integer.MIN_VALUE < bVar.getMinimumValue() + i3) {
            this.f36780d = bVar.getMinimumValue() + i3;
        } else {
            this.f36780d = Integer.MIN_VALUE;
        }
        if (Integer.MAX_VALUE > bVar.getMaximumValue() + i3) {
            this.f36781e = bVar.getMaximumValue() + i3;
        } else {
            this.f36781e = Integer.MAX_VALUE;
        }
    }

    @Override // org.joda.time.field.b, org.joda.time.b
    public final long add(long j, long j2) {
        long jAdd = super.add(j, j2);
        com.bumptech.glide.e.S(this, get(jAdd), this.f36780d, this.f36781e);
        return jAdd;
    }
}
