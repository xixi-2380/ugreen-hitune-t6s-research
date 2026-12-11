package com.quick.qt.analytics;

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.text.TextUtils;
import com.quick.qt.analytics.autotrack.i;
import com.quick.qt.analytics.login.IUserIdChangeListener;
import com.quick.qt.analytics.pro.aa;
import com.quick.qt.analytics.pro.ab;
import com.quick.qt.analytics.pro.ac;
import com.quick.qt.analytics.pro.ah;
import com.quick.qt.analytics.pro.ai;
import com.quick.qt.analytics.pro.az;
import com.quick.qt.analytics.pro.be;
import com.quick.qt.analytics.pro.j;
import com.quick.qt.analytics.pro.o;
import com.quick.qt.analytics.pro.p;
import com.quick.qt.analytics.pro.q;
import com.quick.qt.analytics.pro.r;
import com.quick.qt.analytics.pro.s;
import com.quick.qt.analytics.pro.t;
import com.quick.qt.analytics.pro.u;
import com.quick.qt.analytics.pro.y;
import com.quick.qt.analytics.pro.z;
import com.quick.qt.common.ISysListener;
import com.quick.qt.commonsdk.UMConfigure;
import com.quick.qt.commonsdk.config.FieldManager;
import com.quick.qt.commonsdk.debug.UMLog;
import com.quick.qt.commonsdk.debug.UMRTLog;
import com.quick.qt.commonsdk.framework.UMWorkDispatch;
import com.quick.qt.commonsdk.internal.crash.UMCrashManager;
import com.quick.qt.commonsdk.service.UMGlobalContext;
import com.quick.qt.commonsdk.statistics.AnalyticsConstants;
import com.quick.qt.commonsdk.statistics.common.DataHelper;
import com.quick.qt.commonsdk.statistics.common.DeviceConfig;
import com.quick.qt.commonsdk.statistics.common.HelperUtils;
import com.quick.qt.commonsdk.statistics.common.MLog;
import com.quick.qt.commonsdk.statistics.internal.PreferenceWrapper;
import com.quick.qt.commonsdk.utils.UMUtils;
import com.quick.qt.spm.SpmAgent;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import javax.microedition.khronos.opengles.GL10;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public class b implements t, z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static Context f23836a = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final String f23837g = "sp_uapp";

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final int f23838m = 128;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final int f23839n = 256;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static String f23840o = "";

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static String f23841p = "";

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final String f23843r = "ekv_bl_ver";

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final String f23845u = "ekv_wl_ver";

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private s f23847A;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ISysListener f23848b;
    private ab c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private q f23849d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private aa f23850e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private r f23851f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f23852h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private volatile JSONObject f23853i;
    private volatile JSONObject k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f23854l;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private com.quick.qt.analytics.filter.a f23855s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private com.quick.qt.analytics.filter.b f23856v;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private volatile JSONArray f23857z;
    private static Object j = new Object();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final String f23842q = j.aQ;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final String f23844t = j.aR;
    private static HashSet<String> w = new HashSet<>();
    private static CountDownLatch x = null;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static Object f23846y = new Object();

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final b f23858a = new b();

        private a() {
        }
    }

    static {
        Context appContext = UMGlobalContext.getAppContext();
        if (appContext != null) {
            f23836a = appContext.getApplicationContext();
        }
    }

    public static void b(Context context, String str) {
        try {
            SpmAgent.offerEkvUrl(context, str);
        } catch (Throwable unused) {
        }
    }

    public static void c(Context context, String str) {
        try {
            SpmAgent.pageEnd(context, str);
        } catch (Throwable unused) {
        }
    }

    public static Map<String, Object> d(Context context) {
        try {
            return SpmAgent.getPageUrls(context);
        } catch (Throwable unused) {
            return null;
        }
    }

    private void n(Context context) {
        try {
            if (context == null) {
                MLog.e("unexpected null context in getNativeSuperProperties");
                return;
            }
            if (f23836a == null) {
                f23836a = context.getApplicationContext();
            }
            String string = PreferenceWrapper.getDefault(context).getString(f23837g, null);
            if (TextUtils.isEmpty(string)) {
                this.f23853i = new JSONObject();
            } else {
                this.f23853i = new JSONObject(string);
            }
        } catch (Throwable unused) {
        }
    }

    public void a(Context context, Throwable th) {
    }

    public void e(Context context) {
        if (context == null) {
            return;
        }
        try {
            if (f23836a == null) {
                f23836a = context.getApplicationContext();
            }
            if (this.f23855s == null) {
                com.quick.qt.analytics.filter.a aVar = new com.quick.qt.analytics.filter.a(f23842q, "ekv_bl_ver");
                this.f23855s = aVar;
                aVar.register(f23836a);
            }
            if (this.f23856v == null) {
                com.quick.qt.analytics.filter.b bVar = new com.quick.qt.analytics.filter.b(f23844t, "ekv_wl_ver");
                this.f23856v = bVar;
                bVar.register(f23836a);
            }
            if (UMUtils.isMainProgress(f23836a)) {
                if (!this.f23852h) {
                    this.f23852h = true;
                    n(f23836a);
                }
                synchronized (this) {
                    try {
                        if (!this.f23854l) {
                            r rVarA = r.a(context);
                            this.f23851f = rVarA;
                            if (rVarA.a()) {
                                this.f23854l = true;
                            }
                            this.f23847A = s.a();
                            try {
                                s.a(context);
                                this.f23847A.a(this);
                            } catch (Throwable unused) {
                            }
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                ai.a().a(context);
                if (UMConfigure.isDebugLog()) {
                    UMLog.mutlInfo(p.f24417B, 3, "", null, null);
                }
                UMWorkDispatch.registerConnStateObserver(CoreProtocol.getInstance(f23836a));
            }
        } catch (Throwable unused2) {
        }
    }

    public String f() {
        if (UMUtils.isMainProgress(f23836a)) {
            return f23841p;
        }
        MLog.e("getOnPausedActivityName can not be called in child process");
        return null;
    }

    public void g(Context context) {
        if (context == null) {
            UMLog.aq(p.f24456p, 0, "\\|");
            return;
        }
        if (r.f24466b == MobclickAgent.PageMode.AUTO) {
            return;
        }
        if (f23836a == null) {
            f23836a = context.getApplicationContext();
        }
        if (!UMUtils.isMainProgress(f23836a)) {
            MLog.e("onPause can not be called in child process");
            return;
        }
        if (UMConfigure.isDebugLog() && !(context instanceof Activity)) {
            UMLog.aq(p.f24457q, 2, "\\|");
        }
        try {
            if (!this.f23852h || !this.f23854l) {
                e(context);
            }
            a(context);
            h();
        } catch (Throwable th) {
            if (MLog.DEBUG) {
                MLog.e("Exception occurred in Mobclick.onRause(). ", th);
            }
        }
        if (UMConfigure.isDebugLog() && (context instanceof Activity)) {
            f23841p = context.getClass().getName();
        }
    }

    public void h() {
        try {
            Context context = f23836a;
            if (context != null) {
                if (!UMUtils.isMainProgress(context)) {
                    MLog.e("onEndSessionInternal can not be called in child process");
                    return;
                }
                Context context2 = f23836a;
                UMWorkDispatch.sendEvent(context2, 4104, CoreProtocol.getInstance(context2), Long.valueOf(System.currentTimeMillis()));
                Context context3 = f23836a;
                UMWorkDispatch.sendEvent(context3, 4100, CoreProtocol.getInstance(context3), null);
                Context context4 = f23836a;
                UMWorkDispatch.sendEvent(context4, 4099, CoreProtocol.getInstance(context4), null);
                Context context5 = f23836a;
                UMWorkDispatch.sendEvent(context5, 4105, CoreProtocol.getInstance(context5), null);
            }
        } catch (Throwable unused) {
        }
        ISysListener iSysListener = this.f23848b;
        if (iSysListener != null) {
            iSysListener.onAppPause();
        }
    }

    public void i() {
        try {
            Context context = f23836a;
            if (context == null) {
                return;
            }
            if (!UMUtils.isMainProgress(context)) {
                MLog.e("onProfileSignOff can not be called in child process");
                return;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("ts", jCurrentTimeMillis);
            Context context2 = f23836a;
            UMWorkDispatch.sendEvent(context2, 4102, CoreProtocol.getInstance(context2), jSONObject);
            Context context3 = f23836a;
            UMWorkDispatch.sendEvent(context3, u.a.f24538u, CoreProtocol.getInstance(context3), jSONObject);
        } catch (Throwable th) {
            if (MLog.DEBUG) {
                MLog.e(" Excepthon  in  onProfileSignOff", th);
            }
        }
    }

    public synchronized void j() {
        try {
            Context context = f23836a;
            if (context == null) {
                return;
            }
            if (!UMUtils.isMainProgress(context)) {
                MLog.e("unregisterSuperPropertyByCoreProtocol can not be called in child process");
                return;
            }
            if (this.f23853i != null) {
                SharedPreferences.Editor editorEdit = PreferenceWrapper.getDefault(f23836a).edit();
                editorEdit.putString(f23837g, this.f23853i.toString());
                editorEdit.commit();
            } else {
                this.f23853i = new JSONObject();
            }
        } catch (Throwable unused) {
        }
    }

    public synchronized JSONObject k() {
        Context context = f23836a;
        if (context == null) {
            return null;
        }
        if (!UMUtils.isMainProgress(context)) {
            MLog.e("getSuperPropertiesJSONObject can not be called in child process");
            return null;
        }
        if (this.f23853i == null) {
            this.f23853i = new JSONObject();
        }
        return this.f23853i;
    }

    public synchronized void l() {
        try {
            Context context = f23836a;
            if (context != null) {
                if (!UMUtils.isMainProgress(context)) {
                    MLog.e("clearSuperPropertiesByCoreProtocol can not be called in child process");
                } else {
                    SharedPreferences.Editor editorEdit = PreferenceWrapper.getDefault(f23836a).edit();
                    editorEdit.remove(f23837g);
                    editorEdit.commit();
                }
            }
        } catch (Throwable unused) {
        }
    }

    @Override // com.quick.qt.analytics.pro.t
    public void m() {
        UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> onIntoBackground triggered.");
        if (AnalyticsConfig.enable && FieldManager.b()) {
            if (!FieldManager.allow(com.quick.qt.commonsdk.utils.b.f25034D)) {
                UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> 退出发送策略: 云控控制字关闭。功能不生效");
            } else {
                if (UMWorkDispatch.eventHasExist(u.a.f24517F)) {
                    return;
                }
                UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> 退出时发送策略 被触发！");
                Context context = f23836a;
                UMWorkDispatch.sendEvent(context, u.a.f24517F, CoreProtocol.getInstance(context), null);
            }
        }
    }

    private b() {
        this.c = new ab();
        this.f23849d = new q();
        this.f23850e = aa.a();
        this.f23851f = null;
        this.f23852h = false;
        this.f23853i = null;
        this.k = null;
        this.f23854l = false;
        this.f23855s = null;
        this.f23856v = null;
        this.f23857z = null;
        this.f23847A = null;
    }

    public static boolean a() {
        return true;
    }

    public static Map<String, Object> b(Context context) {
        try {
            return SpmAgent.getExeraArgs(context);
        } catch (Throwable unused) {
            return null;
        }
    }

    public static Map<String, Object> c(Context context) {
        try {
            return SpmAgent.getEkvUrls(context);
        } catch (Throwable unused) {
            return null;
        }
    }

    public JSONObject d() {
        JSONObject jSONObject;
        synchronized (j) {
            jSONObject = this.k;
        }
        return jSONObject;
    }

    public static void a(Context context, String str) {
        try {
            SpmAgent.offerPageUrl(context, str);
        } catch (Throwable unused) {
        }
    }

    public static b b() {
        return a.f23858a;
    }

    public JSONObject c() {
        return this.f23853i;
    }

    public static void a(Context context, String str, HashMap<String, Object> map) {
        try {
            SpmAgent.pageBegin(context, str, "", map);
        } catch (Throwable unused) {
        }
    }

    public void b(String str) {
        if (!UMUtils.isMainProgress(f23836a)) {
            MLog.e("onPageStart can not be called in child process");
            return;
        }
        if (w.contains(str)) {
            UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> [onPageStart] skip page: " + str);
        } else {
            try {
                if (!this.f23852h || !this.f23854l) {
                    e(f23836a);
                }
                a(f23836a, str, (HashMap<String, Object>) new HashMap());
            } catch (Throwable unused) {
            }
        }
    }

    public void c(String str) {
        Context context = f23836a;
        UMWorkDispatch.sendEvent(context, 4128, CoreProtocol.getInstance(context), str);
    }

    public void f(Context context) {
        if (context == null) {
            MLog.e("unexpected null context in onResume");
            return;
        }
        if (r.f24466b == MobclickAgent.PageMode.AUTO) {
            return;
        }
        if (f23836a == null) {
            f23836a = context.getApplicationContext();
        }
        if (!UMUtils.isMainProgress(f23836a)) {
            MLog.e("onResume can not be called in child process");
            return;
        }
        if (UMConfigure.isDebugLog() && !(context instanceof Activity)) {
            UMLog.aq(p.f24455o, 2, "\\|");
        }
        try {
            if (!this.f23852h || !this.f23854l) {
                e(context);
            }
            HashMap map = new HashMap();
            map.put("track_type", Integer.toString(0));
            a(context, context.getClass().getName(), (HashMap<String, Object>) map);
            g();
            if (UMConfigure.isDebugLog() && (context instanceof Activity)) {
                f23840o = context.getClass().getName();
            }
        } catch (Throwable th) {
            MLog.e("Exception occurred in Mobclick.onResume(). ", th);
        }
    }

    public static void a(Context context) {
        try {
            SpmAgent.pageEnd(context);
        } catch (Throwable unused) {
        }
    }

    public void d(String str) {
        if (!UMUtils.isMainProgress(f23836a)) {
            MLog.e("onPageEnd can not be called in child process");
            return;
        }
        if (w.contains(str)) {
            UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> [onPageEnd] skip page: " + str);
        } else {
            try {
                if (!this.f23852h || !this.f23854l) {
                    e(f23836a);
                }
                c(f23836a, str);
            } catch (Throwable unused) {
            }
        }
    }

    public void a(String str) {
        Context context = f23836a;
        UMWorkDispatch.sendEvent(context, 4121, CoreProtocol.getInstance(context), str);
    }

    public synchronized void c(Context context, Map<String, Object> map) {
        String string;
        try {
            if (context == null) {
                UMLog.aq(p.af, 0, "\\|");
                return;
            }
            if (f23836a == null) {
                f23836a = context.getApplicationContext();
            }
            if (!UMUtils.isMainProgress(f23836a)) {
                MLog.e("registerGlobalProperties can not be called in child process");
                return;
            }
            if (!this.f23852h || !this.f23854l) {
                e(f23836a);
            }
            if (map == null) {
                UMLog.aq(p.as, 0, "\\|");
                return;
            }
            if (map.size() == 0) {
                UMLog.aq(p.at, 0, "\\|");
                return;
            }
            Iterator<Map.Entry<String, Object>> it = map.entrySet().iterator();
            while (it.hasNext()) {
                String key = it.next().getKey();
                Object obj = map.get(key);
                if (!TextUtils.isEmpty(key) && obj != null) {
                    if ((obj instanceof String) && !HelperUtils.checkStrLen2(obj.toString(), 256)) {
                        MLog.e("property value is " + obj + ", please check value, lawless!");
                        return;
                    }
                    synchronized (j) {
                        try {
                            if (this.k == null) {
                                this.k = new JSONObject();
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    Locale locale = UMUtils.getLocale(f23836a);
                    if (obj.getClass().isArray()) {
                        if (obj instanceof String[]) {
                            String[] strArr = (String[]) obj;
                            if (strArr.length > 10) {
                                MLog.e("please check value, size is " + strArr.length + ", overstep 10!");
                                return;
                            }
                            JSONArray jSONArray = new JSONArray();
                            for (int i3 = 0; i3 < strArr.length; i3++) {
                                String str = strArr[i3];
                                if (str != null && HelperUtils.checkStrLen(str, 256)) {
                                    jSONArray.put(strArr[i3]);
                                }
                                MLog.e("please check value, length is " + strArr[i3].length() + ", overlength 256!");
                                return;
                            }
                            synchronized (j) {
                                this.k.put(key, jSONArray);
                            }
                        } else if (obj instanceof long[]) {
                            long[] jArr = (long[]) obj;
                            if (jArr.length > 10) {
                                MLog.e("please check value, size is " + jArr.length + ", overstep 10!");
                                return;
                            }
                            JSONArray jSONArray2 = new JSONArray();
                            for (long j2 : jArr) {
                                jSONArray2.put(j2);
                            }
                            synchronized (j) {
                                this.k.put(key, jSONArray2);
                            }
                        } else if (obj instanceof int[]) {
                            int[] iArr = (int[]) obj;
                            if (iArr.length > 10) {
                                MLog.e("please check value, size is " + iArr.length + ", overstep 10!");
                                return;
                            }
                            JSONArray jSONArray3 = new JSONArray();
                            for (int i10 : iArr) {
                                jSONArray3.put(i10);
                            }
                            synchronized (j) {
                                this.k.put(key, jSONArray3);
                            }
                        } else if (obj instanceof float[]) {
                            float[] fArr = (float[]) obj;
                            if (fArr.length > 10) {
                                MLog.e("please check value, size is " + fArr.length + ", overstep 10!");
                                return;
                            }
                            JSONArray jSONArray4 = new JSONArray();
                            for (float f10 : fArr) {
                                jSONArray4.put(f10);
                            }
                            synchronized (j) {
                                this.k.put(key, jSONArray4);
                            }
                        } else if (obj instanceof double[]) {
                            double[] dArr = (double[]) obj;
                            if (dArr.length > 10) {
                                MLog.e("please check value, size is " + dArr.length + ", overstep 10!");
                                return;
                            }
                            JSONArray jSONArray5 = new JSONArray();
                            for (double d10 : dArr) {
                                jSONArray5.put(d10);
                            }
                            synchronized (j) {
                                this.k.put(key, jSONArray5);
                            }
                        } else if (obj instanceof short[]) {
                            short[] sArr = (short[]) obj;
                            if (sArr.length > 10) {
                                MLog.e("please check value, size is " + sArr.length + ", overstep 10!");
                                return;
                            }
                            JSONArray jSONArray6 = new JSONArray();
                            for (short s10 : sArr) {
                                jSONArray6.put((int) s10);
                            }
                            synchronized (j) {
                                this.k.put(key, jSONArray6);
                            }
                        } else {
                            MLog.e("please check value, illegal type!");
                            return;
                        }
                    } else if (!(obj instanceof Long) && !(obj instanceof Integer) && !(obj instanceof Float) && !(obj instanceof Double) && !(obj instanceof Short)) {
                        if (obj instanceof Boolean) {
                            synchronized (j) {
                                this.k.put(key, ((Boolean) obj).booleanValue() ? 1 : 0);
                            }
                        } else if (obj instanceof Date) {
                            synchronized (j) {
                                this.k.put(key, ((Date) obj).getTime());
                            }
                        } else if (obj instanceof String) {
                            synchronized (j) {
                                try {
                                    String str2 = (String) obj;
                                    if (com.quick.qt.analytics.autotrack.r.a(str2, locale) > 0) {
                                        this.k.put(key, com.quick.qt.analytics.autotrack.r.a(str2, locale));
                                    } else {
                                        this.k.put(key, obj);
                                    }
                                } catch (Throwable th2) {
                                    throw th2;
                                }
                            }
                        } else {
                            MLog.e("please check value, illegal type!");
                            return;
                        }
                    } else {
                        synchronized (j) {
                            this.k.put(key, obj);
                        }
                    }
                } else {
                    UMLog.aq(p.ag, 0, "\\|");
                }
            }
            synchronized (j) {
                string = this.k.toString();
            }
            be.b(UMUtils.getAppkey(context), string);
        } catch (Throwable unused) {
        }
    }

    public void a(Context context, String str, Map<String, Object> map) {
        if (context == null || TextUtils.isEmpty(str) || map == null || map.size() <= 0) {
            return;
        }
        for (Map.Entry<String, Object> entry : map.entrySet()) {
            try {
                if (entry.getValue() != null && (entry.getValue() instanceof Date)) {
                    entry.setValue(com.quick.qt.analytics.autotrack.r.a(((Date) entry.getValue()).getTime(), com.quick.qt.analytics.autotrack.r.f23799b));
                } else if (entry.getValue() != null && (entry.getValue() instanceof Boolean)) {
                    entry.setValue(Integer.valueOf(((Boolean) entry.getValue()).booleanValue() ? 1 : 0));
                }
            } catch (Throwable unused) {
            }
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("page_name", str);
            jSONObject.put(j.f24299O, new JSONObject(map));
            Context context2 = f23836a;
            UMWorkDispatch.sendEvent(context2, u.a.f24532o, CoreProtocol.getInstance(context2), jSONObject);
        } catch (Throwable unused2) {
        }
    }

    public void k(Context context) {
        if (context == null) {
            UMLog.aq(p.ah, 0, "\\|");
            return;
        }
        if (f23836a == null) {
            f23836a = context.getApplicationContext();
        }
        if (!UMUtils.isMainProgress(f23836a)) {
            MLog.e("clearGlobalProperties can not be called in child process");
            return;
        }
        if (!this.f23852h || !this.f23854l) {
            e(f23836a);
        }
        synchronized (j) {
            this.k = new JSONObject();
        }
    }

    public String l(Context context) {
        try {
            if (context == null) {
                UMLog.aq(p.ai, 0, "\\|");
                return null;
            }
            if (f23836a == null) {
                f23836a = context.getApplicationContext();
            }
            if (!UMUtils.isMainProgress(f23836a)) {
                MLog.e("getGlobalProperties can not be called in child process");
                return null;
            }
            synchronized (j) {
                try {
                    if (this.k != null) {
                        return this.k.toString();
                    }
                    this.k = new JSONObject();
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (Throwable unused) {
        }
        return null;
    }

    public synchronized JSONObject m(Context context) {
        JSONObject jSONObject;
        jSONObject = new JSONObject();
        try {
            jSONObject.put("app_version", DeviceConfig.getAppVersionName(context));
            jSONObject.put(az.x, AnalyticsConstants.SDK_TYPE);
            jSONObject.put(az.f24071y, Build.VERSION.RELEASE);
            jSONObject.put("device_model", DeviceConfig.getDeviceModel());
            jSONObject.put(az.f24026F, DeviceConfig.getDeviceBrand());
            jSONObject.put(az.f24036P, DeviceConfig.getNetworkOperatorName(context));
            String[] localeInfo = DeviceConfig.getLocaleInfo(context);
            jSONObject.put(az.f24035O, localeInfo[0]);
            jSONObject.put(az.f24034N, localeInfo[1]);
            jSONObject.put(az.f24033M, DeviceConfig.getTimeZone(context));
            jSONObject.put("sdk_version", "1.9.2.PX");
            DeviceConfig.getDisplayResolution(context);
            int[] resolutionArray = DeviceConfig.getResolutionArray(context);
            if (resolutionArray != null) {
                jSONObject.put(az.bs, resolutionArray[0]);
                jSONObject.put(az.br, resolutionArray[1]);
            }
            jSONObject.put(az.f24063o, DeviceConfig.getPackageName(context));
            jSONObject.put(az.f24067s, DeviceConfig.getAppName(context));
        } catch (Throwable th) {
            UMCrashManager.reportCrash(context, th);
        }
        return jSONObject;
    }

    public void b(Context context, String str, Map<String, Object> map) {
        try {
            SpmAgent.setPageProperty(context, str, map);
        } catch (Throwable unused) {
        }
    }

    public void d(Context context, String str) {
        if (context == null) {
            UMLog.aq(p.w, 0, "\\|");
            return;
        }
        if (f23836a == null) {
            f23836a = context.getApplicationContext();
        }
        if (!UMUtils.isMainProgress(f23836a)) {
            MLog.e("reportError can not be called in child process");
            return;
        }
        if (TextUtils.isEmpty(str)) {
            if (UMConfigure.isDebugLog()) {
                UMLog.aq(p.x, 0, "\\|");
                return;
            }
            return;
        }
        try {
            if (!this.f23852h || !this.f23854l) {
                e(f23836a);
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("ts", System.currentTimeMillis());
            jSONObject.put(j.ak, 2);
            jSONObject.put(j.al, str);
            jSONObject.put("__ii", this.f23850e.c());
            Context context2 = f23836a;
            UMWorkDispatch.sendEvent(context2, 4106, CoreProtocol.getInstance(context2), jSONObject);
        } catch (Throwable th) {
            if (MLog.DEBUG) {
                MLog.e(th);
            }
        }
    }

    public void b(Context context, Map<String, Object> map) {
        try {
            SpmAgent.updateNextPageProperties(map);
        } catch (Throwable unused) {
        }
    }

    public synchronized void j(Context context) {
        try {
            if (context == null) {
                UMLog.aq(p.ah, 0, "\\|");
                return;
            }
            if (f23836a == null) {
                f23836a = context.getApplicationContext();
            }
            if (!UMUtils.isMainProgress(f23836a)) {
                MLog.e("clearSuperProperties can not be called in child process");
                return;
            }
            if (!this.f23852h || !this.f23854l) {
                e(f23836a);
            }
            this.f23853i = new JSONObject();
            Context context2 = f23836a;
            UMWorkDispatch.sendEvent(context2, u.a.f24540y, CoreProtocol.getInstance(context2), null);
        } catch (Throwable th) {
            throw th;
        }
    }

    public void b(Context context, String str, HashMap<String, Object> map) {
        if (context == null) {
            return;
        }
        try {
            if (f23836a == null) {
                f23836a = context.getApplicationContext();
            }
            if (!UMUtils.isMainProgress(f23836a)) {
                MLog.e("onGKVEvent can not be called in child process");
                return;
            }
            if (!this.f23852h || !this.f23854l) {
                e(f23836a);
            }
            String string = "";
            if (this.f23853i == null) {
                this.f23853i = new JSONObject();
            } else {
                string = this.f23853i.toString();
            }
            String string2 = "";
            synchronized (j) {
                try {
                    if (this.k == null) {
                        this.k = new JSONObject();
                    } else {
                        string2 = this.k.toString();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            y.a(f23836a).a(str, map, string, string2);
        } catch (Throwable th2) {
            if (MLog.DEBUG) {
                MLog.e(th2);
            }
        }
    }

    public synchronized String i(Context context) {
        try {
            if (context == null) {
                UMLog.aq(p.ai, 0, "\\|");
                return null;
            }
            if (f23836a == null) {
                f23836a = context.getApplicationContext();
            }
            if (!UMUtils.isMainProgress(f23836a)) {
                MLog.e("getSuperProperties can not be called in child process");
                return null;
            }
            if (this.f23853i != null) {
                return this.f23853i.toString();
            }
            this.f23853i = new JSONObject();
            return null;
        } catch (Throwable unused) {
        }
    }

    public void h(Context context) throws InterruptedException {
        if (context == null) {
            return;
        }
        try {
            if (f23836a == null) {
                f23836a = context.getApplicationContext();
            }
            if (!UMUtils.isMainProgress(f23836a)) {
                MLog.e("onKillProcess can not be called in child process");
                return;
            }
            r rVar = this.f23851f;
            if (rVar != null) {
                rVar.c();
            }
            q qVar = this.f23849d;
            if (qVar != null) {
                qVar.b();
            }
            ab abVar = this.c;
            if (abVar != null) {
                abVar.b();
            }
            if (a()) {
                a(f23836a);
            }
            Context context2 = f23836a;
            if (context2 != null) {
                aa aaVar = this.f23850e;
                if (aaVar != null) {
                    aaVar.c(context2, Long.valueOf(System.currentTimeMillis()));
                }
                u.a(f23836a).f();
                ab.a(f23836a);
                if (r.f24466b == MobclickAgent.PageMode.AUTO) {
                    i.a(f23836a);
                    r.d(f23836a);
                }
                PreferenceWrapper.getDefault(f23836a).edit().commit();
            }
            x = new CountDownLatch(1);
            o.a(f23836a).a(ac.f23933a, x);
            ac.d().b();
            ac.d().a(true);
            x.await(500L, TimeUnit.MILLISECONDS);
        } catch (Throwable unused) {
        }
    }

    public void g() {
        try {
            Context context = f23836a;
            if (context != null) {
                if (!UMUtils.isMainProgress(context)) {
                    MLog.e("onStartSessionInternal can not be called in child process");
                    return;
                }
                if (UMConfigure.isDebugLog() && !UMConfigure.getInitStatus()) {
                    UMLog.mutlInfo(p.f24423H, 3, "", null, null);
                }
                long jCurrentTimeMillis = System.currentTimeMillis();
                Context context2 = f23836a;
                UMWorkDispatch.sendEvent(context2, 4352, CoreProtocol.getInstance(context2), Long.valueOf(jCurrentTimeMillis));
                Context context3 = f23836a;
                UMWorkDispatch.sendEvent(context3, 4103, CoreProtocol.getInstance(context3), Long.valueOf(jCurrentTimeMillis));
            }
            ISysListener iSysListener = this.f23848b;
            if (iSysListener != null) {
                iSysListener.onAppResume();
            }
        } catch (Throwable unused) {
        }
    }

    public synchronized void f(Context context, String str) {
        try {
            if (context == null) {
                UMLog.aq(p.ah, 0, "\\|");
                return;
            }
            if (f23836a == null) {
                f23836a = context.getApplicationContext();
            }
            if (!UMUtils.isMainProgress(f23836a)) {
                MLog.e("unregisterSuperProperty can not be called in child process");
                return;
            }
            if (!this.f23852h || !this.f23854l) {
                e(f23836a);
            }
            if (TextUtils.isEmpty(str)) {
                UMLog.aq(p.ag, 0, "\\|");
                return;
            }
            if (this.f23853i == null) {
                this.f23853i = new JSONObject();
            }
            if (this.f23853i.has(str)) {
                this.f23853i.remove(str);
                Context context2 = f23836a;
                UMWorkDispatch.sendEvent(context2, u.a.f24541z, CoreProtocol.getInstance(context2), str);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public void a(Context context, Map<String, Object> map) {
        if (context == null || map == null || map.size() <= 0) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(j.ap, new JSONObject(map));
            Context context2 = f23836a;
            UMWorkDispatch.sendEvent(context2, u.a.f24533p, CoreProtocol.getInstance(context2), jSONObject);
        } catch (Throwable unused) {
        }
    }

    public Object i(Context context, String str) {
        try {
            if (context == null) {
                UMLog.aq(p.ai, 0, "\\|");
                return null;
            }
            if (f23836a == null) {
                f23836a = context.getApplicationContext();
            }
            if (!UMUtils.isMainProgress(f23836a)) {
                MLog.e("getGlobalProperty can not be called in child process");
                return null;
            }
            if (TextUtils.isEmpty(str)) {
                UMLog.aq(p.ag, 0, "\\|");
                return null;
            }
            synchronized (j) {
                try {
                    if (this.k != null) {
                        if (this.k.has(str)) {
                            return this.k.opt(str);
                        }
                    } else {
                        this.k = new JSONObject();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (Throwable unused) {
        }
        return null;
    }

    public String e() {
        if (!UMUtils.isMainProgress(f23836a)) {
            MLog.e("getOnResumedActivityName can not be called in child process");
            return null;
        }
        return f23840o;
    }

    public void j(Context context, String str) {
        r.b(context);
        if (TextUtils.isEmpty(str)) {
            return;
        }
        w.add(str);
    }

    private boolean e(String str) {
        if (this.f23855s.enabled() && this.f23855s.matchHit(str)) {
            return true;
        }
        if (!this.f23856v.enabled()) {
            return false;
        }
        if (!this.f23856v.matchHit(str)) {
            return true;
        }
        UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> white list match! id = " + str);
        return false;
    }

    public void a(ISysListener iSysListener) {
        if (!UMUtils.isMainProgress(f23836a)) {
            MLog.e("setSysListener can not be called in child process");
        } else {
            this.f23848b = iSysListener;
        }
    }

    private void b(Context context, String str, Map<String, Object> map, long j2, Map<String, Object> map2, Map<String, Object> map3, Map<String, Object> map4) {
        String str2;
        String str3;
        try {
            if (context == null) {
                MLog.e("context is null in onEventNoCheck, please check!");
                return;
            }
            if (f23836a == null) {
                f23836a = context.getApplicationContext();
            }
            if (!this.f23852h || !this.f23854l) {
                e(f23836a);
            }
            if (e(str)) {
                UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> filter ekv [" + str + "].");
                return;
            }
            String string = "";
            if (this.f23853i == null) {
                this.f23853i = new JSONObject();
            } else {
                string = this.f23853i.toString();
            }
            String str4 = string;
            String string2 = "";
            synchronized (j) {
                try {
                    if (this.k == null) {
                        this.k = new JSONObject();
                    } else {
                        string2 = this.k.toString();
                    }
                    str2 = string2;
                } catch (Throwable th) {
                    throw th;
                }
            }
            String string3 = "";
            synchronized (f23846y) {
                try {
                    if (this.f23857z == null) {
                        this.f23857z = new JSONArray();
                    } else {
                        string3 = this.f23857z.toString();
                    }
                    str3 = string3;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            UMRTLog.i(UMRTLog.RTLOG_TAG, "internalAgent transferArgs ===" + map3);
            y.a(f23836a).a(str, map, j2, str4, str2, str3, map2, map3, map4);
        } catch (Throwable th3) {
            if (MLog.DEBUG) {
                MLog.e(th3);
            }
        }
    }

    public void e(Context context, String str) {
        if (context == null) {
            UMLog.aq(p.f24464z, 0, "\\|");
            return;
        }
        if (f23836a == null) {
            f23836a = context.getApplicationContext();
        }
        if (!UMUtils.isMainProgress(f23836a)) {
            MLog.e("setSecret can not be called in child process");
            return;
        }
        if (!this.f23852h || !this.f23854l) {
            e(f23836a);
        }
        AnalyticsConfig.a(f23836a, str);
    }

    public synchronized Object g(Context context, String str) {
        try {
            if (context == null) {
                UMLog.aq(p.ai, 0, "\\|");
                return null;
            }
            if (f23836a == null) {
                f23836a = context.getApplicationContext();
            }
            if (!UMUtils.isMainProgress(f23836a)) {
                MLog.e("getSuperProperty can not be called in child process");
                return null;
            }
            if (TextUtils.isEmpty(str)) {
                UMLog.aq(p.ag, 0, "\\|");
                return null;
            }
            if (this.f23853i != null) {
                if (this.f23853i.has(str)) {
                    return this.f23853i.opt(str);
                }
            } else {
                this.f23853i = new JSONObject();
            }
            return null;
        } catch (Throwable unused) {
        }
    }

    public void a(Context context, int i3) {
        if (context == null) {
            MLog.e("unexpected null context in setVerticalType");
            return;
        }
        if (f23836a == null) {
            f23836a = context.getApplicationContext();
        }
        if (!UMUtils.isMainProgress(f23836a)) {
            MLog.e("setVerticalType can not be called in child process");
            return;
        }
        if (!this.f23852h || !this.f23854l) {
            e(f23836a);
        }
        AnalyticsConfig.a(f23836a, i3);
    }

    public void a(Context context, String str, String str2, long j2, int i3) {
        String str3;
        String str4;
        if (context == null) {
            return;
        }
        try {
            if (f23836a == null) {
                f23836a = context.getApplicationContext();
            }
            if (!this.f23852h || !this.f23854l) {
                e(f23836a);
            }
            if (e(str)) {
                UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> filter ekv [" + str + "].");
                return;
            }
            String string = "";
            if (this.f23853i == null) {
                this.f23853i = new JSONObject();
            } else {
                string = this.f23853i.toString();
            }
            String str5 = string;
            String string2 = "";
            synchronized (j) {
                try {
                    if (this.k == null) {
                        this.k = new JSONObject();
                    } else {
                        string2 = this.k.toString();
                    }
                    str3 = string2;
                } catch (Throwable th) {
                    throw th;
                }
            }
            String string3 = "";
            synchronized (f23846y) {
                try {
                    if (this.f23857z == null) {
                        this.f23857z = new JSONArray();
                    } else {
                        string3 = this.f23857z.toString();
                    }
                    str4 = string3;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            y.a(f23836a).a(str, str2, j2, i3, str5, str3, str4);
        } catch (Throwable th3) {
            if (MLog.DEBUG) {
                MLog.e(th3);
            }
        }
    }

    public void h(Context context, String str) {
        try {
            if (context == null) {
                UMLog.aq(p.ah, 0, "\\|");
                return;
            }
            if (f23836a == null) {
                f23836a = context.getApplicationContext();
            }
            if (!UMUtils.isMainProgress(f23836a)) {
                MLog.e("unregisterGlobalProperty can not be called in child process");
                return;
            }
            if (!this.f23852h || !this.f23854l) {
                e(f23836a);
            }
            if (TextUtils.isEmpty(str)) {
                UMLog.aq(p.ag, 0, "\\|");
                return;
            }
            synchronized (j) {
                try {
                    if (this.k == null) {
                        this.k = new JSONObject();
                    }
                    if (this.k.has(str)) {
                        this.k.remove(str);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (Throwable unused) {
        }
    }

    public void a(Context context, String str, Map<String, Object> map, long j2, Map<String, Object> map2, Map<String, Object> map3, Map<String, Object> map4) {
        if (TextUtils.isEmpty(str)) {
            UMLog.aq(p.c, 0, "\\|");
        } else {
            b(context, str, map, j2, map2, map3, map4);
        }
    }

    @Override // com.quick.qt.analytics.pro.z
    public void a(Throwable th) {
        try {
            Context context = f23836a;
            if (context == null) {
                return;
            }
            if (!UMUtils.isMainProgress(context)) {
                MLog.e("onAppCrash can not be called in child process");
                return;
            }
            if (!AnalyticsConfig.enable) {
                UMLog.mutlInfo(1, "您已关闭使用统计功能");
                UMRTLog.w(UMRTLog.RTLOG_TAG, "--->>> 已关闭使用统计功能 onAppCrash");
                return;
            }
            ab abVar = this.c;
            if (abVar != null) {
                abVar.b();
            }
            q qVar = this.f23849d;
            if (qVar != null) {
                qVar.b();
            }
            r rVar = this.f23851f;
            if (rVar != null) {
                rVar.c();
            }
            aa aaVar = this.f23850e;
            if (aaVar != null) {
                aaVar.c(f23836a, Long.valueOf(System.currentTimeMillis()));
            }
            if (th != null) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("ts", System.currentTimeMillis());
                jSONObject.put(j.ak, 1);
                jSONObject.put(j.al, DataHelper.convertExceptionToString(th));
                o.a(f23836a).a(this.f23850e.c(), jSONObject.toString(), 1);
            }
            u.a(f23836a).f();
            ab.a(f23836a);
            if (r.f24466b == MobclickAgent.PageMode.AUTO) {
                i.a(f23836a);
                r.d(f23836a);
            }
            PreferenceWrapper.getDefault(f23836a).edit().commit();
        } catch (Exception e10) {
            if (MLog.DEBUG) {
                MLog.e("Exception in onAppCrash", e10);
            }
        }
    }

    public void a(String str, String str2) {
        try {
            Context context = f23836a;
            if (context == null) {
                return;
            }
            if (!UMUtils.isMainProgress(context)) {
                MLog.e("onProfileSignIn can not be called in child process");
                return;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(j.ag, str);
            jSONObject.put("uid", str2);
            jSONObject.put("ts", jCurrentTimeMillis);
            Context context2 = f23836a;
            UMWorkDispatch.sendEvent(context2, 4101, CoreProtocol.getInstance(context2), jSONObject);
            Context context3 = f23836a;
            UMWorkDispatch.sendEvent(context3, u.a.f24538u, CoreProtocol.getInstance(context3), jSONObject);
        } catch (Throwable th) {
            if (MLog.DEBUG) {
                MLog.e(" Excepthon  in  onProfileSignIn", th);
            }
        }
    }

    public void a(boolean z10) {
        Context context = f23836a;
        if (context == null) {
            return;
        }
        if (!UMUtils.isMainProgress(context)) {
            MLog.e("setCatchUncaughtExceptions can not be called in child process");
        } else {
            if (AnalyticsConfig.CHANGE_CATCH_EXCEPTION_NOTALLOW) {
                return;
            }
            AnalyticsConfig.CATCH_EXCEPTION = z10;
        }
    }

    public void a(GL10 gl10) {
        String[] gpu = UMUtils.getGPU(gl10);
        if (gpu.length == 2) {
            AnalyticsConfig.GPU_VENDER = gpu[0];
            AnalyticsConfig.GPU_RENDERER = gpu[1];
        }
    }

    public void a(MobclickAgent.PageMode pageMode) {
        Context context = f23836a;
        if (context == null) {
            return;
        }
        if (!UMUtils.isMainProgress(context)) {
            MLog.e("setPageCollectionMode can not be called in child process");
        } else {
            r.f24466b = pageMode;
        }
    }

    public void a(double d10, double d11) {
        Context context = f23836a;
        if (context == null) {
            return;
        }
        if (!UMUtils.isMainProgress(context)) {
            MLog.e("setLocation can not be called in child process");
            return;
        }
        if (AnalyticsConfig.f23709a == null) {
            AnalyticsConfig.f23709a = new double[2];
        }
        double[] dArr = AnalyticsConfig.f23709a;
        dArr[0] = d10;
        dArr[1] = d11;
    }

    public void a(Context context, MobclickAgent.EScenarioType eScenarioType) {
        if (context == null) {
            MLog.e("unexpected null context in setScenarioType");
            return;
        }
        if (f23836a == null) {
            f23836a = context.getApplicationContext();
        }
        if (!UMUtils.isMainProgress(f23836a)) {
            MLog.e("setScenarioType can not be called in child process");
            return;
        }
        if (eScenarioType != null) {
            a(f23836a, eScenarioType.toValue());
        }
        if (this.f23852h && this.f23854l) {
            return;
        }
        e(f23836a);
    }

    public void a(long j2) {
        Context context = f23836a;
        if (context == null) {
            return;
        }
        if (!UMUtils.isMainProgress(context)) {
            MLog.e("setSessionContinueMillis can not be called in child process");
        } else {
            AnalyticsConfig.kContinueSessionMillis = j2;
            ah.a().a(AnalyticsConfig.kContinueSessionMillis);
        }
    }

    public synchronized void a(Context context, String str, Object obj) {
        int i3 = 0;
        try {
            if (context == null) {
                UMLog.aq(p.af, 0, "\\|");
                return;
            }
            if (f23836a == null) {
                f23836a = context.getApplicationContext();
            }
            if (!UMUtils.isMainProgress(f23836a)) {
                MLog.e("registerSuperProperty can not be called in child process");
                return;
            }
            if (!this.f23852h || !this.f23854l) {
                e(f23836a);
            }
            if (!TextUtils.isEmpty(str) && obj != null) {
                if ((obj instanceof String) && !HelperUtils.checkStrLen(obj.toString(), 256)) {
                    MLog.e("property value is " + obj + ", please check value, lawless!");
                    return;
                }
                try {
                    if (this.f23853i == null) {
                        this.f23853i = new JSONObject();
                    }
                    if (obj.getClass().isArray()) {
                        if (obj instanceof String[]) {
                            String[] strArr = (String[]) obj;
                            if (strArr.length > 10) {
                                MLog.e("please check value, size is " + strArr.length + ", overstep 10!");
                                return;
                            }
                            JSONArray jSONArray = new JSONArray();
                            while (i3 < strArr.length) {
                                String str2 = strArr[i3];
                                if (str2 != null && HelperUtils.checkStrLen(str2, 256)) {
                                    jSONArray.put(strArr[i3]);
                                    i3++;
                                }
                                MLog.e("please check value, length is " + strArr[i3].length() + ", overlength 256!");
                                return;
                            }
                            this.f23853i.put(str, jSONArray);
                        } else if (obj instanceof long[]) {
                            long[] jArr = (long[]) obj;
                            if (jArr.length > 10) {
                                MLog.e("please check value, size is " + jArr.length + ", overstep 10!");
                                return;
                            }
                            JSONArray jSONArray2 = new JSONArray();
                            while (i3 < jArr.length) {
                                jSONArray2.put(jArr[i3]);
                                i3++;
                            }
                            this.f23853i.put(str, jSONArray2);
                        } else if (obj instanceof int[]) {
                            int[] iArr = (int[]) obj;
                            if (iArr.length > 10) {
                                MLog.e("please check value, size is " + iArr.length + ", overstep 10!");
                                return;
                            }
                            JSONArray jSONArray3 = new JSONArray();
                            while (i3 < iArr.length) {
                                jSONArray3.put(iArr[i3]);
                                i3++;
                            }
                            this.f23853i.put(str, jSONArray3);
                        } else if (obj instanceof float[]) {
                            float[] fArr = (float[]) obj;
                            if (fArr.length > 10) {
                                MLog.e("please check value, size is " + fArr.length + ", overstep 10!");
                                return;
                            }
                            JSONArray jSONArray4 = new JSONArray();
                            while (i3 < fArr.length) {
                                jSONArray4.put(fArr[i3]);
                                i3++;
                            }
                            this.f23853i.put(str, jSONArray4);
                        } else if (obj instanceof double[]) {
                            double[] dArr = (double[]) obj;
                            if (dArr.length > 10) {
                                MLog.e("please check value, size is " + dArr.length + ", overstep 10!");
                                return;
                            }
                            JSONArray jSONArray5 = new JSONArray();
                            while (i3 < dArr.length) {
                                jSONArray5.put(dArr[i3]);
                                i3++;
                            }
                            this.f23853i.put(str, jSONArray5);
                        } else if (obj instanceof short[]) {
                            short[] sArr = (short[]) obj;
                            if (sArr.length > 10) {
                                MLog.e("please check value, size is " + sArr.length + ", overstep 10!");
                                return;
                            }
                            JSONArray jSONArray6 = new JSONArray();
                            while (i3 < sArr.length) {
                                jSONArray6.put((int) sArr[i3]);
                                i3++;
                            }
                            this.f23853i.put(str, jSONArray6);
                        } else {
                            MLog.e("please check value, illegal type!");
                            return;
                        }
                    } else {
                        if (!(obj instanceof String) && !(obj instanceof Long) && !(obj instanceof Integer) && !(obj instanceof Float) && !(obj instanceof Double) && !(obj instanceof Short)) {
                            MLog.e("please check value, illegal type!");
                            return;
                        }
                        this.f23853i.put(str, obj);
                    }
                } catch (Throwable unused) {
                }
                Context context2 = f23836a;
                UMWorkDispatch.sendEvent(context2, 8195, CoreProtocol.getInstance(context2), this.f23853i.toString());
                return;
            }
            UMLog.aq(p.ag, 0, "\\|");
        } catch (Throwable unused2) {
        }
    }

    private void a(String str, Object obj) {
        try {
            if (this.f23853i == null) {
                this.f23853i = new JSONObject();
            }
            int i3 = 0;
            if (obj.getClass().isArray()) {
                if (obj instanceof String[]) {
                    String[] strArr = (String[]) obj;
                    if (strArr.length > 10) {
                        return;
                    }
                    JSONArray jSONArray = new JSONArray();
                    while (i3 < strArr.length) {
                        String str2 = strArr[i3];
                        if (str2 != null && !HelperUtils.checkStrLen(str2, 256)) {
                            jSONArray.put(strArr[i3]);
                        }
                        i3++;
                    }
                    this.f23853i.put(str, jSONArray);
                    return;
                }
                if (obj instanceof long[]) {
                    long[] jArr = (long[]) obj;
                    JSONArray jSONArray2 = new JSONArray();
                    while (i3 < jArr.length) {
                        jSONArray2.put(jArr[i3]);
                        i3++;
                    }
                    this.f23853i.put(str, jSONArray2);
                    return;
                }
                if (obj instanceof int[]) {
                    int[] iArr = (int[]) obj;
                    JSONArray jSONArray3 = new JSONArray();
                    while (i3 < iArr.length) {
                        jSONArray3.put(iArr[i3]);
                        i3++;
                    }
                    this.f23853i.put(str, jSONArray3);
                    return;
                }
                if (obj instanceof float[]) {
                    float[] fArr = (float[]) obj;
                    JSONArray jSONArray4 = new JSONArray();
                    while (i3 < fArr.length) {
                        jSONArray4.put(fArr[i3]);
                        i3++;
                    }
                    this.f23853i.put(str, jSONArray4);
                    return;
                }
                if (obj instanceof double[]) {
                    double[] dArr = (double[]) obj;
                    JSONArray jSONArray5 = new JSONArray();
                    while (i3 < dArr.length) {
                        jSONArray5.put(dArr[i3]);
                        i3++;
                    }
                    this.f23853i.put(str, jSONArray5);
                    return;
                }
                if (obj instanceof short[]) {
                    short[] sArr = (short[]) obj;
                    JSONArray jSONArray6 = new JSONArray();
                    while (i3 < sArr.length) {
                        jSONArray6.put((int) sArr[i3]);
                        i3++;
                    }
                    this.f23853i.put(str, jSONArray6);
                    return;
                }
                return;
            }
            if (obj instanceof List) {
                List list = (List) obj;
                JSONArray jSONArray7 = new JSONArray();
                while (i3 < list.size()) {
                    Object obj2 = list.get(i3);
                    if ((obj2 instanceof String) || (obj2 instanceof Long) || (obj2 instanceof Integer) || (obj2 instanceof Float) || (obj2 instanceof Double) || (obj2 instanceof Short)) {
                        jSONArray7.put(list.get(i3));
                    }
                    i3++;
                }
                this.f23853i.put(str, jSONArray7);
                return;
            }
            if ((obj instanceof String) || (obj instanceof Long) || (obj instanceof Integer) || (obj instanceof Float) || (obj instanceof Double) || (obj instanceof Short)) {
                this.f23853i.put(str, obj);
            }
        } catch (Throwable unused) {
        }
    }

    public synchronized void a(Object obj) {
        try {
            Context context = f23836a;
            if (context == null) {
                return;
            }
            if (!UMUtils.isMainProgress(context)) {
                MLog.e("registerSuperPropertyByCoreProtocol can not be called in child process");
                return;
            }
            if (obj != null) {
                String str = (String) obj;
                SharedPreferences.Editor editorEdit = PreferenceWrapper.getDefault(f23836a).edit();
                if (editorEdit != null && !TextUtils.isEmpty(str)) {
                    editorEdit.putString(f23837g, this.f23853i.toString()).commit();
                }
            }
        } catch (Throwable unused) {
        }
    }

    public synchronized void a(Context context, List<String> list) {
        try {
            if (context == null) {
                UMLog.aq(p.aj, 0, "\\|");
                return;
            }
            if (f23836a == null) {
                f23836a = context.getApplicationContext();
            }
            if (!UMUtils.isMainProgress(f23836a)) {
                MLog.e("setFirstLaunchEvent can not be called in child process");
                return;
            }
            if (!this.f23852h || !this.f23854l) {
                e(f23836a);
            }
            y.a(f23836a).a(list);
        } catch (Throwable th) {
            MLog.e(th);
        }
    }

    public synchronized void a(Context context, JSONArray jSONArray) {
        try {
            if (context == null) {
                UMLog.aq(p.af, 0, "\\|");
                return;
            }
            if (f23836a == null) {
                f23836a = context.getApplicationContext();
            }
            if (!UMUtils.isMainProgress(f23836a)) {
                MLog.e("registerABTestProperty can not be called in child process");
                return;
            }
            if (!this.f23852h || !this.f23854l) {
                e(f23836a);
            }
            synchronized (f23846y) {
                try {
                    if (jSONArray != null) {
                        MLog.i(p.ax, jSONArray.toString());
                    } else {
                        MLog.i(p.ay);
                    }
                    this.f23857z = jSONArray;
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (Throwable unused) {
        }
    }

    public void a(IUserIdChangeListener iUserIdChangeListener) {
        u.a(f23836a).a(iUserIdChangeListener);
    }
}
