package com.quick.qt.commonsdk.statistics;

import android.content.Context;
import android.text.TextUtils;
import com.quick.qt.analytics.pro.be;
import com.quick.qt.analytics.pro.bn;
import com.quick.qt.analytics.pro.cc;
import com.quick.qt.commonsdk.UMConfigure;
import com.quick.qt.commonsdk.config.FieldManager;
import com.quick.qt.commonsdk.debug.UMRTLog;
import com.quick.qt.commonsdk.framework.UMEnvelopeBuild;
import com.quick.qt.commonsdk.framework.UMFrUtils;
import com.quick.qt.commonsdk.framework.UMWorkDispatch;
import com.quick.qt.commonsdk.internal.crash.UMCrashManager;
import com.quick.qt.commonsdk.statistics.common.MLog;
import com.quick.qt.commonsdk.statistics.idtracking.ImprintHandler;
import com.quick.qt.commonsdk.statistics.idtracking.g;
import com.quick.qt.commonsdk.statistics.internal.PreferenceWrapper;
import com.quick.qt.commonsdk.statistics.internal.StatTracer;
import com.quick.qt.commonsdk.statistics.internal.d;
import com.quick.qt.commonsdk.statistics.noise.ABTest;
import com.quick.qt.commonsdk.statistics.noise.Defcon;
import com.quick.qt.commonsdk.statistics.proto.Response;
import com.quick.qt.commonsdk.utils.UMUtils;
import java.io.File;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public class c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int f24854b = 1;
    private static final int c = 2;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f24855d = 3;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    String f24856a;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private com.quick.qt.commonsdk.statistics.internal.c f24858f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private ImprintHandler f24859g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private g f24860h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private ImprintHandler.a f24861i;
    private Defcon k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private Context f24862l;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f24857e = 1;
    private ABTest j = null;

    public c(Context context) {
        this.f24860h = null;
        this.f24861i = null;
        this.k = null;
        this.f24856a = null;
        this.f24862l = context;
        this.f24861i = ImprintHandler.getImprintService(context).c();
        this.k = Defcon.getService(this.f24862l);
        PreferenceWrapper.getDefault(this.f24862l);
        this.f24856a = UMEnvelopeBuild.imprintProperty(this.f24862l, "track_list", null);
        ImprintHandler imprintService = ImprintHandler.getImprintService(this.f24862l);
        this.f24859g = imprintService;
        imprintService.a(new d() { // from class: com.quick.qt.commonsdk.statistics.c.1
            @Override // com.quick.qt.commonsdk.statistics.internal.d
            public void onImprintChanged(ImprintHandler.a aVar) {
                c.this.k.onImprintChanged(aVar);
                c cVar = c.this;
                cVar.f24856a = UMEnvelopeBuild.imprintProperty(cVar.f24862l, "track_list", null);
            }
        });
        if (!UMConfigure.needSendZcfgEnv(this.f24862l)) {
            this.f24860h = g.a(this.f24862l);
        }
        com.quick.qt.commonsdk.statistics.internal.c cVar = new com.quick.qt.commonsdk.statistics.internal.c(this.f24862l);
        this.f24858f = cVar;
        cVar.a(StatTracer.getInstance(this.f24862l));
    }

    public boolean a(File file) {
        String strC;
        if (file == null) {
            return false;
        }
        try {
            byte[] byteArray = UMFrUtils.toByteArray(file.getPath());
            if (byteArray == null) {
                return false;
            }
            String name = file.getName();
            if (TextUtils.isEmpty(name)) {
                return false;
            }
            com.quick.qt.commonsdk.statistics.internal.a aVarA = com.quick.qt.commonsdk.statistics.internal.a.a(this.f24862l);
            aVarA.d(name);
            boolean zA = aVarA.a(name);
            boolean zB = aVarA.b(name);
            boolean zC = aVarA.c(name);
            String strD = com.quick.qt.commonsdk.stateless.d.d(name);
            if (TextUtils.isEmpty(strD)) {
                strC = zC ? UMServerURL.ZCFG_PATH : UMServerURL.PATH_ANALYTICS;
            } else {
                strC = com.quick.qt.commonsdk.stateless.d.c(strD);
            }
            byte[] bArrA = this.f24858f.a(byteArray, zA, zC, strC);
            int iA = bArrA == null ? 1 : a(bArrA);
            if (UMConfigure.isDebugLog()) {
                if (zC && iA == 2) {
                    UMRTLog.i(UMRTLog.RTLOG_TAG, "Zero req: succeed.");
                } else if (zB && iA == 2) {
                    MLog.d("本次启动数据: 发送成功!");
                    UMRTLog.i(UMRTLog.RTLOG_TAG, "Send instant data: succeed.");
                } else if (zA && iA == 2) {
                    MLog.d("普通统计数据: 发送成功!");
                    UMRTLog.i(UMRTLog.RTLOG_TAG, "Send analytics data: succeed.");
                } else {
                    UMRTLog.i(UMRTLog.RTLOG_TAG, "Inner req: succeed.");
                }
            }
            if (iA == 2) {
                g gVar = this.f24860h;
                if (gVar != null) {
                    gVar.e();
                }
                StatTracer.getInstance(this.f24862l).saveSate();
                if (UMConfigure.isDevLogClzExist()) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("envFileName", name);
                    jSONObject.put("status", "success");
                    be.a(UMUtils.getAppkey(this.f24862l), "applog_event_upload_eid", jSONObject);
                }
            } else if (iA == 3) {
                StatTracer.getInstance(this.f24862l).saveSate();
                if (UMConfigure.isDevLogClzExist()) {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("envFileName", name);
                    jSONObject2.put("status", "fail");
                    be.a(UMUtils.getAppkey(this.f24862l), "applog_event_upload_eid", jSONObject2);
                }
                if (zC) {
                    FieldManager.a().a(this.f24862l);
                    UMRTLog.e(UMRTLog.RTLOG_TAG, "--->>> 零号报文应答内容报错!!! ，特殊处理!，继续正常流程。");
                    Context context = this.f24862l;
                    UMWorkDispatch.sendEvent(context, com.quick.qt.commonsdk.internal.a.f24797s, com.quick.qt.commonsdk.internal.b.a(context).a(), null);
                    return true;
                }
            }
            return iA == 2;
        } catch (Throwable th) {
            UMCrashManager.reportCrash(this.f24862l, th);
            return false;
        }
    }

    private int a(byte[] bArr) {
        Response response = new Response();
        try {
            new bn(new cc.a()).a(response, bArr);
            if (response.resp_code == 1) {
                this.f24859g.b(response.getImprint());
                this.f24859g.d();
            }
        } catch (Throwable th) {
            UMCrashManager.reportCrash(this.f24862l, th);
        }
        return response.resp_code == 1 ? 2 : 3;
    }
}
