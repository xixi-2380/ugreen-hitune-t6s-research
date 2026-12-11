package com.baidu.mshield.b.f;

import android.text.TextUtils;
import com.aliyun.alink.linksdk.alcs.coap.resources.LinkFormat;
import com.quick.qt.analytics.pro.az;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.security.MessageDigest;
import org.apache.commons.codec.digest.MessageDigestAlgorithms;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String[] f18384a = {"0", "1", "2", "3", "4", "5", "6", "7", "8", "9", az.av, "b", az.aF, LinkFormat.DOMAIN, "e", "f"};

    public static String a(byte b10) {
        int i3 = b10;
        if (b10 < 0) {
            i3 = b10 + 256;
        }
        StringBuilder sb2 = new StringBuilder();
        String[] strArr = f18384a;
        sb2.append(strArr[i3 / 16]);
        sb2.append(strArr[i3 % 16]);
        return sb2.toString();
    }

    public static String b(byte[] bArr) {
        if (bArr != null && bArr.length > 0) {
            try {
                return a(MessageDigest.getInstance(MessageDigestAlgorithms.MD5).digest(bArr));
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
        return null;
    }

    public static String c(byte[] bArr) {
        char[] cArr = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};
        char[] cArr2 = new char[bArr.length * 2];
        for (int i3 = 0; i3 < bArr.length; i3++) {
            byte b10 = bArr[i3];
            int i10 = i3 * 2;
            cArr2[i10] = cArr[(b10 >>> 4) & 15];
            cArr2[i10 + 1] = cArr[b10 & 15];
        }
        return new String(cArr2);
    }

    public static byte[] d(byte[] bArr) {
        if (bArr != null && bArr.length > 0) {
            try {
                return MessageDigest.getInstance(MessageDigestAlgorithms.MD5).digest(bArr);
            } catch (Throwable th) {
                com.baidu.mshield.b.c.a.a(th);
            }
        }
        return null;
    }

    public static String a(byte[] bArr) {
        StringBuffer stringBuffer = new StringBuffer();
        for (byte b10 : bArr) {
            try {
                stringBuffer.append(a(b10));
            } catch (Throwable th) {
                com.baidu.mshield.b.c.a.a(th);
            }
        }
        return stringBuffer.toString();
    }

    public static String a(String str) {
        String str2 = null;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            String str3 = new String(str);
            try {
                return a(MessageDigest.getInstance(MessageDigestAlgorithms.MD5).digest(str3.getBytes()));
            } catch (Throwable th) {
                th = th;
                str2 = str3;
                th.printStackTrace();
                return str2;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public static String a(File file) {
        FileInputStream fileInputStream;
        if (file == null || !file.exists()) {
            return null;
        }
        try {
            MessageDigest messageDigest = MessageDigest.getInstance(MessageDigestAlgorithms.MD5);
            fileInputStream = new FileInputStream(file);
            try {
                byte[] bArr = new byte[8192];
                while (true) {
                    int i3 = fileInputStream.read(bArr);
                    if (i3 != -1) {
                        messageDigest.update(bArr, 0, i3);
                    } else {
                        String strC = c(messageDigest.digest());
                        try {
                            fileInputStream.close();
                            return strC;
                        } catch (IOException e10) {
                            e10.printStackTrace();
                            return strC;
                        }
                    }
                }
            } catch (Throwable th) {
                th = th;
                try {
                    th.printStackTrace();
                    return null;
                } finally {
                    if (fileInputStream != null) {
                        try {
                            fileInputStream.close();
                        } catch (IOException e11) {
                            e11.printStackTrace();
                        }
                    }
                }
            }
        } catch (Throwable th2) {
            th = th2;
            fileInputStream = null;
        }
    }
}
