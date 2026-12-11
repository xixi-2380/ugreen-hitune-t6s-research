package org.joda.time.chrono;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class h extends g {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ GJChronology f36749i;

    public h(GJChronology gJChronology, org.joda.time.b bVar, org.joda.time.b bVar2, long j) {
        this(gJChronology, bVar, bVar2, null, j, false);
    }

    @Override // org.joda.time.chrono.g, org.joda.time.field.b, org.joda.time.b
    public final long add(long j, int i3) {
        long j2 = this.f36744d;
        GJChronology gJChronology = this.f36749i;
        if (j < j2) {
            long jAdd = this.f36743b.add(j, i3);
            return (jAdd < j2 || jAdd - gJChronology.iGapDuration < j2) ? jAdd : d(jAdd);
        }
        long jAdd2 = this.c.add(j, i3);
        if (jAdd2 >= j2 || gJChronology.iGapDuration + jAdd2 >= j2) {
            return jAdd2;
        }
        if (this.f36745e) {
            if (gJChronology.iGregorianChronology.weekyear().get(jAdd2) <= 0) {
                jAdd2 = gJChronology.iGregorianChronology.weekyear().add(jAdd2, -1);
            }
        } else if (gJChronology.iGregorianChronology.year().get(jAdd2) <= 0) {
            jAdd2 = gJChronology.iGregorianChronology.year().add(jAdd2, -1);
        }
        return c(jAdd2);
    }

    @Override // org.joda.time.chrono.g, org.joda.time.field.b, org.joda.time.b
    public final int getDifference(long j, long j2) {
        long j3 = this.f36744d;
        org.joda.time.b bVar = this.f36743b;
        org.joda.time.b bVar2 = this.c;
        if (j >= j3) {
            return j2 >= j3 ? bVar2.getDifference(j, j2) : bVar.getDifference(c(j), j2);
        }
        return j2 < j3 ? bVar.getDifference(j, j2) : bVar2.getDifference(d(j), j2);
    }

    @Override // org.joda.time.chrono.g, org.joda.time.field.b, org.joda.time.b
    public final long getDifferenceAsLong(long j, long j2) {
        long j3 = this.f36744d;
        org.joda.time.b bVar = this.f36743b;
        org.joda.time.b bVar2 = this.c;
        if (j >= j3) {
            return j2 >= j3 ? bVar2.getDifferenceAsLong(j, j2) : bVar.getDifferenceAsLong(c(j), j2);
        }
        return j2 < j3 ? bVar.getDifferenceAsLong(j, j2) : bVar2.getDifferenceAsLong(d(j), j2);
    }

    @Override // org.joda.time.chrono.g, org.joda.time.field.b, org.joda.time.b
    public final int getMaximumValue(long j) {
        return j >= this.f36744d ? this.c.getMaximumValue(j) : this.f36743b.getMaximumValue(j);
    }

    @Override // org.joda.time.chrono.g, org.joda.time.field.b, org.joda.time.b
    public final int getMinimumValue(long j) {
        return j >= this.f36744d ? this.c.getMinimumValue(j) : this.f36743b.getMinimumValue(j);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(GJChronology gJChronology, org.joda.time.b bVar, org.joda.time.b bVar2, org.joda.time.d dVar, long j, boolean z10) {
        super(gJChronology, bVar, bVar2, j, z10);
        this.f36749i = gJChronology;
        this.f36746f = dVar == null ? new GJChronology.LinkedDurationField(this.f36746f, this) : dVar;
    }

    @Override // org.joda.time.chrono.g, org.joda.time.field.b, org.joda.time.b
    public final long add(long j, long j2) {
        long j3 = this.f36744d;
        GJChronology gJChronology = this.f36749i;
        if (j >= j3) {
            long jAdd = this.c.add(j, j2);
            if (jAdd >= j3 || gJChronology.iGapDuration + jAdd >= j3) {
                return jAdd;
            }
            if (this.f36745e) {
                if (gJChronology.iGregorianChronology.weekyear().get(jAdd) <= 0) {
                    jAdd = gJChronology.iGregorianChronology.weekyear().add(jAdd, -1);
                }
            } else if (gJChronology.iGregorianChronology.year().get(jAdd) <= 0) {
                jAdd = gJChronology.iGregorianChronology.year().add(jAdd, -1);
            }
            return c(jAdd);
        }
        long jAdd2 = this.f36743b.add(j, j2);
        return (jAdd2 < j3 || jAdd2 - gJChronology.iGapDuration < j3) ? jAdd2 : d(jAdd2);
    }
}
