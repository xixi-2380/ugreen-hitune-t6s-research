package com.baidu.xclient.gdid.e;

import android.text.TextUtils;
import androidx.compose.foundation.text.o;
import io.netty.handler.codec.http.websocketx.WebSocketServerHandshaker;

/* JADX INFO: loaded from: classes.dex */
public class c {
    public static String a(String str, String str2, StringBuilder sb2) {
        if (!a(str2) && !TextUtils.isEmpty(str2)) {
            return str2;
        }
        a(sb2, str, str2);
        return "";
    }

    public static void a(StringBuilder sb2, String str, String str2) {
        if (sb2.length() != 0) {
            sb2.append("_");
        }
        o.B(sb2, str, WebSocketServerHandshaker.SUB_PROTOCOL_WILDCARD, str2);
    }

    public static boolean a(String str) {
        return "-1000".equals(str) || "-1001".equals(str);
    }
}
