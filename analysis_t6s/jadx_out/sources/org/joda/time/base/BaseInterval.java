package org.joda.time.base;

import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import com.bumptech.glide.e;
import java.io.Serializable;
import java.util.Map;
import org.joda.time.MutableInterval;
import org.joda.time.a;
import org.joda.time.c;
import org.joda.time.chrono.ISOChronology;
import org.joda.time.g;
import org.joda.time.h;
import org.joda.time.j;
import ye.d;
import ze.f;
import ze.l;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class BaseInterval extends d implements Serializable {
    private static final long serialVersionUID = 576586928732749278L;
    private volatile a iChronology;
    private volatile long iEndMillis;
    private volatile long iStartMillis;

    public BaseInterval(long j, long j2, a aVar) {
        Map map = c.f36703a;
        this.iChronology = aVar == null ? ISOChronology.getInstance() : aVar;
        checkInterval(j, j2);
        this.iStartMillis = j;
        this.iEndMillis = j2;
    }

    @Override // org.joda.time.h
    public a getChronology() {
        return this.iChronology;
    }

    @Override // org.joda.time.h
    public long getEndMillis() {
        return this.iEndMillis;
    }

    @Override // org.joda.time.h
    public long getStartMillis() {
        return this.iStartMillis;
    }

    public void setInterval(long j, long j2, a aVar) {
        checkInterval(j, j2);
        this.iStartMillis = j;
        this.iEndMillis = j2;
        Map map = c.f36703a;
        if (aVar == null) {
            aVar = ISOChronology.getInstance();
        }
        this.iChronology = aVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public BaseInterval(Object obj, a aVar) {
        f fVar = (f) ((ze.c) U2.a.e().f5078f).b(obj == null ? null : obj.getClass());
        if (fVar != 0) {
            if (((ve.a) fVar) instanceof l) {
                h hVar = (h) obj;
                this.iChronology = aVar == null ? hVar.getChronology() : aVar;
                this.iStartMillis = hVar.getStartMillis();
                this.iEndMillis = hVar.getEndMillis();
            } else if (this instanceof MutableInterval) {
                fVar.i((MutableInterval) this, obj, aVar);
            } else {
                MutableInterval mutableInterval = new MutableInterval();
                fVar.i(mutableInterval, obj, aVar);
                this.iChronology = mutableInterval.getChronology();
                this.iStartMillis = mutableInterval.getStartMillis();
                this.iEndMillis = mutableInterval.getEndMillis();
            }
            checkInterval(this.iStartMillis, this.iEndMillis);
            return;
        }
        throw new IllegalArgumentException("No interval converter found for type: ".concat(obj == null ? TmpConstant.GROUP_ROLE_UNKNOWN : obj.getClass().getName()));
    }

    public BaseInterval(org.joda.time.f fVar, g gVar) {
        this.iChronology = c.c(gVar);
        this.iEndMillis = c.d(gVar);
        this.iStartMillis = e.H(this.iEndMillis, -c.b(fVar));
        checkInterval(this.iStartMillis, this.iEndMillis);
    }

    public BaseInterval(g gVar, org.joda.time.f fVar) {
        this.iChronology = c.c(gVar);
        this.iStartMillis = c.d(gVar);
        this.iEndMillis = e.H(this.iStartMillis, c.b(fVar));
        checkInterval(this.iStartMillis, this.iEndMillis);
    }

    public BaseInterval(g gVar, g gVar2) {
        if (gVar == null && gVar2 == null) {
            Map map = c.f36703a;
            long jCurrentTimeMillis = System.currentTimeMillis();
            this.iEndMillis = jCurrentTimeMillis;
            this.iStartMillis = jCurrentTimeMillis;
            this.iChronology = ISOChronology.getInstance();
            return;
        }
        this.iChronology = c.c(gVar);
        this.iStartMillis = c.d(gVar);
        this.iEndMillis = c.d(gVar2);
        checkInterval(this.iStartMillis, this.iEndMillis);
    }

    public BaseInterval(g gVar, j jVar) {
        a aVarC = c.c(gVar);
        this.iChronology = aVarC;
        this.iStartMillis = c.d(gVar);
        if (jVar == null) {
            this.iEndMillis = this.iStartMillis;
        } else {
            this.iEndMillis = aVarC.add(jVar, this.iStartMillis, 1);
        }
        checkInterval(this.iStartMillis, this.iEndMillis);
    }

    public BaseInterval(j jVar, g gVar) {
        a aVarC = c.c(gVar);
        this.iChronology = aVarC;
        this.iEndMillis = c.d(gVar);
        if (jVar == null) {
            this.iStartMillis = this.iEndMillis;
        } else {
            this.iStartMillis = aVarC.add(jVar, this.iEndMillis, -1);
        }
        checkInterval(this.iStartMillis, this.iEndMillis);
    }
}
