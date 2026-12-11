package org.joda.time.field;

import org.joda.time.DateTimeFieldType;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public class g extends h {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f36782d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final org.joda.time.d f36783e;

    public g(DateTimeFieldType dateTimeFieldType, org.joda.time.d dVar, org.joda.time.d dVar2) {
        super(dateTimeFieldType, dVar);
        if (!dVar2.isPrecise()) {
            throw new IllegalArgumentException("Range duration field must be precise");
        }
        int unitMillis = (int) (dVar2.getUnitMillis() / this.f36784b);
        this.f36782d = unitMillis;
        if (unitMillis < 2) {
            throw new IllegalArgumentException("The effective range must be at least 2");
        }
        this.f36783e = dVar2;
    }

    @Override // org.joda.time.field.b, org.joda.time.b
    public final long addWrapField(long j, int i3) {
        int i10 = get(j);
        return (((long) (com.bumptech.glide.e.x(i10, i3, 0, this.f36782d - 1) - i10)) * this.f36784b) + j;
    }

    @Override // org.joda.time.b
    public final int get(long j) {
        int i3 = this.f36782d;
        long j2 = this.f36784b;
        return j >= 0 ? (int) ((j / j2) % ((long) i3)) : (i3 - 1) + ((int) (((j + 1) / j2) % ((long) i3)));
    }

    @Override // org.joda.time.b
    public final int getMaximumValue() {
        return this.f36782d - 1;
    }

    @Override // org.joda.time.b
    public final org.joda.time.d getRangeDurationField() {
        return this.f36783e;
    }

    @Override // org.joda.time.field.h, org.joda.time.b
    public final long set(long j, int i3) {
        com.bumptech.glide.e.S(this, i3, 0, this.f36782d - 1);
        return (((long) (i3 - get(j))) * this.f36784b) + j;
    }
}
