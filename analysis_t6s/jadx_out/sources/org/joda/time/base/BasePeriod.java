package org.joda.time.base;

import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import com.bumptech.glide.e;
import java.io.Serializable;
import java.util.Map;
import org.joda.time.Duration;
import org.joda.time.DurationFieldType;
import org.joda.time.MutablePeriod;
import org.joda.time.PeriodType;
import org.joda.time.a;
import org.joda.time.c;
import org.joda.time.chrono.ISOChronology;
import org.joda.time.g;
import org.joda.time.i;
import org.joda.time.j;
import ye.f;
import ye.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class BasePeriod extends f implements Serializable {
    private static final j DUMMY_PERIOD = new h();
    private static final long serialVersionUID = -2110953284060001145L;
    private final PeriodType iType;
    private final int[] iValues;

    public BasePeriod(int i3, int i10, int i11, int i12, int i13, int i14, int i15, int i16, PeriodType periodType) {
        this.iType = checkPeriodType(periodType);
        this.iValues = setPeriodInternal(i3, i10, i11, i12, i13, i14, i15, i16);
    }

    private void checkAndUpdate(DurationFieldType durationFieldType, int[] iArr, int i3) {
        int iIndexOf = indexOf(durationFieldType);
        if (iIndexOf != -1) {
            iArr[iIndexOf] = i3;
        } else {
            if (i3 == 0) {
                return;
            }
            throw new IllegalArgumentException("Period does not support field '" + durationFieldType.getName() + "'");
        }
    }

    private void setPeriodInternal(j jVar) {
        int[] iArr = new int[size()];
        int size = jVar.size();
        for (int i3 = 0; i3 < size; i3++) {
            checkAndUpdate(jVar.getFieldType(i3), iArr, jVar.getValue(i3));
        }
        setValues(iArr);
    }

    public void addField(DurationFieldType durationFieldType, int i3) {
        addFieldInto(this.iValues, durationFieldType, i3);
    }

    public void addFieldInto(int[] iArr, DurationFieldType durationFieldType, int i3) {
        int iIndexOf = indexOf(durationFieldType);
        if (iIndexOf != -1) {
            iArr[iIndexOf] = e.G(iArr[iIndexOf], i3);
        } else if (i3 != 0 || durationFieldType == null) {
            throw new IllegalArgumentException("Period does not support field '" + durationFieldType + "'");
        }
    }

    public void addPeriod(j jVar) {
        if (jVar != null) {
            setValues(addPeriodInto(getValues(), jVar));
        }
    }

    public int[] addPeriodInto(int[] iArr, j jVar) {
        int size = jVar.size();
        for (int i3 = 0; i3 < size; i3++) {
            DurationFieldType fieldType = jVar.getFieldType(i3);
            int value = jVar.getValue(i3);
            if (value != 0) {
                int iIndexOf = indexOf(fieldType);
                if (iIndexOf == -1) {
                    throw new IllegalArgumentException("Period does not support field '" + fieldType.getName() + "'");
                }
                iArr[iIndexOf] = e.G(getValue(iIndexOf), value);
            }
        }
        return iArr;
    }

    public PeriodType checkPeriodType(PeriodType periodType) {
        Map map = c.f36703a;
        return periodType == null ? PeriodType.standard() : periodType;
    }

    @Override // org.joda.time.j
    public PeriodType getPeriodType() {
        return this.iType;
    }

    @Override // org.joda.time.j
    public int getValue(int i3) {
        return this.iValues[i3];
    }

    public void mergePeriod(j jVar) {
        if (jVar != null) {
            setValues(mergePeriodInto(getValues(), jVar));
        }
    }

    public int[] mergePeriodInto(int[] iArr, j jVar) {
        int size = jVar.size();
        for (int i3 = 0; i3 < size; i3++) {
            checkAndUpdate(jVar.getFieldType(i3), iArr, jVar.getValue(i3));
        }
        return iArr;
    }

    public void setField(DurationFieldType durationFieldType, int i3) {
        setFieldInto(this.iValues, durationFieldType, i3);
    }

    public void setFieldInto(int[] iArr, DurationFieldType durationFieldType, int i3) {
        int iIndexOf = indexOf(durationFieldType);
        if (iIndexOf != -1) {
            iArr[iIndexOf] = i3;
        } else if (i3 != 0 || durationFieldType == null) {
            throw new IllegalArgumentException("Period does not support field '" + durationFieldType + "'");
        }
    }

    public void setPeriod(j jVar) {
        if (jVar == null) {
            setValues(new int[size()]);
        } else {
            setPeriodInternal(jVar);
        }
    }

    public void setValue(int i3, int i10) {
        this.iValues[i3] = i10;
    }

    public void setValues(int[] iArr) {
        int[] iArr2 = this.iValues;
        System.arraycopy(iArr, 0, iArr2, 0, iArr2.length);
    }

    public Duration toDurationFrom(g gVar) {
        long jD = c.d(gVar);
        return new Duration(jD, c.c(gVar).add(this, jD, 1));
    }

    public Duration toDurationTo(g gVar) {
        long jD = c.d(gVar);
        return new Duration(c.c(gVar).add(this, jD, -1), jD);
    }

    public void setPeriod(int i3, int i10, int i11, int i12, int i13, int i14, int i15, int i16) {
        setValues(setPeriodInternal(i3, i10, i11, i12, i13, i14, i15, i16));
    }

    public BasePeriod(long j) {
        this.iType = PeriodType.standard();
        int[] iArr = ISOChronology.getInstanceUTC().get(DUMMY_PERIOD, j);
        int[] iArr2 = new int[8];
        this.iValues = iArr2;
        System.arraycopy(iArr, 0, iArr2, 4, 4);
    }

    private int[] setPeriodInternal(int i3, int i10, int i11, int i12, int i13, int i14, int i15, int i16) {
        int[] iArr = new int[size()];
        checkAndUpdate(DurationFieldType.years(), iArr, i3);
        checkAndUpdate(DurationFieldType.months(), iArr, i10);
        checkAndUpdate(DurationFieldType.weeks(), iArr, i11);
        checkAndUpdate(DurationFieldType.days(), iArr, i12);
        checkAndUpdate(DurationFieldType.hours(), iArr, i13);
        checkAndUpdate(DurationFieldType.minutes(), iArr, i14);
        checkAndUpdate(DurationFieldType.seconds(), iArr, i15);
        checkAndUpdate(DurationFieldType.millis(), iArr, i16);
        return iArr;
    }

    public BasePeriod(long j, long j2, PeriodType periodType, a aVar) {
        PeriodType periodTypeCheckPeriodType = checkPeriodType(periodType);
        Map map = c.f36703a;
        aVar = aVar == null ? ISOChronology.getInstance() : aVar;
        this.iType = periodTypeCheckPeriodType;
        this.iValues = aVar.get(this, j, j2);
    }

    public BasePeriod(long j, PeriodType periodType, a aVar) {
        PeriodType periodTypeCheckPeriodType = checkPeriodType(periodType);
        Map map = c.f36703a;
        aVar = aVar == null ? ISOChronology.getInstance() : aVar;
        this.iType = periodTypeCheckPeriodType;
        this.iValues = aVar.get(this, j);
    }

    public BasePeriod(Object obj, PeriodType periodType, a aVar) {
        ze.j jVar = (ze.j) ((ze.c) U2.a.e().f5077e).b(obj == null ? null : obj.getClass());
        if (jVar != null) {
            PeriodType periodTypeCheckPeriodType = checkPeriodType(periodType == null ? jVar.e(obj) : periodType);
            this.iType = periodTypeCheckPeriodType;
            if (this instanceof MutablePeriod) {
                this.iValues = new int[size()];
                Map map = c.f36703a;
                jVar.d((MutablePeriod) this, obj, aVar == null ? ISOChronology.getInstance() : aVar);
                return;
            }
            this.iValues = new MutablePeriod(obj, periodTypeCheckPeriodType, aVar).getValues();
            return;
        }
        throw new IllegalArgumentException("No period converter found for type: ".concat(obj == null ? TmpConstant.GROUP_ROLE_UNKNOWN : obj.getClass().getName()));
    }

    public BasePeriod(org.joda.time.f fVar, g gVar, PeriodType periodType) {
        PeriodType periodTypeCheckPeriodType = checkPeriodType(periodType);
        long jB = c.b(fVar);
        long jD = c.d(gVar);
        long jM = e.M(jD, jB);
        a aVarC = c.c(gVar);
        this.iType = periodTypeCheckPeriodType;
        this.iValues = aVarC.get(this, jM, jD);
    }

    public BasePeriod(g gVar, org.joda.time.f fVar, PeriodType periodType) {
        PeriodType periodTypeCheckPeriodType = checkPeriodType(periodType);
        long jD = c.d(gVar);
        long jH = e.H(jD, c.b(fVar));
        a aVarC = c.c(gVar);
        this.iType = periodTypeCheckPeriodType;
        this.iValues = aVarC.get(this, jD, jH);
    }

    public BasePeriod(g gVar, g gVar2, PeriodType periodType) {
        a chronology;
        PeriodType periodTypeCheckPeriodType = checkPeriodType(periodType);
        if (gVar == null && gVar2 == null) {
            this.iType = periodTypeCheckPeriodType;
            this.iValues = new int[size()];
            return;
        }
        long jD = c.d(gVar);
        long jD2 = c.d(gVar2);
        if (gVar != null) {
            chronology = gVar.getChronology();
        } else {
            chronology = gVar2 != null ? gVar2.getChronology() : null;
        }
        chronology = chronology == null ? ISOChronology.getInstance() : chronology;
        this.iType = periodTypeCheckPeriodType;
        this.iValues = chronology.get(this, jD, jD2);
    }

    public BasePeriod(i iVar, i iVar2, PeriodType periodType) {
        if (iVar != null && iVar2 != null) {
            if ((iVar instanceof ye.g) && (iVar2 instanceof ye.g) && iVar.getClass() == iVar2.getClass()) {
                PeriodType periodTypeCheckPeriodType = checkPeriodType(periodType);
                long localMillis = ((ye.g) iVar).getLocalMillis();
                long localMillis2 = ((ye.g) iVar2).getLocalMillis();
                a chronology = iVar.getChronology();
                Map map = c.f36703a;
                chronology = chronology == null ? ISOChronology.getInstance() : chronology;
                this.iType = periodTypeCheckPeriodType;
                this.iValues = chronology.get(this, localMillis, localMillis2);
                return;
            }
            if (iVar.size() == iVar2.size()) {
                int size = iVar.size();
                for (int i3 = 0; i3 < size; i3++) {
                    if (iVar.getFieldType(i3) != iVar2.getFieldType(i3)) {
                        throw new IllegalArgumentException("ReadablePartial objects must have the same set of fields");
                    }
                }
                if (c.e(iVar)) {
                    this.iType = checkPeriodType(periodType);
                    a chronology2 = iVar.getChronology();
                    a aVarWithUTC = (chronology2 == null ? ISOChronology.getInstance() : chronology2).withUTC();
                    this.iValues = aVarWithUTC.get(this, aVarWithUTC.set(iVar, 0L), aVarWithUTC.set(iVar2, 0L));
                    return;
                }
                throw new IllegalArgumentException("ReadablePartial objects must be contiguous");
            }
            throw new IllegalArgumentException("ReadablePartial objects must have the same set of fields");
        }
        throw new IllegalArgumentException("ReadablePartial objects must not be null");
    }

    public BasePeriod(int[] iArr, PeriodType periodType) {
        this.iType = periodType;
        this.iValues = iArr;
    }
}
