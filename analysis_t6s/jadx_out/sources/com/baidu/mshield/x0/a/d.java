package com.baidu.mshield.x0.a;

import android.content.Context;
import android.text.TextUtils;
import java.util.Timer;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class d extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static String f18449a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static String f18450b;

    public static void a(Context context) {
        try {
            com.baidu.mshield.x0.j.a aVar = new com.baidu.mshield.x0.j.a(context);
            String strA = aVar.a("plc115");
            com.baidu.mshield.b.c.a.b("handleCollectRoutine: policy=" + strA);
            if (TextUtils.isEmpty(strA)) {
                return;
            }
            JSONObject jSONObject = new JSONObject(strA);
            boolean z10 = true;
            if (jSONObject.optInt("1", 0) != 1) {
                z10 = false;
            }
            com.baidu.mshield.b.c.a.b("handleCollectRoutine: sw=" + z10);
            if (z10) {
                if (System.currentTimeMillis() - aVar.l() < ((long) jSONObject.optInt("3", 24)) * 3600000) {
                    com.baidu.mshield.b.c.a.b("handleCollectRoutine not time");
                    return;
                }
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("5").optJSONObject("uv4");
                if (jSONObjectOptJSONObject != null) {
                    int iOptInt = jSONObjectOptJSONObject.optInt("3", 10);
                    if ((jSONObjectOptJSONObject.has("7") ? jSONObjectOptJSONObject.optJSONObject("7").optInt("2", 0) : 0) == 0) {
                        f18450b = f18449a;
                    } else {
                        f18450b = jSONObjectOptJSONObject.optString("2");
                    }
                    if (TextUtils.isEmpty(f18450b)) {
                        return;
                    }
                    new Timer().schedule(new e(jSONObjectOptJSONObject, context), iOptInt * 1000);
                }
            }
        } catch (Throwable th) {
            com.baidu.mshield.x0.b.d.a(th);
        }
    }
}
