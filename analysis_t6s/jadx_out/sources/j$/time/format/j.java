package j$.time.format;

import java.util.Objects;
import org.eclipse.paho.client.mqttv3.MqttTopic;

/* JADX INFO: loaded from: classes2.dex */
public final class j implements e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final String[] f33293d = {"+HH", "+HHmm", "+HH:mm", "+HHMM", "+HH:MM", "+HHMMss", "+HH:MM:ss", "+HHMMSS", "+HH:MM:SS", "+HHmmss", "+HH:mm:ss", "+H", "+Hmm", "+H:mm", "+HMM", "+H:MM", "+HMMss", "+H:MM:ss", "+HMMSS", "+H:MM:SS", "+Hmmss", "+H:mm:ss"};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final j f33294e = new j("+HH:MM:ss", "Z");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final j f33295f = new j("+HH:MM:ss", "0");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f33296a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f33297b;
    public final int c;

    public j(String str, String str2) {
        Objects.requireNonNull(str, "pattern");
        for (int i3 = 0; i3 < 22; i3++) {
            if (f33293d[i3].equals(str)) {
                this.f33297b = i3;
                this.c = i3 % 11;
                this.f33296a = str2;
                return;
            }
        }
        throw new IllegalArgumentException("Invalid zone offset pattern: ".concat(str));
    }

    @Override // j$.time.format.e
    public final boolean r(w wVar, StringBuilder sb2) {
        Long lA = wVar.a(j$.time.temporal.a.OFFSET_SECONDS);
        boolean z10 = false;
        if (lA == null) {
            return false;
        }
        int intExact = Math.toIntExact(lA.longValue());
        String str = this.f33296a;
        if (intExact == 0) {
            sb2.append(str);
            return true;
        }
        int iAbs = Math.abs((intExact / 3600) % 100);
        int iAbs2 = Math.abs((intExact / 60) % 60);
        int iAbs3 = Math.abs(intExact % 60);
        int length = sb2.length();
        sb2.append(intExact < 0 ? "-" : MqttTopic.SINGLE_LEVEL_WILDCARD);
        if (this.f33297b < 11 || iAbs >= 10) {
            a(false, iAbs, sb2);
        } else {
            sb2.append((char) (iAbs + 48));
        }
        int i3 = this.c;
        if ((i3 >= 3 && i3 <= 8) || ((i3 >= 9 && iAbs3 > 0) || (i3 >= 1 && iAbs2 > 0))) {
            a(i3 > 0 && i3 % 2 == 0, iAbs2, sb2);
            iAbs += iAbs2;
            if (i3 == 7 || i3 == 8 || (i3 >= 5 && iAbs3 > 0)) {
                if (i3 > 0 && i3 % 2 == 0) {
                    z10 = true;
                }
                a(z10, iAbs3, sb2);
                iAbs += iAbs3;
            }
        }
        if (iAbs == 0) {
            sb2.setLength(length);
            sb2.append(str);
        }
        return true;
    }

    public static void a(boolean z10, int i3, StringBuilder sb2) {
        sb2.append(z10 ? ":" : "");
        sb2.append((char) ((i3 / 10) + 48));
        sb2.append((char) ((i3 % 10) + 48));
    }

    @Override // j$.time.format.e
    public final int z(u uVar, CharSequence charSequence, int i3) {
        CharSequence charSequence2;
        int i10;
        int i11;
        int i12;
        int i13;
        int length = charSequence.length();
        int length2 = this.f33296a.length();
        if (length2 == 0) {
            if (i3 == length) {
                return uVar.f(j$.time.temporal.a.OFFSET_SECONDS, 0L, i3, i3);
            }
            charSequence2 = charSequence;
        } else {
            if (i3 == length) {
                return ~i3;
            }
            charSequence2 = charSequence;
            if (uVar.g(charSequence2, i3, this.f33296a, 0, length2)) {
                return uVar.f(j$.time.temporal.a.OFFSET_SECONDS, 0L, i3, i3 + length2);
            }
        }
        char cCharAt = charSequence.charAt(i3);
        if (cCharAt == '+' || cCharAt == '-') {
            int i14 = cCharAt == '-' ? -1 : 1;
            int i15 = this.c;
            boolean z10 = i15 > 0 && i15 % 2 == 0;
            int i16 = this.f33297b;
            boolean z11 = i16 < 11;
            int[] iArr = new int[4];
            iArr[0] = i3 + 1;
            if (!uVar.c) {
                if (z11) {
                    if (z10 || (i16 == 0 && length > (i13 = i3 + 3) && charSequence2.charAt(i13) == ':')) {
                        i16 = 10;
                        z10 = true;
                    } else {
                        i16 = 9;
                    }
                } else if (z10 || (i16 == 11 && length > (i12 = i3 + 3) && (charSequence2.charAt(i3 + 2) == ':' || charSequence2.charAt(i12) == ':'))) {
                    i16 = 21;
                    z10 = true;
                } else {
                    i16 = 20;
                }
            }
            switch (i16) {
                case 0:
                case 11:
                    c(charSequence2, z11, iArr);
                    break;
                case 1:
                case 2:
                case 13:
                    c(charSequence2, z11, iArr);
                    d(charSequence2, z10, false, iArr);
                    break;
                case 3:
                case 4:
                case 15:
                    c(charSequence2, z11, iArr);
                    d(charSequence2, z10, true, iArr);
                    break;
                case 5:
                case 6:
                case 17:
                    c(charSequence2, z11, iArr);
                    d(charSequence2, z10, true, iArr);
                    b(charSequence2, z10, 3, iArr);
                    break;
                case 7:
                case 8:
                case 19:
                    c(charSequence2, z11, iArr);
                    d(charSequence2, z10, true, iArr);
                    if (!b(charSequence2, z10, 3, iArr)) {
                        iArr[0] = ~iArr[0];
                    }
                    break;
                case 9:
                case 10:
                case 21:
                    c(charSequence2, z11, iArr);
                    if (b(charSequence2, z10, 2, iArr)) {
                        b(charSequence2, z10, 3, iArr);
                    }
                    break;
                case 12:
                    e(charSequence2, 1, 4, iArr);
                    break;
                case 14:
                    e(charSequence2, 3, 4, iArr);
                    break;
                case 16:
                    e(charSequence2, 3, 6, iArr);
                    break;
                case 18:
                    e(charSequence2, 5, 6, iArr);
                    break;
                case 20:
                    e(charSequence2, 1, 6, iArr);
                    break;
            }
            int i17 = iArr[0];
            if (i17 > 0) {
                int i18 = iArr[1];
                if (i18 > 23 || (i10 = iArr[2]) > 59 || (i11 = iArr[3]) > 59) {
                    throw new j$.time.c("Value out of range: Hour[0-23], Minute[0-59], Second[0-59]");
                }
                return uVar.f(j$.time.temporal.a.OFFSET_SECONDS, ((((long) i10) * 60) + (((long) i18) * 3600) + ((long) i11)) * ((long) i14), i3, i17);
            }
        }
        return length2 == 0 ? uVar.f(j$.time.temporal.a.OFFSET_SECONDS, 0L, i3, i3) : ~i3;
    }

    public static void c(CharSequence charSequence, boolean z10, int[] iArr) {
        if (z10) {
            if (b(charSequence, false, 1, iArr)) {
                return;
            }
            iArr[0] = ~iArr[0];
            return;
        }
        e(charSequence, 1, 2, iArr);
    }

    public static void d(CharSequence charSequence, boolean z10, boolean z11, int[] iArr) {
        if (b(charSequence, z10, 2, iArr) || !z11) {
            return;
        }
        iArr[0] = ~iArr[0];
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0026  */
    public static boolean b(CharSequence charSequence, boolean z10, int i3, int[] iArr) {
        int i10;
        char cCharAt;
        char cCharAt2;
        int i11;
        int i12 = iArr[0];
        if (i12 < 0) {
            return true;
        }
        if (z10 && i3 != 1) {
            int i13 = i12 + 1;
            if (i13 <= charSequence.length() && charSequence.charAt(i12) == ':') {
                i12 = i13;
                i10 = i12 + 2;
                if (i10 <= charSequence.length()) {
                    int i14 = i12 + 1;
                    cCharAt = charSequence.charAt(i12);
                    cCharAt2 = charSequence.charAt(i14);
                    if (cCharAt >= '0') {
                        i11 = (cCharAt2 - '0') + ((cCharAt - '0') * 10);
                        if (i11 >= 0) {
                            iArr[i3] = i11;
                            iArr[0] = i10;
                            return true;
                        }
                    }
                }
            }
        } else {
            i10 = i12 + 2;
            if (i10 <= charSequence.length()) {
                int i15 = i12 + 1;
                cCharAt = charSequence.charAt(i12);
                cCharAt2 = charSequence.charAt(i15);
                if (cCharAt >= '0' && cCharAt <= '9' && cCharAt2 >= '0' && cCharAt2 <= '9') {
                    i11 = (cCharAt2 - '0') + ((cCharAt - '0') * 10);
                    if (i11 >= 0 && i11 <= 59) {
                        iArr[i3] = i11;
                        iArr[0] = i10;
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static void e(CharSequence charSequence, int i3, int i10, int[] iArr) {
        int i11;
        char cCharAt;
        int i12 = iArr[0];
        char[] cArr = new char[i10];
        int i13 = 0;
        int i14 = 0;
        while (i13 < i10 && (i11 = i12 + 1) <= charSequence.length() && (cCharAt = charSequence.charAt(i12)) >= '0' && cCharAt <= '9') {
            cArr[i13] = cCharAt;
            i14++;
            i13++;
            i12 = i11;
        }
        if (i14 < i3) {
            iArr[0] = ~iArr[0];
            return;
        }
        switch (i14) {
            case 1:
                iArr[1] = cArr[0] - '0';
                break;
            case 2:
                iArr[1] = (cArr[1] - '0') + ((cArr[0] - '0') * 10);
                break;
            case 3:
                iArr[1] = cArr[0] - '0';
                iArr[2] = (cArr[2] - '0') + ((cArr[1] - '0') * 10);
                break;
            case 4:
                iArr[1] = (cArr[1] - '0') + ((cArr[0] - '0') * 10);
                iArr[2] = (cArr[3] - '0') + ((cArr[2] - '0') * 10);
                break;
            case 5:
                iArr[1] = cArr[0] - '0';
                iArr[2] = (cArr[2] - '0') + ((cArr[1] - '0') * 10);
                iArr[3] = (cArr[4] - '0') + ((cArr[3] - '0') * 10);
                break;
            case 6:
                iArr[1] = (cArr[1] - '0') + ((cArr[0] - '0') * 10);
                iArr[2] = (cArr[3] - '0') + ((cArr[2] - '0') * 10);
                iArr[3] = (cArr[5] - '0') + ((cArr[4] - '0') * 10);
                break;
        }
        iArr[0] = i12;
    }

    public final String toString() {
        String strReplace = this.f33296a.replace("'", "''");
        return "Offset(" + f33293d[this.f33297b] + ",'" + strReplace + "')";
    }
}
