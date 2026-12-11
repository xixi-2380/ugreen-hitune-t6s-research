package org.joda.time;

import java.io.Serializable;
import java.util.Map;
import org.joda.convert.FromString;
import org.joda.time.chrono.ISOChronology;
import org.joda.time.format.C2163b;
import org.joda.time.format.v;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class Instant extends ye.c implements Serializable {
    private static final long serialVersionUID = 3299096530934209741L;
    private final long iMillis;

    public Instant() {
        Map map = c.f36703a;
        this.iMillis = System.currentTimeMillis();
    }

    public static Instant now() {
        return new Instant();
    }

    public static Instant parse(String str, C2163b c2163b) {
        return c2163b.a(str).toInstant();
    }

    @Override // org.joda.time.g
    public a getChronology() {
        return ISOChronology.getInstanceUTC();
    }

    @Override // org.joda.time.g
    public long getMillis() {
        return this.iMillis;
    }

    public Instant minus(long j) {
        return withDurationAdded(j, -1);
    }

    public Instant plus(long j) {
        return withDurationAdded(j, 1);
    }

    @Override // ye.c, org.joda.time.e
    public DateTime toDateTime() {
        return new DateTime(getMillis(), ISOChronology.getInstance());
    }

    @Override // ye.c
    @Deprecated
    public DateTime toDateTimeISO() {
        return toDateTime();
    }

    @Override // ye.c
    public MutableDateTime toMutableDateTime() {
        return new MutableDateTime(getMillis(), ISOChronology.getInstance());
    }

    @Override // ye.c
    @Deprecated
    public MutableDateTime toMutableDateTimeISO() {
        return toMutableDateTime();
    }

    public Instant withDurationAdded(long j, int i3) {
        return (j == 0 || i3 == 0) ? this : withMillis(getChronology().add(getMillis(), j, i3));
    }

    public Instant withMillis(long j) {
        return j == this.iMillis ? this : new Instant(j);
    }

    @FromString
    public static Instant parse(String str) {
        return parse(str, v.f36871e0);
    }

    public Instant minus(f fVar) {
        return withDurationAdded(fVar, -1);
    }

    public Instant plus(f fVar) {
        return withDurationAdded(fVar, 1);
    }

    public Instant withDurationAdded(f fVar, int i3) {
        return (fVar == null || i3 == 0) ? this : withDurationAdded(fVar.getMillis(), i3);
    }

    public Instant(long j) {
        this.iMillis = j;
    }

    public Instant(Object obj) {
        this.iMillis = U2.a.e().f(obj).f(obj, ISOChronology.getInstanceUTC());
    }

    @Override // ye.c, org.joda.time.g
    public Instant toInstant() {
        return this;
    }
}
