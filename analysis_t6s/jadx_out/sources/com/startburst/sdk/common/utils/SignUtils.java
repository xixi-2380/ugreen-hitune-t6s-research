package com.startburst.sdk.common.utils;

import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public class SignUtils {
    public static String hmacSHA256(String str, String str2) {
        try {
            Mac mac = Mac.getInstance("HmacSHA256");
            mac.init(new SecretKeySpec(str.getBytes(), "HmacSHA256"));
            byte[] bArrDoFinal = mac.doFinal(str2.getBytes());
            StringBuilder sb2 = new StringBuilder();
            for (byte b10 : bArrDoFinal) {
                int i3 = b10 & 255;
                if (i3 <= 15) {
                    sb2.append("0");
                }
                sb2.append(Integer.toHexString(i3));
            }
            System.out.println(sb2.toString());
            return sb2.toString();
        } catch (Exception e10) {
            throw new RuntimeException("Error generating sign", e10);
        }
    }
}
