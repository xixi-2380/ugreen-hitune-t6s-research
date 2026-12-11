package org.joda.time.field;

import org.joda.time.DateTimeFieldType;
import org.joda.time.DurationFieldType;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class e extends b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f36779b;
    public final org.joda.time.d c;

    public e(DateTimeFieldType dateTimeFieldType, long j) {
        super(dateTimeFieldType);
        this.f36779b = j;
        final DurationFieldType durationType = dateTimeFieldType.getDurationType();
        this.c = new BaseDurationField(durationType) { // from class: org.joda.time.field.ImpreciseDateTimeField$LinkedDurationField
            private static final long serialVersionUID = -203813474600094134L;

            @Override // org.joda.time.d
            public long add(long j2, int i3) {
                return this.this$0.add(j2, i3);
            }

            @Override // org.joda.time.field.BaseDurationField, org.joda.time.d
            public int getDifference(long j2, long j3) {
                return this.this$0.getDifference(j2, j3);
            }

            @Override // org.joda.time.d
            public long getDifferenceAsLong(long j2, long j3) {
                return this.this$0.getDifferenceAsLong(j2, j3);
            }

            @Override // org.joda.time.d
            public long getMillis(int i3, long j2) {
                return this.this$0.add(j2, i3) - j2;
            }

            @Override // org.joda.time.d
            public long getUnitMillis() {
                return this.this$0.f36779b;
            }

            @Override // org.joda.time.field.BaseDurationField, org.joda.time.d
            public int getValue(long j2, long j3) {
                return this.this$0.getDifference(j2 + j3, j3);
            }

            @Override // org.joda.time.d
            public long getValueAsLong(long j2, long j3) {
                return this.this$0.getDifferenceAsLong(j2 + j3, j3);
            }

            @Override // org.joda.time.d
            public boolean isPrecise() {
                return false;
            }

            @Override // org.joda.time.d
            public long add(long j2, long j3) {
                return this.this$0.add(j2, j3);
            }

            @Override // org.joda.time.d
            public long getMillis(long j2, long j3) {
                return this.this$0.add(j3, j2) - j3;
            }
        };
    }

    @Override // org.joda.time.field.b, org.joda.time.b
    public final int getDifference(long j, long j2) {
        return com.bumptech.glide.e.N(getDifferenceAsLong(j, j2));
    }

    @Override // org.joda.time.b
    public final org.joda.time.d getDurationField() {
        return this.c;
    }
}
