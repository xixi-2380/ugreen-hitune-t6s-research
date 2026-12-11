package org.apache.commons.lang3;

import java.lang.reflect.Array;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f36437a = 0;

    static {
        Pattern.compile("\\p{InCombiningDiacriticalMarks}+");
    }

    public static boolean a(String str, char... cArr) {
        if (!e(str)) {
            if ((cArr == null ? 0 : Array.getLength(cArr)) != 0) {
                int length = str.length();
                int length2 = cArr.length;
                int i3 = length - 1;
                int i10 = length2 - 1;
                for (int i11 = 0; i11 < length; i11++) {
                    char cCharAt = str.charAt(i11);
                    for (int i12 = 0; i12 < length2; i12++) {
                        if (cArr[i12] == cCharAt) {
                            if (!Character.isHighSurrogate(cCharAt) || i12 == i10) {
                                return true;
                            }
                            if (i11 < i3 && cArr[i12 + 1] == str.charAt(i11 + 1)) {
                                return true;
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    public static boolean b(String str, char... cArr) {
        if (str == null || cArr == null) {
            return true;
        }
        int length = str.length();
        int i3 = length - 1;
        int length2 = cArr.length;
        int i10 = length2 - 1;
        for (int i11 = 0; i11 < length; i11++) {
            char cCharAt = str.charAt(i11);
            for (int i12 = 0; i12 < length2; i12++) {
                if (cArr[i12] == cCharAt && (!Character.isHighSurrogate(cCharAt) || i12 == i10 || (i11 < i3 && cArr[i12 + 1] == str.charAt(i11 + 1)))) {
                    return false;
                }
            }
        }
        return true;
    }

    public static boolean c(CharSequence charSequence, String str) {
        if (str == charSequence) {
            return true;
        }
        if (str != null && charSequence != null && str.length() == charSequence.length()) {
            if (charSequence instanceof String) {
                return str.equals(charSequence);
            }
            int length = str.length();
            for (int i3 = 0; i3 < length; i3++) {
                if (str.charAt(i3) == charSequence.charAt(i3)) {
                }
            }
            return true;
        }
        return false;
    }

    public static int d(int i3, String str, String str2) {
        if (str == null || str2 == null) {
            return -1;
        }
        return str.indexOf(str2.toString(), i3);
    }

    public static boolean e(CharSequence charSequence) {
        return charSequence == null || charSequence.length() == 0;
    }

    public static int f(CharSequence charSequence) {
        if (charSequence == null) {
            return 0;
        }
        return charSequence.length();
    }

    public static String g(String str, String str2, String str3) {
        if (e(str) || e(str2) || str3 == null) {
            return str;
        }
        int i3 = 0;
        int iD = d(0, str, str2);
        if (iD == -1) {
            return str;
        }
        int length = str2.length();
        StringBuilder sb2 = new StringBuilder(str.length() + (Math.max(str3.length() - length, 0) * 16));
        int i10 = -1;
        while (iD != -1) {
            sb2.append((CharSequence) str, i3, iD);
            sb2.append(str3);
            i3 = iD + length;
            i10--;
            if (i10 == 0) {
                break;
            }
            iD = d(i3, str, str2);
        }
        sb2.append((CharSequence) str, i3, str.length());
        return sb2.toString();
    }
}
