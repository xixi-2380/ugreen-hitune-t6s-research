package org.joda.time.chrono;

import java.util.HashMap;
import org.joda.time.DateTimeZone;
import org.joda.time.IllegalInstantException;
import org.joda.time.field.BaseDurationField;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class ZonedChronology extends AssembledChronology {
    private static final long serialVersionUID = -1079258847191166848L;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class ZonedDurationField extends BaseDurationField {
        private static final long serialVersionUID = -485345310999208286L;
        final org.joda.time.d iField;
        final boolean iTimeField;
        final DateTimeZone iZone;

        public ZonedDurationField(org.joda.time.d dVar, DateTimeZone dateTimeZone) {
            super(dVar.getType());
            if (!dVar.isSupported()) {
                throw new IllegalArgumentException();
            }
            this.iField = dVar;
            this.iTimeField = ZonedChronology.useTimeArithmetic(dVar);
            this.iZone = dateTimeZone;
        }

        private long addOffset(long j) {
            return this.iZone.convertUTCToLocal(j);
        }

        private int getOffsetFromLocalToSubtract(long j) {
            int offsetFromLocal = this.iZone.getOffsetFromLocal(j);
            long j2 = offsetFromLocal;
            if (((j - j2) ^ j) >= 0 || (j ^ j2) >= 0) {
                return offsetFromLocal;
            }
            throw new ArithmeticException("Subtracting time zone offset caused overflow");
        }

        private int getOffsetToAdd(long j) {
            int offset = this.iZone.getOffset(j);
            long j2 = offset;
            if (((j + j2) ^ j) >= 0 || (j ^ j2) < 0) {
                return offset;
            }
            throw new ArithmeticException("Adding time zone offset caused overflow");
        }

        @Override // org.joda.time.d
        public long add(long j, int i3) {
            int offsetToAdd = getOffsetToAdd(j);
            long jAdd = this.iField.add(j + ((long) offsetToAdd), i3);
            if (!this.iTimeField) {
                offsetToAdd = getOffsetFromLocalToSubtract(jAdd);
            }
            return jAdd - ((long) offsetToAdd);
        }

        @Override // org.joda.time.field.BaseDurationField, org.joda.time.d
        public int getDifference(long j, long j2) {
            int offsetToAdd = getOffsetToAdd(j2);
            return this.iField.getDifference(j + ((long) (this.iTimeField ? offsetToAdd : getOffsetToAdd(j))), j2 + ((long) offsetToAdd));
        }

        @Override // org.joda.time.d
        public long getDifferenceAsLong(long j, long j2) {
            int offsetToAdd = getOffsetToAdd(j2);
            return this.iField.getDifferenceAsLong(j + ((long) (this.iTimeField ? offsetToAdd : getOffsetToAdd(j))), j2 + ((long) offsetToAdd));
        }

        @Override // org.joda.time.d
        public long getMillis(int i3, long j) {
            return this.iField.getMillis(i3, addOffset(j));
        }

        @Override // org.joda.time.d
        public long getUnitMillis() {
            return this.iField.getUnitMillis();
        }

        @Override // org.joda.time.field.BaseDurationField, org.joda.time.d
        public int getValue(long j, long j2) {
            return this.iField.getValue(j, addOffset(j2));
        }

        @Override // org.joda.time.d
        public long getValueAsLong(long j, long j2) {
            return this.iField.getValueAsLong(j, addOffset(j2));
        }

        @Override // org.joda.time.d
        public boolean isPrecise() {
            if (this.iTimeField) {
                return this.iField.isPrecise();
            }
            return this.iField.isPrecise() && this.iZone.isFixed();
        }

        @Override // org.joda.time.d
        public long getMillis(long j, long j2) {
            return this.iField.getMillis(j, addOffset(j2));
        }

        @Override // org.joda.time.d
        public long add(long j, long j2) {
            int offsetToAdd = getOffsetToAdd(j);
            long jAdd = this.iField.add(j + ((long) offsetToAdd), j2);
            if (!this.iTimeField) {
                offsetToAdd = getOffsetFromLocalToSubtract(jAdd);
            }
            return jAdd - ((long) offsetToAdd);
        }
    }

    private ZonedChronology(org.joda.time.a aVar, DateTimeZone dateTimeZone) {
        super(aVar, dateTimeZone);
    }

    private org.joda.time.d convertField(org.joda.time.d dVar, HashMap<Object, Object> map) {
        if (dVar == null || !dVar.isSupported()) {
            return dVar;
        }
        if (map.containsKey(dVar)) {
            return (org.joda.time.d) map.get(dVar);
        }
        ZonedDurationField zonedDurationField = new ZonedDurationField(dVar, getZone());
        map.put(dVar, zonedDurationField);
        return zonedDurationField;
    }

    public static ZonedChronology getInstance(org.joda.time.a aVar, DateTimeZone dateTimeZone) {
        if (aVar == null) {
            throw new IllegalArgumentException("Must supply a chronology");
        }
        org.joda.time.a aVarWithUTC = aVar.withUTC();
        if (aVarWithUTC == null) {
            throw new IllegalArgumentException("UTC chronology must not be null");
        }
        if (dateTimeZone != null) {
            return new ZonedChronology(aVarWithUTC, dateTimeZone);
        }
        throw new IllegalArgumentException("DateTimeZone must not be null");
    }

    private long localToUTC(long j) {
        DateTimeZone zone = getZone();
        int offsetFromLocal = zone.getOffsetFromLocal(j);
        long j2 = j - ((long) offsetFromLocal);
        if (offsetFromLocal == zone.getOffset(j2)) {
            return j2;
        }
        throw new IllegalInstantException(j2, zone.getID());
    }

    public static boolean useTimeArithmetic(org.joda.time.d dVar) {
        return dVar != null && dVar.getUnitMillis() < 43200000;
    }

    @Override // org.joda.time.chrono.AssembledChronology
    public void assemble(a aVar) {
        HashMap<Object, Object> map = new HashMap<>();
        aVar.f36721l = convertField(aVar.f36721l, map);
        aVar.k = convertField(aVar.k, map);
        aVar.j = convertField(aVar.j, map);
        aVar.f36720i = convertField(aVar.f36720i, map);
        aVar.f36719h = convertField(aVar.f36719h, map);
        aVar.f36718g = convertField(aVar.f36718g, map);
        aVar.f36717f = convertField(aVar.f36717f, map);
        aVar.f36716e = convertField(aVar.f36716e, map);
        aVar.f36715d = convertField(aVar.f36715d, map);
        aVar.c = convertField(aVar.c, map);
        aVar.f36714b = convertField(aVar.f36714b, map);
        aVar.f36713a = convertField(aVar.f36713a, map);
        aVar.f36708E = convertField(aVar.f36708E, map);
        aVar.f36709F = convertField(aVar.f36709F, map);
        aVar.f36710G = convertField(aVar.f36710G, map);
        aVar.f36711H = convertField(aVar.f36711H, map);
        aVar.f36712I = convertField(aVar.f36712I, map);
        aVar.x = convertField(aVar.x, map);
        aVar.f36732y = convertField(aVar.f36732y, map);
        aVar.f36733z = convertField(aVar.f36733z, map);
        aVar.f36707D = convertField(aVar.f36707D, map);
        aVar.f36704A = convertField(aVar.f36704A, map);
        aVar.f36705B = convertField(aVar.f36705B, map);
        aVar.f36706C = convertField(aVar.f36706C, map);
        aVar.f36722m = convertField(aVar.f36722m, map);
        aVar.f36723n = convertField(aVar.f36723n, map);
        aVar.f36724o = convertField(aVar.f36724o, map);
        aVar.f36725p = convertField(aVar.f36725p, map);
        aVar.f36726q = convertField(aVar.f36726q, map);
        aVar.f36727r = convertField(aVar.f36727r, map);
        aVar.f36728s = convertField(aVar.f36728s, map);
        aVar.f36730u = convertField(aVar.f36730u, map);
        aVar.f36729t = convertField(aVar.f36729t, map);
        aVar.f36731v = convertField(aVar.f36731v, map);
        aVar.w = convertField(aVar.w, map);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ZonedChronology)) {
            return false;
        }
        ZonedChronology zonedChronology = (ZonedChronology) obj;
        return getBase().equals(zonedChronology.getBase()) && getZone().equals(zonedChronology.getZone());
    }

    @Override // org.joda.time.chrono.AssembledChronology, org.joda.time.chrono.BaseChronology, org.joda.time.a
    public long getDateTimeMillis(int i3, int i10, int i11, int i12) throws IllegalArgumentException {
        return localToUTC(getBase().getDateTimeMillis(i3, i10, i11, i12));
    }

    @Override // org.joda.time.chrono.AssembledChronology, org.joda.time.chrono.BaseChronology, org.joda.time.a
    public DateTimeZone getZone() {
        return (DateTimeZone) getParam();
    }

    public int hashCode() {
        return (getBase().hashCode() * 7) + (getZone().hashCode() * 11) + 326565;
    }

    @Override // org.joda.time.chrono.BaseChronology, org.joda.time.a
    public String toString() {
        return "ZonedChronology[" + getBase() + ", " + getZone().getID() + ']';
    }

    @Override // org.joda.time.chrono.BaseChronology, org.joda.time.a
    public org.joda.time.a withUTC() {
        return getBase();
    }

    @Override // org.joda.time.chrono.BaseChronology, org.joda.time.a
    public org.joda.time.a withZone(DateTimeZone dateTimeZone) {
        if (dateTimeZone == null) {
            dateTimeZone = DateTimeZone.getDefault();
        }
        if (dateTimeZone == getParam()) {
            return this;
        }
        return dateTimeZone == DateTimeZone.UTC ? getBase() : new ZonedChronology(getBase(), dateTimeZone);
    }

    @Override // org.joda.time.chrono.AssembledChronology, org.joda.time.chrono.BaseChronology, org.joda.time.a
    public long getDateTimeMillis(int i3, int i10, int i11, int i12, int i13, int i14, int i15) throws IllegalArgumentException {
        return localToUTC(getBase().getDateTimeMillis(i3, i10, i11, i12, i13, i14, i15));
    }

    @Override // org.joda.time.chrono.AssembledChronology, org.joda.time.chrono.BaseChronology, org.joda.time.a
    public long getDateTimeMillis(long j, int i3, int i10, int i11, int i12) throws IllegalArgumentException {
        return localToUTC(getBase().getDateTimeMillis(((long) getZone().getOffset(j)) + j, i3, i10, i11, i12));
    }

    private org.joda.time.b convertField(org.joda.time.b bVar, HashMap<Object, Object> map) {
        if (bVar == null || !bVar.isSupported()) {
            return bVar;
        }
        if (map.containsKey(bVar)) {
            return (org.joda.time.b) map.get(bVar);
        }
        o oVar = new o(bVar, getZone(), convertField(bVar.getDurationField(), map), convertField(bVar.getRangeDurationField(), map), convertField(bVar.getLeapDurationField(), map));
        map.put(bVar, oVar);
        return oVar;
    }
}
