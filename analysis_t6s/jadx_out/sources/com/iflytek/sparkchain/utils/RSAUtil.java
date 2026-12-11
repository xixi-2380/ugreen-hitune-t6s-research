package com.iflytek.sparkchain.utils;

import android.util.Base64;
import androidx.compose.foundation.text.o;
import com.realsil.sdk.bbpro.params.Mmi;
import io.netty.util.internal.StringUtil;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.security.KeyFactory;
import java.security.interfaces.RSAPrivateKey;
import java.security.interfaces.RSAPublicKey;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.X509EncodedKeySpec;
import javax.crypto.Cipher;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class RSAUtil {
    private static final String ALGORITHM = "RSA";
    private static final String TRANSFORMATION = "RSA/ECB/PKCS1Padding";

    private static byte[] ASCII_To_BCD(byte[] bArr, int i3) {
        byte bAsc_to_bcd;
        byte[] bArr2 = new byte[i3 / 2];
        int i10 = 0;
        for (int i11 = 0; i11 < (i3 + 1) / 2; i11++) {
            int i12 = i10 + 1;
            bArr2[i11] = asc_to_bcd(bArr[i10]);
            if (i12 >= i3) {
                i10 = i12;
                bAsc_to_bcd = 0;
            } else {
                i10 += 2;
                bAsc_to_bcd = asc_to_bcd(bArr[i12]);
            }
            bArr2[i11] = (byte) (bAsc_to_bcd + (bArr2[i11] << 4));
        }
        return bArr2;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0020  */
    private static byte asc_to_bcd(byte b10) {
        int i3;
        if (b10 >= 48 && b10 <= 57) {
            i3 = b10 - 48;
        } else if (b10 >= 65 && b10 <= 70) {
            i3 = b10 - 55;
        } else if (b10 < 97 || b10 > 102) {
            i3 = b10 - 48;
        } else {
            i3 = b10 - 87;
        }
        return (byte) i3;
    }

    private static String bcd2Str(byte[] bArr) {
        char[] cArr = new char[bArr.length * 2];
        for (int i3 = 0; i3 < bArr.length; i3++) {
            byte b10 = bArr[i3];
            char c = (char) (((b10 & Mmi.AU_MMI_START_ROLESWAP) >> 4) & 15);
            int i10 = i3 * 2;
            cArr[i10] = (char) (c > '\t' ? c + '7' : c + '0');
            char c10 = (char) (b10 & 15);
            cArr[i10 + 1] = (char) (c10 > '\t' ? c10 + '7' : c10 + '0');
        }
        return new String(cArr);
    }

    public static String decryptByPrivateKey(String str, RSAPrivateKey rSAPrivateKey) throws Exception {
        int iBitLength = rSAPrivateKey.getModulus().bitLength() / 8;
        byte[] bytes = str.getBytes();
        String string = "";
        for (byte[] bArr : splitArray(ASCII_To_BCD(bytes, bytes.length), iBitLength)) {
            StringBuilder sbW = o.w(string);
            sbW.append(new String(decryptByPrivateKey(bArr, rSAPrivateKey)));
            string = sbW.toString();
        }
        return string;
    }

    public static String decryptByPublicKey(String str, RSAPublicKey rSAPublicKey) throws Exception {
        int iBitLength = rSAPublicKey.getModulus().bitLength() / 8;
        byte[] bytes = str.getBytes();
        String string = "";
        for (byte[] bArr : splitArray(ASCII_To_BCD(bytes, bytes.length), iBitLength)) {
            StringBuilder sbW = o.w(string);
            sbW.append(new String(decryptByPublicKey(bArr, rSAPublicKey)));
            string = sbW.toString();
        }
        return string;
    }

    public static String encryptByPrivateKey(String str, RSAPrivateKey rSAPrivateKey) throws Exception {
        String[] strArrSplitString = splitString(str, (rSAPrivateKey.getModulus().bitLength() / 8) - 11);
        StringBuilder sb2 = new StringBuilder();
        for (String str2 : strArrSplitString) {
            sb2.append(bcd2Str(encryptByPrivateKey(str2.getBytes(), rSAPrivateKey)));
        }
        return sb2.toString();
    }

    public static String encryptByPublicKey(String str, RSAPublicKey rSAPublicKey) {
        String[] strArrSplitString = splitString(str, (rSAPublicKey.getModulus().bitLength() / 8) - 11);
        StringBuilder sb2 = new StringBuilder();
        try {
            for (String str2 : strArrSplitString) {
                sb2.append(bcd2Str(encryptByPublicKey(str2.getBytes(), rSAPublicKey)));
            }
        } catch (Exception unused) {
        }
        return sb2.toString();
    }

    public static RSAPrivateKey loadPrivateKey(InputStream inputStream) throws Exception {
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream));
            StringBuilder sb2 = new StringBuilder();
            while (true) {
                String line = bufferedReader.readLine();
                if (line == null) {
                    return loadPrivateKey(sb2.toString());
                }
                if (line.charAt(0) != '-') {
                    sb2.append(line);
                    sb2.append(StringUtil.CARRIAGE_RETURN);
                }
            }
        } catch (Exception unused) {
            return null;
        }
    }

    public static RSAPublicKey loadPublicKey(InputStream inputStream) throws Exception {
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream));
            StringBuilder sb2 = new StringBuilder();
            while (true) {
                String line = bufferedReader.readLine();
                if (line == null) {
                    return loadPublicKey(sb2.toString());
                }
                if (line.charAt(0) != '-') {
                    sb2.append(line);
                    sb2.append(StringUtil.CARRIAGE_RETURN);
                }
            }
        } catch (Exception unused) {
            return null;
        }
    }

    private static byte[][] splitArray(byte[] bArr, int i3) {
        int length = bArr.length / i3;
        int length2 = bArr.length % i3;
        int i10 = length + (length2 != 0 ? 1 : 0);
        byte[][] bArr2 = new byte[i10][];
        for (int i11 = 0; i11 < i10; i11++) {
            byte[] bArr3 = new byte[i3];
            if (i11 != i10 - 1 || length2 == 0) {
                System.arraycopy(bArr, i11 * i3, bArr3, 0, i3);
            } else {
                System.arraycopy(bArr, i11 * i3, bArr3, 0, length2);
            }
            bArr2[i11] = bArr3;
        }
        return bArr2;
    }

    private static String[] splitString(String str, int i3) {
        int i10;
        int i11;
        int length = str.length() / i3;
        int length2 = str.length() % i3;
        int i12 = length + (length2 != 0 ? 1 : 0);
        String[] strArr = new String[i12];
        for (int i13 = 0; i13 < i12; i13++) {
            if (i13 != i12 - 1 || length2 == 0) {
                i10 = i13 * i3;
                i11 = i10 + i3;
            } else {
                i10 = i13 * i3;
                i11 = i10 + length2;
            }
            strArr[i13] = str.substring(i10, i11);
        }
        return strArr;
    }

    public static byte[] encryptByPrivateKey(byte[] bArr, RSAPrivateKey rSAPrivateKey) throws Exception {
        Cipher cipher = Cipher.getInstance(TRANSFORMATION);
        cipher.init(1, rSAPrivateKey);
        return cipher.doFinal(bArr);
    }

    public static byte[] encryptByPublicKey(byte[] bArr, RSAPublicKey rSAPublicKey) throws Exception {
        Cipher cipher = Cipher.getInstance(TRANSFORMATION);
        cipher.init(1, rSAPublicKey);
        return cipher.doFinal(bArr);
    }

    public static RSAPrivateKey loadPrivateKey(String str) throws Exception {
        try {
            return (RSAPrivateKey) KeyFactory.getInstance(ALGORITHM).generatePrivate(new PKCS8EncodedKeySpec(Base64.decode(str, 0)));
        } catch (Exception unused) {
            return null;
        }
    }

    public static RSAPublicKey loadPublicKey(String str) throws Exception {
        try {
            return (RSAPublicKey) KeyFactory.getInstance(ALGORITHM).generatePublic(new X509EncodedKeySpec(Base64.decode(str, 0)));
        } catch (Exception unused) {
            return null;
        }
    }

    public static byte[] decryptByPrivateKey(byte[] bArr, RSAPrivateKey rSAPrivateKey) throws Exception {
        Cipher cipher = Cipher.getInstance(TRANSFORMATION);
        cipher.init(2, rSAPrivateKey);
        return cipher.doFinal(bArr);
    }

    public static byte[] decryptByPublicKey(byte[] bArr, RSAPublicKey rSAPublicKey) throws Exception {
        Cipher cipher = Cipher.getInstance(TRANSFORMATION);
        cipher.init(2, rSAPublicKey);
        return cipher.doFinal(bArr);
    }
}
