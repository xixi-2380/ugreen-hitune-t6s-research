package org.apache.commons.text;

import androidx.compose.foundation.text.o;
import java.io.IOException;
import java.io.Reader;
import java.io.Serializable;
import java.io.Writer;
import java.nio.CharBuffer;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Objects;
import org.apache.commons.lang3.j;
import p167n.B;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public class TextStringBuilder implements CharSequence, Appendable, Serializable {
    static final int CAPACITY = 32;
    private static final int EOS = -1;
    private static final char SPACE = ' ';
    private static final long serialVersionUID = 1;
    private char[] buffer;
    private String newLine;
    private String nullText;
    private int reallocations;
    private int size;
    private static final int FALSE_STRING_SIZE = Boolean.FALSE.toString().length();
    private static final int TRUE_STRING_SIZE = Boolean.TRUE.toString().length();

    public TextStringBuilder() {
        this(32);
    }

    private void appendFalse(int i3) {
        char[] cArr = this.buffer;
        cArr[i3] = 'f';
        cArr[i3 + 1] = 'a';
        cArr[i3 + 2] = 'l';
        cArr[i3 + 3] = 's';
        cArr[i3 + 4] = 'e';
        this.size += FALSE_STRING_SIZE;
    }

    private void appendTrue(int i3) {
        char[] cArr = this.buffer;
        cArr[i3] = 't';
        cArr[i3 + 1] = 'r';
        cArr[i3 + 2] = 'u';
        cArr[i3 + 3] = 'e';
        this.size += TRUE_STRING_SIZE;
    }

    private void deleteImpl(int i3, int i10, int i11) {
        char[] cArr = this.buffer;
        System.arraycopy(cArr, i10, cArr, i3, this.size - i10);
        this.size -= i11;
    }

    private void reallocate(int i3) {
        this.buffer = Arrays.copyOf(this.buffer, i3);
        this.reallocations++;
    }

    private void replaceImpl(int i3, int i10, int i11, String str, int i12) {
        int i13 = (this.size - i11) + i12;
        if (i12 != i11) {
            ensureCapacity(i13);
            char[] cArr = this.buffer;
            System.arraycopy(cArr, i10, cArr, i3 + i12, this.size - i10);
            this.size = i13;
        }
        if (i12 > 0) {
            str.getChars(0, i12, this.buffer, i3);
        }
    }

    public static TextStringBuilder wrap(char[] cArr) {
        Objects.requireNonNull(cArr, "initialBuffer");
        return new TextStringBuilder(cArr, cArr.length);
    }

    public TextStringBuilder appendAll(Iterable<?> iterable) {
        if (iterable != null) {
            Iterator<?> it = iterable.iterator();
            while (it.hasNext()) {
                append(it.next());
            }
        }
        return this;
    }

    public TextStringBuilder appendFixedWidthPadLeft(int i3, int i10, char c) {
        return appendFixedWidthPadLeft(String.valueOf(i3), i10, c);
    }

    public TextStringBuilder appendFixedWidthPadRight(int i3, int i10, char c) {
        return appendFixedWidthPadRight(String.valueOf(i3), i10, c);
    }

    public TextStringBuilder appendNewLine() {
        String str = this.newLine;
        if (str != null) {
            return append(str);
        }
        append(System.lineSeparator());
        return this;
    }

    public TextStringBuilder appendNull() {
        String str = this.nullText;
        return str == null ? this : append(str);
    }

    public TextStringBuilder appendPadding(int i3, char c) {
        if (i3 >= 0) {
            ensureCapacity(this.size + i3);
            for (int i10 = 0; i10 < i3; i10++) {
                char[] cArr = this.buffer;
                int i11 = this.size;
                this.size = i11 + 1;
                cArr[i11] = c;
            }
        }
        return this;
    }

    public TextStringBuilder appendSeparator(char c) {
        if (isNotEmpty()) {
            append(c);
        }
        return this;
    }

    public void appendTo(Appendable appendable) throws IOException {
        if (appendable instanceof Writer) {
            ((Writer) appendable).write(this.buffer, 0, this.size);
            return;
        }
        if (appendable instanceof StringBuilder) {
            ((StringBuilder) appendable).append(this.buffer, 0, this.size);
            return;
        }
        if (appendable instanceof StringBuffer) {
            ((StringBuffer) appendable).append(this.buffer, 0, this.size);
        } else if (appendable instanceof CharBuffer) {
            ((CharBuffer) appendable).put(this.buffer, 0, this.size);
        } else {
            appendable.append(this);
        }
    }

    public TextStringBuilder appendWithSeparators(Iterable<?> iterable, String str) {
        if (iterable != null) {
            String string = Objects.toString(str, "");
            Iterator<?> it = iterable.iterator();
            while (it.hasNext()) {
                append(it.next());
                if (it.hasNext()) {
                    append(string);
                }
            }
        }
        return this;
    }

    public TextStringBuilder appendln(boolean z10) {
        return append(z10).appendNewLine();
    }

    public Reader asReader() {
        return new org.apache.commons.lang3.text.a(this, 2);
    }

    public h asTokenizer() {
        return new i(this);
    }

    public Writer asWriter() {
        return new org.apache.commons.lang3.text.c(this, 2);
    }

    public int capacity() {
        return this.buffer.length;
    }

    @Override // java.lang.CharSequence
    public char charAt(int i3) {
        validateIndex(i3);
        return this.buffer[i3];
    }

    public TextStringBuilder clear() {
        this.size = 0;
        return this;
    }

    public boolean contains(char c) {
        char[] cArr = this.buffer;
        for (int i3 = 0; i3 < this.size; i3++) {
            if (cArr[i3] == c) {
                return true;
            }
        }
        return false;
    }

    public TextStringBuilder delete(int i3, int i10) {
        int iValidateRange = validateRange(i3, i10);
        int i11 = iValidateRange - i3;
        if (i11 > 0) {
            deleteImpl(i3, iValidateRange, i11);
        }
        return this;
    }

    public TextStringBuilder deleteAll(char c) {
        int i3 = 0;
        while (i3 < this.size) {
            if (this.buffer[i3] == c) {
                int i10 = i3;
                do {
                    i10++;
                    if (i10 >= this.size) {
                        break;
                    }
                } while (this.buffer[i10] == c);
                int i11 = i10 - i3;
                deleteImpl(i3, i10, i11);
                i3 = i10 - i11;
            }
            i3++;
        }
        return this;
    }

    public TextStringBuilder deleteCharAt(int i3) {
        validateIndex(i3);
        deleteImpl(i3, i3 + 1, 1);
        return this;
    }

    public TextStringBuilder deleteFirst(char c) {
        for (int i3 = 0; i3 < this.size; i3++) {
            if (this.buffer[i3] == c) {
                deleteImpl(i3, i3 + 1, 1);
                return this;
            }
        }
        return this;
    }

    public char drainChar(int i3) {
        validateIndex(i3);
        char c = this.buffer[i3];
        deleteCharAt(i3);
        return c;
    }

    public int drainChars(int i3, int i10, char[] cArr, int i11) {
        int i12 = i10 - i3;
        if (isEmpty() || i12 == 0 || cArr.length == 0) {
            return 0;
        }
        int iMin = Math.min(Math.min(this.size, i12), cArr.length - i11);
        getChars(i3, iMin, cArr, i11);
        delete(i3, iMin);
        return iMin;
    }

    public boolean endsWith(String str) {
        if (str == null) {
            return false;
        }
        int length = str.length();
        if (length == 0) {
            return true;
        }
        int i3 = this.size;
        if (length > i3) {
            return false;
        }
        int i10 = i3 - length;
        int i11 = 0;
        while (i11 < length) {
            if (this.buffer[i10] != str.charAt(i11)) {
                return false;
            }
            i11++;
            i10++;
        }
        return true;
    }

    public TextStringBuilder ensureCapacity(int i3) {
        if (i3 > this.buffer.length) {
            reallocate(i3 * 2);
        }
        return this;
    }

    public boolean equals(Object obj) {
        return (obj instanceof TextStringBuilder) && equals((TextStringBuilder) obj);
    }

    public boolean equalsIgnoreCase(TextStringBuilder textStringBuilder) {
        if (this == textStringBuilder) {
            return true;
        }
        int i3 = this.size;
        if (i3 != textStringBuilder.size) {
            return false;
        }
        char[] cArr = this.buffer;
        char[] cArr2 = textStringBuilder.buffer;
        for (int i10 = i3 - 1; i10 >= 0; i10--) {
            char c = cArr[i10];
            char c10 = cArr2[i10];
            if (c != c10 && Character.toUpperCase(c) != Character.toUpperCase(c10)) {
                return false;
            }
        }
        return true;
    }

    public char[] getBuffer() {
        return this.buffer;
    }

    public char[] getChars(char[] cArr) {
        int length = length();
        if (cArr == null || cArr.length < length) {
            cArr = new char[length];
        }
        System.arraycopy(this.buffer, 0, cArr, 0, length);
        return cArr;
    }

    public String getNewLineText() {
        return this.newLine;
    }

    public String getNullText() {
        return this.nullText;
    }

    public int hashCode() {
        return Arrays.hashCode(this.buffer);
    }

    public int indexOf(char c) {
        return indexOf(c, 0);
    }

    public TextStringBuilder insert(int i3, boolean z10) {
        validateIndex(i3);
        if (z10) {
            int i10 = this.size;
            int i11 = TRUE_STRING_SIZE;
            ensureCapacity(i10 + i11);
            char[] cArr = this.buffer;
            System.arraycopy(cArr, i3, cArr, i11 + i3, this.size - i3);
            appendTrue(i3);
            return this;
        }
        int i12 = this.size;
        int i13 = FALSE_STRING_SIZE;
        ensureCapacity(i12 + i13);
        char[] cArr2 = this.buffer;
        System.arraycopy(cArr2, i3, cArr2, i13 + i3, this.size - i3);
        appendFalse(i3);
        return this;
    }

    public boolean isEmpty() {
        return this.size == 0;
    }

    public boolean isNotEmpty() {
        return this.size != 0;
    }

    public boolean isReallocated() {
        return this.reallocations > 0;
    }

    public int lastIndexOf(char c) {
        return lastIndexOf(c, this.size - 1);
    }

    public String leftString(int i3) {
        if (i3 <= 0) {
            return "";
        }
        int i10 = this.size;
        return i3 >= i10 ? new String(this.buffer, 0, i10) : new String(this.buffer, 0, i3);
    }

    @Override // java.lang.CharSequence
    public int length() {
        return this.size;
    }

    public String midString(int i3, int i10) {
        int i11;
        if (i3 < 0) {
            i3 = 0;
        }
        if (i10 <= 0 || i3 >= (i11 = this.size)) {
            return "";
        }
        return i11 <= i3 + i10 ? new String(this.buffer, i3, i11 - i3) : new String(this.buffer, i3, i10);
    }

    public TextStringBuilder minimizeCapacity() {
        int length = this.buffer.length;
        int i3 = this.size;
        if (length > i3) {
            reallocate(i3);
        }
        return this;
    }

    public int readFrom(CharBuffer charBuffer) throws IOException {
        int i3 = this.size;
        int iRemaining = charBuffer.remaining();
        ensureCapacity(this.size + iRemaining);
        charBuffer.get(this.buffer, this.size, iRemaining);
        int i10 = this.size + iRemaining;
        this.size = i10;
        return i10 - i3;
    }

    public TextStringBuilder replace(int i3, int i10, String str) {
        int iValidateRange = validateRange(i3, i10);
        replaceImpl(i3, iValidateRange, iValidateRange - i3, str, str == null ? 0 : str.length());
        return this;
    }

    public TextStringBuilder replaceAll(char c, char c10) {
        if (c != c10) {
            for (int i3 = 0; i3 < this.size; i3++) {
                char[] cArr = this.buffer;
                if (cArr[i3] == c) {
                    cArr[i3] = c10;
                }
            }
        }
        return this;
    }

    public TextStringBuilder replaceFirst(char c, char c10) {
        if (c != c10) {
            for (int i3 = 0; i3 < this.size; i3++) {
                char[] cArr = this.buffer;
                if (cArr[i3] == c) {
                    cArr[i3] = c10;
                    return this;
                }
            }
        }
        return this;
    }

    public TextStringBuilder reverse() {
        int i3 = this.size;
        if (i3 != 0) {
            int i10 = i3 / 2;
            char[] cArr = this.buffer;
            int i11 = i3 - 1;
            int i12 = 0;
            while (i12 < i10) {
                char c = cArr[i12];
                cArr[i12] = cArr[i11];
                cArr[i11] = c;
                i12++;
                i11--;
            }
        }
        return this;
    }

    public String rightString(int i3) {
        if (i3 <= 0) {
            return "";
        }
        int i10 = this.size;
        return i3 >= i10 ? new String(this.buffer, 0, i10) : new String(this.buffer, i10 - i3, i3);
    }

    public TextStringBuilder set(CharSequence charSequence) {
        clear();
        append(charSequence);
        return this;
    }

    public TextStringBuilder setCharAt(int i3, char c) {
        validateIndex(i3);
        this.buffer[i3] = c;
        return this;
    }

    public TextStringBuilder setLength(int i3) {
        if (i3 < 0) {
            throw new StringIndexOutOfBoundsException(i3);
        }
        int i10 = this.size;
        if (i3 < i10) {
            this.size = i3;
            return this;
        }
        if (i3 > i10) {
            ensureCapacity(i3);
            int i11 = this.size;
            this.size = i3;
            Arrays.fill(this.buffer, i11, i3, (char) 0);
        }
        return this;
    }

    public TextStringBuilder setNewLineText(String str) {
        this.newLine = str;
        return this;
    }

    public TextStringBuilder setNullText(String str) {
        if (str != null && str.isEmpty()) {
            str = null;
        }
        this.nullText = str;
        return this;
    }

    public int size() {
        return this.size;
    }

    public boolean startsWith(String str) {
        if (str == null) {
            return false;
        }
        int length = str.length();
        if (length == 0) {
            return true;
        }
        if (length > this.size) {
            return false;
        }
        for (int i3 = 0; i3 < length; i3++) {
            if (this.buffer[i3] != str.charAt(i3)) {
                return false;
            }
        }
        return true;
    }

    @Override // java.lang.CharSequence
    public CharSequence subSequence(int i3, int i10) {
        if (i3 < 0) {
            throw new StringIndexOutOfBoundsException(i3);
        }
        if (i10 > this.size) {
            throw new StringIndexOutOfBoundsException(i10);
        }
        if (i3 <= i10) {
            return substring(i3, i10);
        }
        throw new StringIndexOutOfBoundsException(i10 - i3);
    }

    public String substring(int i3) {
        return substring(i3, this.size);
    }

    public char[] toCharArray() {
        int i3 = this.size;
        return i3 == 0 ? org.apache.commons.lang3.b.c : Arrays.copyOf(this.buffer, i3);
    }

    @Override // java.lang.CharSequence
    public String toString() {
        return new String(this.buffer, 0, this.size);
    }

    public StringBuffer toStringBuffer() {
        StringBuffer stringBuffer = new StringBuffer(this.size);
        stringBuffer.append(this.buffer, 0, this.size);
        return stringBuffer;
    }

    public StringBuilder toStringBuilder() {
        StringBuilder sb2 = new StringBuilder(this.size);
        sb2.append(this.buffer, 0, this.size);
        return sb2;
    }

    public TextStringBuilder trim() {
        int i3 = this.size;
        if (i3 != 0) {
            char[] cArr = this.buffer;
            int i10 = 0;
            while (i10 < i3 && cArr[i10] <= ' ') {
                i10++;
            }
            while (i10 < i3 && cArr[i3 - 1] <= ' ') {
                i3--;
            }
            int i11 = this.size;
            if (i3 < i11) {
                delete(i3, i11);
            }
            if (i10 > 0) {
                delete(0, i10);
            }
        }
        return this;
    }

    public void validateIndex(int i3) {
        if (i3 < 0 || i3 >= this.size) {
            throw new StringIndexOutOfBoundsException(i3);
        }
    }

    public int validateRange(int i3, int i10) {
        if (i3 < 0) {
            throw new StringIndexOutOfBoundsException(i3);
        }
        int i11 = this.size;
        if (i10 > i11) {
            i10 = i11;
        }
        if (i3 <= i10) {
            return i10;
        }
        throw new StringIndexOutOfBoundsException("end < start");
    }

    private TextStringBuilder(char[] cArr, int i3) {
        Objects.requireNonNull(cArr, "initialBuffer");
        this.buffer = cArr;
        if (i3 < 0 || i3 > cArr.length) {
            throw new IllegalArgumentException(o.h(cArr.length, i3, ", length=", new StringBuilder("initialBuffer.length=")));
        }
        this.size = i3;
    }

    public TextStringBuilder appendFixedWidthPadLeft(Object obj, int i3, char c) {
        if (i3 > 0) {
            ensureCapacity(this.size + i3);
            String nullText = obj == null ? getNullText() : obj.toString();
            if (nullText == null) {
                nullText = "";
            }
            int length = nullText.length();
            if (length >= i3) {
                nullText.getChars(length - i3, length, this.buffer, this.size);
            } else {
                int i10 = i3 - length;
                for (int i11 = 0; i11 < i10; i11++) {
                    this.buffer[this.size + i11] = c;
                }
                nullText.getChars(0, length, this.buffer, this.size + i10);
            }
            this.size += i3;
        }
        return this;
    }

    public TextStringBuilder appendFixedWidthPadRight(Object obj, int i3, char c) {
        if (i3 > 0) {
            ensureCapacity(this.size + i3);
            String nullText = obj == null ? getNullText() : obj.toString();
            if (nullText == null) {
                nullText = "";
            }
            int length = nullText.length();
            if (length >= i3) {
                nullText.getChars(0, i3, this.buffer, this.size);
            } else {
                int i10 = i3 - length;
                nullText.getChars(0, length, this.buffer, this.size);
                for (int i11 = 0; i11 < i10; i11++) {
                    this.buffer[this.size + length + i11] = c;
                }
            }
            this.size += i3;
        }
        return this;
    }

    public TextStringBuilder appendln(char c) {
        return append(c).appendNewLine();
    }

    public String build() {
        return toString();
    }

    public boolean equals(TextStringBuilder textStringBuilder) {
        return textStringBuilder != null && Arrays.equals(this.buffer, textStringBuilder.buffer);
    }

    public int indexOf(char c, int i3) {
        int iMax = Math.max(0, i3);
        if (iMax >= this.size) {
            return -1;
        }
        char[] cArr = this.buffer;
        while (iMax < this.size) {
            if (cArr[iMax] == c) {
                return iMax;
            }
            iMax++;
        }
        return -1;
    }

    public int lastIndexOf(char c, int i3) {
        int i10 = this.size;
        if (i3 >= i10) {
            i3 = i10 - 1;
        }
        if (i3 < 0) {
            return -1;
        }
        while (i3 >= 0) {
            if (this.buffer[i3] == c) {
                return i3;
            }
            i3--;
        }
        return -1;
    }

    public String substring(int i3, int i10) {
        return new String(this.buffer, i3, validateRange(i3, i10) - i3);
    }

    public char[] toCharArray(int i3, int i10) {
        int iValidateRange = validateRange(i3, i10);
        return iValidateRange - i3 == 0 ? org.apache.commons.lang3.b.c : Arrays.copyOfRange(this.buffer, i3, iValidateRange);
    }

    public static TextStringBuilder wrap(char[] cArr, int i3) {
        return new TextStringBuilder(cArr, i3);
    }

    public TextStringBuilder appendAll(Iterator<?> it) {
        if (it != null) {
            while (it.hasNext()) {
                append(it.next());
            }
        }
        return this;
    }

    public TextStringBuilder appendSeparator(char c, char c10) {
        if (isEmpty()) {
            append(c10);
            return this;
        }
        append(c);
        return this;
    }

    public TextStringBuilder appendln(char[] cArr) {
        return append(cArr).appendNewLine();
    }

    public TextStringBuilder append(boolean z10) {
        if (z10) {
            ensureCapacity(this.size + TRUE_STRING_SIZE);
            appendTrue(this.size);
            return this;
        }
        ensureCapacity(this.size + FALSE_STRING_SIZE);
        appendFalse(this.size);
        return this;
    }

    public TextStringBuilder appendln(char[] cArr, int i3, int i10) {
        return append(cArr, i3, i10).appendNewLine();
    }

    public boolean contains(String str) {
        return indexOf(str, 0) >= 0;
    }

    public TextStringBuilder deleteFirst(String str) {
        int iIndexOf;
        int length = str == null ? 0 : str.length();
        if (length > 0 && (iIndexOf = indexOf(str, 0)) >= 0) {
            deleteImpl(iIndexOf, iIndexOf + length, length);
        }
        return this;
    }

    public int lastIndexOf(String str) {
        return lastIndexOf(str, this.size - 1);
    }

    public TextStringBuilder replace(p105hd.d dVar, String str, int i3, int i10, int i11) {
        return replaceImpl(dVar, str, i3, validateRange(i3, i10), i11);
    }

    public TextStringBuilder replaceAll(String str, String str2) {
        int length = str == null ? 0 : str.length();
        if (length > 0) {
            int length2 = str2 == null ? 0 : str2.length();
            int iIndexOf = indexOf(str, 0);
            while (iIndexOf >= 0) {
                replaceImpl(iIndexOf, iIndexOf + length, length, str2, length2);
                iIndexOf = indexOf(str, iIndexOf + length2);
            }
        }
        return this;
    }

    public TextStringBuilder replaceFirst(String str, String str2) {
        int iIndexOf;
        int length = str == null ? 0 : str.length();
        if (length <= 0 || (iIndexOf = indexOf(str, 0)) < 0) {
            return this;
        }
        replaceImpl(iIndexOf, iIndexOf + length, length, str2, str2 != null ? str2.length() : 0);
        return this;
    }

    public <T> TextStringBuilder appendAll(T... tArr) {
        if (tArr != null && tArr.length > 0) {
            for (T t3 : tArr) {
                append(t3);
            }
        }
        return this;
    }

    public TextStringBuilder appendln(double d10) {
        return append(d10).appendNewLine();
    }

    public boolean contains(p105hd.d dVar) {
        return indexOf(dVar, 0) >= 0;
    }

    public void getChars(int i3, int i10, char[] cArr, int i11) {
        if (i3 >= 0) {
            if (i10 < 0 || i10 > length()) {
                throw new StringIndexOutOfBoundsException(i10);
            }
            if (i3 <= i10) {
                System.arraycopy(this.buffer, i3, cArr, i11, i10 - i3);
                return;
            }
            throw new StringIndexOutOfBoundsException("end < start");
        }
        throw new StringIndexOutOfBoundsException(i3);
    }

    public int lastIndexOf(String str, int i3) {
        int i10 = this.size;
        if (i3 >= i10) {
            i3 = i10 - 1;
        }
        if (str != null && i3 >= 0) {
            int length = str.length();
            if (length > 0 && length <= this.size) {
                if (length == 1) {
                    return lastIndexOf(str.charAt(0), i3);
                }
                for (int i11 = (i3 - length) + 1; i11 >= 0; i11--) {
                    for (int i12 = 0; i12 < length; i12++) {
                        if (str.charAt(i12) != this.buffer[i11 + i12]) {
                        }
                    }
                    return i11;
                }
            }
            if (length == 0) {
                return i3;
            }
        }
        return -1;
    }

    private TextStringBuilder replaceImpl(p105hd.d dVar, String str, int i3, int i10, int i11) {
        String str2;
        if (dVar != null && this.size != 0) {
            int length = str == null ? 0 : str.length();
            int i12 = i3;
            while (i12 < i10 && i11 != 0) {
                int iA = dVar.a(this.buffer, i12);
                if (iA > 0) {
                    str2 = str;
                    replaceImpl(i12, i12 + iA, iA, str2, length);
                    i10 = (i10 - iA) + length;
                    i12 = (i12 + length) - 1;
                    if (i11 > 0) {
                        i11--;
                    }
                } else {
                    str2 = str;
                }
                i12++;
                str = str2;
            }
        }
        return this;
    }

    public TextStringBuilder appendSeparator(char c, int i3) {
        if (i3 > 0) {
            append(c);
        }
        return this;
    }

    public TextStringBuilder appendln(float f10) {
        return append(f10).appendNewLine();
    }

    public TextStringBuilder deleteAll(String str) {
        int length = str == null ? 0 : str.length();
        if (length > 0) {
            int iIndexOf = indexOf(str, 0);
            while (iIndexOf >= 0) {
                deleteImpl(iIndexOf, iIndexOf + length, length);
                iIndexOf = indexOf(str, iIndexOf);
            }
        }
        return this;
    }

    public int readFrom(Readable readable) throws IOException {
        if (readable instanceof Reader) {
            return readFrom((Reader) readable);
        }
        if (readable instanceof CharBuffer) {
            return readFrom((CharBuffer) readable);
        }
        int i3 = this.size;
        while (true) {
            ensureCapacity(this.size + 1);
            char[] cArr = this.buffer;
            int i10 = this.size;
            int i11 = readable.read(CharBuffer.wrap(cArr, i10, cArr.length - i10));
            if (i11 == -1) {
                return this.size - i3;
            }
            this.size += i11;
        }
    }

    public TextStringBuilder appendSeparator(String str) {
        return appendSeparator(str, (String) null);
    }

    public TextStringBuilder appendWithSeparators(Iterator<?> it, String str) {
        if (it != null) {
            String string = Objects.toString(str, "");
            while (it.hasNext()) {
                append(it.next());
                if (it.hasNext()) {
                    append(string);
                }
            }
        }
        return this;
    }

    public TextStringBuilder appendln(int i3) {
        return append(i3).appendNewLine();
    }

    public TextStringBuilder deleteFirst(p105hd.d dVar) {
        return replace(dVar, null, 0, this.size, 1);
    }

    public int indexOf(String str) {
        return indexOf(str, 0);
    }

    @Override // java.lang.Appendable
    public TextStringBuilder append(char c) {
        ensureCapacity(length() + 1);
        char[] cArr = this.buffer;
        int i3 = this.size;
        this.size = i3 + 1;
        cArr[i3] = c;
        return this;
    }

    public TextStringBuilder appendSeparator(String str, int i3) {
        if (str != null && i3 > 0) {
            append(str);
        }
        return this;
    }

    public TextStringBuilder appendln(long j) {
        return append(j).appendNewLine();
    }

    public int indexOf(String str, int i3) {
        int iMax = Math.max(0, i3);
        if (str != null && iMax < this.size) {
            int length = str.length();
            if (length == 1) {
                return indexOf(str.charAt(0), iMax);
            }
            if (length == 0) {
                return iMax;
            }
            int i10 = this.size;
            if (length > i10) {
                return -1;
            }
            char[] cArr = this.buffer;
            int i11 = (i10 - length) + 1;
            while (iMax < i11) {
                for (int i12 = 0; i12 < length; i12++) {
                    if (str.charAt(i12) != cArr[iMax + i12]) {
                        iMax++;
                    }
                }
                return iMax;
            }
        }
        return -1;
    }

    public TextStringBuilder insert(int i3, char c) {
        validateIndex(i3);
        ensureCapacity(this.size + 1);
        char[] cArr = this.buffer;
        System.arraycopy(cArr, i3, cArr, i3 + 1, this.size - i3);
        this.buffer[i3] = c;
        this.size++;
        return this;
    }

    public TextStringBuilder replaceFirst(p105hd.d dVar, String str) {
        return replace(dVar, str, 0, this.size, 1);
    }

    public TextStringBuilder appendSeparator(String str, String str2) {
        if (isEmpty()) {
            str = str2;
        }
        if (str != null) {
            append(str);
        }
        return this;
    }

    public TextStringBuilder appendln(Object obj) {
        return append(obj).appendNewLine();
    }

    public TextStringBuilder replaceAll(p105hd.d dVar, String str) {
        return replace(dVar, str, 0, this.size, -1);
    }

    public TextStringBuilder appendln(String str) {
        return append(str).appendNewLine();
    }

    public TextStringBuilder deleteAll(p105hd.d dVar) {
        return replace(dVar, null, 0, this.size, -1);
    }

    public int lastIndexOf(p105hd.d dVar) {
        return lastIndexOf(dVar, this.size);
    }

    public TextStringBuilder append(char[] cArr) {
        if (cArr == null) {
            return appendNull();
        }
        int length = cArr.length;
        if (length > 0) {
            int length2 = length();
            ensureCapacity(length2 + length);
            System.arraycopy(cArr, 0, this.buffer, length2, length);
            this.size += length;
        }
        return this;
    }

    public TextStringBuilder appendln(String str, int i3, int i10) {
        return append(str, i3, i10).appendNewLine();
    }

    public int lastIndexOf(p105hd.d dVar, int i3) {
        int i10 = this.size;
        if (i3 >= i10) {
            i3 = i10 - 1;
        }
        if (dVar == null || i3 < 0) {
            return -1;
        }
        char[] cArr = this.buffer;
        while (i3 >= 0) {
            if (dVar.a(cArr, i3) > 0) {
                return i3;
            }
            i3--;
        }
        return -1;
    }

    public TextStringBuilder appendWithSeparators(Object[] objArr, String str) {
        if (objArr != null && objArr.length > 0) {
            String string = Objects.toString(str, "");
            append(objArr[0]);
            for (int i3 = 1; i3 < objArr.length; i3++) {
                append(string);
                append(objArr[i3]);
            }
        }
        return this;
    }

    public TextStringBuilder appendln(String str, Object... objArr) {
        return append(str, objArr).appendNewLine();
    }

    public TextStringBuilder(CharSequence charSequence) {
        this(j.f(charSequence) + 32);
        if (charSequence != null) {
            append(charSequence);
        }
    }

    public TextStringBuilder appendln(StringBuffer stringBuffer) {
        return append(stringBuffer).appendNewLine();
    }

    public TextStringBuilder insert(int i3, char[] cArr) {
        validateIndex(i3);
        if (cArr == null) {
            return insert(i3, this.nullText);
        }
        int length = cArr.length;
        if (length > 0) {
            ensureCapacity(this.size + length);
            char[] cArr2 = this.buffer;
            System.arraycopy(cArr2, i3, cArr2, i3 + length, this.size - i3);
            System.arraycopy(cArr, 0, this.buffer, i3, length);
            this.size += length;
        }
        return this;
    }

    public TextStringBuilder appendln(StringBuffer stringBuffer, int i3, int i10) {
        return append(stringBuffer, i3, i10).appendNewLine();
    }

    public TextStringBuilder(int i3) {
        this.buffer = new char[i3 <= 0 ? 32 : i3];
    }

    public TextStringBuilder appendln(StringBuilder sb2) {
        return append(sb2).appendNewLine();
    }

    public int indexOf(p105hd.d dVar) {
        return indexOf(dVar, 0);
    }

    public TextStringBuilder appendln(StringBuilder sb2, int i3, int i10) {
        return append(sb2, i3, i10).appendNewLine();
    }

    public int indexOf(p105hd.d dVar, int i3) {
        int i10;
        int iMax = Math.max(0, i3);
        if (dVar == null || iMax >= (i10 = this.size)) {
            return -1;
        }
        char[] cArr = this.buffer;
        while (iMax < i10) {
            if (dVar.a(cArr, iMax) > 0) {
                return iMax;
            }
            iMax++;
        }
        return -1;
    }

    public int readFrom(Reader reader) throws IOException {
        int i3 = this.size;
        ensureCapacity(i3 + 1);
        char[] cArr = this.buffer;
        int i10 = this.size;
        int i11 = reader.read(cArr, i10, cArr.length - i10);
        if (i11 == -1) {
            return -1;
        }
        do {
            int i12 = this.size + i11;
            this.size = i12;
            ensureCapacity(i12 + 1);
            char[] cArr2 = this.buffer;
            int i13 = this.size;
            i11 = reader.read(cArr2, i13, cArr2.length - i13);
        } while (i11 != -1);
        return this.size - i3;
    }

    public TextStringBuilder(String str) {
        this(j.f(str) + 32);
        if (str != null) {
            append(str);
        }
    }

    public TextStringBuilder append(char[] cArr, int i3, int i10) {
        if (cArr == null) {
            return appendNull();
        }
        if (i3 >= 0 && i3 <= cArr.length) {
            if (i10 < 0 || i3 + i10 > cArr.length) {
                throw new StringIndexOutOfBoundsException(B.b(i10, "Invalid length: "));
            }
            if (i10 > 0) {
                int length = length();
                ensureCapacity(length + i10);
                System.arraycopy(cArr, i3, this.buffer, length, i10);
                this.size += i10;
            }
            return this;
        }
        throw new StringIndexOutOfBoundsException(B.b(i10, "Invalid startIndex: "));
    }

    public TextStringBuilder appendln(TextStringBuilder textStringBuilder) {
        return append(textStringBuilder).appendNewLine();
    }

    public TextStringBuilder appendln(TextStringBuilder textStringBuilder, int i3, int i10) {
        return append(textStringBuilder, i3, i10).appendNewLine();
    }

    public TextStringBuilder insert(int i3, char[] cArr, int i10, int i11) {
        validateIndex(i3);
        if (cArr == null) {
            return insert(i3, this.nullText);
        }
        if (i10 >= 0 && i10 <= cArr.length) {
            if (i11 < 0 || i10 + i11 > cArr.length) {
                throw new StringIndexOutOfBoundsException(B.b(i11, "Invalid length: "));
            }
            if (i11 > 0) {
                ensureCapacity(this.size + i11);
                char[] cArr2 = this.buffer;
                System.arraycopy(cArr2, i3, cArr2, i3 + i11, this.size - i3);
                System.arraycopy(cArr, i10, this.buffer, i3, i11);
                this.size += i11;
            }
            return this;
        }
        throw new StringIndexOutOfBoundsException(B.b(i10, "Invalid offset: "));
    }

    public int readFrom(Reader reader, int i3) throws IOException {
        if (i3 <= 0) {
            return 0;
        }
        int i10 = this.size;
        ensureCapacity(i10 + i3);
        int i11 = reader.read(this.buffer, this.size, i3);
        if (i11 == -1) {
            return -1;
        }
        do {
            i3 -= i11;
            int i12 = this.size + i11;
            this.size = i12;
            i11 = reader.read(this.buffer, i12, i3);
            if (i3 <= 0) {
                break;
            }
        } while (i11 != -1);
        return this.size - i10;
    }

    public TextStringBuilder append(CharBuffer charBuffer) {
        return append(charBuffer, 0, j.f(charBuffer));
    }

    public TextStringBuilder append(CharBuffer charBuffer, int i3, int i10) {
        if (charBuffer == null) {
            return appendNull();
        }
        if (charBuffer.hasArray()) {
            int iRemaining = charBuffer.remaining();
            if (i3 < 0 || i3 > iRemaining) {
                throw new StringIndexOutOfBoundsException("startIndex must be valid");
            }
            if (i10 >= 0 && i3 + i10 <= iRemaining) {
                int length = length();
                ensureCapacity(length + i10);
                System.arraycopy(charBuffer.array(), charBuffer.position() + charBuffer.arrayOffset() + i3, this.buffer, length, i10);
                this.size += i10;
                return this;
            }
            throw new StringIndexOutOfBoundsException("length must be valid");
        }
        append(charBuffer.toString(), i3, i10);
        return this;
    }

    public TextStringBuilder insert(int i3, double d10) {
        return insert(i3, String.valueOf(d10));
    }

    public TextStringBuilder insert(int i3, float f10) {
        return insert(i3, String.valueOf(f10));
    }

    public TextStringBuilder insert(int i3, int i10) {
        return insert(i3, String.valueOf(i10));
    }

    public TextStringBuilder insert(int i3, long j) {
        return insert(i3, String.valueOf(j));
    }

    public TextStringBuilder insert(int i3, Object obj) {
        if (obj == null) {
            return insert(i3, this.nullText);
        }
        return insert(i3, obj.toString());
    }

    public TextStringBuilder insert(int i3, String str) {
        int length;
        validateIndex(i3);
        if (str == null) {
            str = this.nullText;
        }
        if (str != null && (length = str.length()) > 0) {
            int i10 = this.size + length;
            ensureCapacity(i10);
            char[] cArr = this.buffer;
            System.arraycopy(cArr, i3, cArr, i3 + length, this.size - i3);
            this.size = i10;
            str.getChars(0, length, this.buffer, i3);
        }
        return this;
    }

    @Override // java.lang.Appendable
    public TextStringBuilder append(CharSequence charSequence) {
        if (charSequence == null) {
            return appendNull();
        }
        if (charSequence instanceof TextStringBuilder) {
            return append((TextStringBuilder) charSequence);
        }
        if (charSequence instanceof StringBuilder) {
            return append((StringBuilder) charSequence);
        }
        if (charSequence instanceof StringBuffer) {
            return append((StringBuffer) charSequence);
        }
        if (charSequence instanceof CharBuffer) {
            return append((CharBuffer) charSequence);
        }
        return append(charSequence.toString());
    }

    @Override // java.lang.Appendable
    public TextStringBuilder append(CharSequence charSequence, int i3, int i10) {
        if (charSequence == null) {
            return appendNull();
        }
        if (i10 <= 0) {
            throw new StringIndexOutOfBoundsException("endIndex must be valid");
        }
        if (i3 < i10) {
            return append(charSequence.toString(), i3, i10 - i3);
        }
        throw new StringIndexOutOfBoundsException("endIndex must be greater than startIndex");
    }

    public TextStringBuilder append(double d10) {
        return append(String.valueOf(d10));
    }

    public TextStringBuilder append(float f10) {
        return append(String.valueOf(f10));
    }

    public TextStringBuilder append(int i3) {
        return append(String.valueOf(i3));
    }

    public TextStringBuilder append(long j) {
        return append(String.valueOf(j));
    }

    public TextStringBuilder append(Object obj) {
        if (obj == null) {
            return appendNull();
        }
        if (obj instanceof CharSequence) {
            return append((CharSequence) obj);
        }
        return append(obj.toString());
    }

    public TextStringBuilder append(String str) {
        return append(str, 0, j.f(str));
    }

    public TextStringBuilder append(String str, int i3, int i10) {
        int i11;
        if (str == null) {
            return appendNull();
        }
        if (i3 >= 0 && i3 <= str.length()) {
            if (i10 < 0 || (i11 = i3 + i10) > str.length()) {
                throw new StringIndexOutOfBoundsException("length must be valid");
            }
            if (i10 > 0) {
                int length = length();
                ensureCapacity(length + i10);
                str.getChars(i3, i11, this.buffer, length);
                this.size += i10;
            }
            return this;
        }
        throw new StringIndexOutOfBoundsException("startIndex must be valid");
    }

    public TextStringBuilder append(String str, Object... objArr) {
        return append(String.format(str, objArr));
    }

    public TextStringBuilder append(StringBuffer stringBuffer) {
        return append(stringBuffer, 0, j.f(stringBuffer));
    }

    public TextStringBuilder append(StringBuffer stringBuffer, int i3, int i10) {
        int i11;
        if (stringBuffer == null) {
            return appendNull();
        }
        if (i3 >= 0 && i3 <= stringBuffer.length()) {
            if (i10 < 0 || (i11 = i3 + i10) > stringBuffer.length()) {
                throw new StringIndexOutOfBoundsException("length must be valid");
            }
            if (i10 > 0) {
                int length = length();
                ensureCapacity(length + i10);
                stringBuffer.getChars(i3, i11, this.buffer, length);
                this.size += i10;
            }
            return this;
        }
        throw new StringIndexOutOfBoundsException("startIndex must be valid");
    }

    public TextStringBuilder append(StringBuilder sb2) {
        return append(sb2, 0, j.f(sb2));
    }

    public TextStringBuilder append(StringBuilder sb2, int i3, int i10) {
        int i11;
        if (sb2 == null) {
            return appendNull();
        }
        if (i3 >= 0 && i3 <= sb2.length()) {
            if (i10 < 0 || (i11 = i3 + i10) > sb2.length()) {
                throw new StringIndexOutOfBoundsException("length must be valid");
            }
            if (i10 > 0) {
                int length = length();
                ensureCapacity(length + i10);
                sb2.getChars(i3, i11, this.buffer, length);
                this.size += i10;
            }
            return this;
        }
        throw new StringIndexOutOfBoundsException("startIndex must be valid");
    }

    public TextStringBuilder append(TextStringBuilder textStringBuilder) {
        return append(textStringBuilder, 0, j.f(textStringBuilder));
    }

    public TextStringBuilder append(TextStringBuilder textStringBuilder, int i3, int i10) {
        int i11;
        if (textStringBuilder == null) {
            return appendNull();
        }
        if (i3 >= 0 && i3 <= textStringBuilder.length()) {
            if (i10 < 0 || (i11 = i3 + i10) > textStringBuilder.length()) {
                throw new StringIndexOutOfBoundsException("length must be valid");
            }
            if (i10 > 0) {
                int length = length();
                ensureCapacity(length + i10);
                textStringBuilder.getChars(i3, i11, this.buffer, length);
                this.size += i10;
            }
            return this;
        }
        throw new StringIndexOutOfBoundsException("startIndex must be valid");
    }
}
