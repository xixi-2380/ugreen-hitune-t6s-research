package org.joda.time.format;

import java.util.ArrayList;
import java.util.Locale;
import org.joda.time.DateTimeZone;

/* JADX INFO: renamed from: org.joda.time.format.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class C2165d implements t, p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final t[] f36801a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p[] f36802b;
    public final int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f36803d;

    public C2165d(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        int size = arrayList.size();
        for (int i3 = 0; i3 < size; i3 += 2) {
            Object obj = arrayList.get(i3);
            if (obj instanceof C2165d) {
                t[] tVarArr = ((C2165d) obj).f36801a;
                if (tVarArr != null) {
                    for (t tVar : tVarArr) {
                        arrayList2.add(tVar);
                    }
                }
            } else {
                arrayList2.add(obj);
            }
            Object obj2 = arrayList.get(i3 + 1);
            if (obj2 instanceof C2165d) {
                p[] pVarArr = ((C2165d) obj2).f36802b;
                if (pVarArr != null) {
                    for (p pVar : pVarArr) {
                        arrayList3.add(pVar);
                    }
                }
            } else {
                arrayList3.add(obj2);
            }
        }
        if (arrayList2.contains(null) || arrayList2.isEmpty()) {
            this.f36801a = null;
            this.c = 0;
        } else {
            int size2 = arrayList2.size();
            this.f36801a = new t[size2];
            int iEstimatePrintedLength = 0;
            for (int i10 = 0; i10 < size2; i10++) {
                t tVar2 = (t) arrayList2.get(i10);
                iEstimatePrintedLength += tVar2.estimatePrintedLength();
                this.f36801a[i10] = tVar2;
            }
            this.c = iEstimatePrintedLength;
        }
        if (arrayList3.contains(null) || arrayList3.isEmpty()) {
            this.f36802b = null;
            this.f36803d = 0;
            return;
        }
        int size3 = arrayList3.size();
        this.f36802b = new p[size3];
        int iEstimateParsedLength = 0;
        for (int i11 = 0; i11 < size3; i11++) {
            p pVar2 = (p) arrayList3.get(i11);
            iEstimateParsedLength += pVar2.estimateParsedLength();
            this.f36802b[i11] = pVar2;
        }
        this.f36803d = iEstimateParsedLength;
    }

    @Override // org.joda.time.format.p
    public final int estimateParsedLength() {
        return this.f36803d;
    }

    @Override // org.joda.time.format.t
    public final int estimatePrintedLength() {
        return this.c;
    }

    @Override // org.joda.time.format.p
    public final int parseInto(s sVar, String str, int i3) {
        p[] pVarArr = this.f36802b;
        if (pVarArr == null) {
            throw new UnsupportedOperationException();
        }
        int length = pVarArr.length;
        for (int i10 = 0; i10 < length && i3 >= 0; i10++) {
            i3 = pVarArr[i10].parseInto(sVar, str, i3);
        }
        return i3;
    }

    @Override // org.joda.time.format.t
    public final void printTo(StringBuffer stringBuffer, long j, org.joda.time.a aVar, int i3, DateTimeZone dateTimeZone, Locale locale) {
        t[] tVarArr = this.f36801a;
        if (tVarArr == null) {
            throw new UnsupportedOperationException();
        }
        Locale locale2 = locale == null ? Locale.getDefault() : locale;
        for (t tVar : tVarArr) {
            tVar.printTo(stringBuffer, j, aVar, i3, dateTimeZone, locale2);
        }
    }

    @Override // org.joda.time.format.t
    public final void printTo(StringBuffer stringBuffer, org.joda.time.i iVar, Locale locale) {
        t[] tVarArr = this.f36801a;
        if (tVarArr != null) {
            if (locale == null) {
                locale = Locale.getDefault();
            }
            for (t tVar : tVarArr) {
                tVar.printTo(stringBuffer, iVar, locale);
            }
            return;
        }
        throw new UnsupportedOperationException();
    }
}
