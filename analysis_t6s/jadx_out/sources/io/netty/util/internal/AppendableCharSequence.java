package io.netty.util.internal;

import androidx.appcompat.widget.d1;
import androidx.compose.foundation.text.o;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class AppendableCharSequence implements CharSequence, Appendable {
    private char[] chars;
    private int pos;

    public AppendableCharSequence(int i3) {
        if (i3 < 1) {
            throw new IllegalArgumentException(d1.m(i3, "length: ", " (length: >= 1)"));
        }
        this.chars = new char[i3];
    }

    private static char[] expand(char[] cArr, int i3, int i10) {
        int length = cArr.length;
        do {
            length <<= 1;
            if (length < 0) {
                throw new IllegalStateException();
            }
        } while (i3 > length);
        char[] cArr2 = new char[length];
        System.arraycopy(cArr, 0, cArr2, 0, i10);
        return cArr2;
    }

    @Override // java.lang.CharSequence
    public char charAt(int i3) {
        if (i3 <= this.pos) {
            return this.chars[i3];
        }
        throw new IndexOutOfBoundsException();
    }

    public char charAtUnsafe(int i3) {
        return this.chars[i3];
    }

    @Override // java.lang.CharSequence
    public int length() {
        return this.pos;
    }

    public void reset() {
        this.pos = 0;
    }

    public String subStringUnsafe(int i3, int i10) {
        return new String(this.chars, i3, i10 - i3);
    }

    public String substring(int i3, int i10) {
        int i11 = i10 - i3;
        int i12 = this.pos;
        if (i3 > i12 || i11 > i12) {
            throw new IndexOutOfBoundsException();
        }
        return new String(this.chars, i3, i11);
    }

    @Override // java.lang.CharSequence
    public String toString() {
        return new String(this.chars, 0, this.pos);
    }

    @Override // java.lang.CharSequence
    public AppendableCharSequence subSequence(int i3, int i10) {
        return new AppendableCharSequence(Arrays.copyOfRange(this.chars, i3, i10));
    }

    @Override // java.lang.Appendable
    public AppendableCharSequence append(char c) {
        int i3 = this.pos;
        char[] cArr = this.chars;
        if (i3 == cArr.length) {
            char[] cArr2 = new char[cArr.length << 1];
            this.chars = cArr2;
            System.arraycopy(cArr, 0, cArr2, 0, cArr.length);
        }
        char[] cArr3 = this.chars;
        int i10 = this.pos;
        this.pos = i10 + 1;
        cArr3[i10] = c;
        return this;
    }

    @Override // java.lang.Appendable
    public AppendableCharSequence append(CharSequence charSequence) {
        return append(charSequence, 0, charSequence.length());
    }

    @Override // java.lang.Appendable
    public AppendableCharSequence append(CharSequence charSequence, int i3, int i10) {
        if (charSequence.length() >= i10) {
            int i11 = i10 - i3;
            char[] cArr = this.chars;
            int length = cArr.length;
            int i12 = this.pos;
            if (i11 > length - i12) {
                this.chars = expand(cArr, i12 + i11, i12);
            }
            if (charSequence instanceof AppendableCharSequence) {
                System.arraycopy(((AppendableCharSequence) charSequence).chars, i3, this.chars, this.pos, i11);
                this.pos += i11;
                return this;
            }
            while (i3 < i10) {
                char[] cArr2 = this.chars;
                int i13 = this.pos;
                this.pos = i13 + 1;
                cArr2[i13] = charSequence.charAt(i3);
                i3++;
            }
            return this;
        }
        throw new IndexOutOfBoundsException();
    }

    private AppendableCharSequence(char[] cArr) {
        if (cArr.length >= 1) {
            this.chars = cArr;
            this.pos = cArr.length;
            return;
        }
        throw new IllegalArgumentException(o.p(new StringBuilder("length: "), cArr.length, " (length: >= 1)"));
    }
}
