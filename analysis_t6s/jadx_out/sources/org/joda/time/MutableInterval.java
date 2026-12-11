package org.joda.time;

import java.io.Serializable;
import java.util.Map;
import org.joda.time.base.BaseInterval;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public class MutableInterval extends BaseInterval implements Cloneable, Serializable {
    private static final long serialVersionUID = -5982824024992428470L;

    public MutableInterval() {
        super(0L, 0L, null);
    }

    public static MutableInterval parse(String str) {
        return new MutableInterval(str);
    }

    public Object clone() {
        try {
            return super.clone();
        } catch (CloneNotSupportedException unused) {
            throw new InternalError("Clone error");
        }
    }

    public MutableInterval copy() {
        return (MutableInterval) clone();
    }

    public void setChronology(a aVar) {
        super.setInterval(getStartMillis(), getEndMillis(), aVar);
    }

    public void setDurationAfterStart(long j) {
        setEndMillis(com.bumptech.glide.e.H(getStartMillis(), j));
    }

    public void setDurationBeforeEnd(long j) {
        setStartMillis(com.bumptech.glide.e.H(getEndMillis(), -j));
    }

    public void setEnd(g gVar) {
        super.setInterval(getStartMillis(), c.d(gVar), getChronology());
    }

    public void setEndMillis(long j) {
        super.setInterval(getStartMillis(), j, getChronology());
    }

    public void setInterval(long j, long j2) {
        super.setInterval(j, j2, getChronology());
    }

    public void setPeriodAfterStart(j jVar) {
        if (jVar == null) {
            setEndMillis(getStartMillis());
        } else {
            setEndMillis(getChronology().add(jVar, getStartMillis(), 1));
        }
    }

    public void setPeriodBeforeEnd(j jVar) {
        if (jVar == null) {
            setStartMillis(getEndMillis());
        } else {
            setStartMillis(getChronology().add(jVar, getEndMillis(), -1));
        }
    }

    public void setStart(g gVar) {
        super.setInterval(c.d(gVar), getEndMillis(), getChronology());
    }

    public void setStartMillis(long j) {
        super.setInterval(j, getEndMillis(), getChronology());
    }

    public MutableInterval(long j, long j2) {
        super(j, j2, null);
    }

    public void setDurationAfterStart(f fVar) {
        setEndMillis(com.bumptech.glide.e.H(getStartMillis(), c.b(fVar)));
    }

    public void setDurationBeforeEnd(f fVar) {
        setStartMillis(com.bumptech.glide.e.H(getEndMillis(), -c.b(fVar)));
    }

    public void setInterval(h hVar) {
        if (hVar == null) {
            throw new IllegalArgumentException("Interval must not be null");
        }
        super.setInterval(hVar.getStartMillis(), hVar.getEndMillis(), hVar.getChronology());
    }

    public MutableInterval(long j, long j2, a aVar) {
        super(j, j2, aVar);
    }

    public MutableInterval(g gVar, g gVar2) {
        super(gVar, gVar2);
    }

    public MutableInterval(g gVar, f fVar) {
        super(gVar, fVar);
    }

    public MutableInterval(f fVar, g gVar) {
        super(fVar, gVar);
    }

    public MutableInterval(g gVar, j jVar) {
        super(gVar, jVar);
    }

    public void setInterval(g gVar, g gVar2) {
        if (gVar == null && gVar2 == null) {
            Map map = c.f36703a;
            long jCurrentTimeMillis = System.currentTimeMillis();
            setInterval(jCurrentTimeMillis, jCurrentTimeMillis);
            return;
        }
        super.setInterval(c.d(gVar), c.d(gVar2), c.c(gVar));
    }

    public MutableInterval(j jVar, g gVar) {
        super(jVar, gVar);
    }

    public MutableInterval(Object obj) {
        super(obj, (a) null);
    }

    public MutableInterval(Object obj, a aVar) {
        super(obj, aVar);
    }
}
