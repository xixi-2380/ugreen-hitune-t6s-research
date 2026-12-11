package com.aliyun.alink.linksdk.tmp.utils;

import android.util.Log;
import androidx.compose.foundation.text.o;
import androidx.media3.common.d;
import com.aliyun.alink.h2.api.Constraint;
import com.aliyun.alink.linksdk.tools.ALog;
import java.io.UnsupportedEncodingException;
import java.security.InvalidKeyException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import org.apache.commons.codec.digest.MessageDigestAlgorithms;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class Secure {
    private static final String TAG = "[Tmp]Secure";

    public static byte[] getHMacSha1Str(String str, String str2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(str2.getBytes("UTF-8"), "HmacSHA1");
            Mac mac = Mac.getInstance("HmacSHA1");
            mac.init(secretKeySpec);
            return mac.doFinal(str.getBytes("UTF-8"));
        } catch (UnsupportedEncodingException | InvalidKeyException | NoSuchAlgorithmException unused) {
            return null;
        }
    }

    public static String getSignValue(String str, String str2, String str3, String str4) {
        StringBuilder sbO = d.o("clientId:", str, " pk:", str2, " dn:");
        sbO.append(str2);
        sbO.append(" devSec:");
        sbO.append(str4);
        ALog.d(TAG, sbO.toString());
        String strU = o.u(d.o(TmpConstant.KEY_CLIENT_ID, str, "deviceName", str3, Constraint.PARAM_DEVICE_SECRET), str4, "productKey", str2);
        String strByte2hex = null;
        try {
            ALog.d(TAG, "input:" + strU);
            MessageDigest messageDigest = MessageDigest.getInstance(MessageDigestAlgorithms.SHA_256);
            messageDigest.update(strU.getBytes());
            byte[] bArrDigest = messageDigest.digest();
            byte[] bArrCopyOfRange = Arrays.copyOfRange(bArrDigest, 0, bArrDigest.length);
            strByte2hex = TextHelper.byte2hex(bArrCopyOfRange, bArrCopyOfRange.length);
            Log.d(TAG, "digest:" + strByte2hex);
            return strByte2hex;
        } catch (Exception e10) {
            e10.printStackTrace();
            return strByte2hex;
        }
    }

    public static String md5(String str) {
        try {
            byte[] bytes = str.getBytes("ASCII");
            MessageDigest messageDigest = MessageDigest.getInstance(MessageDigestAlgorithms.MD5);
            messageDigest.update(bytes);
            byte[] bArrDigest = messageDigest.digest();
            StringBuffer stringBuffer = new StringBuffer();
            for (byte b10 : bArrDigest) {
                String hexString = Integer.toHexString(b10 & 255);
                if (hexString.length() == 1) {
                    stringBuffer.append('0');
                }
                stringBuffer.append(hexString);
            }
            return stringBuffer.toString();
        } catch (Exception unused) {
            return null;
        }
    }
}
