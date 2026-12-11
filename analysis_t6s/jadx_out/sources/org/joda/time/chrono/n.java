package org.joda.time.chrono;

import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class n extends org.joda.time.field.c {
    public final org.joda.time.d c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final org.joda.time.d f36766d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final org.joda.time.d f36767e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ LimitChronology f36768f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(LimitChronology limitChronology, org.joda.time.b bVar, org.joda.time.d dVar, org.joda.time.d dVar2, org.joda.time.d dVar3) {
        super(bVar, bVar.getType());
        this.f36768f = limitChronology;
        this.c = dVar;
        this.f36766d = dVar2;
        this.f36767e = dVar3;
    }

    @Override // org.joda.time.field.b, org.joda.time.b
    public final long add(long j, int i3) {
        LimitChronology limitChronology = this.f36768f;
        limitChronology.checkLimits(j, null);
        long jAdd = this.f36775b.add(j, i3);
        limitChronology.checkLimits(jAdd, "resulting");
        return jAdd;
    }

    @Override // org.joda.time.field.b, org.joda.time.b
    public final long addWrapField(long j, int i3) {
        LimitChronology limitChronology = this.f36768f;
        limitChronology.checkLimits(j, null);
        long jAddWrapField = this.f36775b.addWrapField(j, i3);
        limitChronology.checkLimits(jAddWrapField, "resulting");
        return jAddWrapField;
    }

    @Override // org.joda.time.b
    public final int get(long j) {
        this.f36768f.checkLimits(j, null);
        return this.f36775b.get(j);
    }

    @Override // org.joda.time.field.b, org.joda.time.b
    public final String getAsShortText(long j, Locale locale) {
        this.f36768f.checkLimits(j, null);
        return this.f36775b.getAsShortText(j, locale);
    }

    @Override // org.joda.time.field.b, org.joda.time.b
    public final String getAsText(long j, Locale locale) {
        this.f36768f.checkLimits(j, null);
        return this.f36775b.getAsText(j, locale);
    }

    @Override // org.joda.time.field.b, org.joda.time.b
    public final int getDifference(long j, long j2) {
        LimitChronology limitChronology = this.f36768f;
        limitChronology.checkLimits(j, "minuend");
        limitChronology.checkLimits(j2, "subtrahend");
        return this.f36775b.getDifference(j, j2);
    }

    @Override // org.joda.time.field.b, org.joda.time.b
    public final long getDifferenceAsLong(long j, long j2) {
        LimitChronology limitChronology = this.f36768f;
        limitChronology.checkLimits(j, "minuend");
        limitChronology.checkLimits(j2, "subtrahend");
        return this.f36775b.getDifferenceAsLong(j, j2);
    }

    @Override // org.joda.time.field.c, org.joda.time.b
    public final org.joda.time.d getDurationField() {
        return this.c;
    }

    @Override // org.joda.time.field.b, org.joda.time.b
    public final int getLeapAmount(long j) {
        this.f36768f.checkLimits(j, null);
        return this.f36775b.getLeapAmount(j);
    }

    @Override // org.joda.time.field.b, org.joda.time.b
    public final org.joda.time.d getLeapDurationField() {
        return this.f36767e;
    }

    @Override // org.joda.time.field.b, org.joda.time.b
    public final int getMaximumShortTextLength(Locale locale) {
        return this.f36775b.getMaximumShortTextLength(locale);
    }

    @Override // org.joda.time.field.b, org.joda.time.b
    public final int getMaximumTextLength(Locale locale) {
        return this.f36775b.getMaximumTextLength(locale);
    }

    @Override // org.joda.time.field.b, org.joda.time.b
    public final int getMaximumValue(long j) {
        this.f36768f.checkLimits(j, null);
        return this.f36775b.getMaximumValue(j);
    }

    @Override // org.joda.time.field.b, org.joda.time.b
    public final int getMinimumValue(long j) {
        this.f36768f.checkLimits(j, null);
        return this.f36775b.getMinimumValue(j);
    }

    @Override // org.joda.time.field.c, org.joda.time.b
    public final org.joda.time.d getRangeDurationField() {
        return this.f36766d;
    }

    @Override // org.joda.time.field.b, org.joda.time.b
    public final boolean isLeap(long j) {
        this.f36768f.checkLimits(j, null);
        return this.f36775b.isLeap(j);
    }

    @Override // org.joda.time.field.b, org.joda.time.b
    public final long remainder(long j) {
        LimitChronology limitChronology = this.f36768f;
        limitChronology.checkLimits(j, null);
        long jRemainder = this.f36775b.remainder(j);
        limitChronology.checkLimits(jRemainder, "resulting");
        return jRemainder;
    }

    @Override // org.joda.time.field.b, org.joda.time.b
    public final long roundCeiling(long j) {
        LimitChronology limitChronology = this.f36768f;
        limitChronology.checkLimits(j, null);
        long jRoundCeiling = this.f36775b.roundCeiling(j);
        limitChronology.checkLimits(jRoundCeiling, "resulting");
        return jRoundCeiling;
    }

    @Override // org.joda.time.b
    public final long roundFloor(long j) {
        LimitChronology limitChronology = this.f36768f;
        limitChronology.checkLimits(j, null);
        long jRoundFloor = this.f36775b.roundFloor(j);
        limitChronology.checkLimits(jRoundFloor, "resulting");
        return jRoundFloor;
    }

    @Override // org.joda.time.field.b, org.joda.time.b
    public final long roundHalfCeiling(long j) {
        LimitChronology limitChronology = this.f36768f;
        limitChronology.checkLimits(j, null);
        long jRoundHalfCeiling = this.f36775b.roundHalfCeiling(j);
        limitChronology.checkLimits(jRoundHalfCeiling, "resulting");
        return jRoundHalfCeiling;
    }

    @Override // org.joda.time.field.b, org.joda.time.b
    public final long roundHalfEven(long j) {
        LimitChronology limitChronology = this.f36768f;
        limitChronology.checkLimits(j, null);
        long jRoundHalfEven = this.f36775b.roundHalfEven(j);
        limitChronology.checkLimits(jRoundHalfEven, "resulting");
        return jRoundHalfEven;
    }

    @Override // org.joda.time.field.b, org.joda.time.b
    public final long roundHalfFloor(long j) {
        LimitChronology limitChronology = this.f36768f;
        limitChronology.checkLimits(j, null);
        long jRoundHalfFloor = this.f36775b.roundHalfFloor(j);
        limitChronology.checkLimits(jRoundHalfFloor, "resulting");
        return jRoundHalfFloor;
    }

    @Override // org.joda.time.b
    public final long set(long j, int i3) {
        LimitChronology limitChronology = this.f36768f;
        limitChronology.checkLimits(j, null);
        long j2 = this.f36775b.set(j, i3);
        limitChronology.checkLimits(j2, "resulting");
        return j2;
    }

    @Override // org.joda.time.field.b, org.joda.time.b
    public final long add(long j, long j2) {
        LimitChronology limitChronology = this.f36768f;
        limitChronology.checkLimits(j, null);
        long jAdd = this.f36775b.add(j, j2);
        limitChronology.checkLimits(jAdd, "resulting");
        return jAdd;
    }

    @Override // org.joda.time.field.b, org.joda.time.b
    public final long set(long j, String str, Locale locale) {
        LimitChronology limitChronology = this.f36768f;
        limitChronology.checkLimits(j, null);
        long j2 = this.f36775b.set(j, str, locale);
        limitChronology.checkLimits(j2, "resulting");
        return j2;
    }
}
