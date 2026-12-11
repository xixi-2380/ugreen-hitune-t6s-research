package com.quick.qt.commonsdk.internal;

import android.content.Context;
import com.quick.qt.analytics.pro.az;
import com.quick.qt.commonsdk.debug.UMRTLog;
import com.quick.qt.commonsdk.framework.UMEnvelopeBuild;
import com.quick.qt.commonsdk.framework.UMLogDataProtocol;
import com.quick.qt.commonsdk.framework.UMWorkDispatch;
import com.quick.qt.commonsdk.internal.crash.UMCrashManager;
import com.quick.qt.commonsdk.statistics.UMServerURL;
import com.quick.qt.commonsdk.statistics.common.ULog;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public class d {
    public static void a(Context context) {
        Context context2;
        try {
            ULog.i("walle", "[internal] workEvent send envelope");
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(az.aM, a.f24785e);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put(az.au, new JSONObject());
            context2 = context;
            try {
                JSONObject jSONObjectBuildEnvelopeWithExtHeader = UMEnvelopeBuild.buildEnvelopeWithExtHeader(context2, jSONObject, jSONObject2, UMServerURL.PATH_ANALYTICS, az.aC, a.f24785e);
                if (jSONObjectBuildEnvelopeWithExtHeader == null || jSONObjectBuildEnvelopeWithExtHeader.has("exception")) {
                    return;
                }
                ULog.i("walle", "[internal] workEvent send envelope back, result is ok");
            } catch (Exception e10) {
                e = e10;
                UMCrashManager.reportCrash(context2, e);
            }
        } catch (Exception e11) {
            e = e11;
            context2 = context;
        }
    }

    public static void b(Context context) {
        ULog.i("walle", "[internal] begin by stateful--->>>");
        if (context != null) {
            c(context);
        }
    }

    private static void c(Context context) {
        Context context2;
        try {
            if (UMEnvelopeBuild.isReadyBuild(context, UMLogDataProtocol.UMBusinessType.U_INTERNAL)) {
                UMWorkDispatch.sendEvent(context, a.f24786f, b.a(context).a(), null);
            }
            UMRTLog.e(UMRTLog.RTLOG_TAG, "--->>> 冷启动：5秒后触发2号数据仓遗留信封检查动作。");
            context2 = context;
            try {
                UMWorkDispatch.sendEvent(context2, a.f24800v, b.a(context).a(), null, 5000L);
            } catch (Throwable th) {
                th = th;
                UMCrashManager.reportCrash(context2, th);
            }
        } catch (Throwable th2) {
            th = th2;
            context2 = context;
        }
    }
}
