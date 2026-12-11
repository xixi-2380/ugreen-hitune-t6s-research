package com.iflytek.sparkchain.utils;

import com.iflytek.sparkchain.utils.log.LogUtil;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.math.BigInteger;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.security.MessageDigest;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;
import org.apache.commons.codec.digest.MessageDigestAlgorithms;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class Encrypter {
    public static final int BUFFER_SIZE = 1024;
    public static final byte GZIP_KEY = 5;
    private static final String RSA_PUBLIC_KEY = "MIGfMA0GCSqGSIb3DQEBAQUAA4GNADCBiQKBgQCt8H0BF3SquJmk6xIo2bTldgvtazLIeSbR4cle\np7zeUAtI/mC7UgFl8xXFCTemVambyQFnM5GsZOI1BpAMJO7N/YHRX7hvCZG6D0rEXQEdKXhKFIBQ\nmOYRYZP042vWRcKZ6iQLdLYmyg6tIzjYVfH0f6YX8OLIU7fy0TA/c88rzwIDAQAB";
    private static final int SDK_VERSION_KITKAT = 19;

    public static synchronized String MD5(String str) {
        StringBuffer stringBuffer;
        try {
            try {
                MessageDigest messageDigest = MessageDigest.getInstance(MessageDigestAlgorithms.MD5);
                char[] charArray = str.toCharArray();
                byte[] bArr = new byte[charArray.length];
                for (int i3 = 0; i3 < charArray.length; i3++) {
                    bArr[i3] = (byte) charArray[i3];
                }
                byte[] bArrDigest = messageDigest.digest(bArr);
                stringBuffer = new StringBuffer();
                for (byte b10 : bArrDigest) {
                    int i10 = b10 & 255;
                    if (i10 < 16) {
                        stringBuffer.append("0");
                    }
                    stringBuffer.append(Integer.toHexString(i10));
                }
            } catch (Exception e10) {
                LogUtil.e(e10);
                return "";
            }
        } catch (Throwable th) {
            throw th;
        }
        return stringBuffer.toString();
    }

    public static int byteArrayToInt(byte[] bArr) {
        int i3 = 0;
        for (int i10 = 0; i10 < 4; i10++) {
            i3 += (bArr[i10] & 255) << ((3 - i10) * 8);
        }
        return i3;
    }

    public static synchronized String cut16MD5(String str) {
        try {
            LogUtil.d("cut16MD5 start:" + str);
            String strMD5 = MD5(str);
            LogUtil.d("cut16MD5 start:" + strMD5);
            StringBuffer stringBuffer = new StringBuffer();
            if (strMD5 != null && strMD5.length() != 0) {
                LogUtil.d("cut16MD5 md5 size is:" + strMD5.length());
                for (int i3 = 0; i3 < strMD5.length(); i3++) {
                    if (i3 % 2 == 0) {
                        LogUtil.d("cut16MD5 result i:" + strMD5.charAt(i3));
                        stringBuffer.append(strMD5.charAt(i3));
                    }
                    LogUtil.d("cut16MD5 result i = :" + i3);
                }
                LogUtil.d("cut16MD5 result:" + ((Object) stringBuffer));
                return stringBuffer.toString();
            }
            return null;
        } catch (Throwable th) {
            throw th;
        }
    }

    public static byte[] encrypt(byte[] bArr) {
        try {
            byte[] encoded = AESUtil.generateKey().getEncoded();
            byte[] bArrEncrypt = bArr != null ? AESUtil.encrypt(zip(bArr), encoded) : null;
            byte[] bArrEncryptByPublicKey = RSAUtil.encryptByPublicKey(encoded, RSAUtil.loadPublicKey(RSA_PUBLIC_KEY));
            if (bArrEncryptByPublicKey != null && bArrEncrypt != null) {
                int length = bArrEncryptByPublicKey.length;
                int length2 = bArrEncrypt.length;
                byte[] bArr2 = new byte[length + length2 + 10];
                bArr2[0] = 1;
                System.arraycopy(intToByteArray(length), 0, bArr2, 1, 4);
                System.arraycopy(bArrEncryptByPublicKey, 0, bArr2, 5, length);
                bArr2[length + 5] = 3;
                System.arraycopy(intToByteArray(length2), 0, bArr2, length + 6, 4);
                System.arraycopy(bArrEncrypt, 0, bArr2, length + 10, length2);
                return bArr2;
            }
        } catch (Exception unused) {
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:37:0x005c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:43:? A[SYNTHETIC] */
    public static String getFileMd5(File file) throws Throwable {
        Throwable th;
        Exception exc;
        FileInputStream fileInputStream;
        FileInputStream fileInputStream2 = null;
        try {
            if (!file.exists()) {
                return null;
            }
            try {
                fileInputStream = new FileInputStream(file);
                try {
                    MappedByteBuffer map = fileInputStream.getChannel().map(FileChannel.MapMode.READ_ONLY, 0L, file.length());
                    MessageDigest messageDigest = MessageDigest.getInstance(MessageDigestAlgorithms.MD5);
                    messageDigest.update(map);
                    String string = new BigInteger(1, messageDigest.digest()).toString(16);
                    fileInputStream.close();
                    return string;
                } catch (Exception e10) {
                    exc = e10;
                    try {
                        exc.printStackTrace();
                        if (fileInputStream != null) {
                            fileInputStream.close();
                        }
                        return null;
                    } catch (Throwable th2) {
                        th = th2;
                        fileInputStream2 = fileInputStream;
                        fileInputStream = fileInputStream2;
                        if (fileInputStream == null) {
                            throw th;
                        }
                        try {
                            fileInputStream.close();
                            throw th;
                        } catch (IOException e11) {
                            e11.printStackTrace();
                            throw th;
                        }
                    }
                } catch (Throwable th3) {
                    th = th3;
                    if (fileInputStream == null) {
                        throw th;
                    }
                    fileInputStream.close();
                    throw th;
                }
            } catch (Exception e12) {
                exc = e12;
                fileInputStream = null;
            } catch (Throwable th4) {
                th = th4;
                fileInputStream = fileInputStream2;
                if (fileInputStream == null) {
                    throw th;
                }
                fileInputStream.close();
                throw th;
            }
        } catch (IOException e13) {
            e13.printStackTrace();
        }
    }

    public static byte[] intToByteArray(int i3) {
        return new byte[]{(byte) ((i3 >> 24) & 255), (byte) ((i3 >> 16) & 255), (byte) ((i3 >> 8) & 255), (byte) (i3 & 255)};
    }

    public static byte[] lightcode(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        for (int i3 = 0; i3 < bArr.length; i3++) {
            bArr[i3] = (byte) (bArr[i3] ^ 5);
        }
        return bArr;
    }

    /* JADX WARN: Code duplicated, block: B:39:0x003b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    private static byte[] zip(byte[] bArr) throws Throwable {
        GZIPOutputStream gZIPOutputStream;
        byte[] byteArray = null;
        byteArray = null;
        byteArray = null;
        GZIPOutputStream gZIPOutputStream2 = null;
        if (bArr == null) {
            return null;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            try {
                gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
                try {
                    gZIPOutputStream.write(bArr);
                    gZIPOutputStream.finish();
                    byteArray = byteArrayOutputStream.toByteArray();
                    gZIPOutputStream.close();
                } catch (IOException e10) {
                    e = e10;
                    try {
                        e.printStackTrace();
                        if (gZIPOutputStream != null) {
                            gZIPOutputStream.close();
                        }
                    } catch (Throwable th) {
                        th = th;
                        gZIPOutputStream2 = gZIPOutputStream;
                        gZIPOutputStream = gZIPOutputStream2;
                        if (gZIPOutputStream != null) {
                            try {
                                gZIPOutputStream.close();
                            } catch (IOException e11) {
                                e11.printStackTrace();
                                throw th;
                            }
                        }
                        byteArrayOutputStream.close();
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    if (gZIPOutputStream != null) {
                        gZIPOutputStream.close();
                    }
                    byteArrayOutputStream.close();
                    throw th;
                }
            } catch (IOException e12) {
                e12.printStackTrace();
            }
        } catch (IOException e13) {
            e = e13;
            gZIPOutputStream = null;
        } catch (Throwable th3) {
            th = th3;
            gZIPOutputStream = gZIPOutputStream2;
            if (gZIPOutputStream != null) {
                gZIPOutputStream.close();
            }
            byteArrayOutputStream.close();
            throw th;
        }
        byteArrayOutputStream.close();
        return byteArray;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3, types: [java.util.zip.GZIPInputStream] */
    /* JADX WARN: Type inference failed for: r9v1, types: [java.io.ByteArrayOutputStream, java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r9v10 */
    /* JADX WARN: Type inference failed for: r9v11 */
    /* JADX WARN: Type inference failed for: r9v12 */
    /* JADX WARN: Type inference failed for: r9v13 */
    /* JADX WARN: Type inference failed for: r9v14 */
    /* JADX WARN: Type inference failed for: r9v15 */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v3, types: [java.io.ByteArrayOutputStream] */
    /* JADX WARN: Type inference failed for: r9v6 */
    /* JADX WARN: Type inference failed for: r9v7 */
    /* JADX WARN: Type inference failed for: r9v9 */
    public static byte[] zip5xDecode(byte[] bArr) throws Throwable {
        IOException iOException;
        byte[] bArr2;
        Throwable th;
        ?? r3;
        ?? r10;
        ?? r11;
        byte[] byteArray = null;
        byteArray = null;
        GZIPInputStream gZIPInputStream = null;
        if (bArr == null) {
            return null;
        }
        for (int i3 = 0; i3 < bArr.length; i3++) {
            bArr[i3] = (byte) (bArr[i3] ^ 5);
        }
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
        ?? byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            try {
                GZIPInputStream gZIPInputStream2 = new GZIPInputStream(byteArrayInputStream);
                try {
                    byte[] bArr3 = new byte[1024];
                    while (true) {
                        int i10 = gZIPInputStream2.read(bArr3, 0, 1024);
                        if (i10 == -1) {
                            break;
                        }
                        byteArrayOutputStream.write(bArr3, 0, i10);
                    }
                    byteArray = byteArrayOutputStream.toByteArray();
                    byteArrayOutputStream.flush();
                    try {
                        gZIPInputStream2.close();
                        byteArrayInputStream.close();
                        byteArrayOutputStream.close();
                        byteArrayOutputStream = byteArrayOutputStream;
                    } catch (IOException e10) {
                        LogUtil.e(e10);
                        byteArrayOutputStream = e10;
                    }
                } catch (IOException e11) {
                    bArr2 = byteArray;
                    gZIPInputStream = gZIPInputStream2;
                    iOException = e11;
                    LogUtil.e(iOException);
                    if (gZIPInputStream != null) {
                        try {
                            gZIPInputStream.close();
                        } catch (IOException e12) {
                            LogUtil.e(e12);
                            r11 = e12;
                            byteArray = bArr2;
                            byteArrayOutputStream = r11;
                            return byteArray;
                        }
                    }
                    byteArrayInputStream.close();
                    byteArrayOutputStream.close();
                    r11 = byteArrayOutputStream;
                    byteArray = bArr2;
                    byteArrayOutputStream = r11;
                } catch (Throwable th2) {
                    th = th2;
                    r3 = gZIPInputStream2;
                    r10 = byteArrayOutputStream;
                    if (r3 != 0) {
                        try {
                            r3.close();
                        } catch (IOException e13) {
                            LogUtil.e(e13);
                            throw th;
                        }
                    }
                    byteArrayInputStream.close();
                    r10.close();
                    throw th;
                }
            } catch (Throwable th3) {
                byte[] bArr4 = byteArray;
                th = th3;
                r3 = bArr4;
                r10 = byteArrayOutputStream;
            }
        } catch (IOException e14) {
            iOException = e14;
            bArr2 = null;
        }
        return byteArray;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r2v4, types: [java.io.OutputStream, java.util.zip.GZIPOutputStream] */
    public static byte[] zip5xEncode(byte[] bArr) throws Throwable {
        byte[] bArr2;
        ?? gZIPOutputStream;
        byte[] byteArray = null;
        byteArray = null;
        ?? r3 = 0;
        if (bArr == null) {
            return null;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            try {
                gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
                try {
                    gZIPOutputStream.write(bArr);
                    gZIPOutputStream.finish();
                    byteArray = byteArrayOutputStream.toByteArray();
                    for (int i3 = 0; i3 < byteArray.length; i3++) {
                        byteArray[i3] = (byte) (byteArray[i3] ^ 5);
                    }
                    try {
                        gZIPOutputStream.close();
                        byteArrayOutputStream.close();
                    } catch (IOException e10) {
                        LogUtil.e(e10);
                    }
                } catch (IOException e11) {
                    e = e11;
                    bArr2 = byteArray;
                    r3 = gZIPOutputStream;
                    LogUtil.e(e);
                    if (r3 != 0) {
                        try {
                            r3.close();
                        } catch (IOException e12) {
                            LogUtil.e(e12);
                            byteArray = bArr2;
                            return byteArray;
                        }
                    }
                    byteArrayOutputStream.close();
                    byteArray = bArr2;
                } catch (Throwable th) {
                    th = th;
                    if (gZIPOutputStream != 0) {
                        try {
                            gZIPOutputStream.close();
                        } catch (IOException e13) {
                            LogUtil.e(e13);
                            throw th;
                        }
                    }
                    byteArrayOutputStream.close();
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                gZIPOutputStream = byteArray;
            }
        } catch (IOException e14) {
            e = e14;
            bArr2 = null;
        }
        return byteArray;
    }
}
