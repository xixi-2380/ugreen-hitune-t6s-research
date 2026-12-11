package com.quick.qt.commonsdk.internal;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.text.TextUtils;
import com.quick.qt.analytics.CoreProtocol;
import com.quick.qt.analytics.pro.am;
import com.quick.qt.analytics.pro.ax;
import com.quick.qt.analytics.pro.az;
import com.quick.qt.analytics.pro.bb;
import com.quick.qt.analytics.pro.bc;
import com.quick.qt.analytics.pro.bd;
import com.quick.qt.analytics.pro.u;
import com.quick.qt.commonsdk.IDeviceInfo;
import com.quick.qt.commonsdk.QtDeviceInfo;
import com.quick.qt.commonsdk.UMConfigure;
import com.quick.qt.commonsdk.UMConfigureImpl;
import com.quick.qt.commonsdk.config.FieldManager;
import com.quick.qt.commonsdk.debug.SelfChecker;
import com.quick.qt.commonsdk.debug.UMRTLog;
import com.quick.qt.commonsdk.framework.UMEnvelopeBuild;
import com.quick.qt.commonsdk.framework.UMFrUtils;
import com.quick.qt.commonsdk.framework.UMLogDataProtocol;
import com.quick.qt.commonsdk.framework.UMWorkDispatch;
import com.quick.qt.commonsdk.internal.crash.UMCrashManager;
import com.quick.qt.commonsdk.listener.OnGetOaidListener;
import com.quick.qt.commonsdk.service.UMGlobalContext;
import com.quick.qt.commonsdk.statistics.AnalyticsConstants;
import com.quick.qt.commonsdk.statistics.UMServerURL;
import com.quick.qt.commonsdk.statistics.common.ULog;
import com.quick.qt.commonsdk.statistics.idtracking.j;
import com.quick.qt.commonsdk.utils.UMUtils;
import com.quick.qt.commonsdk.utils.onMessageSendListener;
import java.io.File;
import java.lang.reflect.Method;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public class c implements UMLogDataProtocol {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static int f24805b = 1;
    private static Class<?> c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static Method f24806d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static Method f24807e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static Method f24808f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static boolean f24809g = false;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f24810a;

    static {
        c();
    }

    public c(Context context) {
        if (context != null) {
            this.f24810a = context.getApplicationContext();
        }
    }

    public static String b() {
        Method method;
        Class<?> cls = c;
        if (cls == null || (method = f24806d) == null || f24808f == null) {
            return "";
        }
        try {
            Object objInvoke = method.invoke(cls, null);
            return objInvoke != null ? (String) f24808f.invoke(objInvoke, null) : "";
        } catch (Throwable unused) {
            return "";
        }
    }

    private static void c() {
    }

    private void d() {
        bb bbVarA = bb.a(this.f24810a);
        bc bcVarA = bbVarA.a(bd.c);
        if (bcVarA != null) {
            UMRTLog.e(UMRTLog.RTLOG_TAG, "--->>> [有状态]二级缓存记录构建成真正信封。");
            try {
                String str = bcVarA.f24119a;
                String str2 = bcVarA.f24120b;
                JSONObject jSONObjectA = new com.quick.qt.commonsdk.statistics.b().a(this.f24810a.getApplicationContext(), new JSONObject(bcVarA.c), new JSONObject(bcVarA.f24121d), bcVarA.f24122e, str2, bcVarA.f24123f);
                if (jSONObjectA == null || !jSONObjectA.has("exception")) {
                    UMRTLog.e(UMRTLog.RTLOG_TAG, "--->>> [有状态]二级缓存记录构建真正信封 成功! 删除二级缓存记录。");
                } else {
                    UMRTLog.e(UMRTLog.RTLOG_TAG, "--->>> [有状态]二级缓存记录构建真正信封 失败。删除二级缓存记录");
                }
                bbVarA.a(bd.c, str);
                bbVarA.b();
            } catch (Throwable unused) {
            }
        }
    }

    private void e() {
        if (f24809g) {
            if (FieldManager.allow(com.quick.qt.commonsdk.utils.b.f25037G)) {
                return;
            }
            f24809g = false;
        } else {
            if (!FieldManager.allow(com.quick.qt.commonsdk.utils.b.f25037G) || Build.VERSION.SDK_INT <= 28) {
                return;
            }
            f24809g = true;
            a(this.f24810a, new OnGetOaidListener() { // from class: com.quick.qt.commonsdk.internal.c.4
                @Override // com.quick.qt.commonsdk.listener.OnGetOaidListener
                public void onGetOaid(String str) {
                    UMRTLog.e(UMRTLog.RTLOG_TAG, "--->>> OAID云控参数更新(不采集->采集)：采集完成");
                    if (TextUtils.isEmpty(str)) {
                        UMRTLog.e(UMRTLog.RTLOG_TAG, "--->>> oaid返回null或者空串，不需要 伪冷启动。");
                        return;
                    }
                    try {
                        SharedPreferences sharedPreferences = c.this.f24810a.getSharedPreferences(j.f24922a, 0);
                        if (sharedPreferences != null) {
                            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                            editorEdit.putString(j.f24923b, str);
                            editorEdit.commit();
                        }
                    } catch (Throwable unused) {
                    }
                    UMWorkDispatch.sendEvent(c.this.f24810a, a.w, b.a(c.this.f24810a).a(), null);
                }
            });
        }
    }

    private void f() {
        IDeviceInfo deviceInfo = UMConfigure.getDeviceInfo();
        if (!(deviceInfo instanceof QtDeviceInfo)) {
            try {
                if (deviceInfo.getClass().getDeclaredMethod("getOaid", Context.class) != null) {
                    String oaid = deviceInfo.getOaid(this.f24810a);
                    SharedPreferences sharedPreferences = this.f24810a.getSharedPreferences(j.f24922a, 0);
                    if (TextUtils.isEmpty(oaid) || sharedPreferences == null) {
                        return;
                    }
                    SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                    editorEdit.putString(j.f24923b, oaid);
                    editorEdit.commit();
                    return;
                }
                return;
            } catch (Throwable unused) {
            }
        }
        if (!FieldManager.allow(com.quick.qt.commonsdk.utils.b.f25037G) || Build.VERSION.SDK_INT <= 28) {
            return;
        }
        f24809g = true;
        UMConfigureImpl.registerInterruptFlag();
        UMConfigureImpl.init(this.f24810a);
        f24805b++;
        UMRTLog.e(UMRTLog.RTLOG_TAG, "--->>> 要读取 oaid，需等待读取结果.");
        UMConfigureImpl.registerMessageSendListener(new onMessageSendListener() { // from class: com.quick.qt.commonsdk.internal.c.5
            @Override // com.quick.qt.commonsdk.utils.onMessageSendListener
            public void onMessageSend() {
                if (c.this.f24810a != null) {
                    UMWorkDispatch.sendEvent(c.this.f24810a, a.x, b.a(c.this.f24810a).a(), null);
                }
                UMConfigureImpl.removeMessageSendListener(this);
            }
        });
        b(this.f24810a);
    }

    private void g() {
        if (f24805b <= 0) {
            h();
            d(this.f24810a);
        }
    }

    private void h() {
        UMRTLog.e(UMRTLog.RTLOG_TAG, "--->>> 真实构建条件满足，开始构建业务信封。");
        if (UMUtils.isMainProgress(this.f24810a)) {
            e(this.f24810a);
            com.quick.qt.commonsdk.b.a(this.f24810a);
            Context context = this.f24810a;
            UMWorkDispatch.sendEvent(context, u.a.f24515D, CoreProtocol.getInstance(context), null);
            Context context2 = this.f24810a;
            UMWorkDispatch.sendEvent(context2, a.f24798t, b.a(context2).a(), null);
        }
    }

    @Override // com.quick.qt.commonsdk.framework.UMLogDataProtocol
    public JSONObject setupReportData(long j) {
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00b1  */
    @Override // com.quick.qt.commonsdk.framework.UMLogDataProtocol
    public void workEvent(Object obj, int i3) throws JSONException {
        boolean z10 = true;
        try {
            switch (i3) {
                case a.f24786f /* 32769 */:
                    ULog.i("walle", "[internal] workEvent send envelope");
                    UMInternalManagerAgent.sendInternalEnvelopeByStateful2(this.f24810a);
                    break;
                case a.f24792n /* 32777 */:
                    ULog.i("walle", "[internal] workEvent send envelope");
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put(az.aM, a.f24785e);
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put(az.au, new JSONObject());
                    JSONObject jSONObjectBuildEnvelopeWithExtHeader = UMEnvelopeBuild.buildEnvelopeWithExtHeader(this.f24810a, jSONObject, jSONObject2);
                    if (jSONObjectBuildEnvelopeWithExtHeader != null && !jSONObjectBuildEnvelopeWithExtHeader.has("exception")) {
                        ULog.i("walle", "[internal] workEvent send envelope back, result is ok");
                        break;
                    }
                    break;
                case a.f24794p /* 32781 */:
                    if (!UMFrUtils.hasEnvelopeFile(this.f24810a, UMLogDataProtocol.UMBusinessType.U_ZeroEnv)) {
                        UMRTLog.e(UMRTLog.RTLOG_TAG, "--->>> 构建零号报文");
                        a(this.f24810a);
                    } else {
                        UMRTLog.e(UMRTLog.RTLOG_TAG, "--->>> 零号报文信封文件已存在，尝试发送之!");
                    }
                    break;
                case a.f24797s /* 32784 */:
                    UMRTLog.e(UMRTLog.RTLOG_TAG, "--->>> 零号报文流程，接收到云控配置加载成功通知(成功收到零号报文应答)。");
                    f();
                    f24805b--;
                    g();
                    break;
                case a.f24798t /* 32785 */:
                    UMRTLog.e(UMRTLog.RTLOG_TAG, "--->>> [有状态]接收到消费二级缓存数据通知.");
                    if (!bb.a(this.f24810a).c()) {
                        d();
                        if (!UMWorkDispatch.eventHasExist(a.f24798t)) {
                            Context context = this.f24810a;
                            UMWorkDispatch.sendEvent(context, a.f24798t, b.a(context).a(), null);
                        }
                    } else {
                        UMRTLog.e(UMRTLog.RTLOG_TAG, "--->>> [有状态]已消费完毕,二级缓存数据库为空.");
                    }
                    break;
                case a.f24799u /* 32786 */:
                    UMCrashManager.buildEnvelope(this.f24810a, obj);
                    break;
                case a.f24800v /* 32787 */:
                    UMRTLog.e(UMRTLog.RTLOG_TAG, "--->>> 触发2号仓遗留信封检查动作。");
                    boolean z11 = false;
                    String strA = com.quick.qt.commonsdk.stateless.d.a(this.f24810a, false);
                    String strA2 = com.quick.qt.commonsdk.stateless.d.a(this.f24810a, true);
                    if (!TextUtils.isEmpty(strA)) {
                        File file = new File(strA);
                        if (file.exists() && file.isDirectory()) {
                            z11 = true;
                        }
                    }
                    if (TextUtils.isEmpty(strA2)) {
                        z10 = z11;
                    } else {
                        File file2 = new File(strA2);
                        if (!file2.exists() || !file2.isDirectory()) {
                            z10 = z11;
                        }
                    }
                    if (!z10) {
                        UMRTLog.e(UMRTLog.RTLOG_TAG, "--->>> 触发2号仓遗留信封检查，没有需要处理的目录，不需要处理。");
                    } else if (!com.quick.qt.commonsdk.stateless.b.a()) {
                        new com.quick.qt.commonsdk.stateless.b(this.f24810a);
                        com.quick.qt.commonsdk.stateless.b.b();
                    } else {
                        UMRTLog.e(UMRTLog.RTLOG_TAG, "--->>> 触发2号仓遗留信封检查，Sender已创建，不需要处理。");
                    }
                    break;
                case a.w /* 32788 */:
                    UMRTLog.e(UMRTLog.RTLOG_TAG, "--->>> 云控下发参数更新，触发 伪冷启动。");
                    com.quick.qt.commonsdk.statistics.b.a();
                    e();
                    if (FieldManager.allow(com.quick.qt.commonsdk.utils.b.f25035E) && !UMWorkDispatch.eventHasExist()) {
                        UMRTLog.e(UMRTLog.RTLOG_TAG, "--->>> 云控下发参数更新 前台计数器功能 打开，触发 5秒周期检查机制");
                        Context context2 = this.f24810a;
                        UMWorkDispatch.sendEventEx(context2, u.a.f24520I, CoreProtocol.getInstance(context2), null, 5000L);
                    }
                    if (FieldManager.allow(com.quick.qt.commonsdk.utils.b.f25036F)) {
                        UMRTLog.e(UMRTLog.RTLOG_TAG, "--->>> 云控下发参数更新 FirstResume功能，私有化版本SDK不支持FirstResume功能。");
                    }
                    break;
                case a.x /* 32790 */:
                    UMRTLog.e(UMRTLog.RTLOG_TAG, "--->>> 成功接收到(OAID)读取结束通知。");
                    f24805b--;
                    g();
                    break;
                case a.f24801y /* 32791 */:
                    UMRTLog.e(UMRTLog.RTLOG_TAG, "--->>> 正常冷启动流程，接收到云控配置加载成功通知。");
                    c(this.f24810a);
                    com.quick.qt.commonsdk.b.a(this.f24810a);
                    d(this.f24810a);
                    break;
                case a.f24776C /* 32801 */:
                    SelfChecker.doCheck(this.f24810a);
                    break;
            }
        } catch (Throwable unused) {
        }
    }

    private static void c(final Context context) {
        if (!FieldManager.allow(com.quick.qt.commonsdk.utils.b.f25037G) || Build.VERSION.SDK_INT <= 28) {
            return;
        }
        a(context, new OnGetOaidListener() { // from class: com.quick.qt.commonsdk.internal.c.3
            @Override // com.quick.qt.commonsdk.listener.OnGetOaidListener
            public void onGetOaid(String str) {
                if (TextUtils.isEmpty(str)) {
                    return;
                }
                try {
                    SharedPreferences sharedPreferences = context.getSharedPreferences(j.f24922a, 0);
                    if (sharedPreferences == null || sharedPreferences.getString(j.f24923b, "").equalsIgnoreCase(str)) {
                        return;
                    }
                    UMRTLog.e(UMRTLog.RTLOG_TAG, "--->>> 更新本地缓存OAID");
                    SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                    editorEdit.putString(j.f24923b, str);
                    editorEdit.commit();
                } catch (Throwable unused) {
                }
            }
        });
    }

    public String a() {
        Method method;
        Class<?> cls = c;
        if (cls == null || (method = f24806d) == null || f24807e == null) {
            return "";
        }
        try {
            Object objInvoke = method.invoke(cls, null);
            return objInvoke != null ? (String) f24807e.invoke(objInvoke, this.f24810a) : "";
        } catch (Throwable unused) {
            return "";
        }
    }

    private static void b(final Context context) {
        new Thread(new Runnable() { // from class: com.quick.qt.commonsdk.internal.c.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    SharedPreferences sharedPreferences = context.getSharedPreferences(j.f24922a, 0);
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    String strA = am.a(context);
                    long jCurrentTimeMillis2 = System.currentTimeMillis();
                    if (!TextUtils.isEmpty(strA) && sharedPreferences != null) {
                        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                        editorEdit.putString(j.c, (jCurrentTimeMillis2 - jCurrentTimeMillis) + "");
                        editorEdit.commit();
                    }
                    if (sharedPreferences != null) {
                        SharedPreferences.Editor editorEdit2 = sharedPreferences.edit();
                        editorEdit2.putString(j.f24923b, strA);
                        editorEdit2.commit();
                    }
                    if (ax.d() && sharedPreferences != null) {
                        SharedPreferences.Editor editorEdit3 = sharedPreferences.edit();
                        editorEdit3.putString(com.quick.qt.commonsdk.statistics.idtracking.d.f24902b, strA);
                        editorEdit3.commit();
                    }
                    if (Build.VERSION.SDK_INT > 28) {
                        UMConfigureImpl.removeInterruptFlag();
                    }
                } catch (Throwable unused) {
                }
            }
        }).start();
    }

    private void a(Context context) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("appkey", UMGlobalContext.getInstance(context).getAppkey());
            jSONObject.put("app_version", UMGlobalContext.getInstance(context).getAppVersion());
            jSONObject.put(az.x, AnalyticsConstants.SDK_TYPE);
            JSONObject jSONObjectBuildZeroEnvelopeWithExtHeader = UMEnvelopeBuild.buildZeroEnvelopeWithExtHeader(context, jSONObject, null, UMServerURL.ZCFG_PATH);
            if (jSONObjectBuildZeroEnvelopeWithExtHeader == null || !jSONObjectBuildZeroEnvelopeWithExtHeader.has("exception")) {
                UMRTLog.e(UMRTLog.RTLOG_TAG, "--->>> 构建零号报文 成功!!!");
            } else {
                UMRTLog.e(UMRTLog.RTLOG_TAG, "--->>> 构建零号报文失败.");
            }
        } catch (Throwable unused) {
        }
    }

    private static void e(Context context) {
        File file = new File(context.getFilesDir().getAbsolutePath() + File.separator + bd.f24132l);
        if (file.exists()) {
            return;
        }
        try {
            file.createNewFile();
        } catch (Throwable unused) {
        }
    }

    private static void a(Context context, final OnGetOaidListener onGetOaidListener) {
        if (context == null) {
            return;
        }
        final Context applicationContext = context.getApplicationContext();
        new Thread(new Runnable() { // from class: com.quick.qt.commonsdk.internal.c.2
            @Override // java.lang.Runnable
            public void run() {
                String strA = am.a(applicationContext);
                OnGetOaidListener onGetOaidListener2 = onGetOaidListener;
                if (onGetOaidListener2 != null) {
                    onGetOaidListener2.onGetOaid(strA);
                }
            }
        }).start();
    }

    private static Class<?> a(String str) {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException unused) {
            return null;
        }
    }

    private void d(Context context) {
        Object objInvoke;
        Method declaredMethod;
        Context applicationContext = context.getApplicationContext();
        String appkey = UMUtils.getAppkey(context);
        try {
            Class<?> clsA = a("com.umeng.umzid.ZIDManager");
            Method declaredMethod2 = clsA.getDeclaredMethod("getInstance", null);
            if (declaredMethod2 == null || (objInvoke = declaredMethod2.invoke(clsA, null)) == null || (declaredMethod = clsA.getDeclaredMethod("init", Context.class, String.class, a("com.umeng.umzid.IZIDCompletionCallback"))) == null) {
                return;
            }
            declaredMethod.invoke(objInvoke, applicationContext, appkey, null);
        } catch (Throwable unused) {
        }
    }

    @Override // com.quick.qt.commonsdk.framework.UMLogDataProtocol
    public void removeCacheData(Object obj) {
    }
}
