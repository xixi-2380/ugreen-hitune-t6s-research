package com.iflytek.sparkchain.utils;

import androidx.compose.foundation.text.o;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class ByteUtil {
    private static ByteBuffer buffer = ByteBuffer.allocate(8);

    public static String byteArrToHexString(byte[] bArr) {
        String string = "";
        for (byte b10 : bArr) {
            StringBuilder sbW = o.w(string);
            sbW.append(Integer.toString((b10 & 255) + 256, 16).substring(1));
            string = sbW.toString();
        }
        return string;
    }

    public static short byteArrToShort(byte[] bArr) {
        return byteArrToShort(bArr, 0);
    }

    public static int byteArrayToInt(byte[] bArr) {
        return byteArrayToInt(bArr, 0);
    }

    public static int byteArrayToShort(byte[] bArr) {
        return byteArrayToShort(bArr, 0);
    }

    public static int byteToInt(byte b10) {
        return b10 & 255;
    }

    public static long bytesToLong(byte[] bArr) {
        buffer.put(bArr, 0, bArr.length);
        buffer.flip();
        return buffer.getLong();
    }

    public static byte[] getByteArr(byte[] bArr, int i3, int i10) {
        byte[] bArr2 = new byte[i10 - i3];
        int i11 = 0;
        while (true) {
            int i12 = i3 + i11;
            if (i12 >= i10) {
                return bArr2;
            }
            bArr2[i11] = bArr[i12];
            i11++;
        }
    }

    public static String getString(byte[] bArr, String str) {
        return getString(bArr, str, null);
    }

    public static int hexStringToInt(String str) {
        return Integer.parseInt(str, 16);
    }

    public static String intToBinary(int i3) {
        return Integer.toBinaryString(i3);
    }

    public static byte intToByte(int i3) {
        return (byte) i3;
    }

    public static byte[] intToByteArray(int i3) {
        return new byte[]{(byte) ((i3 >> 24) & 255), (byte) ((i3 >> 16) & 255), (byte) ((i3 >> 8) & 255), (byte) (i3 & 255)};
    }

    public static boolean isEq(byte[] bArr, byte[] bArr2) {
        int length = bArr.length;
        if (length != bArr2.length) {
            return false;
        }
        for (int i3 = 0; i3 < length; i3++) {
            if (bArr[i3] != bArr2[i3]) {
                return false;
            }
        }
        return true;
    }

    public static byte[] longToBytes(long j) {
        buffer.putLong(0, j);
        return buffer.array();
    }

    public static void main(String[] strArr) {
        System.err.println(isEq(new byte[]{1, 2}, new byte[]{1, 2}));
    }

    public static InputStream readByteArr(byte[] bArr) {
        return new ByteArrayInputStream(bArr);
    }

    /* JADX WARN: Code duplicated, block: B:28:0x003c A[Catch: IOException -> 0x0040, TRY_LEAVE, TryCatch #6 {IOException -> 0x0040, blocks: (B:26:0x0037, B:28:0x003c), top: B:36:0x0037 }] */
    public static byte[] readInputStream(InputStream inputStream) throws Throwable {
        Throwable th;
        ByteArrayOutputStream byteArrayOutputStream;
        try {
            byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                byte[] bArr = new byte[1024];
                while (true) {
                    int i3 = inputStream.read(bArr);
                    if (i3 == -1) {
                        byte[] byteArray = byteArrayOutputStream.toByteArray();
                        try {
                            byteArrayOutputStream.close();
                            inputStream.close();
                            return byteArray;
                        } catch (IOException unused) {
                            return null;
                        }
                    }
                    byteArrayOutputStream.write(bArr, 0, i3);
                }
            } catch (IOException unused2) {
                if (byteArrayOutputStream != null) {
                    try {
                        byteArrayOutputStream.close();
                        if (inputStream != null) {
                            inputStream.close();
                        }
                    } catch (IOException unused3) {
                        return null;
                    }
                } else if (inputStream != null) {
                    inputStream.close();
                }
                return null;
            } catch (Throwable th2) {
                th = th2;
                if (byteArrayOutputStream != null) {
                    try {
                        byteArrayOutputStream.close();
                    } catch (IOException unused4) {
                        return null;
                    }
                }
                if (inputStream == null) {
                    throw th;
                }
                inputStream.close();
                throw th;
            }
        } catch (IOException unused5) {
            byteArrayOutputStream = null;
        } catch (Throwable th3) {
            th = th3;
            byteArrayOutputStream = null;
        }
    }

    public static byte[] shortToByteArr(short s10) {
        byte[] bArr = new byte[2];
        for (int i3 = 0; i3 < 2; i3++) {
            bArr[i3] = (byte) ((s10 >>> ((1 - i3) * 8)) & 255);
        }
        return bArr;
    }

    public static short byteArrToShort(byte[] bArr, int i3) {
        return (short) ((bArr[i3 + 1] & 255) | (bArr[i3] << 8));
    }

    public static int byteArrayToInt(byte[] bArr, int i3) {
        return ((bArr[i3 + 3] & 255) << 24) | (bArr[i3] & 255) | ((bArr[i3 + 1] & 255) << 8) | ((bArr[i3 + 2] & 255) << 16);
    }

    public static short byteArrayToShort(byte[] bArr, int i3) {
        return (short) ((bArr[i3] & 255) | (bArr[i3 + 1] & 65280));
    }

    public static String getString(byte[] bArr, String str, String str2) {
        try {
            return new String(bArr, str);
        } catch (UnsupportedEncodingException unused) {
            if (str2 == null) {
                return null;
            }
            return str2;
        }
    }

    public static void byteArrToShort(byte[] bArr, short s10, int i3) {
        bArr[i3 + 1] = (byte) (s10 >> 8);
        bArr[i3] = (byte) s10;
    }
}
