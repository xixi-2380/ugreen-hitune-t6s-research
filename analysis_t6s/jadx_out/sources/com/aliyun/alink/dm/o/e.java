package com.aliyun.alink.dm.o;

import androidx.compose.foundation.text.o;
import com.jieli.jl_rcsp.util.CHexConver;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Random;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected static final char[] f14904a = CHexConver.f23459b.toCharArray();

    public static String a(String str) {
        StringBuilder sbW = o.w(str);
        sbW.append(a(32));
        String string = sbW.toString();
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("SHA256");
            messageDigest.update(string.getBytes());
            return a(messageDigest.digest());
        } catch (NoSuchAlgorithmException | Exception unused) {
            return a(32);
        }
    }

    public static String a(int i3) {
        Random random = new Random();
        StringBuffer stringBuffer = new StringBuffer();
        for (int i10 = 0; i10 < i3; i10++) {
            stringBuffer.append(f14904a[random.nextInt(16)]);
        }
        return stringBuffer.toString();
    }

    public static String a(byte[] bArr, String str) throws NoSuchAlgorithmException {
        MessageDigest messageDigest = MessageDigest.getInstance(str);
        messageDigest.update(bArr);
        return a(messageDigest.digest());
    }

    public static String a(byte[] bArr) {
        char[] cArr = new char[bArr.length * 2];
        for (int i3 = 0; i3 < bArr.length; i3++) {
            byte b10 = bArr[i3];
            int i10 = i3 * 2;
            char[] cArr2 = f14904a;
            cArr[i10] = cArr2[(b10 & 255) >>> 4];
            cArr[i10 + 1] = cArr2[b10 & 15];
        }
        return new String(cArr);
    }
}
