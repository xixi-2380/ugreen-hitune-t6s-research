package org.joda.time.chrono;

import java.util.Locale;
import org.joda.time.DateTimeZone;
import org.joda.time.IllegalFieldValueException;
import org.joda.time.IllegalInstantException;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class o extends org.joda.time.field.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final org.joda.time.b f36769b;
    public final DateTimeZone c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final org.joda.time.d f36770d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f36771e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final org.joda.time.d f36772f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final org.joda.time.d f36773g;

    public o(org.joda.time.b bVar, DateTimeZone dateTimeZone, org.joda.time.d dVar, org.joda.time.d dVar2, org.joda.time.d dVar3) {
        super(bVar.getType());
        if (!bVar.isSupported()) {
            throw new IllegalArgumentException();
        }
        this.f36769b = bVar;
        this.c = dateTimeZone;
        this.f36770d = dVar;
        this.f36771e = ZonedChronology.useTimeArithmetic(dVar);
        this.f36772f = dVar2;
        this.f36773g = dVar3;
    }

    @Override // org.joda.time.field.b, org.joda.time.b
    public final long add(long j, int i3) {
        boolean z10 = this.f36771e;
        org.joda.time.b bVar = this.f36769b;
        if (z10) {
            long jC = c(j);
            return bVar.add(j + jC, i3) - jC;
        }
        return this.c.convertLocalToUTC(bVar.add(this.c.convertUTCToLocal(j), i3), false, j);
    }

    @Override // org.joda.time.field.b, org.joda.time.b
    public final long addWrapField(long j, int i3) {
        boolean z10 = this.f36771e;
        org.joda.time.b bVar = this.f36769b;
        if (z10) {
            long jC = c(j);
            return bVar.addWrapField(j + jC, i3) - jC;
        }
        return this.c.convertLocalToUTC(bVar.addWrapField(this.c.convertUTCToLocal(j), i3), false, j);
    }

    public final int c(long j) {
        int offset = this.c.getOffset(j);
        long j2 = offset;
        if (((j + j2) ^ j) >= 0 || (j ^ j2) < 0) {
            return offset;
        }
        throw new ArithmeticException("Adding time zone offset caused overflow");
    }

    @Override // org.joda.time.b
    public final int get(long j) {
        return this.f36769b.get(this.c.convertUTCToLocal(j));
    }

    @Override // org.joda.time.field.b, org.joda.time.b
    public final String getAsShortText(long j, Locale locale) {
        return this.f36769b.getAsShortText(this.c.convertUTCToLocal(j), locale);
    }

    @Override // org.joda.time.field.b, org.joda.time.b
    public final String getAsText(long j, Locale locale) {
        return this.f36769b.getAsText(this.c.convertUTCToLocal(j), locale);
    }

    @Override // org.joda.time.field.b, org.joda.time.b
    public final int getDifference(long j, long j2) {
        int iC = c(j2);
        return this.f36769b.getDifference(j + ((long) (this.f36771e ? iC : c(j))), j2 + ((long) iC));
    }

    @Override // org.joda.time.field.b, org.joda.time.b
    public final long getDifferenceAsLong(long j, long j2) {
        int iC = c(j2);
        return this.f36769b.getDifferenceAsLong(j + ((long) (this.f36771e ? iC : c(j))), j2 + ((long) iC));
    }

    @Override // org.joda.time.b
    public final org.joda.time.d getDurationField() {
        return this.f36770d;
    }

    @Override // org.joda.time.field.b, org.joda.time.b
    public final int getLeapAmount(long j) {
        return this.f36769b.getLeapAmount(this.c.convertUTCToLocal(j));
    }

    @Override // org.joda.time.field.b, org.joda.time.b
    public final org.joda.time.d getLeapDurationField() {
        return this.f36773g;
    }

    @Override // org.joda.time.field.b, org.joda.time.b
    public final int getMaximumShortTextLength(Locale locale) {
        return this.f36769b.getMaximumShortTextLength(locale);
    }

    @Override // org.joda.time.field.b, org.joda.time.b
    public final int getMaximumTextLength(Locale locale) {
        return this.f36769b.getMaximumTextLength(locale);
    }

    @Override // org.joda.time.b
    public final int getMaximumValue() {
        return this.f36769b.getMaximumValue();
    }

    @Override // org.joda.time.b
    public final int getMinimumValue() {
        return this.f36769b.getMinimumValue();
    }

    @Override // org.joda.time.b
    public final org.joda.time.d getRangeDurationField() {
        return this.f36772f;
    }

    @Override // org.joda.time.field.b, org.joda.time.b
    public final boolean isLeap(long j) {
        return this.f36769b.isLeap(this.c.convertUTCToLocal(j));
    }

    @Override // org.joda.time.b
    public final boolean isLenient() {
        return this.f36769b.isLenient();
    }

    @Override // org.joda.time.field.b, org.joda.time.b
    public final long remainder(long j) {
        return this.f36769b.remainder(this.c.convertUTCToLocal(j));
    }

    @Override // org.joda.time.field.b, org.joda.time.b
    public final long roundCeiling(long j) {
        boolean z10 = this.f36771e;
        org.joda.time.b bVar = this.f36769b;
        if (z10) {
            long jC = c(j);
            return bVar.roundCeiling(j + jC) - jC;
        }
        return this.c.convertLocalToUTC(bVar.roundCeiling(this.c.convertUTCToLocal(j)), false, j);
    }

    @Override // org.joda.time.b
    public final long roundFloor(long j) {
        boolean z10 = this.f36771e;
        org.joda.time.b bVar = this.f36769b;
        if (z10) {
            long jC = c(j);
            return bVar.roundFloor(j + jC) - jC;
        }
        return this.c.convertLocalToUTC(bVar.roundFloor(this.c.convertUTCToLocal(j)), false, j);
    }

    @Override // org.joda.time.b
    public final long set(long j, int i3) {
        DateTimeZone dateTimeZone = this.c;
        long jConvertUTCToLocal = dateTimeZone.convertUTCToLocal(j);
        org.joda.time.b bVar = this.f36769b;
        long j2 = bVar.set(jConvertUTCToLocal, i3);
        long jConvertLocalToUTC = this.c.convertLocalToUTC(j2, false, j);
        if (get(jConvertLocalToUTC) == i3) {
            return jConvertLocalToUTC;
        }
        IllegalInstantException illegalInstantException = new IllegalInstantException(j2, dateTimeZone.getID());
        IllegalFieldValueException illegalFieldValueException = new IllegalFieldValueException(bVar.getType(), Integer.valueOf(i3), illegalInstantException.getMessage());
        illegalFieldValueException.initCause(illegalInstantException);
        throw illegalFieldValueException;
    }

    @Override // org.joda.time.field.b, org.joda.time.b
    public final int getMaximumValue(long j) {
        return this.f36769b.getMaximumValue(this.c.convertUTCToLocal(j));
    }

    @Override // org.joda.time.field.b, org.joda.time.b
    public final int getMinimumValue(long j) {
        return this.f36769b.getMinimumValue(this.c.convertUTCToLocal(j));
    }

    @Override // org.joda.time.field.b, org.joda.time.b
    public final String getAsShortText(int i3, Locale locale) {
        return this.f36769b.getAsShortText(i3, locale);
    }

    @Override // org.joda.time.field.b, org.joda.time.b
    public final String getAsText(int i3, Locale locale) {
        return this.f36769b.getAsText(i3, locale);
    }

    @Override // org.joda.time.field.b, org.joda.time.b
    public final int getMaximumValue(org.joda.time.i iVar) {
        return this.f36769b.getMaximumValue(iVar);
    }

    @Override // org.joda.time.field.b, org.joda.time.b
    public final int getMinimumValue(org.joda.time.i iVar) {
        return this.f36769b.getMinimumValue(iVar);
    }

    @Override // org.joda.time.field.b, org.joda.time.b
    public final int getMaximumValue(org.joda.time.i iVar, int[] iArr) {
        return this.f36769b.getMaximumValue(iVar, iArr);
    }

    @Override // org.joda.time.field.b, org.joda.time.b
    public final int getMinimumValue(org.joda.time.i iVar, int[] iArr) {
        return this.f36769b.getMinimumValue(iVar, iArr);
    }

    @Override // org.joda.time.field.b, org.joda.time.b
    public final long add(long j, long j2) {
        boolean z10 = this.f36771e;
        org.joda.time.b bVar = this.f36769b;
        if (z10) {
            long jC = c(j);
            return bVar.add(j + jC, j2) - jC;
        }
        return this.c.convertLocalToUTC(bVar.add(this.c.convertUTCToLocal(j), j2), false, j);
    }

    @Override // org.joda.time.field.b, org.joda.time.b
    public final long set(long j, String str, Locale locale) {
        return this.c.convertLocalToUTC(this.f36769b.set(this.c.convertUTCToLocal(j), str, locale), false, j);
    }
}
