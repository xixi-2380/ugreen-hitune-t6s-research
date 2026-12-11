package com.baidu.mshield.x0.b;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.baidu.mshield.x0.EngineImpl;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class g {
    public static String a(Context context) {
        try {
            com.baidu.mshield.x0.j.c cVar = new com.baidu.mshield.x0.j.c(context);
            String strD = cVar.d();
            if (!TextUtils.isEmpty(strD)) {
                return strD;
            }
            if (Build.VERSION.SDK_INT > 25) {
                return "";
            }
            String strB = b(context);
            if (TextUtils.isEmpty("") && TextUtils.isEmpty(strB)) {
                return "";
            }
            byte[] bytes = (":" + strB).getBytes();
            for (int i3 = 0; i3 < bytes.length; i3++) {
                bytes[i3] = (byte) (bytes[i3] ^ 246);
            }
            String strB2 = com.baidu.mshield.b.f.e.b(bytes);
            if (TextUtils.isEmpty(strB2)) {
                return "";
            }
            cVar.c(strB2);
            return strB2;
        } catch (Throwable th) {
            d.a(th);
            return "";
        }
    }

    public static String b(Context context) {
        return EngineImpl.getInstance(context).getPropertyByType("arid");
    }
}
