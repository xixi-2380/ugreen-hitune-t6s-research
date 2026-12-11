package com.quick.qt.analytics.pro;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.quick.qt.analytics.AnalyticsConfig;
import com.quick.qt.analytics.CoreProtocol;
import com.quick.qt.commonsdk.config.FieldManager;
import com.quick.qt.commonsdk.debug.UMRTLog;
import com.quick.qt.commonsdk.framework.UMWorkDispatch;
import com.quick.qt.commonsdk.service.UMGlobalContext;
import com.quick.qt.commonsdk.statistics.common.MLog;
import com.quick.qt.commonsdk.statistics.internal.PreferenceWrapper;
import com.quick.qt.commonsdk.utils.UMUtils;
import java.lang.reflect.Method;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public class aa implements ah.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f23915a = "session_start_time";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String f23916b = "session_end_time";
    public static final String c = "session_id";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final String f23917d = "pre_session_id";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final String f23918e = "a_start_time";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final String f23919f = "a_end_time";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final String f23920g = "fg_count";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static String f23921h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static Context f23922i = null;
    private static boolean j = false;
    private static long k = 0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static boolean f23923l = true;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static long f23924m;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final aa f23925a = new aa();

        private a() {
        }
    }

    public static aa a() {
        return a.f23925a;
    }

    public static void b(Context context) {
        SharedPreferences sharedPreferences = PreferenceWrapper.getDefault(f23922i);
        if (sharedPreferences != null) {
            long j2 = sharedPreferences.getLong(f23920g, 0L);
            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
            if (editorEdit != null) {
                editorEdit.putLong(f23920g, j2 + 1);
                editorEdit.commit();
            }
        }
    }

    private void d(Context context) {
        try {
            SharedPreferences.Editor editorEdit = PreferenceWrapper.getDefault(context).edit();
            editorEdit.putLong(f23920g, 0L);
            editorEdit.commit();
        } catch (Throwable unused) {
        }
    }

    private String e(Context context) {
        if (f23922i == null && context != null) {
            f23922i = context.getApplicationContext();
        }
        String strD = ah.a().d(f23922i);
        try {
            f(context);
            u.a(f23922i).d((Object) null);
        } catch (Throwable unused) {
        }
        return strD;
    }

    private void f(Context context) {
        u.a(context).b(context);
        u.a(context).f();
    }

    public void c(Context context, Object obj) {
        try {
            if (f23922i == null && context != null) {
                f23922i = context.getApplicationContext();
            }
            long jLongValue = ((Long) obj).longValue();
            SharedPreferences sharedPreferences = PreferenceWrapper.getDefault(context);
            if (sharedPreferences == null) {
                return;
            }
            if (sharedPreferences.getLong(f23918e, 0L) == 0) {
                MLog.e("onPause called before onResume");
                return;
            }
            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
            UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> onEndSessionInternal: write activity end time = " + jLongValue);
            editorEdit.putLong(f23919f, jLongValue);
            editorEdit.putLong(f23916b, jLongValue);
            editorEdit.commit();
        } catch (Throwable unused) {
        }
    }

    private aa() {
        ah.a().a(this);
    }

    public static long a(Context context) {
        try {
            return PreferenceWrapper.getDefault(context).getLong(f23920g, 0L);
        } catch (Throwable unused) {
            return 0L;
        }
    }

    public void a(Context context, long j2) {
        SharedPreferences.Editor editorEdit;
        SharedPreferences sharedPreferences = PreferenceWrapper.getDefault(f23922i);
        if (sharedPreferences == null || (editorEdit = sharedPreferences.edit()) == null) {
            return;
        }
        editorEdit.putLong(f23915a, j2);
        editorEdit.commit();
    }

    public void b(Context context, Object obj) {
        long jLongValue;
        try {
            if (f23922i == null) {
                f23922i = UMGlobalContext.getAppContext(context);
            }
            if (obj == null) {
                jLongValue = System.currentTimeMillis();
            } else {
                jLongValue = ((Long) obj).longValue();
            }
            SharedPreferences sharedPreferences = PreferenceWrapper.getDefault(f23922i);
            if (sharedPreferences == null) {
                return;
            }
            k = sharedPreferences.getLong(f23919f, 0L);
            UMRTLog.i(UMRTLog.RTLOG_TAG, "------>>> lastActivityEndTime: " + k);
            String string = sharedPreferences.getString(j.bh, "");
            String appVersionName = UMUtils.getAppVersionName(f23922i);
            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
            if (editorEdit == null) {
                return;
            }
            if (!TextUtils.isEmpty(string) && !string.equals(appVersionName)) {
                UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> requestNewInstantSessionIf: version upgrade");
                editorEdit.putLong(f23915a, jLongValue);
                editorEdit.commit();
                u.a(f23922i).a((Object) null, true);
                UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> force generate new session: session id = " + ah.a().c(f23922i));
                j = true;
                UMRTLog.i(UMRTLog.RTLOG_TAG, "App版本升级，重置rank值。");
                u.a(f23922i).e();
                a(f23922i, jLongValue, true);
                return;
            }
            if (ah.a().e(f23922i)) {
                UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> More then 30 sec from last session.");
                j = true;
                if (!UMUtils.flagFileExist(f23922i, ".qt_session_created")) {
                    UMUtils.createFlagFile(f23922i, ".qt_session_created");
                } else {
                    u.a(f23922i).e();
                }
                editorEdit.putLong(f23915a, jLongValue);
                editorEdit.commit();
                a(f23922i, jLongValue, false);
                return;
            }
            UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> less then 30 sec from last session, do nothing.");
            j = false;
        } catch (Throwable unused) {
        }
    }

    public void a(Context context, Object obj) {
        SharedPreferences.Editor editorEdit;
        try {
            if (f23922i == null && context != null) {
                f23922i = context.getApplicationContext();
            }
            long jLongValue = ((Long) obj).longValue();
            SharedPreferences sharedPreferences = PreferenceWrapper.getDefault(f23922i);
            if (sharedPreferences != null && (editorEdit = sharedPreferences.edit()) != null) {
                String string = sharedPreferences.getString(j.bh, "");
                String appVersionName = UMUtils.getAppVersionName(f23922i);
                if (TextUtils.isEmpty(string)) {
                    editorEdit.putInt("versioncode", Integer.parseInt(UMUtils.getAppVersionCode(context)));
                    editorEdit.putString(j.bh, appVersionName);
                    editorEdit.commit();
                } else if (!string.equals(appVersionName)) {
                    UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> onStartSessionInternal: upgrade version: " + string + "-> " + appVersionName);
                    int i3 = sharedPreferences.getInt("versioncode", 0);
                    String string2 = sharedPreferences.getString("pre_date", "");
                    String string3 = sharedPreferences.getString("pre_version", "");
                    String string4 = sharedPreferences.getString(j.bh, "");
                    editorEdit.putInt("versioncode", Integer.parseInt(UMUtils.getAppVersionCode(context)));
                    editorEdit.putString(j.bh, appVersionName);
                    editorEdit.putString("vers_date", string2);
                    editorEdit.putString("vers_pre_version", string3);
                    editorEdit.putString("cur_version", string4);
                    editorEdit.putInt("vers_code", i3);
                    editorEdit.putString("vers_name", string);
                    editorEdit.commit();
                    if (f23923l) {
                        f23923l = false;
                    }
                    if (j) {
                        j = false;
                        b(f23922i, jLongValue, true);
                        b(f23922i, jLongValue);
                        return;
                    }
                    return;
                }
                if (j) {
                    j = false;
                    if (f23923l) {
                        f23923l = false;
                    }
                    f23921h = e(context);
                    MLog.d("创建新会话: " + f23921h);
                    UMRTLog.i(UMRTLog.RTLOG_TAG, "mSessionChanged flag has been set, Start new session: " + f23921h);
                    return;
                }
                f23921h = sharedPreferences.getString("session_id", null);
                editorEdit.putLong(f23918e, jLongValue);
                editorEdit.putLong(f23919f, 0L);
                editorEdit.commit();
                MLog.d("延续上一个会话: " + f23921h);
                UMRTLog.i(UMRTLog.RTLOG_TAG, "Extend current session: " + f23921h);
                if (f23923l) {
                    f23923l = false;
                    if (FieldManager.allow(com.quick.qt.commonsdk.utils.b.f25035E)) {
                        Context context2 = f23922i;
                        UMWorkDispatch.sendEventEx(context2, u.a.f24520I, CoreProtocol.getInstance(context2), null, 0L);
                    }
                }
                f(context);
                u.a(f23922i).a(false);
            }
        } catch (Throwable unused) {
        }
    }

    public String c(Context context) {
        try {
            if (f23921h == null) {
                return PreferenceWrapper.getDefault(context).getString("session_id", null);
            }
        } catch (Throwable unused) {
        }
        return f23921h;
    }

    public String c() {
        return c(f23922i);
    }

    public boolean b(Context context, long j2, boolean z10) {
        String strA;
        long j3;
        try {
            SharedPreferences sharedPreferences = PreferenceWrapper.getDefault(context);
            if (sharedPreferences != null && (strA = ah.a().a(f23922i)) != null) {
                long j9 = sharedPreferences.getLong(f23918e, 0L);
                long j10 = sharedPreferences.getLong(f23919f, 0L);
                if (j9 <= 0 || j10 != 0) {
                    return false;
                }
                try {
                    if (z10) {
                        j3 = k;
                        if (j3 == 0) {
                            UMRTLog.i(UMRTLog.RTLOG_TAG, "------>>> lastActivityEndTime = 0, In-app upgrade, use currentTime: = " + j2);
                            j3 = j2;
                        } else {
                            UMRTLog.i(UMRTLog.RTLOG_TAG, "------>>> lastActivityEndTime != 0, app upgrade, use lastActivityEndTime: = " + k);
                        }
                        c(f23922i, Long.valueOf(j3));
                    } else {
                        c(f23922i, Long.valueOf(j2));
                        j3 = j2;
                    }
                    JSONObject jSONObject = new JSONObject();
                    if (z10) {
                        jSONObject.put(k.d.a.f24378g, j3);
                    } else {
                        jSONObject.put(k.d.a.f24378g, j2);
                    }
                    JSONObject jSONObjectC = com.quick.qt.analytics.b.b().c();
                    if (jSONObjectC != null && jSONObjectC.length() > 0) {
                        jSONObject.put("__sp", jSONObjectC);
                    }
                    JSONObject jSONObjectD = com.quick.qt.analytics.b.b().d();
                    if (jSONObjectD != null && jSONObjectD.length() > 0) {
                        jSONObject.put("__pp", jSONObjectD);
                    }
                    if (FieldManager.allow(com.quick.qt.commonsdk.utils.b.f25035E)) {
                        UMRTLog.e(UMRTLog.RTLOG_TAG, "--->>>*** foregroundCount = " + f23924m);
                        jSONObject.put(k.d.a.f24379h, f23924m);
                        f23924m = 0L;
                    } else {
                        jSONObject.put(k.d.a.f24379h, 0L);
                    }
                    o.a(context).a(strA, jSONObject, o.a.END);
                    u.a(f23922i).g();
                } catch (Throwable unused) {
                }
                return true;
            }
            return false;
        } catch (Throwable unused2) {
            return false;
        }
    }

    public String a(Context context, long j2, boolean z10) {
        String strB = ah.a().b(context);
        UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> onInstantSessionInternal: current session id = " + strB);
        if (TextUtils.isEmpty(strB)) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("__e", j2);
            JSONObject jSONObjectC = com.quick.qt.analytics.b.b().c();
            if (jSONObjectC != null && jSONObjectC.length() > 0) {
                jSONObject.put("__sp", jSONObjectC);
            }
            JSONObject jSONObjectD = com.quick.qt.analytics.b.b().d();
            if (jSONObjectD != null && jSONObjectD.length() > 0) {
                jSONObject.put("__pp", jSONObjectD);
            }
            o.a(context).a(strB, jSONObject, o.a.INSTANTSESSIONBEGIN);
            u.a(context).a(jSONObject, z10);
        } catch (Throwable unused) {
        }
        return strB;
    }

    public void b(Context context, long j2) {
        if (PreferenceWrapper.getDefault(context) == null) {
            return;
        }
        try {
            u.a(f23922i).c((Object) null);
        } catch (Throwable unused) {
        }
    }

    public String b() {
        return f23921h;
    }

    @Override // com.quick.qt.analytics.pro.ah.a
    public void a(String str, String str2, long j2, long j3, long j9) {
        a(f23922i, str2, j2, j3, j9);
        UMRTLog.i(UMRTLog.RTLOG_TAG, "saveSessionToDB: complete");
    }

    @Override // com.quick.qt.analytics.pro.ah.a
    public void a(String str, long j2, long j3, long j9) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        a(str, j2);
    }

    private void a(Context context, String str, long j2, long j3, long j9) {
        if (TextUtils.isEmpty(f23921h)) {
            f23921h = ah.a().a(f23922i);
        }
        if (TextUtils.isEmpty(str) || str.equals(f23921h)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(k.d.a.f24378g, j3);
            jSONObject.put(k.d.a.f24379h, j9);
            JSONObject jSONObjectC = com.quick.qt.analytics.b.b().c();
            if (jSONObjectC != null && jSONObjectC.length() > 0) {
                jSONObject.put("__sp", jSONObjectC);
            }
            JSONObject jSONObjectD = com.quick.qt.analytics.b.b().d();
            if (jSONObjectD != null && jSONObjectD.length() > 0) {
                jSONObject.put("__pp", jSONObjectD);
            }
            o.a(context).a(f23921h, jSONObject, o.a.END);
        } catch (Exception unused) {
        }
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("__e", j2);
            o.a(context).a(str, jSONObject2, o.a.BEGIN);
            if (FieldManager.allow(com.quick.qt.commonsdk.utils.b.f25035E)) {
                f23924m = j9;
                d(context);
                Context context2 = f23922i;
                UMWorkDispatch.sendEventEx(context2, u.a.f24520I, CoreProtocol.getInstance(context2), null, 0L);
            }
        } catch (Exception unused2) {
        }
        f23921h = str;
    }

    private void a(String str, long j2) {
        SharedPreferences sharedPreferences = PreferenceWrapper.getDefault(f23922i);
        if (sharedPreferences == null) {
            return;
        }
        long j3 = sharedPreferences.getLong(f23916b, 0L);
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("__ii", str);
            jSONObject.put("__e", j2);
            jSONObject.put(k.d.a.f24378g, j3);
            double[] location = AnalyticsConfig.getLocation();
            if (location != null) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put(j.f24306W, location[0]);
                jSONObject2.put(j.f24307X, location[1]);
                jSONObject2.put("ts", System.currentTimeMillis());
                jSONObject.put(k.d.a.f24376e, jSONObject2);
            }
            Class<?> cls = Class.forName("android.net.TrafficStats");
            Class cls2 = Integer.TYPE;
            Method method = cls.getMethod("getUidRxBytes", cls2);
            Method method2 = cls.getMethod("getUidTxBytes", cls2);
            int i3 = f23922i.getApplicationInfo().uid;
            if (i3 == -1) {
                return;
            }
            long jLongValue = ((Long) method.invoke(null, Integer.valueOf(i3))).longValue();
            long jLongValue2 = ((Long) method2.invoke(null, Integer.valueOf(i3))).longValue();
            if (jLongValue > 0 && jLongValue2 > 0) {
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put(j.f24311ab, jLongValue);
                jSONObject3.put(j.aa, jLongValue2);
                jSONObject.put(k.d.a.f24375d, jSONObject3);
            }
            o.a(f23922i).a(str, jSONObject, o.a.NEWSESSION);
            ab.a(f23922i);
            r.d(f23922i);
        } catch (Throwable unused) {
        }
    }
}
