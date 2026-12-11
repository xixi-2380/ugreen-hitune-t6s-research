package org.joda.time.format;

import java.util.Locale;
import okio.Utf8;
import org.joda.time.DateTimeFieldType;
import org.joda.time.DateTimeZone;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class n implements t, p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final DateTimeFieldType f36819a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f36820b;
    public final boolean c;

    public n(DateTimeFieldType dateTimeFieldType, int i3, boolean z10) {
        this.f36819a = dateTimeFieldType;
        this.f36820b = i3;
        this.c = z10;
    }

    @Override // org.joda.time.format.p
    public final int estimateParsedLength() {
        return this.c ? 4 : 2;
    }

    @Override // org.joda.time.format.t
    public final int estimatePrintedLength() {
        return 2;
    }

    @Override // org.joda.time.format.p
    public final int parseInto(s sVar, String str, int i3) {
        int i10;
        int i11;
        int i12 = i3;
        int length = str.length() - i12;
        boolean z10 = this.c;
        DateTimeFieldType dateTimeFieldType = this.f36819a;
        if (z10) {
            int i13 = 0;
            boolean z11 = false;
            boolean z12 = false;
            while (i13 < length) {
                char cCharAt = str.charAt(i12 + i13);
                if (i13 == 0 && (cCharAt == '-' || cCharAt == '+')) {
                    z12 = cCharAt == '-';
                    if (z12) {
                        i13++;
                    } else {
                        i12++;
                        length--;
                    }
                    z11 = true;
                } else {
                    if (cCharAt < '0' || cCharAt > '9') {
                        break;
                    }
                    i13++;
                }
            }
            if (i13 == 0) {
                return ~i12;
            }
            if (z11 || i13 != 2) {
                if (i13 >= 9) {
                    i10 = i13 + i12;
                    i11 = Integer.parseInt(str.substring(i12, i10));
                } else {
                    int i14 = z12 ? i12 + 1 : i12;
                    int i15 = i14 + 1;
                    try {
                        int iCharAt = str.charAt(i14) - '0';
                        i10 = i13 + i12;
                        while (i15 < i10) {
                            int iCharAt2 = (str.charAt(i15) + ((iCharAt << 3) + (iCharAt << 1))) - 48;
                            i15++;
                            iCharAt = iCharAt2;
                        }
                        i11 = z12 ? -iCharAt : iCharAt;
                    } catch (StringIndexOutOfBoundsException unused) {
                        return ~i12;
                    }
                }
                sVar.d(dateTimeFieldType, i11);
                return i10;
            }
        } else if (Math.min(2, length) < 2) {
            return ~i12;
        }
        char cCharAt2 = str.charAt(i12);
        if (cCharAt2 < '0' || cCharAt2 > '9') {
            return ~i12;
        }
        int i16 = cCharAt2 - '0';
        char cCharAt3 = str.charAt(i12 + 1);
        if (cCharAt3 < '0' || cCharAt3 > '9') {
            return ~i12;
        }
        int i17 = (((i16 << 3) + (i16 << 1)) + cCharAt3) - 48;
        int i18 = this.f36820b;
        int i19 = i18 - 50;
        int i20 = i19 >= 0 ? i19 % 100 : ((i18 - 49) % 100) + 99;
        sVar.d(dateTimeFieldType, ((i19 + (i17 < i20 ? 100 : 0)) - i20) + i17);
        return i12 + 2;
    }

    @Override // org.joda.time.format.t
    public final void printTo(StringBuffer stringBuffer, long j, org.joda.time.a aVar, int i3, DateTimeZone dateTimeZone, Locale locale) {
        int i10;
        try {
            int i11 = this.f36819a.getField(aVar).get(j);
            if (i11 < 0) {
                i11 = -i11;
            }
            i10 = i11 % 100;
        } catch (RuntimeException unused) {
            i10 = -1;
        }
        if (i10 >= 0) {
            u.a(stringBuffer, i10, 2);
        } else {
            stringBuffer.append(Utf8.REPLACEMENT_CHARACTER);
            stringBuffer.append(Utf8.REPLACEMENT_CHARACTER);
        }
    }

    @Override // org.joda.time.format.t
    public final void printTo(StringBuffer stringBuffer, org.joda.time.i iVar, Locale locale) {
        int i3;
        DateTimeFieldType dateTimeFieldType = this.f36819a;
        if (iVar.isSupported(dateTimeFieldType)) {
            try {
                int i10 = iVar.get(dateTimeFieldType);
                if (i10 < 0) {
                    i10 = -i10;
                }
                i3 = i10 % 100;
            } catch (RuntimeException unused) {
                i3 = -1;
            }
        } else {
            i3 = -1;
        }
        if (i3 < 0) {
            stringBuffer.append(Utf8.REPLACEMENT_CHARACTER);
            stringBuffer.append(Utf8.REPLACEMENT_CHARACTER);
        } else {
            u.a(stringBuffer, i3, 2);
        }
    }
}
