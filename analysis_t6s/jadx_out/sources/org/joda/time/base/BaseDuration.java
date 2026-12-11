package org.joda.time.base;

import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import com.bumptech.glide.e;
import java.io.Serializable;
import org.joda.time.Interval;
import org.joda.time.Period;
import org.joda.time.PeriodType;
import org.joda.time.a;
import org.joda.time.g;
import ye.b;
import ze.c;
import ze.d;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class BaseDuration extends b implements Serializable {
    private static final long serialVersionUID = 2581698638990L;
    private volatile long iMillis;

    public BaseDuration(long j) {
        this.iMillis = j;
    }

    @Override // org.joda.time.f
    public long getMillis() {
        return this.iMillis;
    }

    public void setMillis(long j) {
        this.iMillis = j;
    }

    public Interval toIntervalFrom(g gVar) {
        return new Interval(gVar, this);
    }

    public Interval toIntervalTo(g gVar) {
        return new Interval(this, gVar);
    }

    public Period toPeriod(PeriodType periodType) {
        return new Period(getMillis(), periodType);
    }

    public Period toPeriodFrom(g gVar) {
        return new Period(gVar, this);
    }

    public Period toPeriodTo(g gVar) {
        return new Period(this, gVar);
    }

    public Period toPeriod(a aVar) {
        return new Period(getMillis(), aVar);
    }

    public Period toPeriodFrom(g gVar, PeriodType periodType) {
        return new Period(gVar, this, periodType);
    }

    public Period toPeriodTo(g gVar, PeriodType periodType) {
        return new Period(this, gVar, periodType);
    }

    public BaseDuration(long j, long j2) {
        this.iMillis = e.H(j2, -j);
    }

    public Period toPeriod(PeriodType periodType, a aVar) {
        return new Period(getMillis(), periodType, aVar);
    }

    public BaseDuration(Object obj) {
        d dVar = (d) ((c) U2.a.e().f5076d).b(obj == null ? null : obj.getClass());
        if (dVar != null) {
            this.iMillis = dVar.c(obj);
            return;
        }
        throw new IllegalArgumentException("No duration converter found for type: ".concat(obj == null ? TmpConstant.GROUP_ROLE_UNKNOWN : obj.getClass().getName()));
    }

    public BaseDuration(g gVar, g gVar2) {
        if (gVar == gVar2) {
            this.iMillis = 0L;
        } else {
            this.iMillis = e.H(org.joda.time.c.d(gVar2), -org.joda.time.c.d(gVar));
        }
    }
}
