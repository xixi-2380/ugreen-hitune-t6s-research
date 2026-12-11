package ye;

import org.joda.time.DateTime;
import org.joda.time.DateTimeFieldType;
import org.joda.time.DurationFieldType;
import org.joda.time.format.C2163b;
import org.joda.time.i;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class e implements i, Comparable {
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        if (size() != iVar.size()) {
            return false;
        }
        int size = size();
        for (int i3 = 0; i3 < size; i3++) {
            if (getValue(i3) != iVar.getValue(i3) || getFieldType(i3) != iVar.getFieldType(i3)) {
                return false;
            }
        }
        return com.bumptech.glide.e.s(getChronology(), iVar.getChronology());
    }

    @Override // org.joda.time.i
    public int get(DateTimeFieldType dateTimeFieldType) {
        return getValue(indexOfSupported(dateTimeFieldType));
    }

    @Override // org.joda.time.i
    public org.joda.time.b getField(int i3) {
        return getField(i3, getChronology());
    }

    public abstract org.joda.time.b getField(int i3, org.joda.time.a aVar);

    @Override // org.joda.time.i
    public DateTimeFieldType getFieldType(int i3) {
        return getField(i3, getChronology()).getType();
    }

    public DateTimeFieldType[] getFieldTypes() {
        int size = size();
        DateTimeFieldType[] dateTimeFieldTypeArr = new DateTimeFieldType[size];
        for (int i3 = 0; i3 < size; i3++) {
            dateTimeFieldTypeArr[i3] = getFieldType(i3);
        }
        return dateTimeFieldTypeArr;
    }

    public org.joda.time.b[] getFields() {
        int size = size();
        org.joda.time.b[] bVarArr = new org.joda.time.b[size];
        for (int i3 = 0; i3 < size; i3++) {
            bVarArr[i3] = getField(i3);
        }
        return bVarArr;
    }

    public int[] getValues() {
        int size = size();
        int[] iArr = new int[size];
        for (int i3 = 0; i3 < size; i3++) {
            iArr[i3] = getValue(i3);
        }
        return iArr;
    }

    public int hashCode() {
        int size = size();
        int iHashCode = 157;
        for (int i3 = 0; i3 < size; i3++) {
            iHashCode = getFieldType(i3).hashCode() + ((getValue(i3) + (iHashCode * 23)) * 23);
        }
        return getChronology().hashCode() + iHashCode;
    }

    public int indexOf(DateTimeFieldType dateTimeFieldType) {
        int size = size();
        for (int i3 = 0; i3 < size; i3++) {
            if (getFieldType(i3) == dateTimeFieldType) {
                return i3;
            }
        }
        return -1;
    }

    public int indexOfSupported(DateTimeFieldType dateTimeFieldType) {
        int iIndexOf = indexOf(dateTimeFieldType);
        if (iIndexOf != -1) {
            return iIndexOf;
        }
        throw new IllegalArgumentException("Field '" + dateTimeFieldType + "' is not supported");
    }

    public boolean isAfter(i iVar) {
        if (iVar != null) {
            return compareTo(iVar) > 0;
        }
        throw new IllegalArgumentException("Partial cannot be null");
    }

    public boolean isBefore(i iVar) {
        if (iVar != null) {
            return compareTo(iVar) < 0;
        }
        throw new IllegalArgumentException("Partial cannot be null");
    }

    public boolean isEqual(i iVar) {
        if (iVar != null) {
            return compareTo(iVar) == 0;
        }
        throw new IllegalArgumentException("Partial cannot be null");
    }

    @Override // org.joda.time.i
    public boolean isSupported(DateTimeFieldType dateTimeFieldType) {
        return indexOf(dateTimeFieldType) != -1;
    }

    public DateTime toDateTime(org.joda.time.g gVar) {
        org.joda.time.a aVarC = org.joda.time.c.c(gVar);
        return new DateTime(aVarC.set(this, org.joda.time.c.d(gVar)), aVarC);
    }

    public String toString(C2163b c2163b) {
        return c2163b == null ? toString() : c2163b.d(this);
    }

    @Override // java.lang.Comparable
    public int compareTo(i iVar) {
        if (this == iVar) {
            return 0;
        }
        if (size() != iVar.size()) {
            throw new ClassCastException("ReadablePartial objects must have matching field types");
        }
        int size = size();
        for (int i3 = 0; i3 < size; i3++) {
            if (getFieldType(i3) != iVar.getFieldType(i3)) {
                throw new ClassCastException("ReadablePartial objects must have matching field types");
            }
        }
        int size2 = size();
        for (int i10 = 0; i10 < size2; i10++) {
            if (getValue(i10) > iVar.getValue(i10)) {
                return 1;
            }
            if (getValue(i10) < iVar.getValue(i10)) {
                return -1;
            }
        }
        return 0;
    }

    public int indexOf(DurationFieldType durationFieldType) {
        int size = size();
        for (int i3 = 0; i3 < size; i3++) {
            if (getFieldType(i3).getDurationType() == durationFieldType) {
                return i3;
            }
        }
        return -1;
    }

    public int indexOfSupported(DurationFieldType durationFieldType) {
        int iIndexOf = indexOf(durationFieldType);
        if (iIndexOf != -1) {
            return iIndexOf;
        }
        throw new IllegalArgumentException("Field '" + durationFieldType + "' is not supported");
    }
}
