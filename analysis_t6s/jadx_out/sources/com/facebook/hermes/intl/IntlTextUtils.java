package com.facebook.hermes.intl;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class IntlTextUtils {
    static final /* synthetic */ boolean $assertionsDisabled = false;

    public static boolean isASCIIDigit(char c) {
        return c >= '0' && c <= '9';
    }

    public static boolean isASCIILetter(char c) {
        if (c < 'a' || c > 'z') {
            return c >= 'A' && c <= 'Z';
        }
        return true;
    }

    public static boolean isASCIILetterOrDigit(char c) {
        return isASCIILetter(c) || isASCIIDigit(c);
    }

    public static boolean isAlpha(CharSequence charSequence, int i3, int i10, int i11, int i12) {
        int i13;
        if (i10 >= charSequence.length() || (i13 = (i10 - i3) + 1) < i11 || i13 > i12) {
            return false;
        }
        while (i3 <= i10) {
            if (!isASCIILetter(charSequence.charAt(i3))) {
                return false;
            }
            i3++;
        }
        return true;
    }

    public static boolean isAlphaNum(CharSequence charSequence, int i3, int i10, int i11, int i12) {
        int i13;
        if (i10 >= charSequence.length() || (i13 = (i10 - i3) + 1) < i11 || i13 > i12) {
            return false;
        }
        while (i3 <= i10) {
            if (!isASCIILetterOrDigit(charSequence.charAt(i3))) {
                return false;
            }
            i3++;
        }
        return true;
    }

    public static boolean isDigit(CharSequence charSequence, int i3, int i10, int i11, int i12) {
        int i13;
        if (i10 >= charSequence.length() || (i13 = (i10 - i3) + 1) < i11 || i13 > i12) {
            return false;
        }
        while (i3 <= i10) {
            if (!isASCIIDigit(charSequence.charAt(i3))) {
                return false;
            }
            i3++;
        }
        return true;
    }

    public static boolean isDigitAlphanum3(CharSequence charSequence, int i3, int i10) {
        return (i10 - i3) + 1 == 4 && isASCIILetter(charSequence.charAt(i3)) && isAlphaNum(charSequence, i3 + 1, i10, 3, 3);
    }

    public static boolean isExtensionSingleton(CharSequence charSequence, int i3, int i10) {
        return isAlphaNum(charSequence, i3, i10, 1, 1);
    }

    public static boolean isOtherExtension(CharSequence charSequence, int i3, int i10) {
        return isAlphaNum(charSequence, i3, i10, 2, 8);
    }

    public static boolean isPrivateUseExtension(CharSequence charSequence, int i3, int i10) {
        return isAlphaNum(charSequence, i3, i10, 1, 8);
    }

    public static boolean isTranformedExtensionTKey(CharSequence charSequence, int i3, int i10) {
        return i10 == i3 + 1 && isASCIILetter(charSequence.charAt(i3)) && isASCIIDigit(charSequence.charAt(i10));
    }

    public static boolean isTranformedExtensionTValueItem(CharSequence charSequence, int i3, int i10) {
        return isAlphaNum(charSequence, i3, i10, 3, 8);
    }

    public static boolean isUnicodeExtensionAttribute(CharSequence charSequence, int i3, int i10) {
        return isAlphaNum(charSequence, i3, i10, 3, 8);
    }

    public static boolean isUnicodeExtensionKey(CharSequence charSequence, int i3, int i10) {
        return i10 == i3 + 1 && isASCIILetterOrDigit(charSequence.charAt(i3)) && isASCIILetter(charSequence.charAt(i10));
    }

    public static boolean isUnicodeExtensionKeyTypeItem(CharSequence charSequence, int i3, int i10) {
        return isAlphaNum(charSequence, i3, i10, 3, 8);
    }

    public static boolean isUnicodeLanguageSubtag(CharSequence charSequence, int i3, int i10) {
        return isAlpha(charSequence, i3, i10, 2, 3) || isAlpha(charSequence, i3, i10, 5, 8) || ((i10 - i3) + 1 == 4 && charSequence.charAt(i3) == 'r' && charSequence.charAt(i3 + 1) == 'o' && charSequence.charAt(i3 + 2) == 'o' && charSequence.charAt(i3 + 3) == 't');
    }

    public static boolean isUnicodeRegionSubtag(CharSequence charSequence, int i3, int i10) {
        return isAlpha(charSequence, i3, i10, 2, 2) || isDigit(charSequence, i3, i10, 3, 3);
    }

    public static boolean isUnicodeScriptSubtag(CharSequence charSequence, int i3, int i10) {
        return isAlpha(charSequence, i3, i10, 4, 4);
    }

    public static boolean isUnicodeVariantSubtag(CharSequence charSequence, int i3, int i10) {
        return isAlphaNum(charSequence, i3, i10, 5, 8) || isDigitAlphanum3(charSequence, i3, i10);
    }
}
