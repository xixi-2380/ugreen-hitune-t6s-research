package org.joda.time.format;

import org.joda.time.DateTimeFieldType;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class h implements t, p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final DateTimeFieldType f36808a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f36809b;
    public final boolean c;

    public h(DateTimeFieldType dateTimeFieldType, int i3, boolean z10) {
        this.f36808a = dateTimeFieldType;
        this.f36809b = i3;
        this.c = z10;
    }

    @Override // org.joda.time.format.p
    public final int estimateParsedLength() {
        return this.f36809b;
    }

    public int parseInto(s sVar, String str, int i3) {
        int i10;
        int i11;
        char cCharAt;
        int iMin = Math.min(this.f36809b, str.length() - i3);
        int i12 = 0;
        boolean z10 = false;
        while (i12 < iMin) {
            int i13 = i3 + i12;
            char cCharAt2 = str.charAt(i13);
            if (i12 == 0 && ((cCharAt2 == '-' || cCharAt2 == '+') && this.c)) {
                z10 = cCharAt2 == '-';
                int i14 = i12 + 1;
                if (i14 >= iMin || (cCharAt = str.charAt(i13 + 1)) < '0' || cCharAt > '9') {
                    break;
                }
                if (z10) {
                    i12 = i14;
                } else {
                    i3++;
                }
                iMin = Math.min(iMin + 1, str.length() - i3);
            } else {
                if (cCharAt2 < '0' || cCharAt2 > '9') {
                    break;
                }
                i12++;
            }
        }
        if (i12 == 0) {
            return ~i3;
        }
        if (i12 >= 9) {
            i10 = i12 + i3;
            i11 = Integer.parseInt(str.substring(i3, i10));
        } else {
            int i15 = z10 ? i3 + 1 : i3;
            int i16 = i15 + 1;
            try {
                int iCharAt = str.charAt(i15) - '0';
                i10 = i12 + i3;
                while (i16 < i10) {
                    int iCharAt2 = (str.charAt(i16) + ((iCharAt << 3) + (iCharAt << 1))) - 48;
                    i16++;
                    iCharAt = iCharAt2;
                }
                i11 = z10 ? -iCharAt : iCharAt;
            } catch (StringIndexOutOfBoundsException unused) {
                return ~i3;
            }
        }
        sVar.d(this.f36808a, i11);
        return i10;
    }
}
