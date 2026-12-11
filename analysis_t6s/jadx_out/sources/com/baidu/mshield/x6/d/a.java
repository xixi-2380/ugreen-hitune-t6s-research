package com.baidu.mshield.x6.d;

import android.content.Context;
import android.text.TextUtils;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class a {
    public static boolean a(Context context, String str) {
        return a(context, str, true);
    }

    public static boolean b(Context context, String str, boolean z10) {
        try {
            String strA = new com.baidu.mshield.x6.a.b(context).a(str);
            if (TextUtils.isEmpty(strA)) {
                return z10;
            }
            return new JSONObject(strA).getInt("1") != 0;
        } catch (Throwable th) {
            com.baidu.mshield.x6.e.f.a(th);
            return z10;
        }
    }

    public static boolean a(Context context, String str, boolean z10) {
        try {
            return b(context, str, z10);
        } catch (Throwable th) {
            com.baidu.mshield.x6.e.f.a(th);
            return z10;
        }
    }

    public static int a(Context context) {
        try {
            int i3 = new com.baidu.mshield.x6.a.b(context).i();
            if (i3 <= 0) {
                i3 = 60;
            }
            return i3 / 60;
        } catch (Throwable th) {
            com.baidu.mshield.x6.e.f.a(th);
            return 1;
        }
    }

    public static boolean a(Context context, String str, String str2, boolean z10) {
        try {
            JSONObject jSONObjectB = b(context, str);
            if (jSONObjectB.has(str2)) {
                return jSONObjectB.optInt(str2, z10 ? 1 : 0) == 1;
            }
            return z10;
        } catch (Throwable th) {
            com.baidu.mshield.x6.e.f.a(th);
            return z10;
        }
    }

    public static JSONObject b(Context context, String str) {
        try {
            return new JSONObject(new com.baidu.mshield.x6.a.b(context).a(str)).optJSONObject("2");
        } catch (Throwable th) {
            com.baidu.mshield.x6.e.f.a(th);
            return new JSONObject();
        }
    }
}
