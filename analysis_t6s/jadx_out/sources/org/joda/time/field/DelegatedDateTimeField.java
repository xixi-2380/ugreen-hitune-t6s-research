package org.joda.time.field;

import java.io.Serializable;
import java.util.Locale;
import org.joda.time.DateTimeFieldType;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public class DelegatedDateTimeField extends org.joda.time.b implements Serializable {
    private static final long serialVersionUID = -4730164440214502503L;
    private final org.joda.time.b iField;
    private final DateTimeFieldType iType;

    public DelegatedDateTimeField(org.joda.time.b bVar, DateTimeFieldType dateTimeFieldType) {
        if (bVar == null) {
            throw new IllegalArgumentException("The field must not be null");
        }
        this.iField = bVar;
        this.iType = dateTimeFieldType == null ? bVar.getType() : dateTimeFieldType;
    }

    @Override // org.joda.time.b
    public long add(long j, int i3) {
        return this.iField.add(j, i3);
    }

    @Override // org.joda.time.b
    public long addWrapField(long j, int i3) {
        return this.iField.addWrapField(j, i3);
    }

    @Override // org.joda.time.b
    public int[] addWrapPartial(org.joda.time.i iVar, int i3, int[] iArr, int i10) {
        return this.iField.addWrapPartial(iVar, i3, iArr, i10);
    }

    @Override // org.joda.time.b
    public int get(long j) {
        return this.iField.get(j);
    }

    @Override // org.joda.time.b
    public String getAsShortText(long j, Locale locale) {
        return this.iField.getAsShortText(j, locale);
    }

    @Override // org.joda.time.b
    public String getAsText(long j, Locale locale) {
        return this.iField.getAsText(j, locale);
    }

    @Override // org.joda.time.b
    public int getDifference(long j, long j2) {
        return this.iField.getDifference(j, j2);
    }

    @Override // org.joda.time.b
    public long getDifferenceAsLong(long j, long j2) {
        return this.iField.getDifferenceAsLong(j, j2);
    }

    @Override // org.joda.time.b
    public org.joda.time.d getDurationField() {
        return this.iField.getDurationField();
    }

    @Override // org.joda.time.b
    public int getLeapAmount(long j) {
        return this.iField.getLeapAmount(j);
    }

    @Override // org.joda.time.b
    public org.joda.time.d getLeapDurationField() {
        return this.iField.getLeapDurationField();
    }

    @Override // org.joda.time.b
    public int getMaximumShortTextLength(Locale locale) {
        return this.iField.getMaximumShortTextLength(locale);
    }

    @Override // org.joda.time.b
    public int getMaximumTextLength(Locale locale) {
        return this.iField.getMaximumTextLength(locale);
    }

    @Override // org.joda.time.b
    public int getMaximumValue() {
        return this.iField.getMaximumValue();
    }

    @Override // org.joda.time.b
    public int getMinimumValue() {
        return this.iField.getMinimumValue();
    }

    @Override // org.joda.time.b
    public String getName() {
        return this.iType.getName();
    }

    @Override // org.joda.time.b
    public org.joda.time.d getRangeDurationField() {
        return this.iField.getRangeDurationField();
    }

    @Override // org.joda.time.b
    public DateTimeFieldType getType() {
        return this.iType;
    }

    public final org.joda.time.b getWrappedField() {
        return this.iField;
    }

    @Override // org.joda.time.b
    public boolean isLeap(long j) {
        return this.iField.isLeap(j);
    }

    @Override // org.joda.time.b
    public boolean isLenient() {
        return this.iField.isLenient();
    }

    @Override // org.joda.time.b
    public boolean isSupported() {
        return this.iField.isSupported();
    }

    @Override // org.joda.time.b
    public long remainder(long j) {
        return this.iField.remainder(j);
    }

    @Override // org.joda.time.b
    public long roundCeiling(long j) {
        return this.iField.roundCeiling(j);
    }

    @Override // org.joda.time.b
    public long roundFloor(long j) {
        return this.iField.roundFloor(j);
    }

    @Override // org.joda.time.b
    public long roundHalfCeiling(long j) {
        return this.iField.roundHalfCeiling(j);
    }

    @Override // org.joda.time.b
    public long roundHalfEven(long j) {
        return this.iField.roundHalfEven(j);
    }

    @Override // org.joda.time.b
    public long roundHalfFloor(long j) {
        return this.iField.roundHalfFloor(j);
    }

    @Override // org.joda.time.b
    public long set(long j, int i3) {
        return this.iField.set(j, i3);
    }

    public String toString() {
        return "DateTimeField[" + getName() + ']';
    }

    @Override // org.joda.time.b
    public long add(long j, long j2) {
        return this.iField.add(j, j2);
    }

    @Override // org.joda.time.b
    public int[] addWrapField(org.joda.time.i iVar, int i3, int[] iArr, int i10) {
        return this.iField.addWrapField(iVar, i3, iArr, i10);
    }

    @Override // org.joda.time.b
    public String getAsShortText(long j) {
        return this.iField.getAsShortText(j);
    }

    @Override // org.joda.time.b
    public String getAsText(long j) {
        return this.iField.getAsText(j);
    }

    @Override // org.joda.time.b
    public int getMaximumValue(long j) {
        return this.iField.getMaximumValue(j);
    }

    @Override // org.joda.time.b
    public int getMinimumValue(long j) {
        return this.iField.getMinimumValue(j);
    }

    @Override // org.joda.time.b
    public long set(long j, String str, Locale locale) {
        return this.iField.set(j, str, locale);
    }

    @Override // org.joda.time.b
    public int[] add(org.joda.time.i iVar, int i3, int[] iArr, int i10) {
        return this.iField.add(iVar, i3, iArr, i10);
    }

    @Override // org.joda.time.b
    public String getAsShortText(org.joda.time.i iVar, int i3, Locale locale) {
        return this.iField.getAsShortText(iVar, i3, locale);
    }

    @Override // org.joda.time.b
    public String getAsText(org.joda.time.i iVar, int i3, Locale locale) {
        return this.iField.getAsText(iVar, i3, locale);
    }

    @Override // org.joda.time.b
    public int getMaximumValue(org.joda.time.i iVar) {
        return this.iField.getMaximumValue(iVar);
    }

    @Override // org.joda.time.b
    public int getMinimumValue(org.joda.time.i iVar) {
        return this.iField.getMinimumValue(iVar);
    }

    @Override // org.joda.time.b
    public long set(long j, String str) {
        return this.iField.set(j, str);
    }

    @Override // org.joda.time.b
    public String getAsShortText(org.joda.time.i iVar, Locale locale) {
        return this.iField.getAsShortText(iVar, locale);
    }

    @Override // org.joda.time.b
    public String getAsText(org.joda.time.i iVar, Locale locale) {
        return this.iField.getAsText(iVar, locale);
    }

    @Override // org.joda.time.b
    public int getMaximumValue(org.joda.time.i iVar, int[] iArr) {
        return this.iField.getMaximumValue(iVar, iArr);
    }

    @Override // org.joda.time.b
    public int getMinimumValue(org.joda.time.i iVar, int[] iArr) {
        return this.iField.getMinimumValue(iVar, iArr);
    }

    @Override // org.joda.time.b
    public int[] set(org.joda.time.i iVar, int i3, int[] iArr, int i10) {
        return this.iField.set(iVar, i3, iArr, i10);
    }

    public DelegatedDateTimeField(org.joda.time.b bVar) {
        this(bVar, null);
    }

    @Override // org.joda.time.b
    public String getAsShortText(int i3, Locale locale) {
        return this.iField.getAsShortText(i3, locale);
    }

    @Override // org.joda.time.b
    public String getAsText(int i3, Locale locale) {
        return this.iField.getAsText(i3, locale);
    }

    @Override // org.joda.time.b
    public int[] set(org.joda.time.i iVar, int i3, int[] iArr, String str, Locale locale) {
        return this.iField.set(iVar, i3, iArr, str, locale);
    }
}
