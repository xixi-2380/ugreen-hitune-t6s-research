package com.quick.qt.analytics.share;

import android.content.Context;
import android.text.TextUtils;
import androidx.compose.foundation.text.o;
import com.quick.qt.analytics.pro.az;
import com.quick.qt.analytics.pro.d;
import com.quick.qt.analytics.pro.p;
import com.quick.qt.commonsdk.debug.UMLogCommon;
import com.quick.qt.commonsdk.framework.UMFrUtils;
import com.quick.qt.commonsdk.statistics.common.MLog;
import com.quick.qt.commonsdk.utils.UMUtils;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f24607a = "ShareManager";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f24608b = "callback参数不能为null";
    private static final String c = "android";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f24609d = 4096;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static Context f24610e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static String f24611f = "/share/getShareId";

    private a() {
    }

    public static void a(Context context, String str, Map<String, String> map, int i3, ShareResultHandler shareResultHandler) {
        String str2;
        String str3;
        String str4;
        if (shareResultHandler == null) {
            MLog.e(f24608b);
            return;
        }
        if (context == null) {
            String str5 = p.ai;
            MLog.w(str5);
            shareResultHandler.onShareResultFail(new Throwable(str5));
        } else {
            f24610e = context.getApplicationContext();
        }
        if (TextUtils.isEmpty(str)) {
            MLog.w(p.aw);
            shareResultHandler.onShareResultFail(new Throwable(p.aw));
            return;
        }
        if (map != null) {
            str2 = map.get("shareId");
            str4 = map.get("campaign");
            str3 = map.get("title");
        } else {
            str2 = "";
            str3 = "";
            str4 = str3;
        }
        if (TextUtils.isEmpty(str3) || (!TextUtils.isEmpty(str3) && str3.length() >= 4096)) {
            MLog.w(p.au);
        }
        if (TextUtils.isEmpty(str4) || (!TextUtils.isEmpty(str4) && str4.length() >= 4096)) {
            MLog.w(p.av);
        }
        if (!UMFrUtils.isOnline(f24610e)) {
            shareResultHandler.onShareResultFail(new Throwable(d.NetworkUnavailable.a()));
            return;
        }
        String trackDomain = UMUtils.getTrackDomain();
        if (TextUtils.isEmpty(trackDomain)) {
            shareResultHandler.onShareResultFail(new Throwable(UMLogCommon.SC_10016));
            return;
        }
        StringBuilder sbW = o.w(trackDomain);
        sbW.append(f24611f);
        String string = sbW.toString();
        String appkey = UMUtils.getAppkey(f24610e);
        String uMId = UMUtils.getUMId(f24610e);
        if (TextUtils.isEmpty(uMId)) {
            shareResultHandler.onShareResultFail(new Throwable(UMLogCommon.SC_10126));
            return;
        }
        String puid = UMUtils.getPuid(f24610e);
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject.put("appkey", appkey);
            jSONObject.put(az.f24057g, uMId);
            jSONObject.put("puid", puid);
            jSONObject.put("shareId", str2);
            jSONObject.put("shareTitle", str3);
            jSONObject.put("sharePlatform", c);
            jSONObject.put("ts", System.currentTimeMillis());
            jSONObject.put("url", str);
            if (!TextUtils.isEmpty(str4)) {
                jSONObject2.put("campaignId", str4);
                jSONObject.put("meta", jSONObject2);
            }
            b.a().a(f24610e, string, jSONObject, i3, shareResultHandler);
        } catch (Exception e10) {
            MLog.e(e10.getMessage());
        }
    }

    public static Map<String, String> a(Context context) {
        return c.e();
    }
}
