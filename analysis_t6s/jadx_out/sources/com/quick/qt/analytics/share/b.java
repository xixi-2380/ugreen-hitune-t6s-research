package com.quick.qt.analytics.share;

import android.content.Context;
import android.text.TextUtils;
import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import com.quick.qt.analytics.autotrack.q;
import com.quick.qt.analytics.pro.d;
import com.quick.qt.analytics.pro.e;
import com.quick.qt.analytics.pro.f;
import com.quick.qt.analytics.pro.g;
import com.quick.qt.commonsdk.statistics.common.MLog;
import io.netty.handler.codec.http.HttpHeaders;
import java.util.HashMap;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int f24612a = 3000;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final b f24618a = new b();

        private a() {
        }
    }

    private b() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean c(String str) {
        try {
            return new JSONObject(str).optInt(TmpConstant.PAYLOAD_CODE) == g.OK.a();
        } catch (Exception unused) {
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String d(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            return "错误详情 [" + jSONObject.optInt(TmpConstant.PAYLOAD_CODE) + "]: " + jSONObject.optString("msg");
        } catch (Throwable unused) {
            return null;
        }
    }

    public static b a() {
        return a.f24618a;
    }

    public void a(Context context, final String str, JSONObject jSONObject, final int i3, final ShareResultHandler shareResultHandler) {
        final String string = jSONObject.toString();
        q.a().execute(new Runnable() { // from class: com.quick.qt.analytics.share.b.1
            @Override // java.lang.Runnable
            public void run() {
                HashMap map = new HashMap(1);
                map.put("Content-Type", HttpHeaders.Values.APPLICATION_JSON);
                e eVar = new e(str, e.a.POST, map, new f() { // from class: com.quick.qt.analytics.share.b.1.1
                    @Override // com.quick.qt.analytics.pro.f
                    public void onRequestFailed(Throwable th) {
                        MLog.e("request share params failed: " + th.getMessage());
                        shareResultHandler.onShareResultFail(th);
                    }

                    @Override // com.quick.qt.analytics.pro.f
                    public void onRequestSuccess(String str2) {
                        MLog.i("request share params success: " + str2);
                        if (TextUtils.isEmpty(str2)) {
                            shareResultHandler.onShareResultFail(new Throwable(d.EmptyResponse.a()));
                        }
                        if (!b.c(str2)) {
                            shareResultHandler.onShareResultFail(new Throwable(b.d(str2)));
                            return;
                        }
                        try {
                            shareResultHandler.onShareResultSuccess(new JSONObject(str2).optJSONObject("data"));
                        } catch (Exception e10) {
                            shareResultHandler.onShareResultFail(e10);
                            MLog.e("parse share params result failed: " + str2);
                        }
                    }

                    @Override // com.quick.qt.analytics.pro.f
                    public void onStartRequest() {
                        MLog.i("start request share params: " + string);
                    }
                });
                int i10 = i3;
                eVar.a((i10 <= 0 || i10 > 10) ? 3000 : i10 * 1000, string);
            }
        });
    }
}
