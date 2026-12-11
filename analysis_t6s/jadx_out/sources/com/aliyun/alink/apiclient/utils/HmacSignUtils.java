package com.aliyun.alink.apiclient.utils;

import com.aliyun.alink.linksdk.channel.core.persistent.mqtt.MqttConfigure;
import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import java.util.Arrays;
import java.util.Map;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class HmacSignUtils {
    private static final String TAG = "HmacSignUtils";

    private static final String bytesToHexString(byte[] bArr) {
        StringBuffer stringBuffer = new StringBuffer(bArr.length);
        for (byte b10 : bArr) {
            String hexString = Integer.toHexString(b10 & 255);
            if (hexString.length() < 2) {
                stringBuffer.append(0);
            }
            stringBuffer.append(hexString.toUpperCase());
        }
        return stringBuffer.toString();
    }

    public static String getHmacSign(Map<String, String> map, String str) {
        if (map != null && !StringUtils.isEmptyString(str)) {
            String toSignString = getToSignString(map);
            LogUtils.print(TAG, "toSignString=" + toSignString);
            try {
                SecretKeySpec secretKeySpec = new SecretKeySpec(str.getBytes("utf-8"), MqttConfigure.SIGN_METHOD);
                Mac mac = Mac.getInstance(secretKeySpec.getAlgorithm());
                mac.init(secretKeySpec);
                return bytesToHexString(mac.doFinal(toSignString.getBytes("utf-8")));
            } catch (Exception e10) {
                LogUtils.error(TAG, "hmacSign error, e" + e10.toString());
                e10.printStackTrace();
            }
        }
        return null;
    }

    public static String getToSignString(Map<String, String> map) {
        try {
            String[] strArr = (String[]) map.keySet().toArray(new String[0]);
            Arrays.sort(strArr);
            StringBuilder sb2 = new StringBuilder();
            for (String str : strArr) {
                if (!TmpConstant.KEY_SIGN_VALUE.equalsIgnoreCase(str)) {
                    sb2.append(str);
                    sb2.append(map.get(str));
                }
            }
            return sb2.toString();
        } catch (Exception e10) {
            e10.printStackTrace();
            return null;
        }
    }
}
