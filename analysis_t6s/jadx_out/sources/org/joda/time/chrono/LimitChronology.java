package org.joda.time.chrono;

import java.util.HashMap;
import org.joda.time.DateTime;
import org.joda.time.DateTimeZone;
import org.joda.time.MutableDateTime;
import org.joda.time.field.DecoratedDurationField;
import org.joda.time.format.C2163b;
import org.joda.time.format.v;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class LimitChronology extends AssembledChronology {
    private static final long serialVersionUID = 7670866536893052522L;
    final DateTime iLowerLimit;
    final DateTime iUpperLimit;
    private transient LimitChronology iWithUTC;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public class LimitException extends IllegalArgumentException {
        private static final long serialVersionUID = -5924689995607498581L;
        private final boolean iIsLow;

        public LimitException(String str, boolean z10) {
            super(str);
            this.iIsLow = z10;
        }

        @Override // java.lang.Throwable
        public String getMessage() {
            StringBuffer stringBuffer = new StringBuffer(85);
            stringBuffer.append("The");
            String message = super.getMessage();
            if (message != null) {
                stringBuffer.append(' ');
                stringBuffer.append(message);
            }
            stringBuffer.append(" instant is ");
            C2163b c2163bH = v.f36842E.h(LimitChronology.this.getBase());
            if (this.iIsLow) {
                stringBuffer.append("below the supported minimum of ");
                c2163bH.f(stringBuffer, LimitChronology.this.getLowerLimit().getMillis(), null);
            } else {
                stringBuffer.append("above the supported maximum of ");
                c2163bH.f(stringBuffer, LimitChronology.this.getUpperLimit().getMillis(), null);
            }
            stringBuffer.append(" (");
            stringBuffer.append(LimitChronology.this.getBase());
            stringBuffer.append(')');
            return stringBuffer.toString();
        }

        @Override // java.lang.Throwable
        public String toString() {
            return "IllegalArgumentException: " + getMessage();
        }
    }

    private LimitChronology(org.joda.time.a aVar, DateTime dateTime, DateTime dateTime2) {
        super(aVar, null);
        this.iLowerLimit = dateTime;
        this.iUpperLimit = dateTime2;
    }

    private org.joda.time.d convertField(org.joda.time.d dVar, HashMap<Object, Object> map) {
        if (dVar == null || !dVar.isSupported()) {
            return dVar;
        }
        if (map.containsKey(dVar)) {
            return (org.joda.time.d) map.get(dVar);
        }
        LimitDurationField limitDurationField = new LimitDurationField(dVar);
        map.put(dVar, limitDurationField);
        return limitDurationField;
    }

    public static LimitChronology getInstance(org.joda.time.a aVar, org.joda.time.e eVar, org.joda.time.e eVar2) {
        if (aVar == null) {
            throw new IllegalArgumentException("Must supply a chronology");
        }
        DateTime dateTime = eVar == null ? null : eVar.toDateTime();
        DateTime dateTime2 = eVar2 != null ? eVar2.toDateTime() : null;
        if (dateTime == null || dateTime2 == null || dateTime.isBefore(dateTime2)) {
            return new LimitChronology(aVar, dateTime, dateTime2);
        }
        throw new IllegalArgumentException("The lower limit must be come before than the upper limit");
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

    public void checkLimits(long j, String str) {
        DateTime dateTime = this.iLowerLimit;
        if (dateTime != null && j < dateTime.getMillis()) {
            throw new LimitException(str, true);
        }
        DateTime dateTime2 = this.iUpperLimit;
        if (dateTime2 != null && j >= dateTime2.getMillis()) {
            throw new LimitException(str, false);
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LimitChronology)) {
            return false;
        }
        LimitChronology limitChronology = (LimitChronology) obj;
        return getBase().equals(limitChronology.getBase()) && com.bumptech.glide.e.s(getLowerLimit(), limitChronology.getLowerLimit()) && com.bumptech.glide.e.s(getUpperLimit(), limitChronology.getUpperLimit());
    }

    @Override // org.joda.time.chrono.AssembledChronology, org.joda.time.chrono.BaseChronology, org.joda.time.a
    public long getDateTimeMillis(int i3, int i10, int i11, int i12) throws IllegalArgumentException {
        long dateTimeMillis = getBase().getDateTimeMillis(i3, i10, i11, i12);
        checkLimits(dateTimeMillis, "resulting");
        return dateTimeMillis;
    }

    public DateTime getLowerLimit() {
        return this.iLowerLimit;
    }

    public DateTime getUpperLimit() {
        return this.iUpperLimit;
    }

    public int hashCode() {
        return (getBase().hashCode() * 7) + (getLowerLimit() != null ? getLowerLimit().hashCode() : 0) + 317351877 + (getUpperLimit() != null ? getUpperLimit().hashCode() : 0);
    }

    @Override // org.joda.time.chrono.BaseChronology, org.joda.time.a
    public String toString() {
        StringBuilder sb2 = new StringBuilder("LimitChronology[");
        sb2.append(getBase().toString());
        sb2.append(", ");
        sb2.append(getLowerLimit() == null ? "NoLimit" : getLowerLimit().toString());
        sb2.append(", ");
        return androidx.compose.foundation.text.o.t(sb2, getUpperLimit() != null ? getUpperLimit().toString() : "NoLimit", ']');
    }

    @Override // org.joda.time.chrono.BaseChronology, org.joda.time.a
    public org.joda.time.a withUTC() {
        return withZone(DateTimeZone.UTC);
    }

    @Override // org.joda.time.chrono.BaseChronology, org.joda.time.a
    public org.joda.time.a withZone(DateTimeZone dateTimeZone) {
        LimitChronology limitChronology;
        if (dateTimeZone == null) {
            dateTimeZone = DateTimeZone.getDefault();
        }
        if (dateTimeZone == getZone()) {
            return this;
        }
        DateTimeZone dateTimeZone2 = DateTimeZone.UTC;
        if (dateTimeZone == dateTimeZone2 && (limitChronology = this.iWithUTC) != null) {
            return limitChronology;
        }
        DateTime dateTime = this.iLowerLimit;
        if (dateTime != null) {
            MutableDateTime mutableDateTime = dateTime.toMutableDateTime();
            mutableDateTime.setZoneRetainFields(dateTimeZone);
            dateTime = mutableDateTime.toDateTime();
        }
        DateTime dateTime2 = this.iUpperLimit;
        if (dateTime2 != null) {
            MutableDateTime mutableDateTime2 = dateTime2.toMutableDateTime();
            mutableDateTime2.setZoneRetainFields(dateTimeZone);
            dateTime2 = mutableDateTime2.toDateTime();
        }
        LimitChronology limitChronology2 = getInstance(getBase().withZone(dateTimeZone), dateTime, dateTime2);
        if (dateTimeZone == dateTimeZone2) {
            this.iWithUTC = limitChronology2;
        }
        return limitChronology2;
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public class LimitDurationField extends DecoratedDurationField {
        private static final long serialVersionUID = 8049297699408782284L;

        public LimitDurationField(org.joda.time.d dVar) {
            super(dVar, dVar.getType());
        }

        @Override // org.joda.time.field.DecoratedDurationField, org.joda.time.d
        public long add(long j, int i3) {
            LimitChronology.this.checkLimits(j, null);
            long jAdd = getWrappedField().add(j, i3);
            LimitChronology.this.checkLimits(jAdd, "resulting");
            return jAdd;
        }

        @Override // org.joda.time.field.BaseDurationField, org.joda.time.d
        public int getDifference(long j, long j2) {
            LimitChronology.this.checkLimits(j, "minuend");
            LimitChronology.this.checkLimits(j2, "subtrahend");
            return getWrappedField().getDifference(j, j2);
        }

        @Override // org.joda.time.field.DecoratedDurationField, org.joda.time.d
        public long getDifferenceAsLong(long j, long j2) {
            LimitChronology.this.checkLimits(j, "minuend");
            LimitChronology.this.checkLimits(j2, "subtrahend");
            return getWrappedField().getDifferenceAsLong(j, j2);
        }

        @Override // org.joda.time.field.DecoratedDurationField, org.joda.time.d
        public long getMillis(int i3, long j) {
            LimitChronology.this.checkLimits(j, null);
            return getWrappedField().getMillis(i3, j);
        }

        @Override // org.joda.time.field.BaseDurationField, org.joda.time.d
        public int getValue(long j, long j2) {
            LimitChronology.this.checkLimits(j2, null);
            return getWrappedField().getValue(j, j2);
        }

        @Override // org.joda.time.field.DecoratedDurationField, org.joda.time.d
        public long getValueAsLong(long j, long j2) {
            LimitChronology.this.checkLimits(j2, null);
            return getWrappedField().getValueAsLong(j, j2);
        }

        @Override // org.joda.time.field.DecoratedDurationField, org.joda.time.d
        public long getMillis(long j, long j2) {
            LimitChronology.this.checkLimits(j2, null);
            return getWrappedField().getMillis(j, j2);
        }

        @Override // org.joda.time.field.DecoratedDurationField, org.joda.time.d
        public long add(long j, long j2) {
            LimitChronology.this.checkLimits(j, null);
            long jAdd = getWrappedField().add(j, j2);
            LimitChronology.this.checkLimits(jAdd, "resulting");
            return jAdd;
        }
    }

    @Override // org.joda.time.chrono.AssembledChronology, org.joda.time.chrono.BaseChronology, org.joda.time.a
    public long getDateTimeMillis(int i3, int i10, int i11, int i12, int i13, int i14, int i15) throws IllegalArgumentException {
        long dateTimeMillis = getBase().getDateTimeMillis(i3, i10, i11, i12, i13, i14, i15);
        checkLimits(dateTimeMillis, "resulting");
        return dateTimeMillis;
    }

    @Override // org.joda.time.chrono.AssembledChronology, org.joda.time.chrono.BaseChronology, org.joda.time.a
    public long getDateTimeMillis(long j, int i3, int i10, int i11, int i12) throws IllegalArgumentException {
        checkLimits(j, null);
        long dateTimeMillis = getBase().getDateTimeMillis(j, i3, i10, i11, i12);
        checkLimits(dateTimeMillis, "resulting");
        return dateTimeMillis;
    }

    private org.joda.time.b convertField(org.joda.time.b bVar, HashMap<Object, Object> map) {
        if (bVar == null || !bVar.isSupported()) {
            return bVar;
        }
        if (map.containsKey(bVar)) {
            return (org.joda.time.b) map.get(bVar);
        }
        n nVar = new n(this, bVar, convertField(bVar.getDurationField(), map), convertField(bVar.getRangeDurationField(), map), convertField(bVar.getLeapDurationField(), map));
        map.put(bVar, nVar);
        return nVar;
    }
}
