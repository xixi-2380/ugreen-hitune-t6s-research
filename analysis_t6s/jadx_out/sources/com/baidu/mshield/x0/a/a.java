package com.baidu.mshield.x0.a;

import android.content.Context;
import android.text.TextUtils;
import java.util.Timer;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class a extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static String f18446a = "";

    public static void a(Context context) {
        JSONObject jSONObjectOptJSONObject;
        try {
            com.baidu.mshield.x0.j.a aVar = new com.baidu.mshield.x0.j.a(context);
            String strA = aVar.a("plc114");
            com.baidu.mshield.b.c.a.b("handleNativeCollect: policy=" + strA);
            if (TextUtils.isEmpty(strA)) {
                return;
            }
            JSONObject jSONObject = new JSONObject(strA);
            boolean z10 = jSONObject.optInt("1", 0) == 1;
            com.baidu.mshield.b.c.a.b("handleNativeCollect: sw=" + z10);
            if (z10 && (jSONObjectOptJSONObject = jSONObject.optJSONObject("5").optJSONObject("uv6")) != null) {
                com.baidu.mshield.b.c.a.b("detect app encrypt===" + f18446a);
                int iOptInt = jSONObjectOptJSONObject.optInt("3", 10);
                if (TextUtils.isEmpty(f18446a)) {
                    return;
                }
                new Timer().schedule(new b(jSONObjectOptJSONObject, context, aVar), iOptInt * 1000);
            }
        } catch (Throwable th) {
            com.baidu.mshield.x0.b.d.a(th);
        }
    }
}
