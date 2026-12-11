package org.joda.time;

import java.io.Serializable;
import java.util.Map;
import org.joda.time.base.BaseInterval;
import org.joda.time.chrono.ISOChronology;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class Interval extends BaseInterval implements Serializable {
    private static final long serialVersionUID = 4922451897541386752L;

    public Interval(long j, long j2) {
        super(j, j2, null);
    }

    public static Interval parse(String str) {
        return new Interval(str);
    }

    public boolean abuts(h hVar) {
        if (hVar != null) {
            return hVar.getEndMillis() == getStartMillis() || getEndMillis() == hVar.getStartMillis();
        }
        Map map = c.f36703a;
        long jCurrentTimeMillis = System.currentTimeMillis();
        return getStartMillis() == jCurrentTimeMillis || getEndMillis() == jCurrentTimeMillis;
    }

    public Interval gap(h hVar) {
        Map map = c.f36703a;
        if (hVar == null) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            hVar = new Interval(jCurrentTimeMillis, jCurrentTimeMillis);
        }
        long startMillis = hVar.getStartMillis();
        long endMillis = hVar.getEndMillis();
        long startMillis2 = getStartMillis();
        long endMillis2 = getEndMillis();
        if (startMillis2 > endMillis) {
            return new Interval(endMillis, startMillis2, getChronology());
        }
        if (startMillis > endMillis2) {
            return new Interval(endMillis2, startMillis, getChronology());
        }
        return null;
    }

    public Interval overlap(h hVar) {
        Map map = c.f36703a;
        if (hVar == null) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            hVar = new Interval(jCurrentTimeMillis, jCurrentTimeMillis);
        }
        if (overlaps(hVar)) {
            return new Interval(Math.max(getStartMillis(), hVar.getStartMillis()), Math.min(getEndMillis(), hVar.getEndMillis()), getChronology());
        }
        return null;
    }

    public Interval withChronology(a aVar) {
        return getChronology() == aVar ? this : new Interval(getStartMillis(), getEndMillis(), aVar);
    }

    public Interval withDurationAfterStart(f fVar) {
        long jB = c.b(fVar);
        if (jB == toDurationMillis()) {
            return this;
        }
        a chronology = getChronology();
        long startMillis = getStartMillis();
        return new Interval(startMillis, chronology.add(startMillis, jB, 1), chronology);
    }

    public Interval withDurationBeforeEnd(f fVar) {
        long jB = c.b(fVar);
        if (jB == toDurationMillis()) {
            return this;
        }
        a chronology = getChronology();
        long endMillis = getEndMillis();
        return new Interval(chronology.add(endMillis, jB, -1), endMillis, chronology);
    }

    public Interval withEnd(g gVar) {
        return withEndMillis(c.d(gVar));
    }

    public Interval withEndMillis(long j) {
        return j == getEndMillis() ? this : new Interval(getStartMillis(), j, getChronology());
    }

    public Interval withPeriodAfterStart(j jVar) {
        if (jVar == null) {
            return withDurationAfterStart(null);
        }
        a chronology = getChronology();
        long startMillis = getStartMillis();
        return new Interval(startMillis, chronology.add(jVar, startMillis, 1), chronology);
    }

    public Interval withPeriodBeforeEnd(j jVar) {
        if (jVar == null) {
            return withDurationBeforeEnd(null);
        }
        a chronology = getChronology();
        long endMillis = getEndMillis();
        return new Interval(chronology.add(jVar, endMillis, -1), endMillis, chronology);
    }

    public Interval withStart(g gVar) {
        return withStartMillis(c.d(gVar));
    }

    public Interval withStartMillis(long j) {
        return j == getStartMillis() ? this : new Interval(j, getEndMillis(), getChronology());
    }

    public Interval(long j, long j2, DateTimeZone dateTimeZone) {
        super(j, j2, ISOChronology.getInstance(dateTimeZone));
    }

    public Interval(long j, long j2, a aVar) {
        super(j, j2, aVar);
    }

    public Interval(g gVar, g gVar2) {
        super(gVar, gVar2);
    }

    public Interval(g gVar, f fVar) {
        super(gVar, fVar);
    }

    public Interval(f fVar, g gVar) {
        super(fVar, gVar);
    }

    public Interval(g gVar, j jVar) {
        super(gVar, jVar);
    }

    public Interval(j jVar, g gVar) {
        super(jVar, gVar);
    }

    public Interval(Object obj) {
        super(obj, (a) null);
    }

    public Interval(Object obj, a aVar) {
        super(obj, aVar);
    }

    @Override // ye.d
    public Interval toInterval() {
        return this;
    }
}
