package org.joda.time;

import java.io.Serializable;
import java.util.Map;
import org.joda.convert.FromString;
import org.joda.time.base.BasePeriod;
import org.joda.time.chrono.ISOChronology;
import org.joda.time.format.w;
import org.joda.time.format.x;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public class MutablePeriod extends BasePeriod implements Cloneable, Serializable, j {
    private static final long serialVersionUID = 3436451121567212165L;

    public MutablePeriod() {
        super(0L, (PeriodType) null, (a) null);
    }

    @FromString
    public static MutablePeriod parse(String str) {
        return parse(str, w.e());
    }

    public void add(DurationFieldType durationFieldType, int i3) {
        super.addField(durationFieldType, i3);
    }

    public void addDays(int i3) {
        super.addField(DurationFieldType.days(), i3);
    }

    public void addHours(int i3) {
        super.addField(DurationFieldType.hours(), i3);
    }

    public void addMillis(int i3) {
        super.addField(DurationFieldType.millis(), i3);
    }

    public void addMinutes(int i3) {
        super.addField(DurationFieldType.minutes(), i3);
    }

    public void addMonths(int i3) {
        super.addField(DurationFieldType.months(), i3);
    }

    public void addSeconds(int i3) {
        super.addField(DurationFieldType.seconds(), i3);
    }

    public void addWeeks(int i3) {
        super.addField(DurationFieldType.weeks(), i3);
    }

    public void addYears(int i3) {
        super.addField(DurationFieldType.years(), i3);
    }

    public void clear() {
        super.setValues(new int[size()]);
    }

    public Object clone() {
        try {
            return super.clone();
        } catch (CloneNotSupportedException unused) {
            throw new InternalError("Clone error");
        }
    }

    public MutablePeriod copy() {
        return (MutablePeriod) clone();
    }

    public int getDays() {
        return getPeriodType().getIndexedField(this, PeriodType.DAY_INDEX);
    }

    public int getHours() {
        return getPeriodType().getIndexedField(this, PeriodType.HOUR_INDEX);
    }

    public int getMillis() {
        return getPeriodType().getIndexedField(this, PeriodType.MILLI_INDEX);
    }

    public int getMinutes() {
        return getPeriodType().getIndexedField(this, PeriodType.MINUTE_INDEX);
    }

    public int getMonths() {
        return getPeriodType().getIndexedField(this, PeriodType.MONTH_INDEX);
    }

    public int getSeconds() {
        return getPeriodType().getIndexedField(this, PeriodType.SECOND_INDEX);
    }

    public int getWeeks() {
        return getPeriodType().getIndexedField(this, PeriodType.WEEK_INDEX);
    }

    public int getYears() {
        return getPeriodType().getIndexedField(this, PeriodType.YEAR_INDEX);
    }

    @Override // org.joda.time.base.BasePeriod
    public void mergePeriod(j jVar) {
        super.mergePeriod(jVar);
    }

    public void set(DurationFieldType durationFieldType, int i3) {
        super.setField(durationFieldType, i3);
    }

    public void setDays(int i3) {
        super.setField(DurationFieldType.days(), i3);
    }

    public void setHours(int i3) {
        super.setField(DurationFieldType.hours(), i3);
    }

    public void setMillis(int i3) {
        super.setField(DurationFieldType.millis(), i3);
    }

    public void setMinutes(int i3) {
        super.setField(DurationFieldType.minutes(), i3);
    }

    public void setMonths(int i3) {
        super.setField(DurationFieldType.months(), i3);
    }

    @Override // org.joda.time.base.BasePeriod
    public void setPeriod(j jVar) {
        super.setPeriod(jVar);
    }

    public void setSeconds(int i3) {
        super.setField(DurationFieldType.seconds(), i3);
    }

    @Override // org.joda.time.base.BasePeriod
    public void setValue(int i3, int i10) {
        super.setValue(i3, i10);
    }

    public void setWeeks(int i3) {
        super.setField(DurationFieldType.weeks(), i3);
    }

    public void setYears(int i3) {
        super.setField(DurationFieldType.years(), i3);
    }

    public MutablePeriod(PeriodType periodType) {
        super(0L, periodType, (a) null);
    }

    public static MutablePeriod parse(String str, x xVar) {
        return xVar.b(str).toMutablePeriod();
    }

    public void add(j jVar) {
        super.addPeriod(jVar);
    }

    @Override // org.joda.time.base.BasePeriod
    public void setPeriod(int i3, int i10, int i11, int i12, int i13, int i14, int i15, int i16) {
        super.setPeriod(i3, i10, i11, i12, i13, i14, i15, i16);
    }

    public MutablePeriod(int i3, int i10, int i11, int i12) {
        super(0, 0, 0, 0, i3, i10, i11, i12, PeriodType.standard());
    }

    public void add(int i3, int i10, int i11, int i12, int i13, int i14, int i15, int i16) {
        setPeriod(com.bumptech.glide.e.G(getYears(), i3), com.bumptech.glide.e.G(getMonths(), i10), com.bumptech.glide.e.G(getWeeks(), i11), com.bumptech.glide.e.G(getDays(), i12), com.bumptech.glide.e.G(getHours(), i13), com.bumptech.glide.e.G(getMinutes(), i14), com.bumptech.glide.e.G(getSeconds(), i15), com.bumptech.glide.e.G(getMillis(), i16));
    }

    public void setPeriod(h hVar) {
        if (hVar == null) {
            setPeriod(0L);
            return;
        }
        a chronology = hVar.getChronology();
        Map map = c.f36703a;
        if (chronology == null) {
            chronology = ISOChronology.getInstance();
        }
        setPeriod(hVar.getStartMillis(), hVar.getEndMillis(), chronology);
    }

    public MutablePeriod(int i3, int i10, int i11, int i12, int i13, int i14, int i15, int i16) {
        super(i3, i10, i11, i12, i13, i14, i15, i16, PeriodType.standard());
    }

    public void add(h hVar) {
        if (hVar != null) {
            add(hVar.toPeriod(getPeriodType()));
        }
    }

    public MutablePeriod(int i3, int i10, int i11, int i12, int i13, int i14, int i15, int i16, PeriodType periodType) {
        super(i3, i10, i11, i12, i13, i14, i15, i16, periodType);
    }

    public void add(f fVar) {
        if (fVar != null) {
            add(new Period(fVar.getMillis(), getPeriodType()));
        }
    }

    public MutablePeriod(long j) {
        super(j);
    }

    public void add(long j) {
        add(new Period(j, getPeriodType()));
    }

    public MutablePeriod(long j, PeriodType periodType) {
        super(j, periodType, (a) null);
    }

    public void add(long j, a aVar) {
        add(new Period(j, getPeriodType(), aVar));
    }

    public void setPeriod(g gVar, g gVar2) {
        a chronology;
        if (gVar == gVar2) {
            setPeriod(0L);
            return;
        }
        long jD = c.d(gVar);
        long jD2 = c.d(gVar2);
        if (gVar != null) {
            chronology = gVar.getChronology();
        } else {
            chronology = gVar2 != null ? gVar2.getChronology() : null;
        }
        if (chronology == null) {
            chronology = ISOChronology.getInstance();
        }
        setPeriod(jD, jD2, chronology);
    }

    public MutablePeriod(long j, a aVar) {
        super(j, (PeriodType) null, aVar);
    }

    public MutablePeriod(long j, PeriodType periodType, a aVar) {
        super(j, periodType, aVar);
    }

    public MutablePeriod(long j, long j2) {
        super(j, j2, null, null);
    }

    public MutablePeriod(long j, long j2, PeriodType periodType) {
        super(j, j2, periodType, null);
    }

    public MutablePeriod(long j, long j2, a aVar) {
        super(j, j2, null, aVar);
    }

    public MutablePeriod(long j, long j2, PeriodType periodType, a aVar) {
        super(j, j2, periodType, aVar);
    }

    public MutablePeriod(g gVar, g gVar2) {
        super(gVar, gVar2, (PeriodType) null);
    }

    public void setPeriod(long j, long j2) {
        setPeriod(j, j2, null);
    }

    public MutablePeriod(g gVar, g gVar2, PeriodType periodType) {
        super(gVar, gVar2, periodType);
    }

    public void setPeriod(long j, long j2, a aVar) {
        Map map = c.f36703a;
        if (aVar == null) {
            aVar = ISOChronology.getInstance();
        }
        setValues(aVar.get(this, j, j2));
    }

    public MutablePeriod(g gVar, f fVar) {
        super(gVar, fVar, (PeriodType) null);
    }

    public MutablePeriod(g gVar, f fVar, PeriodType periodType) {
        super(gVar, fVar, periodType);
    }

    public MutablePeriod(f fVar, g gVar) {
        super(fVar, gVar, (PeriodType) null);
    }

    public void setPeriod(f fVar) {
        setPeriod(fVar, (a) null);
    }

    public MutablePeriod(f fVar, g gVar, PeriodType periodType) {
        super(fVar, gVar, periodType);
    }

    public void setPeriod(f fVar, a aVar) {
        setPeriod(c.b(fVar), aVar);
    }

    public MutablePeriod(Object obj) {
        super(obj, (PeriodType) null, (a) null);
    }

    public MutablePeriod(Object obj, PeriodType periodType) {
        super(obj, periodType, (a) null);
    }

    public void setPeriod(long j) {
        setPeriod(j, (a) null);
    }

    public MutablePeriod(Object obj, a aVar) {
        super(obj, (PeriodType) null, aVar);
    }

    public void setPeriod(long j, a aVar) {
        Map map = c.f36703a;
        if (aVar == null) {
            aVar = ISOChronology.getInstance();
        }
        setValues(aVar.get(this, j));
    }

    public MutablePeriod(Object obj, PeriodType periodType, a aVar) {
        super(obj, periodType, aVar);
    }
}
