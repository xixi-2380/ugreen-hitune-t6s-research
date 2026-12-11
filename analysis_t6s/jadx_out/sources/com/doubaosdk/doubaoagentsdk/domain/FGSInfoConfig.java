package com.doubaosdk.doubaoagentsdk.domain;

import android.text.TextUtils;
import android.util.Log;
import androidx.media3.common.d;
import com.aliyun.alink.h2.api.Constraint;
import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import com.google.firebase.crashlytics.buildtools.reloc.org.apache.commons.codec.binary.Hex;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import org.json.JSONStringer;
import p078fc.b;
import p169n2.a;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class FGSInfoConfig {
    private static final String TAG = "FGSInfoConfig";
    public static String sDeviceName;
    public static String sDeviceSecret;
    public static String sProductKey;
    public static String sTimeStamp;
    public static String sonce;

    public static byte[] fgs2Byte(String str, String str2, String str3, String str4, String str5) {
        byte[] bArrC;
        String str6;
        StringBuilder sbO = d.o("sonce==> ", str5, " timeStamp ==> ", str4, " productKey==> ");
        sbO.append(str3);
        sbO.append(" deviceSecret ==> ");
        sbO.append(str2);
        a.b(TAG, sbO.toString());
        int i3 = Tb.a.f4925a;
        a.b("DataUtils", "deviceName ==> " + str);
        a.b("DataUtils", "deviceSecret ==> " + str2);
        a.b("DataUtils", "productKey ==> " + str3);
        a.b("DataUtils", "timestamp ==> " + str4);
        b.g(str5, "DataUtils", new StringBuilder("sonce ==> "));
        byte[] bArrDoFinal = null;
        try {
            if (TextUtils.isEmpty(str5)) {
                a.b("DataUtils", "r1(sonce)为空，启用固定值测试");
                Log.d("DataUtils", "secretKey: 0123456789abcdef");
                bArrC = "0123456789abcdef".getBytes("UTF-8");
                Log.d("DataUtils", "secretKey hex: " + Hex.encodeHexString(bArrC));
                str2 = "103e325c29ea5368ed421b75f07bdd49";
                str6 = "ds明文 ：103e325c29ea5368ed421b75f07bdd49";
            } else {
                bArrC = p000a.a.c(str5, str4, str3);
                Log.d("DataUtils", "secretKey hex: " + Hex.encodeHexString(bArrC));
                str6 = "ds明文 ：" + str2;
            }
            Log.d("DataUtils", str6);
            byte[] bytes = str2.getBytes();
            SecretKeySpec secretKeySpec = new SecretKeySpec(bArrC, "AES");
            Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
            cipher.init(1, secretKeySpec, new IvParameterSpec(new byte[]{0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15}));
            bArrDoFinal = cipher.doFinal(bytes);
            String strEncodeHexString = Hex.encodeHexString(bArrDoFinal);
            System.out.println("ds密文 Hex: " + strEncodeHexString);
        } catch (Exception e10) {
            Log.d("DataUtils", "加密失败，明文：" + str2);
            e10.printStackTrace();
        }
        String strA = A6.a.a(bArrDoFinal);
        a.b(TAG, "DS密文并进行了base64编码：" + strA);
        return Tb.a.a(Sid.FGS, new JSONStringer().object().key("msg_type").value("FGS_MSG_TYPE_DS_DOWNLOAD_REQ").key(TmpConstant.PAYLOAD_CODE).value(200L).key(Constraint.PARAM_DEVICE_SECRET).value(strA).key("message").value("success").key("sidver").value(1L).endObject().toString());
    }
}
