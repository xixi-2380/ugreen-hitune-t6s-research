package org.joda.time.format;

import org.joda.time.MutablePeriod;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class C implements F, E {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String[] f36788a = {"T"};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f36789b = true;
    public final F c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public volatile F f36790d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final E f36791e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public volatile E f36792f;

    public C(F f10, E e10) {
        this.c = f10;
        this.f36791e = e10;
    }

    @Override // org.joda.time.format.F
    public final void a(StringBuffer stringBuffer, ye.f fVar) {
        F f10 = this.c;
        F f11 = this.f36790d;
        f10.a(stringBuffer, fVar);
        if (this.f36789b && f11.c(fVar, 1) > 0) {
            stringBuffer.append("T");
        }
        f11.a(stringBuffer, fVar);
    }

    @Override // org.joda.time.format.F
    public final int b(ye.f fVar) {
        F f10 = this.c;
        F f11 = this.f36790d;
        int iB = f11.b(fVar) + f10.b(fVar);
        return (!this.f36789b || f11.c(fVar, 1) <= 0) ? iB : 1 + iB;
    }

    @Override // org.joda.time.format.F
    public final int c(ye.f fVar, int i3) {
        int iC = this.c.c(fVar, i3);
        return iC < i3 ? this.f36790d.c(fVar, i3) + iC : iC;
    }

    @Override // org.joda.time.format.E
    public final int d(MutablePeriod mutablePeriod, String str, int i3) {
        String str2;
        int i10;
        int iD = this.f36791e.d(mutablePeriod, str, i3);
        if (iD < 0) {
            return iD;
        }
        int length = 0;
        if (iD > i3) {
            String[] strArr = this.f36788a;
            int length2 = strArr.length;
            int i11 = 0;
            while (true) {
                if (i11 >= length2) {
                    str2 = str;
                    i10 = -1;
                } else {
                    String str3 = strArr[i11];
                    if (str3 == null || str3.length() == 0) {
                        str2 = str;
                    } else {
                        str2 = str;
                        if (!str2.regionMatches(true, iD, str3, 0, str3.length())) {
                            i11++;
                            str = str2;
                        }
                    }
                    length = str3 != null ? str3.length() : 0;
                    iD += length;
                    int i12 = length;
                    length = 1;
                    i10 = i12;
                }
            }
        } else {
            str2 = str;
            i10 = -1;
        }
        int iD2 = this.f36792f.d(mutablePeriod, str2, iD);
        if (iD2 < 0) {
            return iD2;
        }
        if (length == 0 || iD2 != iD || i10 <= 0) {
            return (iD2 <= iD || length != 0) ? iD2 : ~iD;
        }
        return ~iD;
    }
}
