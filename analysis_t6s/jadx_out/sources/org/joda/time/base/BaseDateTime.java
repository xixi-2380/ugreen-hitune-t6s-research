package org.joda.time.base;

import java.io.Serializable;
import java.util.Map;
import org.joda.time.DateTimeZone;
import org.joda.time.c;
import org.joda.time.chrono.ISOChronology;
import ye.a;
import ze.e;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class BaseDateTime extends a implements Serializable {
    private static final long serialVersionUID = -6728882245981L;
    private volatile org.joda.time.a iChronology;
    private volatile long iMillis;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BaseDateTime() {
        this(System.currentTimeMillis(), ISOChronology.getInstance());
        Map map = c.f36703a;
    }

    public org.joda.time.a checkChronology(org.joda.time.a aVar) {
        Map map = c.f36703a;
        return aVar == null ? ISOChronology.getInstance() : aVar;
    }

    @Override // org.joda.time.g
    public org.joda.time.a getChronology() {
        return this.iChronology;
    }

    @Override // org.joda.time.g
    public long getMillis() {
        return this.iMillis;
    }

    public void setChronology(org.joda.time.a aVar) {
        this.iChronology = checkChronology(aVar);
    }

    public void setMillis(long j) {
        this.iMillis = checkInstant(j, this.iChronology);
    }

    public BaseDateTime(int i3, int i10, int i11, int i12, int i13, int i14, int i15, org.joda.time.a aVar) {
        this.iChronology = checkChronology(aVar);
        this.iMillis = checkInstant(this.iChronology.getDateTimeMillis(i3, i10, i11, i12, i13, i14, i15), this.iChronology);
    }

    public BaseDateTime(long j, org.joda.time.a aVar) {
        this.iChronology = checkChronology(aVar);
        this.iMillis = checkInstant(j, this.iChronology);
    }

    public BaseDateTime(Object obj, org.joda.time.a aVar) {
        e eVarF = U2.a.e().f(obj);
        this.iChronology = checkChronology(eVarF.a(obj, aVar));
        this.iMillis = checkInstant(eVarF.f(obj, aVar), this.iChronology);
    }

    public BaseDateTime(Object obj, DateTimeZone dateTimeZone) {
        e eVarF = U2.a.e().f(obj);
        org.joda.time.a aVarCheckChronology = checkChronology(eVarF.b(obj, dateTimeZone));
        this.iChronology = aVarCheckChronology;
        this.iMillis = checkInstant(eVarF.f(obj, aVarCheckChronology), aVarCheckChronology);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BaseDateTime(DateTimeZone dateTimeZone) {
        this(System.currentTimeMillis(), ISOChronology.getInstance(dateTimeZone));
        Map map = c.f36703a;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BaseDateTime(org.joda.time.a aVar) {
        this(System.currentTimeMillis(), aVar);
        Map map = c.f36703a;
    }

    public BaseDateTime(long j) {
        this(j, ISOChronology.getInstance());
    }

    public BaseDateTime(long j, DateTimeZone dateTimeZone) {
        this(j, ISOChronology.getInstance(dateTimeZone));
    }

    public BaseDateTime(int i3, int i10, int i11, int i12, int i13, int i14, int i15) {
        this(i3, i10, i11, i12, i13, i14, i15, ISOChronology.getInstance());
    }

    public BaseDateTime(int i3, int i10, int i11, int i12, int i13, int i14, int i15, DateTimeZone dateTimeZone) {
        this(i3, i10, i11, i12, i13, i14, i15, ISOChronology.getInstance(dateTimeZone));
    }

    public long checkInstant(long j, org.joda.time.a aVar) {
        return j;
    }
}
