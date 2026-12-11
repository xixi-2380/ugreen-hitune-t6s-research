package com.http.helper;

import io.netty.handler.codec.http.HttpHeaders;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class HttpUtils {
    public static HashMap<String, String> getDefaultRequestHeader() {
        HashMap<String, String> map = new HashMap<>();
        map.put("Content-Type", HttpHeaders.Values.APPLICATION_X_WWW_FORM_URLENCODED);
        return map;
    }

    public static HashMap<String, String> getParamMap(String... strArr) {
        if (strArr == null) {
            return null;
        }
        int length = strArr.length;
        HashMap<String, String> map = new HashMap<>();
        for (int i3 = 0; i3 < length; i3 += 2) {
            int i10 = i3 + 1;
            if (i10 >= length) {
                break;
            }
            if (!isEmpty(strArr[i3])) {
                map.put(strArr[i3], strArr[i10]);
            }
        }
        return map;
    }

    public static boolean isEmpty(String str) {
        return str == null || str.isEmpty();
    }

    private static String makeUA() {
        return System.getProperty("os.version", "JavaUtil UA");
    }
}
