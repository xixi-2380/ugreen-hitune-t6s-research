package org.apache.commons.lang3.text;

import java.io.IOException;
import java.io.Reader;
import java.io.Serializable;
import java.io.Writer;
import java.lang.reflect.Array;
import java.nio.CharBuffer;
import java.util.Iterator;
import java.util.Objects;
import p167n.B;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
@Deprecated
public class StrBuilder implements CharSequence, Appendable, Serializable {
    static final int CAPACITY = 32;
    private static final long serialVersionUID = 7628716375283629643L;
    protected char[] buffer;
    private String newLine;
    private String nullText;
    protected int size;

    public StrBuilder() {
        this(32);
    }

    private void deleteImpl(int i3, int i10, int i11) {
        char[] cArr = this.buffer;
        System.arraycopy(cArr, i10, cArr, i3, this.size - i10);
        this.size -= i11;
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

    public StrBuilder appendAll(Iterable<?> iterable) {
        if (iterable != null) {
            Iterator<?> it = iterable.iterator();
            while (it.hasNext()) {
                append(it.next());
            }
        }
        return this;
    }

    public StrBuilder appendFixedWidthPadLeft(Object obj, int i3, char c) {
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

    public StrBuilder appendFixedWidthPadRight(Object obj, int i3, char c) {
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

    public StrBuilder appendNewLine() {
        String str = this.newLine;
        if (str != null) {
            return append(str);
        }
        append(System.lineSeparator());
        return this;
    }

    public StrBuilder appendNull() {
        String str = this.nullText;
        return str == null ? this : append(str);
    }

    public StrBuilder appendPadding(int i3, char c) {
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

    public StrBuilder appendSeparator(String str) {
        return appendSeparator(str, (String) null);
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

    public StrBuilder appendWithSeparators(Object[] objArr, String str) {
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

    public StrBuilder appendln(Object obj) {
        return append(obj).appendNewLine();
    }

    public Reader asReader() {
        return new a(this, 0);
    }

    public h asTokenizer() {
        return new b(this);
    }

    public Writer asWriter() {
        return new c(this, 0);
    }

    public int capacity() {
        return this.buffer.length;
    }

    @Override // java.lang.CharSequence
    public char charAt(int i3) {
        if (i3 < 0 || i3 >= length()) {
            throw new StringIndexOutOfBoundsException(i3);
        }
        return this.buffer[i3];
    }

    public StrBuilder clear() {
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

    public StrBuilder delete(int i3, int i10) {
        int iValidateRange = validateRange(i3, i10);
        int i11 = iValidateRange - i3;
        if (i11 > 0) {
            deleteImpl(i3, iValidateRange, i11);
        }
        return this;
    }

    public StrBuilder deleteAll(char c) {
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

    public StrBuilder deleteCharAt(int i3) {
        if (i3 < 0 || i3 >= this.size) {
            throw new StringIndexOutOfBoundsException(i3);
        }
        deleteImpl(i3, i3 + 1, 1);
        return this;
    }

    public StrBuilder deleteFirst(char c) {
        for (int i3 = 0; i3 < this.size; i3++) {
            if (this.buffer[i3] == c) {
                deleteImpl(i3, i3 + 1, 1);
                return this;
            }
        }
        return this;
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

    public StrBuilder ensureCapacity(int i3) {
        char[] cArr = this.buffer;
        if (i3 > cArr.length) {
            char[] cArr2 = new char[i3 * 2];
            this.buffer = cArr2;
            System.arraycopy(cArr, 0, cArr2, 0, this.size);
        }
        return this;
    }

    public boolean equals(StrBuilder strBuilder) {
        int i3;
        if (this == strBuilder) {
            return true;
        }
        if (strBuilder == null || (i3 = this.size) != strBuilder.size) {
            return false;
        }
        char[] cArr = this.buffer;
        char[] cArr2 = strBuilder.buffer;
        for (int i10 = i3 - 1; i10 >= 0; i10--) {
            if (cArr[i10] != cArr2[i10]) {
                return false;
            }
        }
        return true;
    }

    public boolean equalsIgnoreCase(StrBuilder strBuilder) {
        if (this == strBuilder) {
            return true;
        }
        int i3 = this.size;
        if (i3 != strBuilder.size) {
            return false;
        }
        char[] cArr = this.buffer;
        char[] cArr2 = strBuilder.buffer;
        for (int i10 = i3 - 1; i10 >= 0; i10--) {
            char c = cArr[i10];
            char c10 = cArr2[i10];
            if (c != c10 && Character.toUpperCase(c) != Character.toUpperCase(c10)) {
                return false;
            }
        }
        return true;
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
        char[] cArr = this.buffer;
        int i3 = 0;
        for (int i10 = this.size - 1; i10 >= 0; i10--) {
            i3 = (i3 * 31) + cArr[i10];
        }
        return i3;
    }

    public int indexOf(char c) {
        return indexOf(c, 0);
    }

    public StrBuilder insert(int i3, Object obj) {
        return obj == null ? insert(i3, this.nullText) : insert(i3, obj.toString());
    }

    public boolean isEmpty() {
        return this.size == 0;
    }

    public boolean isNotEmpty() {
        return this.size > 0;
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

    public StrBuilder minimizeCapacity() {
        if (this.buffer.length > length()) {
            char[] cArr = this.buffer;
            char[] cArr2 = new char[length()];
            this.buffer = cArr2;
            System.arraycopy(cArr, 0, cArr2, 0, this.size);
        }
        return this;
    }

    public int readFrom(Readable readable) throws IOException {
        int i3 = this.size;
        if (readable instanceof Reader) {
            Reader reader = (Reader) readable;
            ensureCapacity(i3 + 1);
            while (true) {
                char[] cArr = this.buffer;
                int i10 = this.size;
                int i11 = reader.read(cArr, i10, cArr.length - i10);
                if (i11 == -1) {
                    break;
                }
                int i12 = this.size + i11;
                this.size = i12;
                ensureCapacity(i12 + 1);
            }
        } else if (readable instanceof CharBuffer) {
            CharBuffer charBuffer = (CharBuffer) readable;
            int iRemaining = charBuffer.remaining();
            ensureCapacity(this.size + iRemaining);
            charBuffer.get(this.buffer, this.size, iRemaining);
            this.size += iRemaining;
        } else {
            while (true) {
                ensureCapacity(this.size + 1);
                char[] cArr2 = this.buffer;
                int i13 = this.size;
                int i14 = readable.read(CharBuffer.wrap(cArr2, i13, cArr2.length - i13));
                if (i14 == -1) {
                    break;
                }
                this.size += i14;
            }
        }
        return this.size - i3;
    }

    public StrBuilder replace(int i3, int i10, String str) {
        int iValidateRange = validateRange(i3, i10);
        replaceImpl(i3, iValidateRange, iValidateRange - i3, str, str == null ? 0 : str.length());
        return this;
    }

    public StrBuilder replaceAll(char c, char c10) {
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

    public StrBuilder replaceFirst(char c, char c10) {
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

    public StrBuilder reverse() {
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

    public StrBuilder setCharAt(int i3, char c) {
        if (i3 < 0 || i3 >= length()) {
            throw new StringIndexOutOfBoundsException(i3);
        }
        this.buffer[i3] = c;
        return this;
    }

    public StrBuilder setLength(int i3) {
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
            this.size = i3;
            for (int i11 = this.size; i11 < i3; i11++) {
                this.buffer[i11] = 0;
            }
        }
        return this;
    }

    public StrBuilder setNewLineText(String str) {
        this.newLine = str;
        return this;
    }

    public StrBuilder setNullText(String str) {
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
        if (i3 == 0) {
            return org.apache.commons.lang3.b.c;
        }
        char[] cArr = new char[i3];
        System.arraycopy(this.buffer, 0, cArr, 0, i3);
        return cArr;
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

    public StrBuilder trim() {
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
        if (i3 < 0 || i3 > this.size) {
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

    public StrBuilder(int i3) {
        this.buffer = new char[i3 <= 0 ? 32 : i3];
    }

    public StrBuilder appendSeparator(String str, String str2) {
        if (isEmpty()) {
            str = str2;
        }
        if (str != null) {
            append(str);
        }
        return this;
    }

    public StrBuilder appendln(String str) {
        return append(str).appendNewLine();
    }

    public String build() {
        return toString();
    }

    public int indexOf(char c, int i3) {
        int iMax = Math.max(i3, 0);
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

    public StrBuilder appendAll(Iterator<?> it) {
        if (it != null) {
            while (it.hasNext()) {
                append(it.next());
            }
        }
        return this;
    }

    public StrBuilder appendln(String str, int i3, int i10) {
        return append(str, i3, i10).appendNewLine();
    }

    public StrBuilder insert(int i3, String str) {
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

    public StrBuilder(String str) {
        if (str == null) {
            this.buffer = new char[32];
        } else {
            this.buffer = new char[str.length() + 32];
            append(str);
        }
    }

    public StrBuilder append(Object obj) {
        if (obj == null) {
            return appendNull();
        }
        if (obj instanceof CharSequence) {
            return append((CharSequence) obj);
        }
        return append(obj.toString());
    }

    public StrBuilder appendSeparator(char c) {
        if (isNotEmpty()) {
            append(c);
        }
        return this;
    }

    public StrBuilder appendln(String str, Object... objArr) {
        return append(str, objArr).appendNewLine();
    }

    public boolean contains(String str) {
        return indexOf(str, 0) >= 0;
    }

    public StrBuilder deleteFirst(String str) {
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

    public StrBuilder replace(g gVar, String str, int i3, int i10, int i11) {
        return replaceImpl(gVar, str, i3, validateRange(i3, i10), i11);
    }

    public StrBuilder replaceAll(String str, String str2) {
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

    public StrBuilder replaceFirst(String str, String str2) {
        int iIndexOf;
        int length = str == null ? 0 : str.length();
        if (length <= 0 || (iIndexOf = indexOf(str, 0)) < 0) {
            return this;
        }
        replaceImpl(iIndexOf, iIndexOf + length, length, str2, str2 != null ? str2.length() : 0);
        return this;
    }

    public <T> StrBuilder appendAll(T... tArr) {
        if (!((tArr == null ? 0 : Array.getLength(tArr)) == 0)) {
            for (T t3 : tArr) {
                append(t3);
            }
        }
        return this;
    }

    public StrBuilder appendln(StringBuffer stringBuffer) {
        return append(stringBuffer).appendNewLine();
    }

    public boolean contains(g gVar) {
        return indexOf(gVar, 0) >= 0;
    }

    public boolean equals(Object obj) {
        return (obj instanceof StrBuilder) && equals((StrBuilder) obj);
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

    public char[] toCharArray(int i3, int i10) {
        int iValidateRange = validateRange(i3, i10) - i3;
        if (iValidateRange == 0) {
            return org.apache.commons.lang3.b.c;
        }
        char[] cArr = new char[iValidateRange];
        System.arraycopy(this.buffer, i3, cArr, 0, iValidateRange);
        return cArr;
    }

    private StrBuilder replaceImpl(g gVar, String str, int i3, int i10, int i11) {
        String str2;
        if (gVar != null && this.size != 0) {
            int length = str == null ? 0 : str.length();
            int i12 = i3;
            while (i12 < i10 && i11 != 0) {
                int iA = gVar.a(this.buffer, i12);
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

    public StrBuilder appendSeparator(char c, char c10) {
        if (isNotEmpty()) {
            append(c);
            return this;
        }
        append(c10);
        return this;
    }

    public StrBuilder appendln(StringBuilder sb2) {
        return append(sb2).appendNewLine();
    }

    public StrBuilder deleteAll(String str) {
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

    public StrBuilder appendWithSeparators(Iterable<?> iterable, String str) {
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

    public StrBuilder appendln(StringBuilder sb2, int i3, int i10) {
        return append(sb2, i3, i10).appendNewLine();
    }

    public StrBuilder deleteFirst(g gVar) {
        return replace(gVar, null, 0, this.size, 1);
    }

    public int indexOf(String str) {
        return indexOf(str, 0);
    }

    @Override // java.lang.Appendable
    public StrBuilder append(CharSequence charSequence) {
        if (charSequence == null) {
            return appendNull();
        }
        if (charSequence instanceof StrBuilder) {
            return append((StrBuilder) charSequence);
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

    public StrBuilder appendln(StringBuffer stringBuffer, int i3, int i10) {
        return append(stringBuffer, i3, i10).appendNewLine();
    }

    public int indexOf(String str, int i3) {
        int iMax = Math.max(i3, 0);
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

    public StrBuilder replaceFirst(g gVar, String str) {
        return replace(gVar, str, 0, this.size, 1);
    }

    public StrBuilder appendFixedWidthPadLeft(int i3, int i10, char c) {
        return appendFixedWidthPadLeft(String.valueOf(i3), i10, c);
    }

    public StrBuilder appendFixedWidthPadRight(int i3, int i10, char c) {
        return appendFixedWidthPadRight(String.valueOf(i3), i10, c);
    }

    public StrBuilder appendSeparator(String str, int i3) {
        if (str != null && i3 > 0) {
            append(str);
        }
        return this;
    }

    public StrBuilder appendln(StrBuilder strBuilder) {
        return append(strBuilder).appendNewLine();
    }

    public StrBuilder replaceAll(g gVar, String str) {
        return replace(gVar, str, 0, this.size, -1);
    }

    public StrBuilder appendSeparator(char c, int i3) {
        if (i3 > 0) {
            append(c);
        }
        return this;
    }

    public StrBuilder appendln(StrBuilder strBuilder, int i3, int i10) {
        return append(strBuilder, i3, i10).appendNewLine();
    }

    public StrBuilder deleteAll(g gVar) {
        return replace(gVar, null, 0, this.size, -1);
    }

    public int lastIndexOf(g gVar) {
        return lastIndexOf(gVar, this.size);
    }

    public StrBuilder appendln(char[] cArr) {
        return append(cArr).appendNewLine();
    }

    public StrBuilder insert(int i3, char[] cArr) {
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

    public int lastIndexOf(g gVar, int i3) {
        int i10 = this.size;
        if (i3 >= i10) {
            i3 = i10 - 1;
        }
        if (gVar == null || i3 < 0) {
            return -1;
        }
        char[] cArr = this.buffer;
        while (i3 >= 0) {
            if (gVar.a(cArr, i3) > 0) {
                return i3;
            }
            i3--;
        }
        return -1;
    }

    public StrBuilder appendln(char[] cArr, int i3, int i10) {
        return append(cArr, i3, i10).appendNewLine();
    }

    public StrBuilder appendWithSeparators(Iterator<?> it, String str) {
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

    public StrBuilder appendln(boolean z10) {
        return append(z10).appendNewLine();
    }

    public StrBuilder appendln(char c) {
        return append(c).appendNewLine();
    }

    public StrBuilder appendln(int i3) {
        return append(i3).appendNewLine();
    }

    public int indexOf(g gVar) {
        return indexOf(gVar, 0);
    }

    public StrBuilder appendln(long j) {
        return append(j).appendNewLine();
    }

    public int indexOf(g gVar, int i3) {
        int i10;
        int iMax = Math.max(i3, 0);
        if (gVar == null || iMax >= (i10 = this.size)) {
            return -1;
        }
        char[] cArr = this.buffer;
        while (iMax < i10) {
            if (gVar.a(cArr, iMax) > 0) {
                return iMax;
            }
            iMax++;
        }
        return -1;
    }

    public StrBuilder appendln(float f10) {
        return append(f10).appendNewLine();
    }

    @Override // java.lang.Appendable
    public StrBuilder append(CharSequence charSequence, int i3, int i10) {
        if (charSequence == null) {
            return appendNull();
        }
        return append(charSequence.toString(), i3, i10);
    }

    public StrBuilder appendln(double d10) {
        return append(d10).appendNewLine();
    }

    public StrBuilder insert(int i3, char[] cArr, int i10, int i11) {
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

    public StrBuilder append(String str) {
        if (str == null) {
            return appendNull();
        }
        int length = str.length();
        if (length > 0) {
            int length2 = length();
            ensureCapacity(length2 + length);
            str.getChars(0, length, this.buffer, length2);
            this.size += length;
        }
        return this;
    }

    public StrBuilder append(String str, int i3, int i10) {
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

    public StrBuilder append(String str, Object... objArr) {
        return append(String.format(str, objArr));
    }

    public StrBuilder append(CharBuffer charBuffer) {
        if (charBuffer == null) {
            return appendNull();
        }
        if (charBuffer.hasArray()) {
            int iRemaining = charBuffer.remaining();
            int length = length();
            ensureCapacity(length + iRemaining);
            System.arraycopy(charBuffer.array(), charBuffer.position() + charBuffer.arrayOffset(), this.buffer, length, iRemaining);
            this.size += iRemaining;
            return this;
        }
        append(charBuffer.toString());
        return this;
    }

    public StrBuilder insert(int i3, boolean z10) {
        validateIndex(i3);
        if (z10) {
            ensureCapacity(this.size + 4);
            char[] cArr = this.buffer;
            System.arraycopy(cArr, i3, cArr, i3 + 4, this.size - i3);
            char[] cArr2 = this.buffer;
            cArr2[i3] = 't';
            cArr2[i3 + 1] = 'r';
            cArr2[i3 + 2] = 'u';
            cArr2[i3 + 3] = 'e';
            this.size += 4;
            return this;
        }
        ensureCapacity(this.size + 5);
        char[] cArr3 = this.buffer;
        System.arraycopy(cArr3, i3, cArr3, i3 + 5, this.size - i3);
        char[] cArr4 = this.buffer;
        cArr4[i3] = 'f';
        cArr4[i3 + 1] = 'a';
        cArr4[i3 + 2] = 'l';
        cArr4[i3 + 3] = 's';
        cArr4[i3 + 4] = 'e';
        this.size += 5;
        return this;
    }

    public StrBuilder append(CharBuffer charBuffer, int i3, int i10) {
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

    public StrBuilder append(StringBuffer stringBuffer) {
        if (stringBuffer == null) {
            return appendNull();
        }
        int length = stringBuffer.length();
        if (length > 0) {
            int length2 = length();
            ensureCapacity(length2 + length);
            stringBuffer.getChars(0, length, this.buffer, length2);
            this.size += length;
        }
        return this;
    }

    public StrBuilder insert(int i3, char c) {
        validateIndex(i3);
        ensureCapacity(this.size + 1);
        char[] cArr = this.buffer;
        System.arraycopy(cArr, i3, cArr, i3 + 1, this.size - i3);
        this.buffer[i3] = c;
        this.size++;
        return this;
    }

    public StrBuilder append(StringBuffer stringBuffer, int i3, int i10) {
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

    public StrBuilder insert(int i3, int i10) {
        return insert(i3, String.valueOf(i10));
    }

    public StrBuilder insert(int i3, long j) {
        return insert(i3, String.valueOf(j));
    }

    public StrBuilder insert(int i3, float f10) {
        return insert(i3, String.valueOf(f10));
    }

    public StrBuilder insert(int i3, double d10) {
        return insert(i3, String.valueOf(d10));
    }

    public StrBuilder append(StringBuilder sb2) {
        if (sb2 == null) {
            return appendNull();
        }
        int length = sb2.length();
        if (length > 0) {
            int length2 = length();
            ensureCapacity(length2 + length);
            sb2.getChars(0, length, this.buffer, length2);
            this.size += length;
        }
        return this;
    }

    public StrBuilder append(StringBuilder sb2, int i3, int i10) {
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

    public StrBuilder append(StrBuilder strBuilder) {
        if (strBuilder == null) {
            return appendNull();
        }
        int length = strBuilder.length();
        if (length > 0) {
            int length2 = length();
            ensureCapacity(length2 + length);
            System.arraycopy(strBuilder.buffer, 0, this.buffer, length2, length);
            this.size += length;
        }
        return this;
    }

    public StrBuilder append(StrBuilder strBuilder, int i3, int i10) {
        int i11;
        if (strBuilder == null) {
            return appendNull();
        }
        if (i3 >= 0 && i3 <= strBuilder.length()) {
            if (i10 < 0 || (i11 = i3 + i10) > strBuilder.length()) {
                throw new StringIndexOutOfBoundsException("length must be valid");
            }
            if (i10 > 0) {
                int length = length();
                ensureCapacity(length + i10);
                strBuilder.getChars(i3, i11, this.buffer, length);
                this.size += i10;
            }
            return this;
        }
        throw new StringIndexOutOfBoundsException("startIndex must be valid");
    }

    public StrBuilder append(char[] cArr) {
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

    public StrBuilder append(char[] cArr, int i3, int i10) {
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

    public StrBuilder append(boolean z10) {
        if (z10) {
            ensureCapacity(this.size + 4);
            char[] cArr = this.buffer;
            int i3 = this.size;
            int i10 = i3 + 1;
            this.size = i10;
            cArr[i3] = 't';
            int i11 = i3 + 2;
            this.size = i11;
            cArr[i10] = 'r';
            int i12 = i3 + 3;
            this.size = i12;
            cArr[i11] = 'u';
            this.size = i3 + 4;
            cArr[i12] = 'e';
            return this;
        }
        ensureCapacity(this.size + 5);
        char[] cArr2 = this.buffer;
        int i13 = this.size;
        int i14 = i13 + 1;
        this.size = i14;
        cArr2[i13] = 'f';
        int i15 = i13 + 2;
        this.size = i15;
        cArr2[i14] = 'a';
        int i16 = i13 + 3;
        this.size = i16;
        cArr2[i15] = 'l';
        int i17 = i13 + 4;
        this.size = i17;
        cArr2[i16] = 's';
        this.size = i13 + 5;
        cArr2[i17] = 'e';
        return this;
    }

    @Override // java.lang.Appendable
    public StrBuilder append(char c) {
        ensureCapacity(length() + 1);
        char[] cArr = this.buffer;
        int i3 = this.size;
        this.size = i3 + 1;
        cArr[i3] = c;
        return this;
    }

    public StrBuilder append(int i3) {
        return append(String.valueOf(i3));
    }

    public StrBuilder append(long j) {
        return append(String.valueOf(j));
    }

    public StrBuilder append(float f10) {
        return append(String.valueOf(f10));
    }

    public StrBuilder append(double d10) {
        return append(String.valueOf(d10));
    }
}
