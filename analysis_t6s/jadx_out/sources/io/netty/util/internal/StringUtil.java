package io.netty.util.internal;

import D0.c;
import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import com.facebook.react.views.textinput.ReactEditTextInputConnectionWrapper;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import p167n.B;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class StringUtil {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    public static final char CARRIAGE_RETURN = '\r';
    public static final char COMMA = ',';
    private static final int CSV_NUMBER_ESCAPE_CHARACTERS = 7;
    public static final char DOUBLE_QUOTE = '\"';
    public static final String EMPTY_STRING = "";
    public static final char LINE_FEED = '\n';
    private static final char PACKAGE_SEPARATOR_CHAR = '.';
    public static final char SPACE = ' ';
    public static final char TAB = '\t';
    public static final String NEWLINE = SystemPropertyUtil.get("line.separator", ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE);
    private static final String[] BYTE2HEX_PAD = new String[256];
    private static final String[] BYTE2HEX_NOPAD = new String[256];

    static {
        int i3 = 0;
        while (true) {
            String[] strArr = BYTE2HEX_PAD;
            if (i3 >= strArr.length) {
                return;
            }
            String hexString = Integer.toHexString(i3);
            strArr[i3] = i3 > 15 ? hexString : c.k("0", hexString);
            BYTE2HEX_NOPAD[i3] = hexString;
            i3++;
        }
    }

    private StringUtil() {
    }

    public static String byteToHexString(int i3) {
        return BYTE2HEX_NOPAD[i3 & 255];
    }

    public static String byteToHexStringPadded(int i3) {
        return BYTE2HEX_PAD[i3 & 255];
    }

    public static boolean commonSuffixOfLength(String str, String str2, int i3) {
        return str != null && str2 != null && i3 >= 0 && str.regionMatches(str.length() - i3, str2, str2.length() - i3, i3);
    }

    public static byte decodeHexByte(CharSequence charSequence, int i3) {
        int iDecodeHexNibble = decodeHexNibble(charSequence.charAt(i3));
        int iDecodeHexNibble2 = decodeHexNibble(charSequence.charAt(i3 + 1));
        if (iDecodeHexNibble == -1 || iDecodeHexNibble2 == -1) {
            throw new IllegalArgumentException(String.format("invalid hex byte '%s' at index %d of '%s'", charSequence.subSequence(i3, i3 + 2), Integer.valueOf(i3), charSequence));
        }
        return (byte) ((iDecodeHexNibble << 4) + iDecodeHexNibble2);
    }

    public static byte[] decodeHexDump(CharSequence charSequence, int i3, int i10) {
        if (i10 < 0 || (i10 & 1) != 0) {
            throw new IllegalArgumentException(B.b(i10, "length: "));
        }
        if (i10 == 0) {
            return EmptyArrays.EMPTY_BYTES;
        }
        byte[] bArr = new byte[i10 >>> 1];
        for (int i11 = 0; i11 < i10; i11 += 2) {
            bArr[i11 >>> 1] = decodeHexByte(charSequence, i3 + i11);
        }
        return bArr;
    }

    public static int decodeHexNibble(char c) {
        if (c >= '0' && c <= '9') {
            return c - '0';
        }
        if (c >= 'A' && c <= 'F') {
            return c - '7';
        }
        if (c < 'a' || c > 'f') {
            return -1;
        }
        return c - 'W';
    }

    public static boolean endsWith(CharSequence charSequence, char c) {
        int length = charSequence.length();
        return length > 0 && charSequence.charAt(length - 1) == c;
    }

    public static CharSequence escapeCsv(CharSequence charSequence) {
        return escapeCsv(charSequence, false);
    }

    private static int indexOfFirstNonOwsChar(CharSequence charSequence, int i3) {
        int i10 = 0;
        while (i10 < i3 && isOws(charSequence.charAt(i10))) {
            i10++;
        }
        return i10;
    }

    private static int indexOfLastNonOwsChar(CharSequence charSequence, int i3, int i10) {
        int i11 = i10 - 1;
        while (i11 > i3 && isOws(charSequence.charAt(i11))) {
            i11--;
        }
        return i11;
    }

    public static int indexOfNonWhiteSpace(CharSequence charSequence, int i3) {
        while (i3 < charSequence.length()) {
            if (!Character.isWhitespace(charSequence.charAt(i3))) {
                return i3;
            }
            i3++;
        }
        return -1;
    }

    private static boolean isDoubleQuote(char c) {
        return c == '\"';
    }

    public static boolean isNullOrEmpty(String str) {
        return str == null || str.isEmpty();
    }

    private static boolean isOws(char c) {
        return c == ' ' || c == '\t';
    }

    public static boolean isSurrogate(char c) {
        return c >= 55296 && c <= 57343;
    }

    public static int length(String str) {
        if (str == null) {
            return 0;
        }
        return str.length();
    }

    private static IllegalArgumentException newInvalidEscapedCsvFieldException(CharSequence charSequence, int i3) {
        return new IllegalArgumentException("invalid escaped CSV field: " + ((Object) charSequence) + " index: " + i3);
    }

    public static String simpleClassName(Object obj) {
        return obj == null ? "null_object" : simpleClassName(obj.getClass());
    }

    public static String substringAfter(String str, char c) {
        int iIndexOf = str.indexOf(c);
        if (iIndexOf >= 0) {
            return str.substring(iIndexOf + 1);
        }
        return null;
    }

    public static String toHexString(byte[] bArr) {
        return toHexString(bArr, 0, bArr.length);
    }

    public static String toHexStringPadded(byte[] bArr) {
        return toHexStringPadded(bArr, 0, bArr.length);
    }

    public static CharSequence trimOws(CharSequence charSequence) {
        int length = charSequence.length();
        if (length != 0) {
            int iIndexOfFirstNonOwsChar = indexOfFirstNonOwsChar(charSequence, length);
            int iIndexOfLastNonOwsChar = indexOfLastNonOwsChar(charSequence, iIndexOfFirstNonOwsChar, length);
            if (iIndexOfFirstNonOwsChar != 0 || iIndexOfLastNonOwsChar != length - 1) {
                return charSequence.subSequence(iIndexOfFirstNonOwsChar, iIndexOfLastNonOwsChar + 1);
            }
        }
        return charSequence;
    }

    public static CharSequence unescapeCsv(CharSequence charSequence) {
        int length = ((CharSequence) ObjectUtil.checkNotNull(charSequence, TmpConstant.PROPERTY_VALUE)).length();
        if (length == 0) {
            return charSequence;
        }
        int i3 = length - 1;
        if (!isDoubleQuote(charSequence.charAt(0)) || !isDoubleQuote(charSequence.charAt(i3)) || length == 1) {
            validateCsvFormat(charSequence);
            return charSequence;
        }
        StringBuilder sbStringBuilder = InternalThreadLocalMap.get().stringBuilder();
        int i10 = 1;
        while (i10 < i3) {
            char cCharAt = charSequence.charAt(i10);
            if (cCharAt == '\"') {
                int i11 = i10 + 1;
                if (!isDoubleQuote(charSequence.charAt(i11)) || i11 == i3) {
                    throw newInvalidEscapedCsvFieldException(charSequence, i10);
                }
                i10 = i11;
            }
            sbStringBuilder.append(cCharAt);
            i10++;
        }
        return sbStringBuilder.toString();
    }

    public static List<CharSequence> unescapeCsvFields(CharSequence charSequence) {
        ArrayList arrayList = new ArrayList(2);
        StringBuilder sbStringBuilder = InternalThreadLocalMap.get().stringBuilder();
        int length = charSequence.length() - 1;
        int i3 = 0;
        boolean z10 = false;
        while (i3 <= length) {
            char cCharAt = charSequence.charAt(i3);
            if (!z10) {
                if (cCharAt != '\n' && cCharAt != '\r') {
                    if (cCharAt != '\"') {
                        if (cCharAt != ',') {
                            sbStringBuilder.append(cCharAt);
                        } else {
                            arrayList.add(sbStringBuilder.toString());
                            sbStringBuilder.setLength(0);
                        }
                    } else if (sbStringBuilder.length() == 0) {
                        z10 = true;
                    }
                }
                throw newInvalidEscapedCsvFieldException(charSequence, i3);
            }
            if (cCharAt != '\"') {
                sbStringBuilder.append(cCharAt);
            } else {
                if (i3 == length) {
                    arrayList.add(sbStringBuilder.toString());
                    return arrayList;
                }
                int i10 = i3 + 1;
                char cCharAt2 = charSequence.charAt(i10);
                if (cCharAt2 == '\"') {
                    sbStringBuilder.append(DOUBLE_QUOTE);
                } else {
                    if (cCharAt2 != ',') {
                        throw newInvalidEscapedCsvFieldException(charSequence, i3);
                    }
                    arrayList.add(sbStringBuilder.toString());
                    sbStringBuilder.setLength(0);
                    z10 = false;
                }
                i3 = i10;
            }
            i3++;
        }
        if (z10) {
            throw newInvalidEscapedCsvFieldException(charSequence, length);
        }
        arrayList.add(sbStringBuilder.toString());
        return arrayList;
    }

    private static void validateCsvFormat(CharSequence charSequence) {
        int length = charSequence.length();
        for (int i3 = 0; i3 < length; i3++) {
            char cCharAt = charSequence.charAt(i3);
            if (cCharAt == '\n' || cCharAt == '\r' || cCharAt == '\"' || cCharAt == ',') {
                throw newInvalidEscapedCsvFieldException(charSequence, i3);
            }
        }
    }

    public static <T extends Appendable> T byteToHexString(T t3, int i3) {
        try {
            t3.append(byteToHexString(i3));
            return t3;
        } catch (IOException e10) {
            PlatformDependent.throwException(e10);
            return t3;
        }
    }

    public static <T extends Appendable> T byteToHexStringPadded(T t3, int i3) {
        try {
            t3.append(byteToHexStringPadded(i3));
            return t3;
        } catch (IOException e10) {
            PlatformDependent.throwException(e10);
            return t3;
        }
    }

    public static CharSequence escapeCsv(CharSequence charSequence, boolean z10) {
        int iIndexOfLastNonOwsChar;
        int iIndexOfFirstNonOwsChar;
        boolean z11;
        int i3;
        int i10;
        int i11;
        int i12;
        int length = ((CharSequence) ObjectUtil.checkNotNull(charSequence, TmpConstant.PROPERTY_VALUE)).length();
        boolean z12 = false;
        if (z10) {
            iIndexOfFirstNonOwsChar = indexOfFirstNonOwsChar(charSequence, length);
            iIndexOfLastNonOwsChar = indexOfLastNonOwsChar(charSequence, iIndexOfFirstNonOwsChar, length);
        } else {
            iIndexOfLastNonOwsChar = length - 1;
            iIndexOfFirstNonOwsChar = 0;
        }
        if (iIndexOfFirstNonOwsChar > iIndexOfLastNonOwsChar) {
            return "";
        }
        if (isDoubleQuote(charSequence.charAt(iIndexOfFirstNonOwsChar))) {
            if (isDoubleQuote(charSequence.charAt(iIndexOfLastNonOwsChar)) && iIndexOfLastNonOwsChar > iIndexOfFirstNonOwsChar) {
                z12 = true;
            }
            if (z12) {
                iIndexOfFirstNonOwsChar++;
                iIndexOfLastNonOwsChar--;
                z11 = z12;
                i3 = iIndexOfLastNonOwsChar;
                i10 = iIndexOfFirstNonOwsChar;
                iIndexOfFirstNonOwsChar = -1;
            } else {
                z11 = z12;
                i3 = iIndexOfLastNonOwsChar;
                i10 = iIndexOfFirstNonOwsChar;
            }
        } else {
            z11 = z12;
            i3 = iIndexOfLastNonOwsChar;
            i10 = iIndexOfFirstNonOwsChar;
            iIndexOfFirstNonOwsChar = -1;
        }
        if (iIndexOfFirstNonOwsChar < 0) {
            if (!z11) {
                i11 = i10;
                while (i11 <= i3) {
                    char cCharAt = charSequence.charAt(i11);
                    if (cCharAt != '\n' && cCharAt != '\r' && cCharAt != ',') {
                        if (isDoubleQuote(cCharAt)) {
                            if (i11 != i3) {
                                int i13 = i11 + 1;
                                if (isDoubleQuote(charSequence.charAt(i13))) {
                                    i11 = i13;
                                }
                            }
                        }
                        i11++;
                    }
                    iIndexOfFirstNonOwsChar = i11;
                    break;
                }
            }
            i11 = i10;
            while (i11 <= i3) {
                if (isDoubleQuote(charSequence.charAt(i11))) {
                    if (i11 != i3) {
                        int i14 = i11 + 1;
                        if (isDoubleQuote(charSequence.charAt(i14))) {
                            i11 = i14;
                        }
                    }
                    iIndexOfFirstNonOwsChar = i11;
                    break;
                }
                i11++;
            }
            if (iIndexOfFirstNonOwsChar < 0) {
                if (z11) {
                    i10--;
                    i12 = i3 + 2;
                } else {
                    i12 = i3 + 1;
                }
                return charSequence.subSequence(i10, i12);
            }
        }
        StringBuilder sb2 = new StringBuilder((i3 - i10) + 8);
        sb2.append(DOUBLE_QUOTE);
        sb2.append(charSequence, i10, iIndexOfFirstNonOwsChar);
        while (iIndexOfFirstNonOwsChar <= i3) {
            char cCharAt2 = charSequence.charAt(iIndexOfFirstNonOwsChar);
            if (isDoubleQuote(cCharAt2)) {
                sb2.append(DOUBLE_QUOTE);
                if (iIndexOfFirstNonOwsChar < i3) {
                    int i15 = iIndexOfFirstNonOwsChar + 1;
                    if (isDoubleQuote(charSequence.charAt(i15))) {
                        iIndexOfFirstNonOwsChar = i15;
                    }
                }
            }
            sb2.append(cCharAt2);
            iIndexOfFirstNonOwsChar++;
        }
        sb2.append(DOUBLE_QUOTE);
        return sb2;
    }

    public static String toHexString(byte[] bArr, int i3, int i10) {
        return ((StringBuilder) toHexString(new StringBuilder(i10 << 1), bArr, i3, i10)).toString();
    }

    public static String toHexStringPadded(byte[] bArr, int i3, int i10) {
        return ((StringBuilder) toHexStringPadded(new StringBuilder(i10 << 1), bArr, i3, i10)).toString();
    }

    public static String simpleClassName(Class<?> cls) {
        String name = ((Class) ObjectUtil.checkNotNull(cls, "clazz")).getName();
        int iLastIndexOf = name.lastIndexOf(46);
        return iLastIndexOf > -1 ? name.substring(iLastIndexOf + 1) : name;
    }

    public static <T extends Appendable> T toHexString(T t3, byte[] bArr) {
        return (T) toHexString(t3, bArr, 0, bArr.length);
    }

    public static <T extends Appendable> T toHexStringPadded(T t3, byte[] bArr) {
        return (T) toHexStringPadded(t3, bArr, 0, bArr.length);
    }

    public static <T extends Appendable> T toHexString(T t3, byte[] bArr, int i3, int i10) {
        if (i10 == 0) {
            return t3;
        }
        int i11 = i10 + i3;
        int i12 = i11 - 1;
        while (i3 < i12 && bArr[i3] == 0) {
            i3++;
        }
        int i13 = i3 + 1;
        byteToHexString(t3, bArr[i3]);
        toHexStringPadded(t3, bArr, i13, i11 - i13);
        return t3;
    }

    public static <T extends Appendable> T toHexStringPadded(T t3, byte[] bArr, int i3, int i10) {
        int i11 = i10 + i3;
        while (i3 < i11) {
            byteToHexStringPadded(t3, bArr[i3]);
            i3++;
        }
        return t3;
    }

    public static byte[] decodeHexDump(CharSequence charSequence) {
        return decodeHexDump(charSequence, 0, charSequence.length());
    }
}
