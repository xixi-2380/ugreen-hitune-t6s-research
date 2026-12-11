package org.joda.time.chrono;

import org.joda.time.DateTimeZone;
import org.joda.time.field.LenientDateTimeField;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class LenientChronology extends AssembledChronology {
    private static final long serialVersionUID = -3148237568046877177L;
    private transient org.joda.time.a iWithUTC;

    private LenientChronology(org.joda.time.a aVar) {
        super(aVar, null);
    }

    private final org.joda.time.b convertField(org.joda.time.b bVar) {
        return LenientDateTimeField.getInstance(bVar, getBase());
    }

    public static LenientChronology getInstance(org.joda.time.a aVar) {
        if (aVar != null) {
            return new LenientChronology(aVar);
        }
        throw new IllegalArgumentException("Must supply a chronology");
    }

    @Override // org.joda.time.chrono.AssembledChronology
    public void assemble(a aVar) {
        aVar.f36708E = convertField(aVar.f36708E);
        aVar.f36709F = convertField(aVar.f36709F);
        aVar.f36710G = convertField(aVar.f36710G);
        aVar.f36711H = convertField(aVar.f36711H);
        aVar.f36712I = convertField(aVar.f36712I);
        aVar.x = convertField(aVar.x);
        aVar.f36732y = convertField(aVar.f36732y);
        aVar.f36733z = convertField(aVar.f36733z);
        aVar.f36707D = convertField(aVar.f36707D);
        aVar.f36704A = convertField(aVar.f36704A);
        aVar.f36705B = convertField(aVar.f36705B);
        aVar.f36706C = convertField(aVar.f36706C);
        aVar.f36722m = convertField(aVar.f36722m);
        aVar.f36723n = convertField(aVar.f36723n);
        aVar.f36724o = convertField(aVar.f36724o);
        aVar.f36725p = convertField(aVar.f36725p);
        aVar.f36726q = convertField(aVar.f36726q);
        aVar.f36727r = convertField(aVar.f36727r);
        aVar.f36728s = convertField(aVar.f36728s);
        aVar.f36730u = convertField(aVar.f36730u);
        aVar.f36729t = convertField(aVar.f36729t);
        aVar.f36731v = convertField(aVar.f36731v);
        aVar.w = convertField(aVar.w);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof LenientChronology) {
            return getBase().equals(((LenientChronology) obj).getBase());
        }
        return false;
    }

    public int hashCode() {
        return (getBase().hashCode() * 7) + 236548278;
    }

    @Override // org.joda.time.chrono.BaseChronology, org.joda.time.a
    public String toString() {
        return "LenientChronology[" + getBase().toString() + ']';
    }

    @Override // org.joda.time.chrono.BaseChronology, org.joda.time.a
    public org.joda.time.a withUTC() {
        if (this.iWithUTC == null) {
            if (getZone() == DateTimeZone.UTC) {
                this.iWithUTC = this;
            } else {
                this.iWithUTC = getInstance(getBase().withUTC());
            }
        }
        return this.iWithUTC;
    }

    @Override // org.joda.time.chrono.BaseChronology, org.joda.time.a
    public org.joda.time.a withZone(DateTimeZone dateTimeZone) {
        if (dateTimeZone == null) {
            dateTimeZone = DateTimeZone.getDefault();
        }
        if (dateTimeZone == DateTimeZone.UTC) {
            return withUTC();
        }
        return dateTimeZone == getZone() ? this : getInstance(getBase().withZone(dateTimeZone));
    }
}
