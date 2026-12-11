package org.joda.time.field;

import java.io.Serializable;
import org.joda.time.DurationFieldType;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public class DelegatedDurationField extends org.joda.time.d implements Serializable {
    private static final long serialVersionUID = -5576443481242007829L;
    private final org.joda.time.d iField;
    private final DurationFieldType iType;

    public DelegatedDurationField(org.joda.time.d dVar, DurationFieldType durationFieldType) {
        if (dVar == null) {
            throw new IllegalArgumentException("The field must not be null");
        }
        this.iField = dVar;
        this.iType = durationFieldType == null ? dVar.getType() : durationFieldType;
    }

    @Override // org.joda.time.d
    public long add(long j, int i3) {
        return this.iField.add(j, i3);
    }

    public boolean equals(Object obj) {
        if (obj instanceof DelegatedDurationField) {
            return this.iField.equals(((DelegatedDurationField) obj).iField);
        }
        return false;
    }

    @Override // org.joda.time.d
    public int getDifference(long j, long j2) {
        return this.iField.getDifference(j, j2);
    }

    @Override // org.joda.time.d
    public long getDifferenceAsLong(long j, long j2) {
        return this.iField.getDifferenceAsLong(j, j2);
    }

    @Override // org.joda.time.d
    public long getMillis(int i3) {
        return this.iField.getMillis(i3);
    }

    @Override // org.joda.time.d
    public String getName() {
        return this.iType.getName();
    }

    @Override // org.joda.time.d
    public DurationFieldType getType() {
        return this.iType;
    }

    @Override // org.joda.time.d
    public long getUnitMillis() {
        return this.iField.getUnitMillis();
    }

    @Override // org.joda.time.d
    public int getValue(long j) {
        return this.iField.getValue(j);
    }

    @Override // org.joda.time.d
    public long getValueAsLong(long j) {
        return this.iField.getValueAsLong(j);
    }

    public final org.joda.time.d getWrappedField() {
        return this.iField;
    }

    public int hashCode() {
        return this.iField.hashCode() ^ this.iType.hashCode();
    }

    @Override // org.joda.time.d
    public boolean isPrecise() {
        return this.iField.isPrecise();
    }

    @Override // org.joda.time.d
    public boolean isSupported() {
        return this.iField.isSupported();
    }

    @Override // org.joda.time.d
    public String toString() {
        if (this.iType == null) {
            return this.iField.toString();
        }
        return "DurationField[" + this.iType + ']';
    }

    @Override // org.joda.time.d
    public long add(long j, long j2) {
        return this.iField.add(j, j2);
    }

    @Override // java.lang.Comparable
    public int compareTo(org.joda.time.d dVar) {
        return this.iField.compareTo(dVar);
    }

    @Override // org.joda.time.d
    public long getMillis(long j) {
        return this.iField.getMillis(j);
    }

    @Override // org.joda.time.d
    public int getValue(long j, long j2) {
        return this.iField.getValue(j, j2);
    }

    @Override // org.joda.time.d
    public long getValueAsLong(long j, long j2) {
        return this.iField.getValueAsLong(j, j2);
    }

    @Override // org.joda.time.d
    public long getMillis(int i3, long j) {
        return this.iField.getMillis(i3, j);
    }

    @Override // org.joda.time.d
    public long getMillis(long j, long j2) {
        return this.iField.getMillis(j, j2);
    }

    public DelegatedDurationField(org.joda.time.d dVar) {
        this(dVar, null);
    }
}
