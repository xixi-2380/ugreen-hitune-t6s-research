package ye;

import org.joda.convert.ToString;
import org.joda.time.DurationFieldType;
import org.joda.time.MutablePeriod;
import org.joda.time.Period;
import org.joda.time.format.w;
import org.joda.time.format.x;
import org.joda.time.j;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class f implements j {
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        if (size() != jVar.size()) {
            return false;
        }
        int size = size();
        for (int i3 = 0; i3 < size; i3++) {
            if (getValue(i3) != jVar.getValue(i3) || getFieldType(i3) != jVar.getFieldType(i3)) {
                return false;
            }
        }
        return true;
    }

    @Override // org.joda.time.j
    public int get(DurationFieldType durationFieldType) {
        int iIndexOf = indexOf(durationFieldType);
        if (iIndexOf == -1) {
            return 0;
        }
        return getValue(iIndexOf);
    }

    @Override // org.joda.time.j
    public DurationFieldType getFieldType(int i3) {
        return getPeriodType().getFieldType(i3);
    }

    public DurationFieldType[] getFieldTypes() {
        int size = size();
        DurationFieldType[] durationFieldTypeArr = new DurationFieldType[size];
        for (int i3 = 0; i3 < size; i3++) {
            durationFieldTypeArr[i3] = getFieldType(i3);
        }
        return durationFieldTypeArr;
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
        int iHashCode = 17;
        for (int i3 = 0; i3 < size; i3++) {
            iHashCode = getFieldType(i3).hashCode() + ((getValue(i3) + (iHashCode * 27)) * 27);
        }
        return iHashCode;
    }

    public int indexOf(DurationFieldType durationFieldType) {
        return getPeriodType().indexOf(durationFieldType);
    }

    public boolean isSupported(DurationFieldType durationFieldType) {
        return getPeriodType().isSupported(durationFieldType);
    }

    @Override // org.joda.time.j
    public int size() {
        return getPeriodType().size();
    }

    public MutablePeriod toMutablePeriod() {
        return new MutablePeriod(this);
    }

    public Period toPeriod() {
        return new Period(this);
    }

    @ToString
    public String toString() {
        return w.e().c(this);
    }

    public String toString(x xVar) {
        return xVar == null ? toString() : xVar.c(this);
    }
}
