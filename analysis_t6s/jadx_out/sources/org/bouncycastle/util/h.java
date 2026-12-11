package org.bouncycastle.util;

import com.facebook.react.views.textinput.ReactEditTextInputConnectionWrapper;
import com.iflytek.sparkchain.utils.DataUtil;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.security.AccessController;

/* JADX INFO: loaded from: classes5.dex */
public abstract class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f36694a;

    static {
        try {
            try {
                f36694a = (String) AccessController.doPrivileged(new g());
            } catch (Exception unused) {
                f36694a = String.format("%n", new Object[0]);
            }
        } catch (Exception unused2) {
            f36694a = ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE;
        }
    }

    public static String a(byte[] bArr) {
        int length = bArr.length;
        char[] cArr = new char[length];
        for (int i3 = 0; i3 != length; i3++) {
            cArr[i3] = (char) (bArr[i3] & 255);
        }
        return new String(cArr);
    }

    public static byte[] b(String str) {
        int length = str.length();
        byte[] bArr = new byte[length];
        for (int i3 = 0; i3 != length; i3++) {
            bArr[i3] = (byte) str.charAt(i3);
        }
        return bArr;
    }

    public static String c(String str) {
        char[] charArray = str.toCharArray();
        boolean z10 = false;
        for (int i3 = 0; i3 != charArray.length; i3++) {
            char c = charArray[i3];
            if ('A' <= c && 'Z' >= c) {
                charArray[i3] = (char) (c + ' ');
                z10 = true;
            }
        }
        return z10 ? new String(charArray) : str;
    }

    public static void d(char[] cArr, ByteArrayOutputStream byteArrayOutputStream) throws IOException {
        int i3;
        int i10;
        int i11;
        int i12 = 0;
        while (i12 < cArr.length) {
            char c = cArr[i12];
            if (c >= 128) {
                if (c < 2048) {
                    i3 = c;
                    i10 = (c >> 6) | 192;
                } else {
                    if (c < 55296 || c > 57343) {
                        i3 = c;
                        i3 = c;
                        byteArrayOutputStream.write((c >> '\f') | 224);
                        i10 = ((c >> 6) & 63) | 128;
                    } else {
                        i12++;
                        if (i12 >= cArr.length) {
                            i3 = c;
                            throw new IllegalStateException("invalid UTF-16 codepoint");
                        }
                        char c10 = cArr[i12];
                        if (c > 56319) {
                            i3 = c;
                            throw new IllegalStateException("invalid UTF-16 codepoint");
                        }
                        i3 = c;
                        int i13 = (((c & 1023) << 10) | (c10 & 1023)) + DataUtil.SIZE_64K;
                        byteArrayOutputStream.write((i13 >> 18) | 240);
                        byteArrayOutputStream.write(((i13 >> 12) & 63) | 128);
                        byteArrayOutputStream.write(((i13 >> 6) & 63) | 128);
                        i11 = i13;
                    }
                    i3 = (i11 & 63) | 128;
                }
                byteArrayOutputStream.write(i10);
                i11 = c;
                i3 = (i11 & 63) | 128;
            }
            i3 = c;
            byteArrayOutputStream.write(i3);
            i12++;
        }
    }

    public static String e(String str) {
        char[] charArray = str.toCharArray();
        boolean z10 = false;
        for (int i3 = 0; i3 != charArray.length; i3++) {
            char c = charArray[i3];
            if ('a' <= c && 'z' >= c) {
                charArray[i3] = (char) (c - ' ');
                z10 = true;
            }
        }
        return z10 ? new String(charArray) : str;
    }
}
