package org.eclipse.paho.client.mqttv3.util;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class Strings {
    private static final int INDEX_NOT_FOUND = -1;

    private Strings() {
    }

    public static boolean containsAny(CharSequence charSequence, CharSequence charSequence2) {
        if (charSequence2 == null) {
            return false;
        }
        return containsAny(charSequence, toCharArray(charSequence2));
    }

    public static int countMatches(CharSequence charSequence, CharSequence charSequence2) {
        int length = 0;
        if (isEmpty(charSequence) || isEmpty(charSequence2)) {
            return 0;
        }
        int i3 = 0;
        while (true) {
            int iIndexOf = indexOf(charSequence, charSequence2, length);
            if (iIndexOf == -1) {
                return i3;
            }
            i3++;
            length = iIndexOf + charSequence2.length();
        }
    }

    public static boolean equalsAny(CharSequence charSequence, CharSequence[] charSequenceArr) {
        boolean z10 = charSequence == null && charSequenceArr == null;
        if (charSequenceArr != null) {
            for (CharSequence charSequence2 : charSequenceArr) {
                z10 = z10 || charSequence2.equals(charSequence);
            }
        }
        return z10;
    }

    private static int indexOf(CharSequence charSequence, CharSequence charSequence2, int i3) {
        return charSequence.toString().indexOf(charSequence2.toString(), i3);
    }

    public static boolean isEmpty(CharSequence charSequence) {
        return charSequence == null || charSequence.length() == 0;
    }

    private static char[] toCharArray(CharSequence charSequence) {
        if (charSequence instanceof String) {
            return ((String) charSequence).toCharArray();
        }
        int length = charSequence.length();
        char[] cArr = new char[charSequence.length()];
        for (int i3 = 0; i3 < length; i3++) {
            cArr[i3] = charSequence.charAt(i3);
        }
        return cArr;
    }

    public static boolean containsAny(CharSequence charSequence, char[] cArr) {
        if (!isEmpty(charSequence) && !isEmpty(cArr)) {
            int length = charSequence.length();
            int length2 = cArr.length;
            int i3 = length - 1;
            int i10 = length2 - 1;
            for (int i11 = 0; i11 < length; i11++) {
                char cCharAt = charSequence.charAt(i11);
                for (int i12 = 0; i12 < length2; i12++) {
                    if (cArr[i12] == cCharAt) {
                        if (!Character.isHighSurrogate(cCharAt) || i12 == i10) {
                            return true;
                        }
                        if (i11 < i3 && cArr[i12 + 1] == charSequence.charAt(i11 + 1)) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    private static boolean isEmpty(char[] cArr) {
        return cArr == null || cArr.length == 0;
    }
}
