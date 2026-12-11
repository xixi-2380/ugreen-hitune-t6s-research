package org.joda.time.format;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class g implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p[] f36806a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f36807b;

    public g(p[] pVarArr) {
        int iEstimateParsedLength;
        this.f36806a = pVarArr;
        int length = pVarArr.length;
        int i3 = 0;
        while (true) {
            length--;
            if (length < 0) {
                this.f36807b = i3;
                return;
            }
            p pVar = pVarArr[length];
            if (pVar != null && (iEstimateParsedLength = pVar.estimateParsedLength()) > i3) {
                i3 = iEstimateParsedLength;
            }
        }
    }

    @Override // org.joda.time.format.p
    public final int estimateParsedLength() {
        return this.f36807b;
    }

    @Override // org.joda.time.format.p
    public final int parseInto(s sVar, String str, int i3) {
        int i10;
        int i11;
        p[] pVarArr = this.f36806a;
        int length = pVarArr.length;
        if (sVar.f36835i == null) {
            sVar.f36835i = new r(sVar);
        }
        r rVar = sVar.f36835i;
        boolean z10 = false;
        r rVar2 = null;
        int i12 = i3;
        int i13 = i12;
        for (int i14 = 0; i14 < length; i14++) {
            p pVar = pVarArr[i14];
            if (pVar == null) {
                if (i12 > i3) {
                    z10 = true;
                    break;
                }
                return i3;
            }
            int into = pVar.parseInto(sVar, str, i3);
            if (into >= i3) {
                if (into <= i12) {
                    continue;
                } else {
                    if (into >= str.length() || (i11 = i14 + 1) >= length || pVarArr[i11] == null) {
                        return into;
                    }
                    if (sVar.f36835i == null) {
                        sVar.f36835i = new r(sVar);
                    }
                    rVar2 = sVar.f36835i;
                    i12 = into;
                }
            } else if (into < 0 && (i10 = ~into) > i13) {
                i13 = i10;
            }
            sVar.c(rVar);
        }
        if (i12 <= i3 && (i12 != i3 || !z10)) {
            return ~i13;
        }
        if (rVar2 != null) {
            sVar.c(rVar2);
        }
        return i12;
    }
}
