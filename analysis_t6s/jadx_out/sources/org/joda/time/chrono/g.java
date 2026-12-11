package org.joda.time.chrono;

import java.util.Locale;
import org.joda.time.IllegalFieldValueException;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public class g extends org.joda.time.field.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final org.joda.time.b f36743b;
    public final org.joda.time.b c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f36744d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f36745e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public org.joda.time.d f36746f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public org.joda.time.d f36747g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ GJChronology f36748h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(GJChronology gJChronology, org.joda.time.b bVar, org.joda.time.b bVar2, long j, boolean z10) {
        super(bVar2.getType());
        this.f36748h = gJChronology;
        this.f36743b = bVar;
        this.c = bVar2;
        this.f36744d = j;
        this.f36745e = z10;
        this.f36746f = bVar2.getDurationField();
        org.joda.time.d rangeDurationField = bVar2.getRangeDurationField();
        this.f36747g = rangeDurationField == null ? bVar.getRangeDurationField() : rangeDurationField;
    }

    @Override // org.joda.time.field.b, org.joda.time.b
    public long add(long j, int i3) {
        return this.c.add(j, i3);
    }

    public final long c(long j) {
        boolean z10 = this.f36745e;
        GJChronology gJChronology = this.f36748h;
        return z10 ? gJChronology.gregorianToJulianByWeekyear(j) : gJChronology.gregorianToJulianByYear(j);
    }

    public final long d(long j) {
        boolean z10 = this.f36745e;
        GJChronology gJChronology = this.f36748h;
        return z10 ? gJChronology.julianToGregorianByWeekyear(j) : gJChronology.julianToGregorianByYear(j);
    }

    @Override // org.joda.time.b
    public final int get(long j) {
        return j >= this.f36744d ? this.c.get(j) : this.f36743b.get(j);
    }

    @Override // org.joda.time.field.b, org.joda.time.b
    public final String getAsShortText(long j, Locale locale) {
        return j >= this.f36744d ? this.c.getAsShortText(j, locale) : this.f36743b.getAsShortText(j, locale);
    }

    @Override // org.joda.time.field.b, org.joda.time.b
    public final String getAsText(long j, Locale locale) {
        return j >= this.f36744d ? this.c.getAsText(j, locale) : this.f36743b.getAsText(j, locale);
    }

    @Override // org.joda.time.field.b, org.joda.time.b
    public int getDifference(long j, long j2) {
        return this.c.getDifference(j, j2);
    }

    @Override // org.joda.time.field.b, org.joda.time.b
    public long getDifferenceAsLong(long j, long j2) {
        return this.c.getDifferenceAsLong(j, j2);
    }

    @Override // org.joda.time.b
    public final org.joda.time.d getDurationField() {
        return this.f36746f;
    }

    @Override // org.joda.time.field.b, org.joda.time.b
    public final int getLeapAmount(long j) {
        return j >= this.f36744d ? this.c.getLeapAmount(j) : this.f36743b.getLeapAmount(j);
    }

    @Override // org.joda.time.field.b, org.joda.time.b
    public final org.joda.time.d getLeapDurationField() {
        return this.c.getLeapDurationField();
    }

    @Override // org.joda.time.field.b, org.joda.time.b
    public final int getMaximumShortTextLength(Locale locale) {
        return Math.max(this.f36743b.getMaximumShortTextLength(locale), this.c.getMaximumShortTextLength(locale));
    }

    @Override // org.joda.time.field.b, org.joda.time.b
    public final int getMaximumTextLength(Locale locale) {
        return Math.max(this.f36743b.getMaximumTextLength(locale), this.c.getMaximumTextLength(locale));
    }

    @Override // org.joda.time.b
    public final int getMaximumValue() {
        return this.c.getMaximumValue();
    }

    @Override // org.joda.time.b
    public final int getMinimumValue() {
        return this.f36743b.getMinimumValue();
    }

    @Override // org.joda.time.b
    public final org.joda.time.d getRangeDurationField() {
        return this.f36747g;
    }

    @Override // org.joda.time.field.b, org.joda.time.b
    public final boolean isLeap(long j) {
        return j >= this.f36744d ? this.c.isLeap(j) : this.f36743b.isLeap(j);
    }

    @Override // org.joda.time.b
    public final boolean isLenient() {
        return false;
    }

    @Override // org.joda.time.field.b, org.joda.time.b
    public final long roundCeiling(long j) {
        long j2 = this.f36744d;
        if (j >= j2) {
            return this.c.roundCeiling(j);
        }
        long jRoundCeiling = this.f36743b.roundCeiling(j);
        return (jRoundCeiling < j2 || jRoundCeiling - this.f36748h.iGapDuration < j2) ? jRoundCeiling : d(jRoundCeiling);
    }

    @Override // org.joda.time.b
    public final long roundFloor(long j) {
        long j2 = this.f36744d;
        if (j < j2) {
            return this.f36743b.roundFloor(j);
        }
        long jRoundFloor = this.c.roundFloor(j);
        return (jRoundFloor >= j2 || this.f36748h.iGapDuration + jRoundFloor >= j2) ? jRoundFloor : c(jRoundFloor);
    }

    @Override // org.joda.time.b
    public final long set(long j, int i3) {
        long j2 = this.f36744d;
        GJChronology gJChronology = this.f36748h;
        if (j >= j2) {
            org.joda.time.b bVar = this.c;
            long jC = bVar.set(j, i3);
            if (jC >= j2) {
                return jC;
            }
            if (gJChronology.iGapDuration + jC < j2) {
                jC = c(jC);
            }
            if (get(jC) == i3) {
                return jC;
            }
            throw new IllegalFieldValueException(bVar.getType(), Integer.valueOf(i3), (Number) null, (Number) null);
        }
        org.joda.time.b bVar2 = this.f36743b;
        long jD = bVar2.set(j, i3);
        if (jD < j2) {
            return jD;
        }
        if (jD - gJChronology.iGapDuration >= j2) {
            jD = d(jD);
        }
        if (get(jD) == i3) {
            return jD;
        }
        throw new IllegalFieldValueException(bVar2.getType(), Integer.valueOf(i3), (Number) null, (Number) null);
    }

    @Override // org.joda.time.field.b, org.joda.time.b
    public long add(long j, long j2) {
        return this.c.add(j, j2);
    }

    @Override // org.joda.time.field.b, org.joda.time.b
    public int getMaximumValue(long j) {
        long j2 = this.f36744d;
        if (j >= j2) {
            return this.c.getMaximumValue(j);
        }
        org.joda.time.b bVar = this.f36743b;
        int maximumValue = bVar.getMaximumValue(j);
        return bVar.set(j, maximumValue) >= j2 ? bVar.get(bVar.add(j2, -1)) : maximumValue;
    }

    @Override // org.joda.time.field.b, org.joda.time.b
    public final int getMinimumValue(org.joda.time.i iVar) {
        return this.f36743b.getMinimumValue(iVar);
    }

    @Override // org.joda.time.field.b, org.joda.time.b
    public final int[] add(org.joda.time.i iVar, int i3, int[] iArr, int i10) {
        if (i10 == 0) {
            return iArr;
        }
        if (org.joda.time.c.e(iVar)) {
            int size = iVar.size();
            long j = 0;
            int i11 = 0;
            while (true) {
                GJChronology gJChronology = this.f36748h;
                if (i11 < size) {
                    j = iVar.getFieldType(i11).getField(gJChronology).set(j, iArr[i11]);
                    i11++;
                } else {
                    return gJChronology.get(iVar, add(j, i10));
                }
            }
        } else {
            return super.add(iVar, i3, iArr, i10);
        }
    }

    @Override // org.joda.time.field.b, org.joda.time.b
    public final int getMinimumValue(org.joda.time.i iVar, int[] iArr) {
        return this.f36743b.getMinimumValue(iVar, iArr);
    }

    @Override // org.joda.time.field.b, org.joda.time.b
    public final String getAsShortText(int i3, Locale locale) {
        return this.c.getAsShortText(i3, locale);
    }

    @Override // org.joda.time.field.b, org.joda.time.b
    public final String getAsText(int i3, Locale locale) {
        return this.c.getAsText(i3, locale);
    }

    @Override // org.joda.time.field.b, org.joda.time.b
    public int getMinimumValue(long j) {
        long j2 = this.f36744d;
        if (j < j2) {
            return this.f36743b.getMinimumValue(j);
        }
        org.joda.time.b bVar = this.c;
        int minimumValue = bVar.getMinimumValue(j);
        return bVar.set(j, minimumValue) < j2 ? bVar.get(j2) : minimumValue;
    }

    @Override // org.joda.time.field.b, org.joda.time.b
    public final int getMaximumValue(org.joda.time.i iVar) {
        return getMaximumValue(GJChronology.getInstanceUTC().set(iVar, 0L));
    }

    @Override // org.joda.time.field.b, org.joda.time.b
    public final int getMaximumValue(org.joda.time.i iVar, int[] iArr) {
        GJChronology instanceUTC = GJChronology.getInstanceUTC();
        int size = iVar.size();
        long j = 0;
        for (int i3 = 0; i3 < size; i3++) {
            org.joda.time.b field = iVar.getFieldType(i3).getField(instanceUTC);
            if (iArr[i3] <= field.getMaximumValue(j)) {
                j = field.set(j, iArr[i3]);
            }
        }
        return getMaximumValue(j);
    }

    @Override // org.joda.time.field.b, org.joda.time.b
    public final long set(long j, String str, Locale locale) {
        long j2 = this.f36744d;
        GJChronology gJChronology = this.f36748h;
        if (j >= j2) {
            long j3 = this.c.set(j, str, locale);
            return (j3 >= j2 || gJChronology.iGapDuration + j3 >= j2) ? j3 : c(j3);
        }
        long j9 = this.f36743b.set(j, str, locale);
        return (j9 < j2 || j9 - gJChronology.iGapDuration < j2) ? j9 : d(j9);
    }
}
