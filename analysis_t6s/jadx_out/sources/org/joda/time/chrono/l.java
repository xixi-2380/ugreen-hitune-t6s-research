package org.joda.time.chrono;

import org.joda.time.DateTimeFieldType;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class l extends org.joda.time.field.c {
    public final BasicChronology c;

    public l(f fVar, BasicChronology basicChronology) {
        super(fVar, DateTimeFieldType.yearOfEra());
        this.c = basicChronology;
    }

    @Override // org.joda.time.field.b, org.joda.time.b
    public final long add(long j, int i3) {
        return this.f36775b.add(j, i3);
    }

    @Override // org.joda.time.field.b, org.joda.time.b
    public final long addWrapField(long j, int i3) {
        return this.f36775b.addWrapField(j, i3);
    }

    @Override // org.joda.time.b
    public final int get(long j) {
        int i3 = this.f36775b.get(j);
        return i3 <= 0 ? 1 - i3 : i3;
    }

    @Override // org.joda.time.field.b, org.joda.time.b
    public final int getDifference(long j, long j2) {
        return this.f36775b.getDifference(j, j2);
    }

    @Override // org.joda.time.field.b, org.joda.time.b
    public final long getDifferenceAsLong(long j, long j2) {
        return this.f36775b.getDifferenceAsLong(j, j2);
    }

    @Override // org.joda.time.field.c, org.joda.time.b
    public final int getMaximumValue() {
        return this.f36775b.getMaximumValue();
    }

    @Override // org.joda.time.field.c, org.joda.time.b
    public final int getMinimumValue() {
        return 1;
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

    @Override // org.joda.time.b
    public final long set(long j, int i3) {
        org.joda.time.b bVar = this.f36775b;
        com.bumptech.glide.e.S(this, i3, 1, bVar.getMaximumValue());
        if (this.c.getYear(j) <= 0) {
            i3 = 1 - i3;
        }
        return bVar.set(j, i3);
    }

    @Override // org.joda.time.field.b, org.joda.time.b
    public final long add(long j, long j2) {
        return this.f36775b.add(j, j2);
    }

    @Override // org.joda.time.field.b, org.joda.time.b
    public final int[] addWrapField(org.joda.time.i iVar, int i3, int[] iArr, int i10) {
        return this.f36775b.addWrapField(iVar, i3, iArr, i10);
    }
}
