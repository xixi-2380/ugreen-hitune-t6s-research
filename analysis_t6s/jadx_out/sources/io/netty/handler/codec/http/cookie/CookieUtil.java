package io.netty.handler.codec.http.cookie;

import D0.c;
import com.aliyun.alink.linkkit.api.LinkKitErrorCode;
import io.netty.util.internal.InternalThreadLocalMap;
import io.netty.util.internal.StringUtil;
import java.util.BitSet;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
final class CookieUtil {
    private static final BitSet VALID_COOKIE_NAME_OCTETS = validCookieNameOctets();
    private static final BitSet VALID_COOKIE_VALUE_OCTETS = validCookieValueOctets();
    private static final BitSet VALID_COOKIE_ATTRIBUTE_VALUE_OCTETS = validCookieAttributeValueOctets();

    private CookieUtil() {
    }

    public static void add(StringBuilder sb2, String str, long j) {
        sb2.append(str);
        sb2.append('=');
        sb2.append(j);
        sb2.append(';');
        sb2.append(' ');
    }

    public static void addQuoted(StringBuilder sb2, String str, String str2) {
        if (str2 == null) {
            str2 = "";
        }
        sb2.append(str);
        sb2.append('=');
        sb2.append(StringUtil.DOUBLE_QUOTE);
        sb2.append(str2);
        sb2.append(StringUtil.DOUBLE_QUOTE);
        sb2.append(';');
        sb2.append(' ');
    }

    public static int firstInvalidCookieNameOctet(CharSequence charSequence) {
        return firstInvalidOctet(charSequence, VALID_COOKIE_NAME_OCTETS);
    }

    public static int firstInvalidCookieValueOctet(CharSequence charSequence) {
        return firstInvalidOctet(charSequence, VALID_COOKIE_VALUE_OCTETS);
    }

    public static int firstInvalidOctet(CharSequence charSequence, BitSet bitSet) {
        for (int i3 = 0; i3 < charSequence.length(); i3++) {
            if (!bitSet.get(charSequence.charAt(i3))) {
                return i3;
            }
        }
        return -1;
    }

    public static StringBuilder stringBuilder() {
        return InternalThreadLocalMap.get().stringBuilder();
    }

    public static String stripTrailingSeparator(StringBuilder sb2) {
        if (sb2.length() > 0) {
            sb2.setLength(sb2.length() - 2);
        }
        return sb2.toString();
    }

    public static String stripTrailingSeparatorOrNull(StringBuilder sb2) {
        if (sb2.length() == 0) {
            return null;
        }
        return stripTrailingSeparator(sb2);
    }

    public static CharSequence unwrapValue(CharSequence charSequence) {
        int length = charSequence.length();
        if (length <= 0 || charSequence.charAt(0) != '\"') {
            return charSequence;
        }
        if (length >= 2) {
            int i3 = length - 1;
            if (charSequence.charAt(i3) == '\"') {
                return length == 2 ? "" : charSequence.subSequence(1, i3);
            }
        }
        return null;
    }

    private static BitSet validCookieAttributeValueOctets() {
        BitSet bitSet = new BitSet();
        for (int i3 = 32; i3 < 127; i3++) {
            bitSet.set(i3);
        }
        bitSet.set(59, false);
        return bitSet;
    }

    private static BitSet validCookieNameOctets() {
        BitSet bitSet = new BitSet();
        for (int i3 = 32; i3 < 127; i3++) {
            bitSet.set(i3);
        }
        int[] iArr = {40, 41, 60, 62, 64, 44, 59, 58, 92, 34, 47, 91, 93, 63, 61, LinkKitErrorCode.ERROR_STATE_LINKKIT_DEINITING, 125, 32, 9};
        for (int i10 = 0; i10 < 19; i10++) {
            bitSet.set(iArr[i10], false);
        }
        return bitSet;
    }

    private static BitSet validCookieValueOctets() {
        BitSet bitSet = new BitSet();
        bitSet.set(33);
        for (int i3 = 35; i3 <= 43; i3++) {
            bitSet.set(i3);
        }
        for (int i10 = 45; i10 <= 58; i10++) {
            bitSet.set(i10);
        }
        for (int i11 = 60; i11 <= 91; i11++) {
            bitSet.set(i11);
        }
        for (int i12 = 93; i12 <= 126; i12++) {
            bitSet.set(i12);
        }
        return bitSet;
    }

    public static String validateAttributeValue(String str, String str2) {
        if (str2 == null) {
            return null;
        }
        String strTrim = str2.trim();
        if (strTrim.isEmpty()) {
            return null;
        }
        int iFirstInvalidOctet = firstInvalidOctet(strTrim, VALID_COOKIE_ATTRIBUTE_VALUE_OCTETS);
        if (iFirstInvalidOctet == -1) {
            return strTrim;
        }
        StringBuilder sbR = c.r(str, " contains the prohibited characters: ");
        sbR.append(strTrim.charAt(iFirstInvalidOctet));
        throw new IllegalArgumentException(sbR.toString());
    }

    public static void add(StringBuilder sb2, String str, String str2) {
        sb2.append(str);
        sb2.append('=');
        sb2.append(str2);
        sb2.append(';');
        sb2.append(' ');
    }

    public static void add(StringBuilder sb2, String str) {
        sb2.append(str);
        sb2.append(';');
        sb2.append(' ');
    }
}
