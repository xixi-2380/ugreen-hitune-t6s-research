package org.joda.time.base;

import com.bumptech.glide.e;
import java.io.Serializable;
import org.joda.time.DurationFieldType;
import org.joda.time.MutablePeriod;
import org.joda.time.Period;
import org.joda.time.PeriodType;
import org.joda.time.a;
import org.joda.time.c;
import org.joda.time.chrono.ISOChronology;
import org.joda.time.d;
import org.joda.time.g;
import org.joda.time.i;
import org.joda.time.j;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class BaseSingleFieldPeriod implements j, Comparable<BaseSingleFieldPeriod>, Serializable {
    private static final long START_1972 = 63072000000L;
    private static final long serialVersionUID = 9386874258972L;
    private volatile int iPeriod;

    public BaseSingleFieldPeriod(int i3) {
        this.iPeriod = i3;
    }

    public static int between(g gVar, g gVar2, DurationFieldType durationFieldType) {
        if (gVar == null || gVar2 == null) {
            throw new IllegalArgumentException("ReadableInstant objects must not be null");
        }
        return durationFieldType.getField(c.c(gVar)).getDifference(gVar2.getMillis(), gVar.getMillis());
    }

    public static int standardPeriodIn(j jVar, long j) {
        if (jVar == null) {
            return 0;
        }
        ISOChronology instanceUTC = ISOChronology.getInstanceUTC();
        long jH = 0;
        for (int i3 = 0; i3 < jVar.size(); i3++) {
            int value = jVar.getValue(i3);
            if (value != 0) {
                d field = jVar.getFieldType(i3).getField(instanceUTC);
                if (!field.isPrecise()) {
                    throw new IllegalArgumentException("Cannot convert period to duration as " + field.getName() + " is not precise in the period " + jVar);
                }
                jH = e.H(jH, e.J(value, field.getUnitMillis()));
            }
        }
        return e.N(jH / j);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return jVar.getPeriodType() == getPeriodType() && jVar.getValue(0) == getValue();
    }

    @Override // org.joda.time.j
    public int get(DurationFieldType durationFieldType) {
        if (durationFieldType == getFieldType()) {
            return getValue();
        }
        return 0;
    }

    public abstract DurationFieldType getFieldType();

    @Override // org.joda.time.j
    public DurationFieldType getFieldType(int i3) {
        if (i3 == 0) {
            return getFieldType();
        }
        throw new IndexOutOfBoundsException(String.valueOf(i3));
    }

    @Override // org.joda.time.j
    public abstract PeriodType getPeriodType();

    public int getValue() {
        return this.iPeriod;
    }

    public int hashCode() {
        return getFieldType().hashCode() + ((getValue() + 459) * 27);
    }

    public boolean isSupported(DurationFieldType durationFieldType) {
        return durationFieldType == getFieldType();
    }

    public void setValue(int i3) {
        this.iPeriod = i3;
    }

    @Override // org.joda.time.j
    public int size() {
        return 1;
    }

    public MutablePeriod toMutablePeriod() {
        MutablePeriod mutablePeriod = new MutablePeriod();
        mutablePeriod.add(this);
        return mutablePeriod;
    }

    public Period toPeriod() {
        return Period.ZERO.withFields(this);
    }

    @Override // java.lang.Comparable
    public int compareTo(BaseSingleFieldPeriod baseSingleFieldPeriod) {
        if (baseSingleFieldPeriod.getClass() == getClass()) {
            int value = baseSingleFieldPeriod.getValue();
            int value2 = getValue();
            if (value2 > value) {
                return 1;
            }
            return value2 < value ? -1 : 0;
        }
        throw new ClassCastException(getClass() + " cannot be compared to " + baseSingleFieldPeriod.getClass());
    }

    @Override // org.joda.time.j
    public int getValue(int i3) {
        if (i3 == 0) {
            return getValue();
        }
        throw new IndexOutOfBoundsException(String.valueOf(i3));
    }

    public static int between(i iVar, i iVar2, j jVar) {
        if (iVar != null && iVar2 != null) {
            if (iVar.size() == iVar2.size()) {
                int size = iVar.size();
                for (int i3 = 0; i3 < size; i3++) {
                    if (iVar.getFieldType(i3) != iVar2.getFieldType(i3)) {
                        throw new IllegalArgumentException("ReadablePartial objects must have the same set of fields");
                    }
                }
                if (c.e(iVar)) {
                    a chronology = iVar.getChronology();
                    if (chronology == null) {
                        chronology = ISOChronology.getInstance();
                    }
                    a aVarWithUTC = chronology.withUTC();
                    return aVarWithUTC.get(jVar, aVarWithUTC.set(iVar, START_1972), aVarWithUTC.set(iVar2, START_1972))[0];
                }
                throw new IllegalArgumentException("ReadablePartial objects must be contiguous");
            }
            throw new IllegalArgumentException("ReadablePartial objects must have the same set of fields");
        }
        throw new IllegalArgumentException("ReadablePartial objects must not be null");
    }
}
