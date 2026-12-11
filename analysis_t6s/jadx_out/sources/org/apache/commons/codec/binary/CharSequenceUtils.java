package org.apache.commons.codec.binary;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public class CharSequenceUtils {
    public static boolean regionMatches(CharSequence charSequence, boolean z10, int i3, CharSequence charSequence2, int i10, int i11) {
        if ((charSequence instanceof String) && (charSequence2 instanceof String)) {
            return ((String) charSequence).regionMatches(z10, i3, (String) charSequence2, i10, i11);
        }
        while (true) {
            int i12 = i11 - 1;
            if (i11 <= 0) {
                return true;
            }
            int i13 = i3 + 1;
            char cCharAt = charSequence.charAt(i3);
            int i14 = i10 + 1;
            char cCharAt2 = charSequence2.charAt(i10);
            if (cCharAt != cCharAt2) {
                if (!z10) {
                    return false;
                }
                if (Character.toUpperCase(cCharAt) != Character.toUpperCase(cCharAt2) && Character.toLowerCase(cCharAt) != Character.toLowerCase(cCharAt2)) {
                    return false;
                }
            }
            i3 = i13;
            i11 = i12;
            i10 = i14;
        }
    }
}
