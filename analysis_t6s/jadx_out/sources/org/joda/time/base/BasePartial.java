package org.joda.time.base;

import java.io.Serializable;
import java.util.Locale;
import java.util.Map;
import org.joda.time.a;
import org.joda.time.c;
import org.joda.time.chrono.ISOChronology;
import org.joda.time.format.AbstractC2162a;
import org.joda.time.format.C2163b;
import ye.e;
import ze.i;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class BasePartial extends e implements Serializable {
    private static final long serialVersionUID = 2353678632973660L;
    private final a iChronology;
    private final int[] iValues;

    public BasePartial(long j, a aVar) {
        Map map = c.f36703a;
        aVar = aVar == null ? ISOChronology.getInstance() : aVar;
        this.iChronology = aVar.withUTC();
        this.iValues = aVar.get(this, j);
    }

    @Override // org.joda.time.i
    public a getChronology() {
        return this.iChronology;
    }

    @Override // org.joda.time.i
    public int getValue(int i3) {
        return this.iValues[i3];
    }

    @Override // ye.e
    public int[] getValues() {
        return (int[]) this.iValues.clone();
    }

    public void setValue(int i3, int i10) {
        int[] iArr = getField(i3).set(this, i3, this.iValues, i10);
        int[] iArr2 = this.iValues;
        System.arraycopy(iArr, 0, iArr2, 0, iArr2.length);
    }

    public void setValues(int[] iArr) {
        getChronology().validate(this, iArr);
        int[] iArr2 = this.iValues;
        System.arraycopy(iArr, 0, iArr2, 0, iArr2.length);
    }

    @Override // org.joda.time.i
    public abstract /* synthetic */ int size();

    public String toString(String str) {
        return str == null ? toString() : AbstractC2162a.a(str).d(this);
    }

    public String toString(String str, Locale locale) throws IllegalArgumentException {
        if (str == null) {
            return toString();
        }
        return AbstractC2162a.a(str).i(locale).d(this);
    }

    public BasePartial(Object obj, a aVar) {
        i iVarG = U2.a.e().g(obj);
        a aVarA = iVarG.a(obj, aVar);
        Map map = c.f36703a;
        aVarA = aVarA == null ? ISOChronology.getInstance() : aVarA;
        this.iChronology = aVarA.withUTC();
        this.iValues = iVarG.j(this, obj, aVarA);
    }

    public BasePartial(Object obj, a aVar, C2163b c2163b) {
        i iVarG = U2.a.e().g(obj);
        a aVarA = iVarG.a(obj, aVar);
        Map map = c.f36703a;
        aVarA = aVarA == null ? ISOChronology.getInstance() : aVarA;
        this.iChronology = aVarA.withUTC();
        this.iValues = iVarG.g(this, obj, aVarA, c2163b);
    }

    public BasePartial(BasePartial basePartial, a aVar) {
        this.iChronology = aVar.withUTC();
        this.iValues = basePartial.iValues;
    }

    public BasePartial(BasePartial basePartial, int[] iArr) {
        this.iChronology = basePartial.iChronology;
        this.iValues = iArr;
    }

    public BasePartial(int[] iArr, a aVar) {
        Map map = c.f36703a;
        aVar = aVar == null ? ISOChronology.getInstance() : aVar;
        this.iChronology = aVar.withUTC();
        aVar.validate(this, iArr);
        this.iValues = iArr;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BasePartial() {
        this(System.currentTimeMillis(), (a) null);
        Map map = c.f36703a;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BasePartial(a aVar) {
        this(System.currentTimeMillis(), aVar);
        Map map = c.f36703a;
    }

    public BasePartial(long j) {
        this(j, (a) null);
    }
}
