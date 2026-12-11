package org.joda.time.chrono;

import java.util.HashMap;
import java.util.Map;
import org.joda.time.DateTime;
import org.joda.time.DateTimeFieldType;
import org.joda.time.DateTimeZone;
import org.joda.time.field.DelegatedDateTimeField;
import org.joda.time.field.SkipUndoDateTimeField;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class BuddhistChronology extends AssembledChronology {
    public static final int BE = 1;
    private static final int BUDDHIST_OFFSET = 543;
    private static final long serialVersionUID = -3474595157769370126L;
    private static final org.joda.time.b ERA_FIELD = new i("BE");
    private static final Map<DateTimeZone, BuddhistChronology> cCache = new HashMap();
    private static final BuddhistChronology INSTANCE_UTC = getInstance(DateTimeZone.UTC);

    private BuddhistChronology(org.joda.time.a aVar, Object obj) {
        super(aVar, obj);
    }

    public static BuddhistChronology getInstance() {
        return getInstance(DateTimeZone.getDefault());
    }

    public static BuddhistChronology getInstanceUTC() {
        return INSTANCE_UTC;
    }

    private Object readResolve() {
        org.joda.time.a base = getBase();
        return base == null ? getInstanceUTC() : getInstance(base.getZone());
    }

    @Override // org.joda.time.chrono.AssembledChronology
    public void assemble(a aVar) {
        if (getParam() == null) {
            org.joda.time.field.f fVar = new org.joda.time.field.f(new SkipUndoDateTimeField(this, aVar.f36708E), BUDDHIST_OFFSET);
            aVar.f36708E = fVar;
            aVar.f36709F = new DelegatedDateTimeField(fVar, DateTimeFieldType.yearOfEra());
            aVar.f36705B = new org.joda.time.field.f(new SkipUndoDateTimeField(this, aVar.f36705B), BUDDHIST_OFFSET);
            org.joda.time.field.f fVar2 = new org.joda.time.field.f(aVar.f36709F, 99);
            DateTimeFieldType dateTimeFieldTypeCenturyOfEra = DateTimeFieldType.centuryOfEra();
            org.joda.time.field.d dVar = new org.joda.time.field.d(fVar2, dateTimeFieldTypeCenturyOfEra);
            aVar.f36711H = dVar;
            aVar.f36710G = new org.joda.time.field.f(new org.joda.time.field.i(dVar, dateTimeFieldTypeCenturyOfEra), DateTimeFieldType.yearOfCentury(), 1);
            aVar.f36706C = new org.joda.time.field.f(new org.joda.time.field.i(aVar.f36705B, DateTimeFieldType.weekyearOfCentury()), DateTimeFieldType.weekyearOfCentury(), 1);
            aVar.f36712I = ERA_FIELD;
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof BuddhistChronology) {
            return getZone().equals(((BuddhistChronology) obj).getZone());
        }
        return false;
    }

    public int hashCode() {
        return getZone().hashCode() + 499287079;
    }

    @Override // org.joda.time.chrono.BaseChronology, org.joda.time.a
    public String toString() {
        DateTimeZone zone = getZone();
        if (zone == null) {
            return "BuddhistChronology";
        }
        return "BuddhistChronology[" + zone.getID() + ']';
    }

    @Override // org.joda.time.chrono.BaseChronology, org.joda.time.a
    public org.joda.time.a withUTC() {
        return INSTANCE_UTC;
    }

    @Override // org.joda.time.chrono.BaseChronology, org.joda.time.a
    public org.joda.time.a withZone(DateTimeZone dateTimeZone) {
        if (dateTimeZone == null) {
            dateTimeZone = DateTimeZone.getDefault();
        }
        return dateTimeZone == getZone() ? this : getInstance(dateTimeZone);
    }

    public static synchronized BuddhistChronology getInstance(DateTimeZone dateTimeZone) {
        BuddhistChronology buddhistChronology;
        if (dateTimeZone == null) {
            try {
                dateTimeZone = DateTimeZone.getDefault();
            } catch (Throwable th) {
                throw th;
            }
        }
        Map<DateTimeZone, BuddhistChronology> map = cCache;
        synchronized (map) {
            try {
                buddhistChronology = map.get(dateTimeZone);
                if (buddhistChronology == null) {
                    BuddhistChronology buddhistChronology2 = new BuddhistChronology(GJChronology.getInstance(dateTimeZone, null), null);
                    BuddhistChronology buddhistChronology3 = new BuddhistChronology(LimitChronology.getInstance(buddhistChronology2, new DateTime(1, 1, 1, 0, 0, 0, 0, buddhistChronology2), null), "");
                    map.put(dateTimeZone, buddhistChronology3);
                    buddhistChronology = buddhistChronology3;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return buddhistChronology;
    }
}
