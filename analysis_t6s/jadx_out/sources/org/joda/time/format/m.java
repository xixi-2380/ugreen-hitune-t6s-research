package org.joda.time.format;

import com.aliyun.alink.linksdk.alcs.api.utils.AlcsConstUtils;
import java.util.Locale;
import org.apache.commons.codec.language.Soundex;
import org.joda.time.DateTimeZone;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class m implements t, p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f36815a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f36816b;
    public final boolean c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f36817d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f36818e;

    public m(String str, String str2, boolean z10, int i3) {
        this.f36815a = str;
        this.f36816b = str2;
        this.c = z10;
        if (i3 < 2) {
            throw new IllegalArgumentException();
        }
        this.f36817d = 2;
        this.f36818e = i3;
    }

    public static int a(int i3, int i10, String str) {
        int i11 = 0;
        for (int iMin = Math.min(str.length() - i3, i10); iMin > 0; iMin--) {
            char cCharAt = str.charAt(i3 + i11);
            if (cCharAt < '0' || cCharAt > '9') {
                break;
            }
            i11++;
        }
        return i11;
    }

    @Override // org.joda.time.format.p
    public final int estimateParsedLength() {
        return estimatePrintedLength();
    }

    @Override // org.joda.time.format.t
    public final int estimatePrintedLength() {
        int i3 = this.f36817d;
        int i10 = (i3 + 1) << 1;
        if (this.c) {
            i10 += i3 - 1;
        }
        String str = this.f36815a;
        return (str == null || str.length() <= i10) ? i10 : str.length();
    }

    /* JADX WARN: Code duplicated, block: B:60:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:82:0x00f1  */
    @Override // org.joda.time.format.p
    public final int parseInto(s sVar, String str, int i3) {
        String str2;
        int i10;
        boolean z10;
        char cCharAt;
        boolean z11 = false;
        int length = str.length() - i3;
        String str3 = this.f36816b;
        if (str3 == null) {
            str2 = str;
            i10 = i3;
        } else if (str3.length() == 0) {
            if (length <= 0 || ((cCharAt = str.charAt(i3)) != '-' && cCharAt != '+')) {
                sVar.f36835i = null;
                sVar.c = 0;
                return i3;
            }
            str2 = str;
            i10 = i3;
        } else {
            str2 = str;
            i10 = i3;
            if (str2.regionMatches(true, i10, str3, 0, str3.length())) {
                sVar.f36835i = null;
                sVar.c = 0;
                return str3.length() + i10;
            }
        }
        if (length <= 1) {
            return ~i10;
        }
        char cCharAt2 = str2.charAt(i10);
        if (cCharAt2 == '-') {
            z10 = true;
        } else {
            if (cCharAt2 != '+') {
                return ~i10;
            }
            z10 = false;
        }
        int i11 = i10 + 1;
        if (a(i11, 2, str2) < 2) {
            return ~i11;
        }
        int iE = u.e(i11, str2);
        if (iE > 23) {
            return ~i11;
        }
        int iCharAt = iE * 3600000;
        int i12 = length - 3;
        int i13 = i10 + 3;
        if (i12 > 0) {
            char cCharAt3 = str2.charAt(i13);
            if (cCharAt3 == ':') {
                i12 = length - 4;
                i13 = i10 + 4;
                z11 = true;
            } else if (cCharAt3 >= '0' && cCharAt3 <= '9') {
            }
            int iA = a(i13, 2, str2);
            if (iA != 0 || z11) {
                if (iA < 2) {
                    return ~i13;
                }
                int iE2 = u.e(i13, str2);
                if (iE2 > 59) {
                    return ~i13;
                }
                iCharAt += iE2 * AlcsConstUtils.HEARTBEAT_DEFAULT_TIME;
                int i14 = i12 - 2;
                int i15 = i13 + 2;
                if (i14 > 0) {
                    if (!z11) {
                        i13 = i15;
                    } else if (str2.charAt(i15) != ':') {
                        i13 = i15;
                    } else {
                        i14 = i12 - 3;
                        i13 += 3;
                    }
                    int iA2 = a(i13, 2, str2);
                    if (iA2 != 0 || z11) {
                        if (iA2 < 2) {
                            return ~i13;
                        }
                        int iE3 = u.e(i13, str2);
                        if (iE3 > 59) {
                            return ~i13;
                        }
                        iCharAt += iE3 * 1000;
                        int i16 = i13 + 2;
                        if (i14 - 2 > 0) {
                            if (!z11) {
                                i13 = i16;
                            } else if (str2.charAt(i16) == '.' || str2.charAt(i16) == ',') {
                                i13 += 3;
                            } else {
                                i13 = i16;
                            }
                            int iA3 = a(i13, 3, str2);
                            if (iA3 != 0 || z11) {
                                if (iA3 < 1) {
                                    return ~i13;
                                }
                                int i17 = i13 + 1;
                                iCharAt += (str2.charAt(i13) - '0') * 100;
                                if (iA3 > 1) {
                                    int i18 = i13 + 2;
                                    iCharAt += (str2.charAt(i17) - '0') * 10;
                                    if (iA3 > 2) {
                                        i13 += 3;
                                        iCharAt += str2.charAt(i18) - '0';
                                    } else {
                                        i13 = i18;
                                    }
                                } else {
                                    i13 = i17;
                                }
                            }
                        } else {
                            i13 = i16;
                        }
                    }
                } else {
                    i13 = i15;
                }
            }
        }
        if (z10) {
            iCharAt = -iCharAt;
        }
        Integer numValueOf = Integer.valueOf(iCharAt);
        sVar.f36835i = null;
        sVar.c = numValueOf;
        return i13;
    }

    @Override // org.joda.time.format.t
    public final void printTo(StringBuffer stringBuffer, org.joda.time.i iVar, Locale locale) {
    }

    @Override // org.joda.time.format.t
    public final void printTo(StringBuffer stringBuffer, long j, org.joda.time.a aVar, int i3, DateTimeZone dateTimeZone, Locale locale) {
        String str;
        if (dateTimeZone == null) {
            return;
        }
        if (i3 == 0 && (str = this.f36815a) != null) {
            stringBuffer.append(str);
            return;
        }
        if (i3 >= 0) {
            stringBuffer.append('+');
        } else {
            stringBuffer.append(Soundex.SILENT_MARKER);
            i3 = -i3;
        }
        int i10 = i3 / 3600000;
        u.a(stringBuffer, i10, 2);
        int i11 = this.f36818e;
        if (i11 == 1) {
            return;
        }
        int i12 = i3 - (i10 * 3600000);
        int i13 = this.f36817d;
        if (i12 != 0 || i13 > 1) {
            int i14 = i12 / AlcsConstUtils.HEARTBEAT_DEFAULT_TIME;
            boolean z10 = this.c;
            if (z10) {
                stringBuffer.append(':');
            }
            u.a(stringBuffer, i14, 2);
            if (i11 == 2) {
                return;
            }
            int i15 = i12 - (i14 * AlcsConstUtils.HEARTBEAT_DEFAULT_TIME);
            if (i15 != 0 || i13 > 2) {
                int i16 = i15 / 1000;
                if (z10) {
                    stringBuffer.append(':');
                }
                u.a(stringBuffer, i16, 2);
                if (i11 == 3) {
                    return;
                }
                int i17 = i15 - (i16 * 1000);
                if (i17 != 0 || i13 > 3) {
                    if (z10) {
                        stringBuffer.append('.');
                    }
                    u.a(stringBuffer, i17, 3);
                }
            }
        }
    }
}
