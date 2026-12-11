package org.joda.time.field;

import org.joda.time.DateTimeFieldType;
import org.joda.time.IllegalFieldValueException;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class SkipDateTimeField extends DelegatedDateTimeField {
    private static final long serialVersionUID = -8869148464118507846L;
    private final org.joda.time.a iChronology;
    private transient int iMinValue;
    private final int iSkip;

    public SkipDateTimeField(org.joda.time.a aVar, org.joda.time.b bVar) {
        this(aVar, bVar, 0);
    }

    private Object readResolve() {
        return getType().getField(this.iChronology);
    }

    @Override // org.joda.time.field.DelegatedDateTimeField, org.joda.time.b
    public int get(long j) {
        int i3 = super.get(j);
        return i3 <= this.iSkip ? i3 - 1 : i3;
    }

    @Override // org.joda.time.field.DelegatedDateTimeField, org.joda.time.b
    public int getMinimumValue() {
        return this.iMinValue;
    }

    @Override // org.joda.time.field.DelegatedDateTimeField, org.joda.time.b
    public long set(long j, int i3) {
        com.bumptech.glide.e.S(this, i3, this.iMinValue, getMaximumValue());
        int i10 = this.iSkip;
        if (i3 <= i10) {
            if (i3 == i10) {
                throw new IllegalFieldValueException(DateTimeFieldType.year(), Integer.valueOf(i3), (Number) null, (Number) null);
            }
            i3++;
        }
        return super.set(j, i3);
    }

    public SkipDateTimeField(org.joda.time.a aVar, org.joda.time.b bVar, int i3) {
        super(bVar);
        this.iChronology = aVar;
        int minimumValue = super.getMinimumValue();
        if (minimumValue < i3) {
            this.iMinValue = minimumValue - 1;
        } else if (minimumValue == i3) {
            this.iMinValue = i3 + 1;
        } else {
            this.iMinValue = minimumValue;
        }
        this.iSkip = i3;
    }
}
