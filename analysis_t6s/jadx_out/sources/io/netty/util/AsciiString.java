package io.netty.util;

import D0.c;
import androidx.appcompat.widget.d1;
import androidx.compose.foundation.text.o;
import androidx.media3.common.d;
import io.netty.util.internal.EmptyArrays;
import io.netty.util.internal.InternalThreadLocalMap;
import io.netty.util.internal.MathUtil;
import io.netty.util.internal.ObjectUtil;
import io.netty.util.internal.PlatformDependent;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.Charset;
import java.nio.charset.CharsetEncoder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class AsciiString implements CharSequence, Comparable<CharSequence> {
    public static final int INDEX_NOT_FOUND = -1;
    private static final char MAX_CHAR_VALUE = 255;
    private int hash;
    private final int length;
    private final int offset;
    private String string;
    private final byte[] value;
    public static final AsciiString EMPTY_STRING = cached("");
    public static final HashingStrategy<CharSequence> CASE_INSENSITIVE_HASHER = new HashingStrategy<CharSequence>() { // from class: io.netty.util.AsciiString.1
        @Override // io.netty.util.HashingStrategy
        public boolean equals(CharSequence charSequence, CharSequence charSequence2) {
            return AsciiString.contentEqualsIgnoreCase(charSequence, charSequence2);
        }

        @Override // io.netty.util.HashingStrategy
        public int hashCode(CharSequence charSequence) {
            return AsciiString.hashCode(charSequence);
        }
    };
    public static final HashingStrategy<CharSequence> CASE_SENSITIVE_HASHER = new HashingStrategy<CharSequence>() { // from class: io.netty.util.AsciiString.2
        @Override // io.netty.util.HashingStrategy
        public boolean equals(CharSequence charSequence, CharSequence charSequence2) {
            return AsciiString.contentEquals(charSequence, charSequence2);
        }

        @Override // io.netty.util.HashingStrategy
        public int hashCode(CharSequence charSequence) {
            return AsciiString.hashCode(charSequence);
        }
    };

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static final class AsciiCaseInsensitiveCharEqualityComparator implements CharEqualityComparator {
        static final AsciiCaseInsensitiveCharEqualityComparator INSTANCE = new AsciiCaseInsensitiveCharEqualityComparator();

        private AsciiCaseInsensitiveCharEqualityComparator() {
        }

        @Override // io.netty.util.AsciiString.CharEqualityComparator
        public boolean equals(char c, char c10) {
            return AsciiString.equalsIgnoreCase(c, c10);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public interface CharEqualityComparator {
        boolean equals(char c, char c10);
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static final class DefaultCharEqualityComparator implements CharEqualityComparator {
        static final DefaultCharEqualityComparator INSTANCE = new DefaultCharEqualityComparator();

        private DefaultCharEqualityComparator() {
        }

        @Override // io.netty.util.AsciiString.CharEqualityComparator
        public boolean equals(char c, char c10) {
            return c == c10;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static final class GeneralCaseInsensitiveCharEqualityComparator implements CharEqualityComparator {
        static final GeneralCaseInsensitiveCharEqualityComparator INSTANCE = new GeneralCaseInsensitiveCharEqualityComparator();

        private GeneralCaseInsensitiveCharEqualityComparator() {
        }

        @Override // io.netty.util.AsciiString.CharEqualityComparator
        public boolean equals(char c, char c10) {
            return Character.toUpperCase(c) == Character.toUpperCase(c10) || Character.toLowerCase(c) == Character.toLowerCase(c10);
        }
    }

    public AsciiString(byte[] bArr) {
        this(bArr, true);
    }

    public static char b2c(byte b10) {
        return (char) (b10 & 255);
    }

    public static byte c2b(char c) {
        if (c > 255) {
            c = '?';
        }
        return (byte) c;
    }

    private static byte c2b0(char c) {
        return (byte) c;
    }

    public static AsciiString cached(String str) {
        AsciiString asciiString = new AsciiString(str);
        asciiString.string = str;
        return asciiString;
    }

    public static boolean containsAllContentEqualsIgnoreCase(Collection<CharSequence> collection, Collection<CharSequence> collection2) {
        Iterator<CharSequence> it = collection2.iterator();
        while (it.hasNext()) {
            if (!containsContentEqualsIgnoreCase(collection, it.next())) {
                return false;
            }
        }
        return true;
    }

    public static boolean containsContentEqualsIgnoreCase(Collection<CharSequence> collection, CharSequence charSequence) {
        Iterator<CharSequence> it = collection.iterator();
        while (it.hasNext()) {
            if (contentEqualsIgnoreCase(charSequence, it.next())) {
                return true;
            }
        }
        return false;
    }

    public static boolean containsIgnoreCase(CharSequence charSequence, CharSequence charSequence2) {
        return contains(charSequence, charSequence2, AsciiCaseInsensitiveCharEqualityComparator.INSTANCE);
    }

    private static boolean equalsIgnoreCase(byte b10, byte b11) {
        return b10 == b11 || toLowerCase(b10) == toLowerCase(b11);
    }

    private int forEachByte0(int i3, int i10, ByteProcessor byteProcessor) throws Exception {
        int i11 = this.offset;
        int i12 = i11 + i3 + i10;
        for (int i13 = i11 + i3; i13 < i12; i13++) {
            if (!byteProcessor.process(this.value[i13])) {
                return i13 - this.offset;
            }
        }
        return -1;
    }

    private int forEachByteDesc0(int i3, int i10, ByteProcessor byteProcessor) throws Exception {
        int i11 = this.offset;
        int i12 = i11 + i3;
        for (int i13 = ((i11 + i3) + i10) - 1; i13 >= i12; i13--) {
            if (!byteProcessor.process(this.value[i13])) {
                return i13 - this.offset;
            }
        }
        return -1;
    }

    public static int indexOfIgnoreCase(CharSequence charSequence, CharSequence charSequence2, int i3) {
        if (charSequence != null && charSequence2 != null) {
            if (i3 < 0) {
                i3 = 0;
            }
            int length = charSequence2.length();
            int length2 = (charSequence.length() - length) + 1;
            if (i3 > length2) {
                return -1;
            }
            if (length == 0) {
                return i3;
            }
            int i10 = i3;
            while (i10 < length2) {
                CharSequence charSequence3 = charSequence;
                CharSequence charSequence4 = charSequence2;
                if (regionMatches(charSequence3, true, i10, charSequence4, 0, length)) {
                    return i10;
                }
                i10++;
                charSequence = charSequence3;
                charSequence2 = charSequence4;
            }
        }
        return -1;
    }

    public static int indexOfIgnoreCaseAscii(CharSequence charSequence, CharSequence charSequence2, int i3) {
        if (charSequence != null && charSequence2 != null) {
            if (i3 < 0) {
                i3 = 0;
            }
            int length = charSequence2.length();
            int length2 = (charSequence.length() - length) + 1;
            if (i3 > length2) {
                return -1;
            }
            if (length == 0) {
                return i3;
            }
            int i10 = i3;
            while (i10 < length2) {
                CharSequence charSequence3 = charSequence;
                CharSequence charSequence4 = charSequence2;
                if (regionMatchesAscii(charSequence3, true, i10, charSequence4, 0, length)) {
                    return i10;
                }
                i10++;
                charSequence = charSequence3;
                charSequence2 = charSequence4;
            }
        }
        return -1;
    }

    private static boolean isLowerCase(byte b10) {
        return b10 >= 97 && b10 <= 122;
    }

    public static boolean isUpperCase(byte b10) {
        return b10 >= 65 && b10 <= 90;
    }

    public static AsciiString of(CharSequence charSequence) {
        return charSequence.getClass() == AsciiString.class ? (AsciiString) charSequence : new AsciiString(charSequence);
    }

    public static boolean regionMatchesAscii(CharSequence charSequence, boolean z10, int i3, CharSequence charSequence2, int i10, int i11) {
        if (charSequence == null || charSequence2 == null) {
            return false;
        }
        if (!z10 && (charSequence instanceof String) && (charSequence2 instanceof String)) {
            return ((String) charSequence).regionMatches(false, i3, (String) charSequence2, i10, i11);
        }
        if (charSequence instanceof AsciiString) {
            return ((AsciiString) charSequence).regionMatches(z10, i3, charSequence2, i10, i11);
        }
        return regionMatchesCharSequences(charSequence, i3, charSequence2, i10, i11, z10 ? AsciiCaseInsensitiveCharEqualityComparator.INSTANCE : DefaultCharEqualityComparator.INSTANCE);
    }

    private static boolean regionMatchesCharSequences(CharSequence charSequence, int i3, CharSequence charSequence2, int i10, int i11, CharEqualityComparator charEqualityComparator) {
        if (i3 < 0 || i11 > charSequence.length() - i3 || i10 < 0 || i11 > charSequence2.length() - i10) {
            return false;
        }
        int i12 = i11 + i3;
        while (i3 < i12) {
            int i13 = i3 + 1;
            int i14 = i10 + 1;
            if (!charEqualityComparator.equals(charSequence.charAt(i3), charSequence2.charAt(i10))) {
                return false;
            }
            i3 = i13;
            i10 = i14;
        }
        return true;
    }

    private static AsciiString[] toAsciiStringArray(String[] strArr) {
        AsciiString[] asciiStringArr = new AsciiString[strArr.length];
        for (int i3 = 0; i3 < strArr.length; i3++) {
            asciiStringArr[i3] = new AsciiString(strArr[i3]);
        }
        return asciiStringArr;
    }

    public static CharSequence trim(CharSequence charSequence) {
        if (charSequence.getClass() == AsciiString.class) {
            return ((AsciiString) charSequence).trim();
        }
        if (charSequence instanceof String) {
            return ((String) charSequence).trim();
        }
        int length = charSequence.length() - 1;
        int i3 = 0;
        while (i3 <= length && charSequence.charAt(i3) <= ' ') {
            i3++;
        }
        int i10 = length;
        while (i10 >= i3 && charSequence.charAt(i10) <= ' ') {
            i10--;
        }
        return (i3 == 0 && i10 == length) ? charSequence : charSequence.subSequence(i3, i10);
    }

    public byte[] array() {
        return this.value;
    }

    public void arrayChanged() {
        this.string = null;
        this.hash = 0;
    }

    public int arrayOffset() {
        return this.offset;
    }

    public byte byteAt(int i3) {
        if (i3 < 0 || i3 >= this.length) {
            throw new IndexOutOfBoundsException(o.p(c.p(i3, "index: ", " must be in the range [0,"), this.length, ")"));
        }
        return PlatformDependent.hasUnsafe() ? PlatformDependent.getByte(this.value, i3 + this.offset) : this.value[i3 + this.offset];
    }

    @Override // java.lang.CharSequence
    public char charAt(int i3) {
        return b2c(byteAt(i3));
    }

    public AsciiString concat(CharSequence charSequence) {
        int length = length();
        int length2 = charSequence.length();
        if (length2 == 0) {
            return this;
        }
        if (charSequence.getClass() == AsciiString.class) {
            AsciiString asciiString = (AsciiString) charSequence;
            if (isEmpty()) {
                return asciiString;
            }
            byte[] bArr = new byte[length + length2];
            System.arraycopy(this.value, arrayOffset(), bArr, 0, length);
            System.arraycopy(asciiString.value, asciiString.arrayOffset(), bArr, length, length2);
            return new AsciiString(bArr, false);
        }
        if (isEmpty()) {
            return new AsciiString(charSequence);
        }
        int i3 = length2 + length;
        byte[] bArr2 = new byte[i3];
        System.arraycopy(this.value, arrayOffset(), bArr2, 0, length);
        int i10 = 0;
        while (length < i3) {
            bArr2[length] = c2b(charSequence.charAt(i10));
            length++;
            i10++;
        }
        return new AsciiString(bArr2, false);
    }

    public boolean contains(CharSequence charSequence) {
        return indexOf(charSequence) >= 0;
    }

    public boolean contentEquals(CharSequence charSequence) {
        if (charSequence == null || charSequence.length() != length()) {
            return false;
        }
        if (charSequence.getClass() == AsciiString.class) {
            return equals(charSequence);
        }
        int iArrayOffset = arrayOffset();
        for (int i3 = 0; i3 < charSequence.length(); i3++) {
            if (b2c(this.value[iArrayOffset]) != charSequence.charAt(i3)) {
                return false;
            }
            iArrayOffset++;
        }
        return true;
    }

    public boolean contentEqualsIgnoreCase(CharSequence charSequence) {
        if (charSequence == null || charSequence.length() != length()) {
            return false;
        }
        if (charSequence.getClass() != AsciiString.class) {
            int iArrayOffset = arrayOffset();
            int i3 = 0;
            while (iArrayOffset < length()) {
                if (!equalsIgnoreCase(b2c(this.value[iArrayOffset]), charSequence.charAt(i3))) {
                    return false;
                }
                iArrayOffset++;
                i3++;
            }
            return true;
        }
        AsciiString asciiString = (AsciiString) charSequence;
        int iArrayOffset2 = arrayOffset();
        int iArrayOffset3 = asciiString.arrayOffset();
        while (iArrayOffset2 < length()) {
            if (!equalsIgnoreCase(this.value[iArrayOffset2], asciiString.value[iArrayOffset3])) {
                return false;
            }
            iArrayOffset2++;
            iArrayOffset3++;
        }
        return true;
    }

    public void copy(int i3, byte[] bArr, int i10, int i11) {
        if (!MathUtil.isOutOfBounds(i3, i11, length())) {
            System.arraycopy(this.value, i3 + this.offset, ObjectUtil.checkNotNull(bArr, "dst"), i10, i11);
            return;
        }
        StringBuilder sbL = d.l(i3, i11, "expected: 0 <= srcIdx(", ") <= srcIdx + length(", ") <= srcLen(");
        sbL.append(length());
        sbL.append(')');
        throw new IndexOutOfBoundsException(sbL.toString());
    }

    public boolean endsWith(CharSequence charSequence) {
        int length = charSequence.length();
        return regionMatches(length() - length, charSequence, 0, length);
    }

    public boolean equals(Object obj) {
        if (obj != null && obj.getClass() == AsciiString.class) {
            if (this == obj) {
                return true;
            }
            AsciiString asciiString = (AsciiString) obj;
            if (length() == asciiString.length() && hashCode() == asciiString.hashCode() && PlatformDependent.equals(array(), arrayOffset(), asciiString.array(), asciiString.arrayOffset(), length())) {
                return true;
            }
        }
        return false;
    }

    public int forEachByte(ByteProcessor byteProcessor) throws Exception {
        return forEachByte0(0, length(), byteProcessor);
    }

    public int forEachByteDesc(ByteProcessor byteProcessor) throws Exception {
        return forEachByteDesc0(0, length(), byteProcessor);
    }

    public int hashCode() {
        int i3 = this.hash;
        if (i3 != 0) {
            return i3;
        }
        int iHashCodeAscii = PlatformDependent.hashCodeAscii(this.value, this.offset, this.length);
        this.hash = iHashCodeAscii;
        return iHashCodeAscii;
    }

    public int indexOf(CharSequence charSequence) {
        return indexOf(charSequence, 0);
    }

    public boolean isEmpty() {
        return this.length == 0;
    }

    public boolean isEntireArrayUsed() {
        return this.offset == 0 && this.length == this.value.length;
    }

    public int lastIndexOf(CharSequence charSequence) {
        return lastIndexOf(charSequence, length());
    }

    @Override // java.lang.CharSequence
    public int length() {
        return this.length;
    }

    public boolean matches(String str) {
        return Pattern.matches(str, this);
    }

    public boolean parseBoolean() {
        return this.length >= 1 && this.value[this.offset] != 0;
    }

    public char parseChar() {
        return parseChar(0);
    }

    public double parseDouble() {
        return parseDouble(0, length());
    }

    public float parseFloat() {
        return parseFloat(0, length());
    }

    public int parseInt() {
        return parseInt(0, length(), 10);
    }

    public long parseLong() {
        return parseLong(0, length(), 10);
    }

    public short parseShort() {
        return parseShort(0, length(), 10);
    }

    public boolean regionMatches(int i3, CharSequence charSequence, int i10, int i11) {
        if (charSequence == null) {
            throw new NullPointerException("string");
        }
        if (i10 >= 0 && charSequence.length() - i10 >= i11) {
            int length = length();
            if (i3 >= 0 && length - i3 >= i11) {
                if (i11 <= 0) {
                    return true;
                }
                int i12 = i11 + i10;
                int iArrayOffset = arrayOffset() + i3;
                while (i10 < i12) {
                    if (b2c(this.value[iArrayOffset]) != charSequence.charAt(i10)) {
                        return false;
                    }
                    i10++;
                    iArrayOffset++;
                }
                return true;
            }
        }
        return false;
    }

    public AsciiString replace(char c, char c10) {
        if (c <= 255) {
            byte bC2b0 = c2b0(c);
            byte bC2b = c2b(c10);
            int i3 = this.offset;
            int i10 = this.length + i3;
            while (i3 < i10) {
                if (this.value[i3] == bC2b0) {
                    byte[] bArr = new byte[length()];
                    byte[] bArr2 = this.value;
                    int i11 = this.offset;
                    System.arraycopy(bArr2, i11, bArr, 0, i3 - i11);
                    bArr[i3 - this.offset] = bC2b;
                    while (true) {
                        i3++;
                        if (i3 >= i10) {
                            return new AsciiString(bArr, false);
                        }
                        byte b10 = this.value[i3];
                        int i12 = i3 - this.offset;
                        if (b10 == bC2b0) {
                            b10 = bC2b;
                        }
                        bArr[i12] = b10;
                    }
                } else {
                    i3++;
                }
            }
        }
        return this;
    }

    public AsciiString[] split(String str, int i3) {
        return toAsciiStringArray(Pattern.compile(str).split(this, i3));
    }

    public boolean startsWith(CharSequence charSequence) {
        return startsWith(charSequence, 0);
    }

    public byte[] toByteArray() {
        return toByteArray(0, length());
    }

    public char[] toCharArray() {
        return toCharArray(0, length());
    }

    public AsciiString toLowerCase() {
        int iArrayOffset = arrayOffset() + length();
        for (int iArrayOffset2 = arrayOffset(); iArrayOffset2 < iArrayOffset; iArrayOffset2++) {
            byte b10 = this.value[iArrayOffset2];
            if (b10 >= 65 && b10 <= 90) {
                int length = length();
                byte[] bArr = new byte[length];
                int iArrayOffset3 = arrayOffset();
                int i3 = 0;
                while (i3 < length) {
                    bArr[i3] = toLowerCase(this.value[iArrayOffset3]);
                    i3++;
                    iArrayOffset3++;
                }
                return new AsciiString(bArr, false);
            }
        }
        return this;
    }

    @Override // java.lang.CharSequence
    public String toString() {
        String str = this.string;
        if (str != null) {
            return str;
        }
        String string = toString(0);
        this.string = string;
        return string;
    }

    public AsciiString toUpperCase() {
        int iArrayOffset = arrayOffset() + length();
        for (int iArrayOffset2 = arrayOffset(); iArrayOffset2 < iArrayOffset; iArrayOffset2++) {
            byte b10 = this.value[iArrayOffset2];
            if (b10 >= 97 && b10 <= 122) {
                int length = length();
                byte[] bArr = new byte[length];
                int iArrayOffset3 = arrayOffset();
                int i3 = 0;
                while (i3 < length) {
                    bArr[i3] = toUpperCase(this.value[iArrayOffset3]);
                    i3++;
                    iArrayOffset3++;
                }
                return new AsciiString(bArr, false);
            }
        }
        return this;
    }

    public AsciiString(byte[] bArr, boolean z10) {
        this(bArr, 0, bArr.length, z10);
    }

    public static boolean contains(CharSequence charSequence, CharSequence charSequence2) {
        return contains(charSequence, charSequence2, DefaultCharEqualityComparator.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean equalsIgnoreCase(char c, char c10) {
        return c == c10 || toLowerCase(c) == toLowerCase(c10);
    }

    public static boolean isUpperCase(char c) {
        return c >= 'A' && c <= 'Z';
    }

    @Override // java.lang.Comparable
    public int compareTo(CharSequence charSequence) {
        int i3 = 0;
        if (this == charSequence) {
            return 0;
        }
        int length = length();
        int length2 = charSequence.length();
        int iMin = Math.min(length, length2);
        int iArrayOffset = arrayOffset();
        while (i3 < iMin) {
            int iB2c = b2c(this.value[iArrayOffset]) - charSequence.charAt(i3);
            if (iB2c != 0) {
                return iB2c;
            }
            i3++;
            iArrayOffset++;
        }
        return length - length2;
    }

    public int forEachByte(int i3, int i10, ByteProcessor byteProcessor) throws Exception {
        if (!MathUtil.isOutOfBounds(i3, i10, length())) {
            return forEachByte0(i3, i10, byteProcessor);
        }
        StringBuilder sbL = d.l(i3, i10, "expected: 0 <= index(", ") <= start + length(", ") <= length(");
        sbL.append(length());
        sbL.append(')');
        throw new IndexOutOfBoundsException(sbL.toString());
    }

    public int forEachByteDesc(int i3, int i10, ByteProcessor byteProcessor) throws Exception {
        if (!MathUtil.isOutOfBounds(i3, i10, length())) {
            return forEachByteDesc0(i3, i10, byteProcessor);
        }
        StringBuilder sbL = d.l(i3, i10, "expected: 0 <= index(", ") <= start + length(", ") <= length(");
        sbL.append(length());
        sbL.append(')');
        throw new IndexOutOfBoundsException(sbL.toString());
    }

    public int indexOf(CharSequence charSequence, int i3) {
        char cCharAt;
        int length = charSequence.length();
        if (i3 < 0) {
            i3 = 0;
        }
        if (length <= 0) {
            int i10 = this.length;
            return i3 < i10 ? i3 : i10;
        }
        if (length > this.length - i3 || (cCharAt = charSequence.charAt(0)) > 255) {
            return -1;
        }
        byte bC2b0 = c2b0(cCharAt);
        int i11 = this.offset;
        int i12 = ((i11 + i3) + this.length) - length;
        for (int i13 = i3 + i11; i13 <= i12; i13++) {
            if (this.value[i13] == bC2b0) {
                int i14 = i13;
                int i15 = 0;
                do {
                    i15++;
                    if (i15 >= length) {
                        break;
                    }
                    i14++;
                } while (b2c(this.value[i14]) == charSequence.charAt(i15));
                if (i15 == length) {
                    return i13 - this.offset;
                }
            }
        }
        return -1;
    }

    public int lastIndexOf(CharSequence charSequence, int i3) {
        char cCharAt;
        int length = charSequence.length();
        if (i3 < 0) {
            i3 = 0;
        }
        if (length <= 0) {
            int i10 = this.length;
            return i3 < i10 ? i3 : i10;
        }
        if (length > this.length - i3 || (cCharAt = charSequence.charAt(0)) > 255) {
            return -1;
        }
        byte bC2b0 = c2b0(cCharAt);
        int i11 = this.offset;
        int i12 = i11 + i3;
        for (int i13 = ((i11 + i3) + this.length) - length; i13 >= i12; i13--) {
            if (this.value[i13] == bC2b0) {
                int i14 = 0;
                int i15 = i13;
                do {
                    i14++;
                    if (i14 >= length) {
                        break;
                    }
                    i15++;
                } while (b2c(this.value[i15]) == charSequence.charAt(i14));
                if (i14 == length) {
                    return i13 - this.offset;
                }
            }
        }
        return -1;
    }

    public char parseChar(int i3) {
        if (i3 + 1 >= length()) {
            throw new IndexOutOfBoundsException(d1.m(i3, "2 bytes required to convert to character. index ", " would go out of bounds."));
        }
        int i10 = i3 + this.offset;
        return (char) (b2c(this.value[i10 + 1]) | (b2c(this.value[i10]) << '\b'));
    }

    public double parseDouble(int i3, int i10) {
        return Double.parseDouble(toString(i3, i10));
    }

    public float parseFloat(int i3, int i10) {
        return Float.parseFloat(toString(i3, i10));
    }

    public int parseInt(int i3) {
        return parseInt(0, length(), i3);
    }

    public long parseLong(int i3) {
        return parseLong(0, length(), i3);
    }

    public short parseShort(int i3) {
        return parseShort(0, length(), i3);
    }

    public AsciiString[] split(char c) {
        ArrayList arrayList = InternalThreadLocalMap.get().arrayList();
        int length = length();
        int i3 = 0;
        for (int i10 = 0; i10 < length; i10++) {
            if (charAt(i10) == c) {
                if (i3 == i10) {
                    arrayList.add(EMPTY_STRING);
                } else {
                    arrayList.add(new AsciiString(this.value, arrayOffset() + i3, i10 - i3, false));
                }
                i3 = i10 + 1;
            }
        }
        if (i3 == 0) {
            arrayList.add(this);
        } else if (i3 != length) {
            arrayList.add(new AsciiString(this.value, arrayOffset() + i3, length - i3, false));
        } else {
            for (int size = arrayList.size() - 1; size >= 0 && ((AsciiString) arrayList.get(size)).isEmpty(); size--) {
                arrayList.remove(size);
            }
        }
        return (AsciiString[]) arrayList.toArray(new AsciiString[arrayList.size()]);
    }

    public boolean startsWith(CharSequence charSequence, int i3) {
        return regionMatches(i3, charSequence, 0, charSequence.length());
    }

    public AsciiString subSequence(int i3) {
        return subSequence(i3, length());
    }

    public byte[] toByteArray(int i3, int i10) {
        byte[] bArr = this.value;
        int i11 = this.offset;
        return Arrays.copyOfRange(bArr, i3 + i11, i10 + i11);
    }

    public char[] toCharArray(int i3, int i10) {
        int i11 = i10 - i3;
        if (i11 == 0) {
            return EmptyArrays.EMPTY_CHARS;
        }
        if (MathUtil.isOutOfBounds(i3, i11, length())) {
            StringBuilder sbL = d.l(i3, i11, "expected: 0 <= start(", ") <= srcIdx + length(", ") <= srcLen(");
            sbL.append(length());
            sbL.append(')');
            throw new IndexOutOfBoundsException(sbL.toString());
        }
        char[] cArr = new char[i11];
        int iArrayOffset = arrayOffset() + i3;
        int i12 = 0;
        while (i12 < i11) {
            cArr[i12] = b2c(this.value[iArrayOffset]);
            i12++;
            iArrayOffset++;
        }
        return cArr;
    }

    public AsciiString(byte[] bArr, int i3, int i10, boolean z10) {
        if (z10) {
            this.value = Arrays.copyOfRange(bArr, i3, i3 + i10);
            this.offset = 0;
        } else if (!MathUtil.isOutOfBounds(i3, i10, bArr.length)) {
            this.value = bArr;
            this.offset = i3;
        } else {
            throw new IndexOutOfBoundsException(c.m(d.l(i3, i10, "expected: 0 <= start(", ") <= start + length(", ") <= value.length("), bArr.length, ')'));
        }
        this.length = i10;
    }

    private static boolean contains(CharSequence charSequence, CharSequence charSequence2, CharEqualityComparator charEqualityComparator) {
        if (charSequence != null && charSequence2 != null && charSequence.length() >= charSequence2.length()) {
            if (charSequence2.length() == 0) {
                return true;
            }
            int i3 = 0;
            for (int i10 = 0; i10 < charSequence.length(); i10++) {
                if (charEqualityComparator.equals(charSequence2.charAt(i3), charSequence.charAt(i10))) {
                    i3++;
                    if (i3 == charSequence2.length()) {
                        return true;
                    }
                } else {
                    if (charSequence.length() - i10 < charSequence2.length()) {
                        return false;
                    }
                    i3 = 0;
                }
            }
        }
        return false;
    }

    public int parseInt(int i3, int i10) {
        return parseInt(i3, i10, 10);
    }

    public long parseLong(int i3, int i10) {
        return parseLong(i3, i10, 10);
    }

    public short parseShort(int i3, int i10) {
        return parseShort(i3, i10, 10);
    }

    @Override // java.lang.CharSequence
    public AsciiString subSequence(int i3, int i10) {
        return subSequence(i3, i10, true);
    }

    public static int hashCode(CharSequence charSequence) {
        if (charSequence == null) {
            return 0;
        }
        if (charSequence.getClass() == AsciiString.class) {
            return charSequence.hashCode();
        }
        return PlatformDependent.hashCodeAscii(charSequence);
    }

    public int parseInt(int i3, int i10, int i11) {
        if (i11 < 2 || i11 > 36) {
            throw new NumberFormatException();
        }
        if (i3 != i10) {
            boolean z10 = byteAt(i3) == 45;
            if (z10) {
                int i12 = i3 + 1;
                if (i12 == i10) {
                    throw new NumberFormatException(subSequence(i3, i10, false).toString());
                }
                i3 = i12;
            }
            return parseInt(i3, i10, i11, z10);
        }
        throw new NumberFormatException();
    }

    public long parseLong(int i3, int i10, int i11) {
        if (i11 < 2 || i11 > 36) {
            throw new NumberFormatException();
        }
        if (i3 != i10) {
            boolean z10 = byteAt(i3) == 45;
            if (z10) {
                int i12 = i3 + 1;
                if (i12 == i10) {
                    throw new NumberFormatException(subSequence(i3, i10, false).toString());
                }
                i3 = i12;
            }
            return parseLong(i3, i10, i11, z10);
        }
        throw new NumberFormatException();
    }

    public short parseShort(int i3, int i10, int i11) {
        int i12 = parseInt(i3, i10, i11);
        short s10 = (short) i12;
        if (s10 == i12) {
            return s10;
        }
        throw new NumberFormatException(subSequence(i3, i10, false).toString());
    }

    public AsciiString subSequence(int i3, int i10, boolean z10) {
        int i11 = i10 - i3;
        if (!MathUtil.isOutOfBounds(i3, i11, length())) {
            if (i3 == 0 && i10 == length()) {
                return this;
            }
            if (i10 == i3) {
                return EMPTY_STRING;
            }
            return new AsciiString(this.value, i3 + this.offset, i11, z10);
        }
        StringBuilder sbL = d.l(i3, i10, "expected: 0 <= start(", ") <= end (", ") <= length(");
        sbL.append(length());
        sbL.append(')');
        throw new IndexOutOfBoundsException(sbL.toString());
    }

    public String toString(int i3) {
        return toString(i3, length());
    }

    public String toString(int i3, int i10) {
        int i11 = i10 - i3;
        if (i11 == 0) {
            return "";
        }
        if (!MathUtil.isOutOfBounds(i3, i11, length())) {
            return new String(this.value, 0, i3 + this.offset, i11);
        }
        StringBuilder sbL = d.l(i3, i11, "expected: 0 <= start(", ") <= srcIdx + length(", ") <= srcLen(");
        sbL.append(length());
        sbL.append(')');
        throw new IndexOutOfBoundsException(sbL.toString());
    }

    public static boolean contentEquals(CharSequence charSequence, CharSequence charSequence2) {
        if (charSequence == null || charSequence2 == null) {
            return charSequence == charSequence2;
        }
        if (charSequence.getClass() == AsciiString.class) {
            return ((AsciiString) charSequence).contentEquals(charSequence2);
        }
        if (charSequence2.getClass() == AsciiString.class) {
            return ((AsciiString) charSequence2).contentEquals(charSequence);
        }
        if (charSequence.length() != charSequence2.length()) {
            return false;
        }
        for (int i3 = 0; i3 < charSequence.length(); i3++) {
            if (charSequence.charAt(i3) != charSequence2.charAt(i3)) {
                return false;
            }
        }
        return true;
    }

    public boolean regionMatches(boolean z10, int i3, CharSequence charSequence, int i10, int i11) {
        if (!z10) {
            return regionMatches(i3, charSequence, i10, i11);
        }
        if (charSequence != null) {
            int length = length();
            if (i3 < 0 || i11 > length - i3 || i10 < 0 || i11 > charSequence.length() - i10) {
                return false;
            }
            int iArrayOffset = arrayOffset() + i3;
            int i12 = i11 + iArrayOffset;
            while (iArrayOffset < i12) {
                int i13 = iArrayOffset + 1;
                int i14 = i10 + 1;
                if (!equalsIgnoreCase(b2c(this.value[iArrayOffset]), charSequence.charAt(i10))) {
                    return false;
                }
                i10 = i14;
                iArrayOffset = i13;
            }
            return true;
        }
        throw new NullPointerException("string");
    }

    public static boolean contentEqualsIgnoreCase(CharSequence charSequence, CharSequence charSequence2) {
        if (charSequence == null || charSequence2 == null) {
            return charSequence == charSequence2;
        }
        if (charSequence.getClass() == AsciiString.class) {
            return ((AsciiString) charSequence).contentEqualsIgnoreCase(charSequence2);
        }
        if (charSequence2.getClass() == AsciiString.class) {
            return ((AsciiString) charSequence2).contentEqualsIgnoreCase(charSequence);
        }
        if (charSequence.length() != charSequence2.length()) {
            return false;
        }
        int i3 = 0;
        int i10 = 0;
        while (i3 < charSequence.length()) {
            if (!equalsIgnoreCase(charSequence.charAt(i3), charSequence2.charAt(i10))) {
                return false;
            }
            i3++;
            i10++;
        }
        return true;
    }

    private static byte toLowerCase(byte b10) {
        return isUpperCase(b10) ? (byte) (b10 + 32) : b10;
    }

    private static byte toUpperCase(byte b10) {
        return isLowerCase(b10) ? (byte) (b10 - 32) : b10;
    }

    private int parseInt(int i3, int i10, int i11, boolean z10) {
        int i12 = Integer.MIN_VALUE / i11;
        int i13 = i3;
        int i14 = 0;
        while (i13 < i10) {
            int i15 = i13 + 1;
            int iDigit = Character.digit((char) (this.value[i13 + this.offset] & 255), i11);
            if (iDigit == -1) {
                throw new NumberFormatException(subSequence(i3, i10, false).toString());
            }
            if (i12 > i14) {
                throw new NumberFormatException(subSequence(i3, i10, false).toString());
            }
            int i16 = (i14 * i11) - iDigit;
            if (i16 > i14) {
                throw new NumberFormatException(subSequence(i3, i10, false).toString());
            }
            i14 = i16;
            i13 = i15;
        }
        if (z10) {
            return i14;
        }
        int i17 = -i14;
        if (i17 >= 0) {
            return i17;
        }
        throw new NumberFormatException(subSequence(i3, i10, false).toString());
    }

    private long parseLong(int i3, int i10, int i11, boolean z10) {
        long j = i11;
        long j2 = Long.MIN_VALUE / j;
        int i12 = i3;
        long j3 = 0;
        while (i12 < i10) {
            int i13 = i12 + 1;
            int iDigit = Character.digit((char) (this.value[i12 + this.offset] & 255), i11);
            if (iDigit == -1) {
                throw new NumberFormatException(subSequence(i3, i10, false).toString());
            }
            if (j2 > j3) {
                throw new NumberFormatException(subSequence(i3, i10, false).toString());
            }
            long j9 = (j3 * j) - ((long) iDigit);
            if (j9 > j3) {
                throw new NumberFormatException(subSequence(i3, i10, false).toString());
            }
            j3 = j9;
            i12 = i13;
        }
        if (z10) {
            return j3;
        }
        long j10 = -j3;
        if (j10 >= 0) {
            return j10;
        }
        throw new NumberFormatException(subSequence(i3, i10, false).toString());
    }

    private static char toLowerCase(char c) {
        return isUpperCase(c) ? (char) (c + ' ') : c;
    }

    public AsciiString trim() {
        int iArrayOffset = arrayOffset();
        int length = (length() + arrayOffset()) - 1;
        while (iArrayOffset <= length && this.value[iArrayOffset] <= 32) {
            iArrayOffset++;
        }
        int i3 = length;
        while (i3 >= iArrayOffset && this.value[i3] <= 32) {
            i3--;
        }
        return (iArrayOffset == 0 && i3 == length) ? this : new AsciiString(this.value, iArrayOffset, (i3 - iArrayOffset) + 1, false);
    }

    public int indexOf(char c, int i3) {
        if (c > 255) {
            return -1;
        }
        if (i3 < 0) {
            i3 = 0;
        }
        byte bC2b0 = c2b0(c);
        int i10 = this.offset;
        int i11 = i10 + i3 + this.length;
        for (int i12 = i3 + i10; i12 < i11; i12++) {
            if (this.value[i12] == bC2b0) {
                return i12 - this.offset;
            }
        }
        return -1;
    }

    public static boolean regionMatches(CharSequence charSequence, boolean z10, int i3, CharSequence charSequence2, int i10, int i11) {
        if (charSequence == null || charSequence2 == null) {
            return false;
        }
        if ((charSequence instanceof String) && (charSequence2 instanceof String)) {
            return ((String) charSequence).regionMatches(z10, i3, (String) charSequence2, i10, i11);
        }
        if (charSequence instanceof AsciiString) {
            return ((AsciiString) charSequence).regionMatches(z10, i3, charSequence2, i10, i11);
        }
        return regionMatchesCharSequences(charSequence, i3, charSequence2, i10, i11, z10 ? GeneralCaseInsensitiveCharEqualityComparator.INSTANCE : DefaultCharEqualityComparator.INSTANCE);
    }

    public void copy(int i3, char[] cArr, int i10, int i11) {
        if (cArr != null) {
            if (!MathUtil.isOutOfBounds(i3, i11, length())) {
                int i12 = i11 + i10;
                int iArrayOffset = arrayOffset() + i3;
                while (i10 < i12) {
                    cArr[i10] = b2c(this.value[iArrayOffset]);
                    i10++;
                    iArrayOffset++;
                }
                return;
            }
            StringBuilder sbL = d.l(i3, i11, "expected: 0 <= srcIdx(", ") <= srcIdx + length(", ") <= srcLen(");
            sbL.append(length());
            sbL.append(')');
            throw new IndexOutOfBoundsException(sbL.toString());
        }
        throw new NullPointerException("dst");
    }

    public static int indexOf(CharSequence charSequence, char c, int i3) {
        if (charSequence instanceof String) {
            return ((String) charSequence).indexOf(c, i3);
        }
        if (charSequence instanceof AsciiString) {
            return ((AsciiString) charSequence).indexOf(c, i3);
        }
        if (charSequence == null) {
            return -1;
        }
        int length = charSequence.length();
        if (i3 < 0) {
            i3 = 0;
        }
        while (i3 < length) {
            if (charSequence.charAt(i3) == c) {
                return i3;
            }
            i3++;
        }
        return -1;
    }

    public AsciiString(ByteBuffer byteBuffer) {
        this(byteBuffer, true);
    }

    public AsciiString(ByteBuffer byteBuffer, boolean z10) {
        this(byteBuffer, byteBuffer.position(), byteBuffer.remaining(), z10);
    }

    public AsciiString(ByteBuffer byteBuffer, int i3, int i10, boolean z10) {
        if (!MathUtil.isOutOfBounds(i3, i10, byteBuffer.capacity())) {
            if (!byteBuffer.hasArray()) {
                byte[] bArr = new byte[i10];
                this.value = bArr;
                int iPosition = byteBuffer.position();
                byteBuffer.get(bArr, 0, i10);
                byteBuffer.position(iPosition);
                this.offset = 0;
            } else if (z10) {
                int iArrayOffset = byteBuffer.arrayOffset() + i3;
                this.value = Arrays.copyOfRange(byteBuffer.array(), iArrayOffset, iArrayOffset + i10);
                this.offset = 0;
            } else {
                this.value = byteBuffer.array();
                this.offset = i3;
            }
            this.length = i10;
            return;
        }
        StringBuilder sbL = d.l(i3, i10, "expected: 0 <= start(", ") <= start + length(", ") <= value.capacity(");
        sbL.append(byteBuffer.capacity());
        sbL.append(')');
        throw new IndexOutOfBoundsException(sbL.toString());
    }

    public AsciiString(char[] cArr) {
        this(cArr, 0, cArr.length);
    }

    public AsciiString(char[] cArr, int i3, int i10) {
        if (!MathUtil.isOutOfBounds(i3, i10, cArr.length)) {
            this.value = new byte[i10];
            int i11 = 0;
            while (i11 < i10) {
                this.value[i11] = c2b(cArr[i3]);
                i11++;
                i3++;
            }
            this.offset = 0;
            this.length = i10;
            return;
        }
        throw new IndexOutOfBoundsException(c.m(d.l(i3, i10, "expected: 0 <= start(", ") <= start + length(", ") <= value.length("), cArr.length, ')'));
    }

    public AsciiString(char[] cArr, Charset charset) {
        this(cArr, charset, 0, cArr.length);
    }

    public AsciiString(char[] cArr, Charset charset, int i3, int i10) {
        CharBuffer charBufferWrap = CharBuffer.wrap(cArr, i3, i10);
        CharsetEncoder charsetEncoderEncoder = CharsetUtil.encoder(charset);
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate((int) (charsetEncoderEncoder.maxBytesPerChar() * i10));
        charsetEncoderEncoder.encode(charBufferWrap, byteBufferAllocate, true);
        int iArrayOffset = byteBufferAllocate.arrayOffset();
        byte[] bArrCopyOfRange = Arrays.copyOfRange(byteBufferAllocate.array(), iArrayOffset, byteBufferAllocate.position() + iArrayOffset);
        this.value = bArrCopyOfRange;
        this.offset = 0;
        this.length = bArrCopyOfRange.length;
    }

    public AsciiString(CharSequence charSequence) {
        this(charSequence, 0, charSequence.length());
    }

    public AsciiString(CharSequence charSequence, int i3, int i10) {
        if (!MathUtil.isOutOfBounds(i3, i10, charSequence.length())) {
            this.value = new byte[i10];
            int i11 = 0;
            while (i11 < i10) {
                this.value[i11] = c2b(charSequence.charAt(i3));
                i11++;
                i3++;
            }
            this.offset = 0;
            this.length = i10;
            return;
        }
        StringBuilder sbL = d.l(i3, i10, "expected: 0 <= start(", ") <= start + length(", ") <= value.length(");
        sbL.append(charSequence.length());
        sbL.append(')');
        throw new IndexOutOfBoundsException(sbL.toString());
    }

    public AsciiString(CharSequence charSequence, Charset charset) {
        this(charSequence, charset, 0, charSequence.length());
    }

    public AsciiString(CharSequence charSequence, Charset charset, int i3, int i10) {
        CharBuffer charBufferWrap = CharBuffer.wrap(charSequence, i3, i3 + i10);
        CharsetEncoder charsetEncoderEncoder = CharsetUtil.encoder(charset);
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate((int) (charsetEncoderEncoder.maxBytesPerChar() * i10));
        charsetEncoderEncoder.encode(charBufferWrap, byteBufferAllocate, true);
        int iArrayOffset = byteBufferAllocate.arrayOffset();
        byte[] bArrCopyOfRange = Arrays.copyOfRange(byteBufferAllocate.array(), iArrayOffset, byteBufferAllocate.position() + iArrayOffset);
        this.value = bArrCopyOfRange;
        this.offset = 0;
        this.length = bArrCopyOfRange.length;
    }
}
