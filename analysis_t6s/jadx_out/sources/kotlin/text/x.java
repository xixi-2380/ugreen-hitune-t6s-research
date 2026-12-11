package kotlin.text;

import androidx.appcompat.widget.d1;
import java.util.Comparator;
import kotlin.collections.AbstractC1936f;
import kotlin.collections.C1933c;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class x extends w {
    public static String k0(char[] cArr, int i3, int i10) {
        C1933c c1933c = AbstractC1936f.Companion;
        int length = cArr.length;
        c1933c.getClass();
        C1933c.a(i3, i10, length);
        return new String(cArr, i3, i10 - i3);
    }

    public static boolean l0(CharSequence charSequence, CharSequence charSequence2) {
        boolean z10 = charSequence instanceof String;
        if (z10 && charSequence2 != null) {
            return ((String) charSequence).contentEquals(charSequence2);
        }
        if (z10 && (charSequence2 instanceof String)) {
            return charSequence.equals(charSequence2);
        }
        if (charSequence == charSequence2) {
            return true;
        }
        if (charSequence != null && charSequence2 != null && charSequence.length() == charSequence2.length()) {
            int length = charSequence.length();
            for (int i3 = 0; i3 < length; i3++) {
                if (charSequence.charAt(i3) == charSequence2.charAt(i3)) {
                }
            }
            return true;
        }
        return false;
    }

    public static boolean m0(String str, String suffix, boolean z10) {
        kotlin.jvm.internal.h.g(str, "<this>");
        kotlin.jvm.internal.h.g(suffix, "suffix");
        return !z10 ? str.endsWith(suffix) : p0(str.length() - suffix.length(), 0, suffix.length(), str, suffix, true);
    }

    public static boolean n0(String str, String str2, boolean z10) {
        if (str == null) {
            return str2 == null;
        }
        return !z10 ? str.equals(str2) : str.equalsIgnoreCase(str2);
    }

    public static void o0() {
        Comparator CASE_INSENSITIVE_ORDER = String.CASE_INSENSITIVE_ORDER;
        kotlin.jvm.internal.h.f(CASE_INSENSITIVE_ORDER, "CASE_INSENSITIVE_ORDER");
    }

    public static boolean p0(int i3, int i10, int i11, String str, String other, boolean z10) {
        kotlin.jvm.internal.h.g(str, "<this>");
        kotlin.jvm.internal.h.g(other, "other");
        return !z10 ? str.regionMatches(i3, other, i10, i11) : str.regionMatches(z10, i3, other, i10, i11);
    }

    public static String q0(int i3, String str) {
        if (i3 < 0) {
            throw new IllegalArgumentException(d1.o("Count 'n' must be non-negative, but was ", i3, '.').toString());
        }
        if (i3 == 0) {
            return "";
        }
        int i10 = 1;
        if (i3 == 1) {
            return str.toString();
        }
        int length = str.length();
        if (length == 0) {
            return "";
        }
        if (length == 1) {
            char cCharAt = str.charAt(0);
            char[] cArr = new char[i3];
            for (int i11 = 0; i11 < i3; i11++) {
                cArr[i11] = cCharAt;
            }
            return new String(cArr);
        }
        StringBuilder sb2 = new StringBuilder(str.length() * i3);
        if (1 <= i3) {
            while (true) {
                sb2.append((CharSequence) str);
                if (i10 == i3) {
                    break;
                }
                i10++;
            }
        }
        String string = sb2.toString();
        kotlin.jvm.internal.h.d(string);
        return string;
    }

    public static String r0(char c, String str, char c10) {
        kotlin.jvm.internal.h.g(str, "<this>");
        String strReplace = str.replace(c, c10);
        kotlin.jvm.internal.h.f(strReplace, "replace(...)");
        return strReplace;
    }

    public static String s0(String str, String oldValue, String newValue) {
        kotlin.jvm.internal.h.g(str, "<this>");
        kotlin.jvm.internal.h.g(oldValue, "oldValue");
        kotlin.jvm.internal.h.g(newValue, "newValue");
        int iI0 = q.I0(str, oldValue, 0, false);
        if (iI0 < 0) {
            return str;
        }
        int length = oldValue.length();
        int i3 = length >= 1 ? length : 1;
        int length2 = newValue.length() + (str.length() - length);
        if (length2 < 0) {
            throw new OutOfMemoryError();
        }
        StringBuilder sb2 = new StringBuilder(length2);
        int i10 = 0;
        do {
            sb2.append((CharSequence) str, i10, iI0);
            sb2.append(newValue);
            i10 = iI0 + length;
            if (iI0 >= str.length()) {
                break;
            }
            iI0 = q.I0(str, oldValue, iI0 + i3, false);
        } while (iI0 > 0);
        sb2.append((CharSequence) str, i10, str.length());
        String string = sb2.toString();
        kotlin.jvm.internal.h.f(string, "toString(...)");
        return string;
    }

    public static String t0(String str, String str2) {
        kotlin.jvm.internal.h.g(str, "<this>");
        int iL0 = q.L0(str, str2, 0, false, 2);
        return iL0 < 0 ? str : q.V0(str, iL0, str2.length() + iL0, "").toString();
    }

    public static boolean u0(int i3, String str, String str2, boolean z10) {
        kotlin.jvm.internal.h.g(str, "<this>");
        return !z10 ? str.startsWith(str2, i3) : p0(i3, 0, str2.length(), str, str2, z10);
    }

    public static boolean v0(String str, String prefix, boolean z10) {
        kotlin.jvm.internal.h.g(str, "<this>");
        kotlin.jvm.internal.h.g(prefix, "prefix");
        return !z10 ? str.startsWith(prefix) : p0(0, 0, prefix.length(), str, prefix, z10);
    }

    public static Integer w0(String str) {
        boolean z10;
        int i3;
        int i10;
        kotlin.jvm.internal.h.g(str, "<this>");
        F0.a.l(10);
        int length = str.length();
        if (length == 0) {
            return null;
        }
        int i11 = 0;
        char cCharAt = str.charAt(0);
        int i12 = -2147483647;
        if (kotlin.jvm.internal.h.i(cCharAt, 48) < 0) {
            i3 = 1;
            if (length == 1) {
                return null;
            }
            if (cCharAt == '+') {
                z10 = false;
            } else {
                if (cCharAt != '-') {
                    return null;
                }
                i12 = Integer.MIN_VALUE;
                z10 = true;
            }
        } else {
            z10 = false;
            i3 = 0;
        }
        int i13 = -59652323;
        while (i3 < length) {
            int iDigit = Character.digit((int) str.charAt(i3), 10);
            if (iDigit < 0) {
                return null;
            }
            if ((i11 < i13 && (i13 != -59652323 || i11 < (i13 = i12 / 10))) || (i10 = i11 * 10) < i12 + iDigit) {
                return null;
            }
            i11 = i10 - iDigit;
            i3++;
        }
        return z10 ? Integer.valueOf(i11) : Integer.valueOf(-i11);
    }

    public static Long x0(String str) {
        boolean z10;
        kotlin.jvm.internal.h.g(str, "<this>");
        F0.a.l(10);
        int length = str.length();
        if (length == 0) {
            return null;
        }
        int i3 = 0;
        char cCharAt = str.charAt(0);
        long j = -9223372036854775807L;
        if (kotlin.jvm.internal.h.i(cCharAt, 48) < 0) {
            z10 = true;
            if (length == 1) {
                return null;
            }
            if (cCharAt == '+') {
                z10 = false;
                i3 = 1;
            } else {
                if (cCharAt != '-') {
                    return null;
                }
                j = Long.MIN_VALUE;
                i3 = 1;
            }
        } else {
            z10 = false;
        }
        long j2 = 0;
        long j3 = -256204778801521550L;
        while (i3 < length) {
            int iDigit = Character.digit((int) str.charAt(i3), 10);
            if (iDigit < 0) {
                return null;
            }
            if (j2 < j3) {
                if (j3 != -256204778801521550L) {
                    return null;
                }
                j3 = j / ((long) 10);
                if (j2 < j3) {
                    return null;
                }
            }
            long j9 = j2 * ((long) 10);
            long j10 = iDigit;
            if (j9 < j + j10) {
                return null;
            }
            j2 = j9 - j10;
            i3++;
        }
        return z10 ? Long.valueOf(j2) : Long.valueOf(-j2);
    }
}
