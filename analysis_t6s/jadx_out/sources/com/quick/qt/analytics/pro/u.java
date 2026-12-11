package com.quick.qt.analytics.pro;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import android.util.Base64;
import com.quick.qt.analytics.AnalyticsConfig;
import com.quick.qt.analytics.CoreProtocol;
import com.quick.qt.analytics.autotrack.AutoTrackManager;
import com.quick.qt.analytics.login.IUserIdChangeListener;
import com.quick.qt.analytics.process.UMProcessDBHelper;
import com.quick.qt.analytics.vshelper.PageNameMonitor;
import com.quick.qt.commonsdk.UMConfigure;
import com.quick.qt.commonsdk.config.FieldManager;
import com.quick.qt.commonsdk.debug.UMLog;
import com.quick.qt.commonsdk.debug.UMRTLog;
import com.quick.qt.commonsdk.framework.UMEnvelopeBuild;
import com.quick.qt.commonsdk.framework.UMFrUtils;
import com.quick.qt.commonsdk.framework.UMLogDataProtocol;
import com.quick.qt.commonsdk.framework.UMWorkDispatch;
import com.quick.qt.commonsdk.service.UMGlobalContext;
import com.quick.qt.commonsdk.statistics.common.DeviceConfig;
import com.quick.qt.commonsdk.statistics.common.HelperUtils;
import com.quick.qt.commonsdk.statistics.common.MLog;
import com.quick.qt.commonsdk.statistics.common.ReportPolicy;
import com.quick.qt.commonsdk.statistics.internal.PreferenceWrapper;
import com.quick.qt.commonsdk.statistics.internal.StatTracer;
import com.quick.qt.commonsdk.statistics.noise.ABTest;
import com.quick.qt.commonsdk.statistics.noise.Defcon;
import com.quick.qt.commonsdk.utils.JSONArraySortUtil;
import com.quick.qt.commonsdk.utils.UMUtils;
import java.lang.reflect.Method;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static Context f24492a = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final String f24493h = "first_activate_time";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final String f24494i = "ana_is_f";
    private static final String k = "-1";

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final long f24495o = 100000;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final String f24496p = "rank";

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static long f24497q = 0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final String f24498r = "com.umeng.umcrash.UMCrashUtils";

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final String f24499s = "com.umeng.umefs.UMEfsUtils";

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static Class<?> f24500t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static Class<?> f24501u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static Method f24502v;
    private static Method w;
    private static Object x = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private d f24503b;
    private SharedPreferences c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f24504d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f24505e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f24506f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private volatile JSONArray f24507g;
    private final long j;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f24508l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f24509m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private Object f24510n;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private volatile List<IUserIdChangeListener> f24511y;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class a {

        /* JADX INFO: renamed from: A, reason: collision with root package name */
        public static final int f24512A = 8199;

        /* JADX INFO: renamed from: B, reason: collision with root package name */
        public static final int f24513B = 8200;

        /* JADX INFO: renamed from: C, reason: collision with root package name */
        public static final int f24514C = 8201;

        /* JADX INFO: renamed from: D, reason: collision with root package name */
        public static final int f24515D = 8208;

        /* JADX INFO: renamed from: E, reason: collision with root package name */
        public static final int f24516E = 8209;

        /* JADX INFO: renamed from: F, reason: collision with root package name */
        public static final int f24517F = 8210;

        /* JADX INFO: renamed from: G, reason: collision with root package name */
        public static final int f24518G = 8211;

        /* JADX INFO: renamed from: H, reason: collision with root package name */
        public static final int f24519H = 8212;

        /* JADX INFO: renamed from: I, reason: collision with root package name */
        public static final int f24520I = 8213;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final int f24521a = 4097;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final int f24522b = 4098;
        public static final int c = 4099;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final int f24523d = 4100;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final int f24524e = 4101;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final int f24525f = 4102;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static final int f24526g = 4103;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final int f24527h = 4104;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public static final int f24528i = 4105;
        public static final int j = 4106;
        public static final int k = 4118;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public static final int f24529l = 4120;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public static final int f24530m = 4121;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public static final int f24531n = 4128;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public static final int f24532o = 4129;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public static final int f24533p = 4130;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final int f24534q = 4352;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public static final int f24535r = 4353;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public static final int f24536s = 4354;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public static final int f24537t = 4355;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public static final int f24538u = 4356;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public static final int f24539v = 8193;
        public static final int w = 8194;
        public static final int x = 8195;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public static final int f24540y = 8196;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        public static final int f24541z = 8197;
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final u f24542a = new u();

        private b() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public class c {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f24544b;
        private HashMap<String, Object> c;

        public c(String str, HashMap<String, Object> map) {
            this.f24544b = str;
            this.c = map;
        }

        public String a() {
            return this.f24544b;
        }

        public HashMap<String, Object> b() {
            return this.c;
        }
    }

    static {
        j();
    }

    private boolean a(long j, int i3) {
        return true;
    }

    private boolean d(Context context) {
        String strImprintProperty = UMEnvelopeBuild.imprintProperty(context, AutoTrackManager.FRAGMENT_SWITCH, "");
        if (TextUtils.isEmpty(strImprintProperty)) {
            return AutoTrackManager.getInstance().isFragmentPageCollectionEnabled();
        }
        String str = new String(Base64.decode(strImprintProperty.getBytes(), 0));
        if ("1".equalsIgnoreCase(str)) {
            return true;
        }
        if ("2".equalsIgnoreCase(str)) {
            UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> 云控全埋点开关codelessCollectorFGPageEnable 关闭");
            return false;
        }
        if ("0".equalsIgnoreCase(str)) {
            return AutoTrackManager.getInstance().isFragmentPageCollectionEnabled();
        }
        return false;
    }

    private boolean e(Context context) {
        String strImprintProperty = UMEnvelopeBuild.imprintProperty(context, AutoTrackManager.ACTIVITY_SWITCH, "");
        if (TextUtils.isEmpty(strImprintProperty)) {
            return AnalyticsConfig.autoPageTrack;
        }
        String str = new String(Base64.decode(strImprintProperty.getBytes(), 0));
        if ("2".equalsIgnoreCase(str)) {
            UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> 云控全埋点开关codelessCollectorPageEnable 关闭");
            return false;
        }
        if ("0".equalsIgnoreCase(str)) {
            return AnalyticsConfig.autoPageTrack;
        }
        return true;
    }

    private boolean f(Context context) {
        String strImprintProperty = UMEnvelopeBuild.imprintProperty(context, AutoTrackManager.CODELESS_SWITCH, "");
        if (TextUtils.isEmpty(strImprintProperty)) {
            return true;
        }
        String str = new String(Base64.decode(strImprintProperty.getBytes(), 0));
        if ("2".equalsIgnoreCase(str)) {
            return false;
        }
        return "1".equalsIgnoreCase(str) || "0".equalsIgnoreCase(str);
    }

    private boolean g(Context context) {
        if (!f(context)) {
            UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> 云控全埋点开关codelessEnable 关闭。");
            return false;
        }
        if (AutoTrackManager.getInstance().isAutoTrackEnabled()) {
            UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> 本地全埋点开关 开启");
        } else {
            UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> 本地全埋点开关 关闭");
        }
        UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> 本地全埋点是否开启");
        String strImprintProperty = UMEnvelopeBuild.imprintProperty(context, AutoTrackManager.CLICK_SWITCH, "");
        if (TextUtils.isEmpty(strImprintProperty)) {
            return AutoTrackManager.getInstance().isAutoTrackEnabled();
        }
        String str = new String(Base64.decode(strImprintProperty.getBytes(), 0));
        if ("2".equalsIgnoreCase(str)) {
            return false;
        }
        if ("1".equalsIgnoreCase(str)) {
            return true;
        }
        if ("0".equalsIgnoreCase(str)) {
            return AutoTrackManager.getInstance().isAutoTrackEnabled();
        }
        return false;
    }

    private static void j() {
        try {
            Class<?> cls = Class.forName(f24498r);
            f24500t = cls;
            Method declaredMethod = cls.getDeclaredMethod("setPuidAndProvider", String.class, String.class);
            if (declaredMethod != null) {
                f24502v = declaredMethod;
            }
        } catch (Throwable unused) {
        }
        try {
            Class<?> cls2 = Class.forName(f24499s);
            f24501u = cls2;
            Method declaredMethod2 = cls2.getDeclaredMethod("setPuidAndProvider", String.class, String.class);
            if (declaredMethod2 != null) {
                w = declaredMethod2;
            }
        } catch (Throwable unused2) {
        }
    }

    private void k() {
        JSONObject jSONObjectB = b(UMEnvelopeBuild.maxDataSpace(f24492a));
        if (jSONObjectB == null || jSONObjectB.length() < 1) {
            return;
        }
        JSONObject jSONObject = (JSONObject) jSONObjectB.opt("header");
        JSONObject jSONObject2 = (JSONObject) jSONObjectB.opt("content");
        if (f24492a == null || jSONObject == null || jSONObject2 == null) {
            return;
        }
        UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> constructInstantMessage: request build envelope.");
        JSONObject jSONObjectBuildEnvelopeWithExtHeader = UMEnvelopeBuild.buildEnvelopeWithExtHeader(f24492a, jSONObject, jSONObject2);
        if (jSONObjectBuildEnvelopeWithExtHeader != null) {
            try {
                if (jSONObjectBuildEnvelopeWithExtHeader.has("exception")) {
                    UMRTLog.i(UMRTLog.RTLOG_TAG, "Build envelope error code: " + jSONObjectBuildEnvelopeWithExtHeader.getInt("exception"));
                }
            } catch (Throwable unused) {
            }
            be.a(UMUtils.getAppkey(f24492a), "applog_event_pack", jSONObjectBuildEnvelopeWithExtHeader);
            if (UMConfigure.isDebugLog()) {
                e(jSONObjectBuildEnvelopeWithExtHeader);
            }
            b((Object) jSONObjectBuildEnvelopeWithExtHeader);
        }
    }

    private void l() {
        JSONObject jSONObjectBuildEnvelopeWithExtHeader;
        JSONObject jSONObjectA = a(UMEnvelopeBuild.maxDataSpace(f24492a));
        if (jSONObjectA == null || jSONObjectA.length() < 1) {
            return;
        }
        JSONObject jSONObject = (JSONObject) jSONObjectA.opt("header");
        JSONObject jSONObject2 = (JSONObject) jSONObjectA.opt("content");
        Context context = f24492a;
        if (context == null || jSONObject == null || jSONObject2 == null || (jSONObjectBuildEnvelopeWithExtHeader = UMEnvelopeBuild.buildEnvelopeWithExtHeader(context, jSONObject, jSONObject2)) == null) {
            return;
        }
        try {
            if (jSONObjectBuildEnvelopeWithExtHeader.has("exception")) {
                UMRTLog.i(UMRTLog.RTLOG_TAG, "Build envelope error code: " + jSONObjectBuildEnvelopeWithExtHeader.getInt("exception"));
            }
        } catch (Throwable unused) {
        }
        be.a(UMUtils.getAppkey(f24492a), "applog_event_pack", jSONObjectBuildEnvelopeWithExtHeader);
        if (UMConfigure.isDebugLog()) {
            d(jSONObjectBuildEnvelopeWithExtHeader);
        }
        a((Object) jSONObjectBuildEnvelopeWithExtHeader);
    }

    private JSONObject m() {
        JSONObject jSONObjectN = n();
        if (jSONObjectN != null) {
            try {
                jSONObjectN.put("st", "1");
            } catch (Throwable unused) {
            }
        }
        return jSONObjectN;
    }

    private JSONObject n() {
        String str;
        JSONObject jSONObject = new JSONObject();
        try {
            if (AnalyticsConfig.mWrapperType != null && (str = AnalyticsConfig.mWrapperVersion) != null) {
                jSONObject.put("wrapper_version", str);
                jSONObject.put("wrapper_type", AnalyticsConfig.mWrapperType);
            }
            int verticalType = AnalyticsConfig.getVerticalType(f24492a);
            jSONObject.put(j.f24323i, verticalType);
            String str2 = "1.9.2.PX";
            if (verticalType == 1) {
                String gameSdkVersion = AnalyticsConfig.getGameSdkVersion(f24492a);
                if (!TextUtils.isEmpty(gameSdkVersion)) {
                    str2 = gameSdkVersion;
                }
                jSONObject.put("sdk_version", str2);
            } else {
                jSONObject.put("sdk_version", "1.9.2.PX");
            }
            String strMD5 = HelperUtils.MD5(AnalyticsConfig.getSecretKey(f24492a));
            if (!TextUtils.isEmpty(strMD5)) {
                jSONObject.put("secret", strMD5);
            }
            String strImprintProperty = UMEnvelopeBuild.imprintProperty(f24492a, "pr_ve", null);
            SharedPreferences sharedPreferences = PreferenceWrapper.getDefault(f24492a);
            String strImprintProperty2 = UMEnvelopeBuild.imprintProperty(f24492a, j.aS, "");
            if (!TextUtils.isEmpty(strImprintProperty2)) {
                if (AnalyticsConfig.CLEAR_EKV_BL) {
                    jSONObject.put(j.aU, "");
                } else {
                    jSONObject.put(j.aU, strImprintProperty2);
                }
            }
            String strImprintProperty3 = UMEnvelopeBuild.imprintProperty(f24492a, j.aT, "");
            if (!TextUtils.isEmpty(strImprintProperty3)) {
                if (AnalyticsConfig.CLEAR_EKV_WL) {
                    jSONObject.put(j.aV, "");
                } else {
                    jSONObject.put(j.aV, strImprintProperty3);
                }
            }
            jSONObject.put(j.aM, "1.0.0");
            if (u()) {
                jSONObject.put(j.aO, "1");
                if (sharedPreferences != null) {
                    sharedPreferences.edit().putLong(f24494i, 0L).commit();
                }
            }
            jSONObject.put(j.f24324l, o());
            jSONObject.put(j.f24325m, p());
            if (sharedPreferences != null) {
                String string = sharedPreferences.getString("vers_name", "");
                if (!TextUtils.isEmpty(string)) {
                    String str3 = new SimpleDateFormat(com.quick.qt.analytics.autotrack.r.f23798a, Locale.getDefault()).format(new Date(System.currentTimeMillis()));
                    if (TextUtils.isEmpty(strImprintProperty)) {
                        jSONObject.put(j.f24324l, sharedPreferences.getString("vers_pre_version", "0"));
                        jSONObject.put(j.f24325m, sharedPreferences.getString("vers_date", str3));
                    }
                    sharedPreferences.edit().putString("pre_version", string).putString("cur_version", DeviceConfig.getAppVersionName(f24492a)).putString("pre_date", str3).remove("vers_name").remove("vers_code").remove("vers_date").remove("vers_pre_version").commit();
                }
            }
            return jSONObject;
        } catch (Throwable th) {
            th.printStackTrace();
            return jSONObject;
        }
    }

    private String o() {
        String string = "0";
        String strImprintProperty = null;
        try {
            strImprintProperty = UMEnvelopeBuild.imprintProperty(f24492a, "pr_ve", null);
            if (!TextUtils.isEmpty(strImprintProperty)) {
                string = strImprintProperty;
            } else {
                if (!TextUtils.isEmpty(this.f24504d)) {
                    return this.f24504d;
                }
                if (this.c == null) {
                    this.c = PreferenceWrapper.getDefault(f24492a);
                }
                String string2 = this.c.getString("pre_version", "");
                String appVersionName = DeviceConfig.getAppVersionName(f24492a);
                if (TextUtils.isEmpty(string2)) {
                    this.c.edit().putString("pre_version", "0").putString("cur_version", appVersionName).commit();
                } else {
                    string = this.c.getString("cur_version", "");
                    if (appVersionName.equals(string)) {
                        string = string2;
                    } else {
                        this.c.edit().putString("pre_version", string).putString("cur_version", appVersionName).commit();
                    }
                }
            }
        } catch (Throwable unused) {
        }
        this.f24504d = string;
        return string;
    }

    private String p() {
        String strImprintProperty = null;
        try {
            strImprintProperty = UMEnvelopeBuild.imprintProperty(f24492a, "ud_da", null);
            if (TextUtils.isEmpty(strImprintProperty)) {
                if (!TextUtils.isEmpty(this.f24505e)) {
                    return this.f24505e;
                }
                if (this.c == null) {
                    this.c = PreferenceWrapper.getDefault(f24492a);
                }
                String string = this.c.getString("pre_date", "");
                if (TextUtils.isEmpty(string)) {
                    string = new SimpleDateFormat(com.quick.qt.analytics.autotrack.r.f23798a, Locale.getDefault()).format(new Date(System.currentTimeMillis()));
                    this.c.edit().putString("pre_date", string).commit();
                } else {
                    String str = new SimpleDateFormat(com.quick.qt.analytics.autotrack.r.f23798a, Locale.getDefault()).format(new Date(System.currentTimeMillis()));
                    if (!string.equals(str)) {
                        this.c.edit().putString("pre_date", str).commit();
                        strImprintProperty = str;
                    }
                }
                strImprintProperty = string;
            }
        } catch (Throwable unused) {
        }
        this.f24505e = strImprintProperty;
        return strImprintProperty;
    }

    private long q() {
        if (UMUtils.isMainProgress(f24492a)) {
            return f24497q;
        }
        return 0L;
    }

    private boolean r() {
        try {
            if (!TextUtils.isEmpty(aa.a().b())) {
                b(f24492a);
            }
            if (this.f24507g.length() <= 0) {
                return false;
            }
            for (int i3 = 0; i3 < this.f24507g.length(); i3++) {
                JSONObject jSONObjectOptJSONObject = this.f24507g.optJSONObject(i3);
                if (jSONObjectOptJSONObject != null && jSONObjectOptJSONObject.length() > 0) {
                    String strOptString = jSONObjectOptJSONObject.optString("__i");
                    if (TextUtils.isEmpty(strOptString) || k.equals(strOptString)) {
                        return false;
                    }
                }
            }
            return true;
        } catch (Throwable unused) {
            return true;
        }
    }

    private void s() {
        if (this.f24507g.length() > 0) {
            JSONArray jSONArray = new JSONArray();
            for (int i3 = 0; i3 < this.f24507g.length(); i3++) {
                try {
                    JSONObject jSONObject = this.f24507g.getJSONObject(i3);
                    if (jSONObject == null || jSONObject.length() <= 0) {
                        jSONArray.put(jSONObject);
                    } else {
                        String strOptString = jSONObject.optString("__i");
                        boolean zIsEmpty = TextUtils.isEmpty(strOptString);
                        String str = k;
                        if (zIsEmpty || k.equals(strOptString)) {
                            String strB = aa.a().b();
                            if (!TextUtils.isEmpty(strB)) {
                                str = strB;
                            }
                            jSONObject.put("__i", str);
                        }
                        jSONArray.put(jSONObject);
                    }
                } catch (Throwable unused) {
                }
            }
            this.f24507g = jSONArray;
        }
    }

    private void t() {
        Context context;
        SharedPreferences sharedPreferences;
        try {
            if (!u() || (context = f24492a) == null || (sharedPreferences = PreferenceWrapper.getDefault(context)) == null || sharedPreferences.getLong(f24493h, 0L) != 0) {
                return;
            }
            sharedPreferences.edit().putLong(f24493h, System.currentTimeMillis()).commit();
        } catch (Throwable unused) {
        }
    }

    private boolean u() {
        SharedPreferences sharedPreferences;
        try {
            Context context = f24492a;
            return (context == null || (sharedPreferences = PreferenceWrapper.getDefault(context)) == null || sharedPreferences.getLong(f24494i, -1L) == 0) ? false : true;
        } catch (Throwable unused) {
            return false;
        }
    }

    public void b() {
    }

    public void c() {
        b(f24492a);
        f();
        a(true);
    }

    public long h() {
        SharedPreferences sharedPreferences;
        long jCurrentTimeMillis = 0;
        try {
            Context context = f24492a;
            if (context == null || (sharedPreferences = PreferenceWrapper.getDefault(context)) == null) {
                return 0L;
            }
            long j = sharedPreferences.getLong(f24493h, 0L);
            if (j != 0) {
                return j;
            }
            try {
                jCurrentTimeMillis = System.currentTimeMillis();
                sharedPreferences.edit().putLong(f24493h, jCurrentTimeMillis).commit();
                return jCurrentTimeMillis;
            } catch (Throwable unused) {
                return j;
            }
        } catch (Throwable unused2) {
            return jCurrentTimeMillis;
        }
    }

    private u() {
        this.f24503b = null;
        this.c = null;
        this.f24504d = null;
        this.f24505e = null;
        this.f24506f = 1;
        this.f24507g = new JSONArray();
        this.j = 28800000L;
        this.f24508l = false;
        this.f24509m = false;
        this.f24510n = new Object();
        this.f24511y = new ArrayList();
        try {
            if (UMUtils.isMainProgress(f24492a)) {
                f24497q = PreferenceWrapper.getDefault(f24492a).getLong("rank", 0L);
            }
            this.f24503b = new d();
        } catch (Throwable unused) {
        }
    }

    public static u a(Context context) {
        if (f24492a == null && context != null) {
            f24492a = context.getApplicationContext();
        }
        return b.f24542a;
    }

    private void b(String str, String str2) {
        Method method;
        Class<?> cls = f24501u;
        if (cls == null || (method = w) == null) {
            return;
        }
        try {
            method.invoke(cls, str, str2);
        } catch (Throwable unused) {
            UMRTLog.e(UMRTLog.RTLOG_TAG, "--->>> reflect call setPuidAndProvider method of efs lib failed.");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private ReportPolicy.ReportStrategy f24545a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f24546b = -1;
        private int c = -1;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f24547d = 11;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f24548e = 3;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private ABTest f24549f;

        public d() {
            this.f24549f = null;
            this.f24549f = ABTest.getService(u.f24492a);
        }

        public void a() {
            try {
                int[] iArrA = a(11, 3);
                this.f24546b = iArrA[0];
                this.c = iArrA[1];
            } catch (Throwable unused) {
            }
        }

        public void b() {
            Defcon service = Defcon.getService(u.f24492a);
            if (service.isOpen()) {
                ReportPolicy.ReportStrategy reportStrategy = this.f24545a;
                this.f24545a = ((reportStrategy instanceof ReportPolicy.DefconPolicy) && reportStrategy.isValid()) ? this.f24545a : new ReportPolicy.DefconPolicy(StatTracer.getInstance(u.f24492a), service);
            } else {
                int iA = 0;
                boolean z10 = Integer.valueOf(UMEnvelopeBuild.imprintProperty(u.f24492a, "integrated_test", u.k)).intValue() == 1;
                if (UMConfigure.isDebugLog() && z10 && !MLog.DEBUG) {
                    UMLog.mutlInfo(p.f24426K, 3, "\\|", null, null);
                }
                if (MLog.DEBUG && z10) {
                    this.f24545a = new ReportPolicy.DebugPolicy(StatTracer.getInstance(u.f24492a));
                } else if (this.f24549f.isInTest() && "RPT".equals(this.f24549f.getTestName())) {
                    if (this.f24549f.getTestPolicy() == 6) {
                        if (Integer.valueOf(UMEnvelopeBuild.imprintProperty(u.f24492a, "test_report_interval", u.k)).intValue() != -1) {
                            iA = a(90000);
                        } else {
                            iA = this.c;
                            if (iA <= 0) {
                                iA = this.f24548e;
                            }
                        }
                    }
                    this.f24545a = b(this.f24549f.getTestPolicy(), iA);
                } else {
                    int i3 = this.f24547d;
                    int i10 = this.f24548e;
                    int i11 = this.f24546b;
                    if (i11 != -1) {
                        i10 = this.c;
                        i3 = i11;
                    }
                    this.f24545a = b(i3, i10);
                }
            }
            if (UMConfigure.isDebugLog()) {
                try {
                    ReportPolicy.ReportStrategy reportStrategy2 = this.f24545a;
                    if (reportStrategy2 instanceof ReportPolicy.ReportAtLaunch) {
                        UMLog.mutlInfo(p.f24424I, 3, "", null, null);
                        return;
                    }
                    if (reportStrategy2 instanceof ReportPolicy.ReportByInterval) {
                        UMLog.mutlInfo(p.f24425J, 3, "", new String[]{"@"}, new String[]{String.valueOf(((ReportPolicy.ReportByInterval) reportStrategy2).getReportInterval() / 1000)});
                    } else if (reportStrategy2 instanceof ReportPolicy.DebugPolicy) {
                        UMLog.mutlInfo(p.f24427L, 3, "", null, null);
                    } else if (reportStrategy2 instanceof ReportPolicy.ReportQuasiRealtime) {
                        UMLog.mutlInfo(p.f24428M, 3, "", new String[]{"@"}, new String[]{String.valueOf(((ReportPolicy.ReportQuasiRealtime) reportStrategy2).getReportInterval() / 1000)});
                    }
                } catch (Throwable unused) {
                }
            }
        }

        public ReportPolicy.ReportStrategy c() {
            b();
            return this.f24545a;
        }

        public int[] a(int i3, int i10) {
            int iIntValue = Integer.valueOf(UMEnvelopeBuild.imprintProperty(u.f24492a, "report_policy", "11")).intValue();
            int iIntValue2 = Integer.valueOf(UMEnvelopeBuild.imprintProperty(u.f24492a, "report_interval", "3")).intValue();
            if (iIntValue == -1 || !ReportPolicy.isValid(iIntValue)) {
                return new int[]{i3, i10};
            }
            if (6 == iIntValue) {
                if (iIntValue2 == -1 || iIntValue2 < 90 || iIntValue2 > 86400) {
                    iIntValue2 = 90;
                }
                return new int[]{iIntValue, iIntValue2 * 1000};
            }
            if (11 == iIntValue) {
                if (iIntValue2 == -1 || iIntValue2 < 1 || iIntValue2 > 90) {
                    iIntValue2 = 3;
                }
                return new int[]{iIntValue, iIntValue2 * 1000};
            }
            return new int[]{i3, i10};
        }

        public int a(int i3) {
            int iIntValue = Integer.valueOf(UMEnvelopeBuild.imprintProperty(u.f24492a, "test_report_interval", u.k)).intValue();
            return (iIntValue == -1 || iIntValue < 90 || iIntValue > 86400) ? i3 : iIntValue * 1000;
        }

        private ReportPolicy.ReportStrategy b(int i3, int i10) {
            if (i3 == 0) {
                ReportPolicy.ReportStrategy reportStrategy = this.f24545a;
                return reportStrategy instanceof ReportPolicy.ReportRealtime ? reportStrategy : new ReportPolicy.ReportRealtime();
            }
            if (i3 == 1) {
                ReportPolicy.ReportStrategy reportStrategy2 = this.f24545a;
                return reportStrategy2 instanceof ReportPolicy.ReportAtLaunch ? reportStrategy2 : new ReportPolicy.ReportAtLaunch();
            }
            if (i3 == 4) {
                ReportPolicy.ReportStrategy reportStrategy3 = this.f24545a;
                return reportStrategy3 instanceof ReportPolicy.ReportDaily ? reportStrategy3 : new ReportPolicy.ReportDaily(StatTracer.getInstance(u.f24492a));
            }
            if (i3 == 5) {
                ReportPolicy.ReportStrategy reportStrategy4 = this.f24545a;
                return reportStrategy4 instanceof ReportPolicy.ReportWifiOnly ? reportStrategy4 : new ReportPolicy.ReportWifiOnly(u.f24492a);
            }
            if (i3 == 6) {
                ReportPolicy.ReportStrategy reportStrategy5 = this.f24545a;
                if (reportStrategy5 instanceof ReportPolicy.ReportByInterval) {
                    ((ReportPolicy.ReportByInterval) reportStrategy5).setReportInterval(i10);
                    return reportStrategy5;
                }
                return new ReportPolicy.ReportByInterval(StatTracer.getInstance(u.f24492a), i10);
            }
            if (i3 == 8) {
                ReportPolicy.ReportStrategy reportStrategy6 = this.f24545a;
                return reportStrategy6 instanceof ReportPolicy.SmartPolicy ? reportStrategy6 : new ReportPolicy.SmartPolicy(StatTracer.getInstance(u.f24492a));
            }
            if (i3 != 11) {
                ReportPolicy.ReportStrategy reportStrategy7 = this.f24545a;
                return reportStrategy7 instanceof ReportPolicy.ReportAtLaunch ? reportStrategy7 : new ReportPolicy.ReportAtLaunch();
            }
            ReportPolicy.ReportStrategy reportStrategy8 = this.f24545a;
            if (reportStrategy8 instanceof ReportPolicy.ReportQuasiRealtime) {
                ((ReportPolicy.ReportQuasiRealtime) reportStrategy8).setReportInterval(i10);
                return reportStrategy8;
            }
            ReportPolicy.ReportQuasiRealtime reportQuasiRealtime = new ReportPolicy.ReportQuasiRealtime();
            reportQuasiRealtime.setReportInterval(i10);
            return reportQuasiRealtime;
        }
    }

    private boolean c(Context context) {
        String strImprintProperty = UMEnvelopeBuild.imprintProperty(context, AutoTrackManager.DEVICE_SWITCH, "");
        if (TextUtils.isEmpty(strImprintProperty)) {
            return false;
        }
        String str = new String(Base64.decode(strImprintProperty.getBytes(), 0));
        return !"True".equalsIgnoreCase(str) && "False".equalsIgnoreCase(str);
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Map<String, Object> f24550a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f24551b;
        private String c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private long f24552d;

        private e() {
            this.f24550a = null;
            this.f24551b = null;
            this.c = null;
            this.f24552d = 0L;
        }

        public Map<String, Object> a() {
            return this.f24550a;
        }

        public String b() {
            return this.c;
        }

        public String c() {
            return this.f24551b;
        }

        public long d() {
            return this.f24552d;
        }

        public e(String str, Map<String, Object> map, String str2, long j) {
            this.f24550a = map;
            this.f24551b = str;
            this.f24552d = j;
            this.c = str2;
        }
    }

    private boolean b(Context context, JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject;
        if (!jSONObject.has(j.aq) || (jSONObjectOptJSONObject = jSONObject.optJSONObject(j.aq)) == null || !jSONObjectOptJSONObject.has(j.f24297M)) {
            return false;
        }
        String strOptString = jSONObjectOptJSONObject.optString(j.f24297M);
        if (TextUtils.isEmpty(strOptString)) {
            return false;
        }
        boolean zIsComponetIgnored = AutoTrackManager.isComponetIgnored(strOptString);
        if (zIsComponetIgnored) {
            UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> 控件类型黑名单命中，忽略此自动点击事件。type: " + strOptString);
        }
        return zIsComponetIgnored;
    }

    public void a() {
        if (f24492a != null) {
            synchronized (this.f24510n) {
                try {
                    if (this.f24508l) {
                        UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> network is now available, rebuild instant session data packet.");
                        Context context = f24492a;
                        UMWorkDispatch.sendEvent(context, 4353, CoreProtocol.getInstance(context), null);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            synchronized (this.f24510n) {
                try {
                    if (this.f24509m) {
                        Context context2 = f24492a;
                        UMWorkDispatch.sendEvent(context2, a.f24536s, CoreProtocol.getInstance(context2), null);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    private void h(Object obj) {
        try {
            JSONObject jSONObject = (JSONObject) obj;
            if (jSONObject == null || jSONObject.length() <= 0 || !jSONObject.has("__ii")) {
                return;
            }
            String strOptString = jSONObject.optString("__ii");
            jSONObject.remove("__ii");
            if (TextUtils.isEmpty(strOptString)) {
                return;
            }
            o.a(f24492a).a(strOptString, obj.toString(), 2);
        } catch (Throwable unused) {
        }
    }

    public void f() {
        try {
            if (this.f24507g.length() > 0) {
                UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>>*** flushMemoryData: 事件落库。");
                o.a(f24492a).a(this.f24507g);
                be.a(UMUtils.getAppkey(f24492a), "applog_event_save_db", this.f24507g);
                this.f24507g = new JSONArray();
            }
        } catch (Throwable unused) {
        }
    }

    private void c(JSONObject jSONObject) {
        try {
            if (!o.a(f24492a).e()) {
                JSONObject jSONObjectG = o.a(f24492a).g();
                if (jSONObjectG != null) {
                    String strOptString = jSONObjectG.optString("__av");
                    String strOptString2 = jSONObjectG.optString("__vc");
                    if (TextUtils.isEmpty(strOptString)) {
                        jSONObject.put("app_version", UMUtils.getAppVersionName(f24492a));
                    } else {
                        jSONObject.put("app_version", strOptString);
                    }
                    if (TextUtils.isEmpty(strOptString2)) {
                        jSONObject.put("version_code", UMUtils.getAppVersionCode(f24492a));
                        return;
                    } else {
                        jSONObject.put("version_code", strOptString2);
                        return;
                    }
                }
                return;
            }
            jSONObject.put("app_version", UMUtils.getAppVersionName(f24492a));
            jSONObject.put("version_code", UMUtils.getAppVersionCode(f24492a));
        } catch (Throwable unused) {
        }
    }

    public void e() {
        f24497q = 0L;
        PreferenceWrapper.getDefault(f24492a).edit().putLong("rank", f24497q).commit();
    }

    public void d() {
        this.f24507g = new JSONArray();
    }

    private void b(JSONObject jSONObject) {
        JSONObject jSONObjectF;
        if (o.a(UMGlobalContext.getAppContext(f24492a)).c() || (jSONObjectF = o.a(UMGlobalContext.getAppContext(f24492a)).f()) == null) {
            return;
        }
        String strOptString = jSONObjectF.optString("__av");
        String strOptString2 = jSONObjectF.optString("__vc");
        try {
            if (TextUtils.isEmpty(strOptString)) {
                jSONObject.put("app_version", UMUtils.getAppVersionName(f24492a));
            } else {
                jSONObject.put("app_version", strOptString);
            }
            if (TextUtils.isEmpty(strOptString2)) {
                jSONObject.put("version_code", UMUtils.getAppVersionCode(f24492a));
            } else {
                jSONObject.put("version_code", strOptString2);
            }
        } catch (Throwable unused) {
        }
    }

    private void d(JSONObject jSONObject) {
        String str;
        JSONObject jSONObject2;
        if (jSONObject == null) {
            return;
        }
        try {
            if (jSONObject.length() <= 0) {
                return;
            }
            JSONObject jSONObject3 = new JSONObject();
            if (jSONObject.has("analytics")) {
                JSONObject jSONObject4 = jSONObject.getJSONObject("analytics");
                if (jSONObject4.has(j.am)) {
                    str = "sdk_version";
                    jSONObject3.put(j.am, jSONObject4.getJSONArray(j.am));
                    if (jSONObject3.length() > 0) {
                        MLog.d("事件:" + jSONObject3.toString());
                        jSONObject3 = new JSONObject();
                    }
                } else {
                    str = "sdk_version";
                }
                if (jSONObject4.has(j.ay)) {
                    jSONObject3.put(j.ay, jSONObject4.getJSONArray(j.ay));
                    if (jSONObject3.length() > 0) {
                        MLog.d("游戏事件:" + jSONObject3.toString());
                        jSONObject3 = new JSONObject();
                    }
                }
                if (jSONObject4.has(j.ai)) {
                    jSONObject3.put(j.ai, jSONObject4.getJSONArray(j.ai));
                    if (jSONObject3.length() > 0) {
                        MLog.d("错误:" + jSONObject3.toString());
                        jSONObject3 = new JSONObject();
                    }
                }
                if (jSONObject4.has(j.f24326n)) {
                    JSONArray jSONArray = jSONObject4.getJSONArray(j.f24326n);
                    JSONArray jSONArray2 = new JSONArray();
                    for (int i3 = 0; i3 < jSONArray.length(); i3++) {
                        JSONObject jSONObject5 = jSONArray.getJSONObject(i3);
                        if (jSONObject5 != null && jSONObject5.length() > 0) {
                            if (jSONObject5.has(j.f24334v)) {
                                jSONObject5.remove(j.f24334v);
                            }
                            jSONArray2.put(jSONObject5);
                        }
                    }
                    jSONObject3.put(j.f24326n, jSONArray2);
                    if (jSONObject3.length() > 0) {
                        MLog.d("会话:" + jSONObject3.toString());
                        jSONObject3 = new JSONObject();
                    }
                }
                if (jSONObject4.has(j.ac)) {
                    jSONObject3.put(j.ac, jSONObject4.getJSONObject(j.ac));
                }
                if (jSONObject4.has(j.af)) {
                    jSONObject3.put(j.af, jSONObject4.getJSONObject(j.af));
                    if (jSONObject3.length() > 0) {
                        MLog.d("账号:" + jSONObject3.toString());
                        jSONObject3 = new JSONObject();
                    }
                }
            } else {
                str = "sdk_version";
            }
            if (jSONObject.has("dplus")) {
                jSONObject3.put("dplus", jSONObject.getJSONObject("dplus"));
            }
            if (jSONObject.has("header") && jSONObject.has("header") && (jSONObject2 = jSONObject.getJSONObject("header")) != null && jSONObject2.length() > 0) {
                String str2 = str;
                if (jSONObject2.has(str2)) {
                    jSONObject3.put(str2, jSONObject2.getString(str2));
                }
                if (jSONObject2.has("device_id")) {
                    jSONObject3.put("device_id", jSONObject2.getString("device_id"));
                }
                if (jSONObject2.has("device_model")) {
                    jSONObject3.put("device_model", jSONObject2.getString("device_model"));
                }
                if (jSONObject2.has("version_code")) {
                    jSONObject3.put("version", jSONObject2.getInt("version_code"));
                }
                if (jSONObject2.has("appkey")) {
                    jSONObject3.put("appkey", jSONObject2.getString("appkey"));
                }
                if (jSONObject2.has("channel")) {
                    jSONObject3.put("channel", jSONObject2.getString("channel"));
                }
                if (jSONObject3.length() > 0) {
                    MLog.d("基础信息:" + jSONObject3.toString());
                    jSONObject3 = new JSONObject();
                }
            }
            jSONObject3.length();
        } catch (Throwable th) {
            MLog.e(th);
        }
    }

    private void e(Object obj) {
        String strOptString;
        Map<String, Object> mapC;
        try {
            JSONObject jSONObject = (JSONObject) obj;
            String strOptString2 = jSONObject.optString("id");
            String strOptString3 = jSONObject.optString(j.ar);
            boolean zEquals = j.f24288D.equals(strOptString2);
            if (com.quick.qt.analytics.b.a()) {
                String strOptString4 = jSONObject.optString("track_type");
                if (zEquals) {
                    UMRTLog.i(UMRTLog.RTLOG_TAG, "$$_page_end:" + jSONObject.toString());
                    if (!"0".equalsIgnoreCase(strOptString4)) {
                        a(com.quick.qt.analytics.b.b(f24492a), jSONObject);
                    }
                } else {
                    if (jSONObject.has("vt_area")) {
                        strOptString = jSONObject.optString("page_name");
                        UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>>### save page_name : " + strOptString);
                    } else {
                        strOptString = "";
                    }
                    if (!jSONObject.has(j.bd)) {
                        Map<String, Object> mapB = com.quick.qt.analytics.b.b(f24492a);
                        if (!com.quick.qt.analytics.autotrack.b.f23764s.equalsIgnoreCase(strOptString3) && !com.quick.qt.analytics.autotrack.b.f23765t.equalsIgnoreCase(strOptString3)) {
                            if (!jSONObject.has(j.f24298N)) {
                                b(mapB, jSONObject);
                                if (!strOptString2.startsWith(j.f24289E) && (mapC = com.quick.qt.analytics.b.c(f24492a)) != null) {
                                    if (mapC.containsKey("url")) {
                                        String str = (String) mapC.get("url");
                                        UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> manual trigger ekvUrl = " + str);
                                        jSONObject.put("url", str);
                                    }
                                    if (mapC.containsKey(j.f24293I)) {
                                        String str2 = (String) mapC.get(j.f24293I);
                                        UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> manual trigger ekvRefUrl = " + str2);
                                        jSONObject.put(j.f24293I, str2);
                                    }
                                }
                            }
                        } else {
                            a(mapB, jSONObject);
                        }
                    }
                    if (jSONObject.has("vt_area") && jSONObject.has("page_name")) {
                        UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>>### change page_name: " + strOptString);
                        jSONObject.put("page_name", strOptString);
                    }
                }
                if (!jSONObject.has("url")) {
                    String currentActivityName = PageNameMonitor.getInstance().getCurrentActivityName();
                    if (!TextUtils.isEmpty(currentActivityName)) {
                        jSONObject.put("url", currentActivityName);
                    } else {
                        jSONObject.put("url", "");
                    }
                }
            } else {
                if (zEquals) {
                    if ("0".equalsIgnoreCase(jSONObject.optString("track_type"))) {
                        UMRTLog.i(UMRTLog.RTLOG_TAG, "$$_page_end: " + jSONObject.toString());
                    }
                } else if (!com.quick.qt.analytics.autotrack.b.f23764s.equalsIgnoreCase(strOptString3) && !com.quick.qt.analytics.autotrack.b.f23765t.equalsIgnoreCase(strOptString3)) {
                    String customPageName = PageNameMonitor.getInstance().getCustomPageName();
                    if (!TextUtils.isEmpty(customPageName)) {
                        jSONObject.put("page_name", customPageName);
                    } else {
                        jSONObject.put("page_name", "");
                    }
                }
                String currentActivityName2 = PageNameMonitor.getInstance().getCurrentActivityName();
                if (!TextUtils.isEmpty(currentActivityName2)) {
                    jSONObject.put("url", currentActivityName2);
                } else {
                    jSONObject.put("url", "");
                }
            }
            if (zEquals) {
                if (!jSONObject.has(j.bd)) {
                    jSONObject.put("status", 1);
                }
            } else {
                if (!jSONObject.has(j.bd)) {
                    if (DeviceConfig.getGlobleActivity(f24492a) != null) {
                        jSONObject.put("status", 1);
                    } else {
                        jSONObject.put("status", 3);
                    }
                }
                if (jSONObject.has(j.f24305U)) {
                    String strOptString5 = jSONObject.optString(j.f24305U);
                    if (!TextUtils.isEmpty(strOptString5)) {
                        jSONObject.put("page_name", strOptString5);
                        jSONObject.remove(j.f24305U);
                    }
                }
            }
            UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>>*** rankValue in ekv= " + f24497q);
            jSONObject.put("rank", f24497q);
            jSONObject.put(j.f24301Q, UUID.randomUUID().toString());
            if (UMUtils.isMainProgress(f24492a)) {
                long j = f24497q + 1;
                f24497q = j;
                if (j <= f24495o) {
                    PreferenceWrapper.getDefault(f24492a).edit().putLong("rank", f24497q).commit();
                } else {
                    UMRTLog.i(UMRTLog.RTLOG_TAG, "rank值超限，重置rank值。");
                    e();
                }
            }
            if (this.f24507g.length() >= this.f24506f) {
                UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>>*** 超过10个事件，事件落库。");
                o.a(f24492a).a(this.f24507g);
                be.a(UMUtils.getAppkey(f24492a), "applog_event_save_db", this.f24507g);
                this.f24507g = new JSONArray();
            }
            this.f24507g.put(jSONObject);
            be.a(UMUtils.getAppkey(f24492a), "applog_event_receive", jSONObject);
        } catch (Throwable th) {
            MLog.e(th);
        }
    }

    private void f(JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2;
        try {
            if (jSONObject.getJSONObject("header").has(j.bj)) {
                if (jSONObject.has("content")) {
                    jSONObject = jSONObject.getJSONObject("content");
                }
                if (jSONObject.has("analytics")) {
                    JSONObject jSONObject2 = jSONObject.getJSONObject("analytics");
                    if (jSONObject2.has(j.f24326n) && (jSONObjectOptJSONObject2 = jSONObject2.getJSONArray(j.f24326n).optJSONObject(0)) != null) {
                        String strOptString = jSONObjectOptJSONObject2.optString("id");
                        if (!TextUtils.isEmpty(strOptString)) {
                            UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> removeAllInstantData: really delete instant session data");
                            o.a(f24492a).b(strOptString);
                        }
                    }
                }
                o.a(f24492a).b();
                UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> removeAllInstantData: send INSTANT_SESSION_START_CONTINUE event because OVERSIZE.");
                Context context = f24492a;
                UMWorkDispatch.sendEvent(context, 4353, CoreProtocol.getInstance(context), null);
                return;
            }
            if (jSONObject.has("content")) {
                jSONObject = jSONObject.getJSONObject("content");
            }
            if (jSONObject.has("analytics") && (jSONObjectOptJSONObject = jSONObject.optJSONObject("analytics")) != null && jSONObjectOptJSONObject.length() > 0 && jSONObjectOptJSONObject.has(j.f24326n)) {
                o.a(f24492a).a(true, false);
            }
            o.a(f24492a).b();
        } catch (Exception unused) {
        }
    }

    private void a(String str, String str2) {
        Method method;
        Class<?> cls = f24500t;
        if (cls == null || (method = f24502v) == null) {
            return;
        }
        try {
            method.invoke(cls, str, str2);
        } catch (Throwable unused) {
            UMRTLog.e(UMRTLog.RTLOG_TAG, "--->>> reflect call setPuidAndProvider method of crash lib failed.");
        }
    }

    private void g(JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject;
        try {
            if (jSONObject.getJSONObject("header").has(j.bj)) {
                if (jSONObject.has("content")) {
                    jSONObject = jSONObject.getJSONObject("content");
                }
                if (jSONObject.has("analytics")) {
                    if (jSONObject.getJSONObject("analytics").has(j.f24326n)) {
                        o.a(f24492a).i();
                        o.a(f24492a).h();
                        o.a(f24492a).b(true, false);
                        o.a(f24492a).a();
                        return;
                    }
                    UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> Error, Should not go to this branch.");
                    return;
                }
                return;
            }
            if (jSONObject.has("content")) {
                jSONObject = jSONObject.getJSONObject("content");
            }
            if (jSONObject.has("analytics") && (jSONObjectOptJSONObject = jSONObject.optJSONObject("analytics")) != null && jSONObjectOptJSONObject.length() > 0) {
                if (jSONObjectOptJSONObject.has(j.f24326n)) {
                    o.a(f24492a).b(true, false);
                }
                if (jSONObjectOptJSONObject.has(j.am) || jSONObjectOptJSONObject.has(j.ay)) {
                    o.a(f24492a).h();
                }
                if (jSONObjectOptJSONObject.has(j.ai)) {
                    o.a(f24492a).i();
                }
            }
            o.a(f24492a).a();
        } catch (Exception unused) {
        }
    }

    private c a(JSONObject jSONObject) {
        String strOptString = jSONObject.optString("page_name");
        String strOptString2 = jSONObject.optString(j.f24296L);
        String strOptString3 = jSONObject.optString(j.f24297M);
        String strOptString4 = jSONObject.optString("url");
        String strOptString5 = jSONObject.optString(j.f24293I);
        String strOptString6 = jSONObject.optString(j.f24291G);
        long jOptLong = jSONObject.optLong("duration");
        long jOptLong2 = jSONObject.optLong("page_start");
        String strOptString7 = jSONObject.optString("track_type");
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(j.ao);
        HashMap mapR = androidx.media3.common.d.r("page_name", strOptString, j.f24291G, strOptString6);
        mapR.put(j.f24296L, strOptString2);
        mapR.put(j.f24297M, strOptString3);
        mapR.put("url", strOptString4);
        mapR.put(j.f24293I, strOptString5);
        mapR.put("duration", Long.valueOf(jOptLong));
        mapR.put("page_start", Long.valueOf(jOptLong2));
        mapR.put("track_type", strOptString7);
        if (jSONObjectOptJSONObject != null) {
            mapR.put(j.ao, jSONObjectOptJSONObject);
        }
        if ("0".equalsIgnoreCase(strOptString7)) {
            UMRTLog.e(UMRTLog.RTLOG_TAG, "--->>> 触发 自动页面: name: " + strOptString);
        } else if ("2".equalsIgnoreCase(strOptString7)) {
            UMRTLog.e(UMRTLog.RTLOG_TAG, "--->>> 触发 手动页面: name: " + strOptString);
        } else {
            UMRTLog.e(UMRTLog.RTLOG_TAG, "--->>> 触发 **页面: name: " + strOptString);
        }
        return new c(j.f24288D, mapR);
    }

    private boolean c(boolean z10) {
        if (u()) {
            return true;
        }
        if (this.f24503b == null) {
            this.f24503b = new d();
        }
        this.f24503b.a();
        ReportPolicy.ReportStrategy reportStrategyC = this.f24503b.c();
        boolean zShouldSendMessage = reportStrategyC.shouldSendMessage(z10);
        if (zShouldSendMessage) {
            if (((reportStrategyC instanceof ReportPolicy.ReportByInterval) || (reportStrategyC instanceof ReportPolicy.DebugPolicy) || (reportStrategyC instanceof ReportPolicy.ReportQuasiRealtime)) && r()) {
                f();
            }
            if ((reportStrategyC instanceof ReportPolicy.DefconPolicy) && r()) {
                f();
            }
            if (UMConfigure.isDebugLog()) {
                MLog.d("数据发送策略 : ".concat(reportStrategyC.getClass().getSimpleName()));
            }
        }
        return zShouldSendMessage;
    }

    public JSONObject b(long j) {
        if (TextUtils.isEmpty(ah.a().d(UMGlobalContext.getAppContext(f24492a)))) {
            return null;
        }
        JSONObject jSONObjectB = o.a(UMGlobalContext.getAppContext(f24492a)).b(false);
        String[] strArrA = com.quick.qt.analytics.c.a(f24492a);
        if (strArrA != null && !TextUtils.isEmpty(strArrA[0]) && !TextUtils.isEmpty(strArrA[1])) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put(j.ag, strArrA[0]);
                jSONObject.put("puid", strArrA[1]);
                if (jSONObject.length() > 0) {
                    jSONObjectB.put(j.af, jSONObject);
                }
            } catch (Throwable unused) {
            }
        }
        int iA = x.a().a(f24492a);
        if (jSONObjectB.length() == 1 && jSONObjectB.optJSONObject(j.af) != null && iA != 3) {
            return null;
        }
        x.a().b(jSONObjectB, f24492a);
        if (jSONObjectB.length() <= 0 && iA != 3) {
            return null;
        }
        JSONObject jSONObjectM = m();
        if (jSONObjectM != null) {
            b(jSONObjectM);
        }
        JSONObject jSONObject2 = new JSONObject();
        JSONObject jSONObject3 = new JSONObject();
        try {
            if (iA == 3) {
                jSONObject3.put("analytics", new JSONObject());
            } else if (jSONObjectB.length() > 0) {
                jSONObject3.put("analytics", jSONObjectB);
            }
            if (jSONObjectM != null && jSONObjectM.length() > 0) {
                jSONObject2.put("header", jSONObjectM);
            }
            if (jSONObject3.length() > 0) {
                jSONObject2.put("content", jSONObject3);
            }
            return b(jSONObject2, j);
        } catch (Throwable unused2) {
            return jSONObject2;
        }
    }

    public void c(Object obj) {
        b(f24492a);
        f();
        if (d(false)) {
            l();
        }
    }

    private void f(Object obj) {
        try {
            JSONObject jSONObject = (JSONObject) obj;
            if (jSONObject != null && jSONObject.length() > 0) {
                long j = jSONObject.getLong("ts");
                b(f24492a);
                f();
                String[] strArrA = com.quick.qt.analytics.c.a(f24492a);
                if (strArrA == null || TextUtils.isEmpty(strArrA[0]) || TextUtils.isEmpty(strArrA[1])) {
                    return;
                }
                aa.a().a(f24492a, j);
                UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> onProfileSignIn: force generate new session: session id = " + ah.a().c(f24492a));
                boolean zB = aa.a().b(f24492a, j, false);
                com.quick.qt.analytics.c.b(f24492a);
                UMRTLog.i(UMRTLog.RTLOG_TAG, "账号登出，重置rank值。");
                e();
                aa.a().a(f24492a, j, true);
                if (zB) {
                    aa.a().b(f24492a, j);
                }
                synchronized (x) {
                    try {
                        if (!this.f24511y.isEmpty()) {
                            Iterator<IUserIdChangeListener> it = this.f24511y.iterator();
                            while (it.hasNext()) {
                                it.next().onUserIDchanged();
                            }
                        }
                        be.a(UMUtils.getAppkey(UMGlobalContext.getAppContext()), false, "");
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        } catch (Throwable th2) {
            if (MLog.DEBUG) {
                MLog.e(" Excepthon  in  onProfileSignOff", th2);
            }
        }
    }

    public void g() {
        if (d(false)) {
            l();
        }
    }

    private void g(Object obj) {
        try {
            b(f24492a);
            f();
            JSONObject jSONObject = (JSONObject) obj;
            if (jSONObject != null && jSONObject.length() > 0) {
                String string = jSONObject.getString(j.ag);
                String string2 = jSONObject.getString("uid");
                long j = jSONObject.getLong("ts");
                String[] strArrA = com.quick.qt.analytics.c.a(f24492a);
                if (strArrA != null && string.equals(strArrA[0]) && string2.equals(strArrA[1])) {
                    return;
                }
                aa.a().a(f24492a, j);
                String strC = ah.a().c(f24492a);
                boolean zB = aa.a().b(f24492a, j, false);
                com.quick.qt.analytics.c.a(f24492a, string, string2);
                UMRTLog.i(UMRTLog.RTLOG_TAG, "账号登入，重置rank值。");
                e();
                UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> onProfileSignIn: force generate new session: session id = " + strC);
                aa.a().a(f24492a, j, true);
                synchronized (x) {
                    try {
                        if (!this.f24511y.isEmpty()) {
                            Iterator<IUserIdChangeListener> it = this.f24511y.iterator();
                            while (it.hasNext()) {
                                it.next().onUserIDchanged();
                            }
                        }
                        be.a(UMUtils.getAppkey(UMGlobalContext.getAppContext()), true, string2);
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (zB) {
                    aa.a().b(f24492a, j);
                }
            }
        } catch (Throwable unused) {
        }
    }

    private boolean a(Context context, JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject;
        if (!f(context)) {
            UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> 云控全埋点开关codelessEnable 关闭。");
            return false;
        }
        if (!jSONObject.has(j.aq) || (jSONObjectOptJSONObject = jSONObject.optJSONObject(j.aq)) == null || !jSONObjectOptJSONObject.has(j.f24297M)) {
            return true;
        }
        String strOptString = jSONObjectOptJSONObject.optString(j.f24297M);
        if ("Activity".equalsIgnoreCase(strOptString)) {
            return e(context);
        }
        if ("Fragment".equalsIgnoreCase(strOptString)) {
            return d(context);
        }
        return true;
    }

    private JSONObject b(JSONObject jSONObject, long j) {
        try {
            if (w.a(jSONObject) <= j) {
                return jSONObject;
            }
            jSONObject = null;
            o.a(f24492a).a(true, false);
            o.a(f24492a).b();
            UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> Instant session packet overload !!! ");
            return null;
        } catch (Throwable unused) {
            return jSONObject;
        }
    }

    /* JADX WARN: Code duplicated, block: B:56:0x0105 A[Catch: all -> 0x0181, TryCatch #1 {all -> 0x0181, blocks: (B:3:0x0009, B:5:0x0017, B:54:0x00fd, B:56:0x0105, B:58:0x0111, B:59:0x0114, B:61:0x011c, B:63:0x0124, B:65:0x012d, B:67:0x0146, B:68:0x014b, B:70:0x0157, B:71:0x0178, B:8:0x0021, B:10:0x0027, B:11:0x0031, B:13:0x0037, B:16:0x0049, B:23:0x005b, B:24:0x0061, B:26:0x0067, B:28:0x0074, B:30:0x007a, B:31:0x0086, B:32:0x009a, B:34:0x00a0, B:35:0x00aa, B:36:0x00b0, B:38:0x00b6, B:39:0x00bb, B:41:0x00c1, B:45:0x00d0, B:49:0x00e0, B:53:0x00f5, B:50:0x00e4, B:51:0x00ef), top: B:76:0x0009 }] */
    /* JADX WARN: Code duplicated, block: B:58:0x0111 A[Catch: all -> 0x0181, TryCatch #1 {all -> 0x0181, blocks: (B:3:0x0009, B:5:0x0017, B:54:0x00fd, B:56:0x0105, B:58:0x0111, B:59:0x0114, B:61:0x011c, B:63:0x0124, B:65:0x012d, B:67:0x0146, B:68:0x014b, B:70:0x0157, B:71:0x0178, B:8:0x0021, B:10:0x0027, B:11:0x0031, B:13:0x0037, B:16:0x0049, B:23:0x005b, B:24:0x0061, B:26:0x0067, B:28:0x0074, B:30:0x007a, B:31:0x0086, B:32:0x009a, B:34:0x00a0, B:35:0x00aa, B:36:0x00b0, B:38:0x00b6, B:39:0x00bb, B:41:0x00c1, B:45:0x00d0, B:49:0x00e0, B:53:0x00f5, B:50:0x00e4, B:51:0x00ef), top: B:76:0x0009 }] */
    /* JADX WARN: Code duplicated, block: B:61:0x011c A[Catch: all -> 0x0181, TryCatch #1 {all -> 0x0181, blocks: (B:3:0x0009, B:5:0x0017, B:54:0x00fd, B:56:0x0105, B:58:0x0111, B:59:0x0114, B:61:0x011c, B:63:0x0124, B:65:0x012d, B:67:0x0146, B:68:0x014b, B:70:0x0157, B:71:0x0178, B:8:0x0021, B:10:0x0027, B:11:0x0031, B:13:0x0037, B:16:0x0049, B:23:0x005b, B:24:0x0061, B:26:0x0067, B:28:0x0074, B:30:0x007a, B:31:0x0086, B:32:0x009a, B:34:0x00a0, B:35:0x00aa, B:36:0x00b0, B:38:0x00b6, B:39:0x00bb, B:41:0x00c1, B:45:0x00d0, B:49:0x00e0, B:53:0x00f5, B:50:0x00e4, B:51:0x00ef), top: B:76:0x0009 }] */
    /* JADX WARN: Code duplicated, block: B:67:0x0146 A[Catch: all -> 0x0181, TryCatch #1 {all -> 0x0181, blocks: (B:3:0x0009, B:5:0x0017, B:54:0x00fd, B:56:0x0105, B:58:0x0111, B:59:0x0114, B:61:0x011c, B:63:0x0124, B:65:0x012d, B:67:0x0146, B:68:0x014b, B:70:0x0157, B:71:0x0178, B:8:0x0021, B:10:0x0027, B:11:0x0031, B:13:0x0037, B:16:0x0049, B:23:0x005b, B:24:0x0061, B:26:0x0067, B:28:0x0074, B:30:0x007a, B:31:0x0086, B:32:0x009a, B:34:0x00a0, B:35:0x00aa, B:36:0x00b0, B:38:0x00b6, B:39:0x00bb, B:41:0x00c1, B:45:0x00d0, B:49:0x00e0, B:53:0x00f5, B:50:0x00e4, B:51:0x00ef), top: B:76:0x0009 }] */
    /* JADX WARN: Code duplicated, block: B:70:0x0157 A[Catch: all -> 0x0181, TryCatch #1 {all -> 0x0181, blocks: (B:3:0x0009, B:5:0x0017, B:54:0x00fd, B:56:0x0105, B:58:0x0111, B:59:0x0114, B:61:0x011c, B:63:0x0124, B:65:0x012d, B:67:0x0146, B:68:0x014b, B:70:0x0157, B:71:0x0178, B:8:0x0021, B:10:0x0027, B:11:0x0031, B:13:0x0037, B:16:0x0049, B:23:0x005b, B:24:0x0061, B:26:0x0067, B:28:0x0074, B:30:0x007a, B:31:0x0086, B:32:0x009a, B:34:0x00a0, B:35:0x00aa, B:36:0x00b0, B:38:0x00b6, B:39:0x00bb, B:41:0x00c1, B:45:0x00d0, B:49:0x00e0, B:53:0x00f5, B:50:0x00e4, B:51:0x00ef), top: B:76:0x0009 }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11, types: [com.quick.qt.analytics.pro.x] */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v2, types: [org.json.JSONObject] */
    /* JADX WARN: Type inference failed for: r4v3, types: [org.json.JSONObject] */
    /* JADX WARN: Type inference failed for: r4v4, types: [org.json.JSONObject] */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r7v0, types: [java.lang.Object, org.json.JSONArray] */
    public JSONObject b(boolean z10) {
        char c10;
        SharedPreferences sharedPreferences;
        String[] strArrA;
        JSONObject jSONObject;
        String string;
        ?? jSONObject2;
        ?? r5 = 0;
        try {
            ?? A10 = o.a(f24492a).a(z10);
            if (A10 == 0) {
                jSONObject2 = new JSONObject();
            } else {
                try {
                    boolean zHas = A10.has(j.f24326n);
                    jSONObject2 = A10;
                    if (zHas) {
                        JSONArray jSONArray = A10.getJSONArray(j.f24326n);
                        ?? jSONArray2 = new JSONArray();
                        int i3 = 0;
                        while (i3 < jSONArray.length()) {
                            JSONObject jSONObject3 = (JSONObject) jSONArray.get(i3);
                            JSONArray jSONArrayOptJSONArray = jSONObject3.optJSONArray(j.f24333u);
                            JSONArray jSONArrayOptJSONArray2 = jSONObject3.optJSONArray(j.f24334v);
                            if (jSONArrayOptJSONArray == null && jSONArrayOptJSONArray2 != null) {
                                jSONObject3.put(j.f24333u, jSONArrayOptJSONArray2);
                                jSONObject3.remove(j.f24334v);
                            }
                            if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray2 != null) {
                                ArrayList arrayList = new ArrayList();
                                for (int i10 = 0; i10 < jSONArrayOptJSONArray.length(); i10++) {
                                    arrayList.add((JSONObject) jSONArrayOptJSONArray.get(i10));
                                }
                                for (int i11 = 0; i11 < jSONArrayOptJSONArray2.length(); i11++) {
                                    arrayList.add((JSONObject) jSONArrayOptJSONArray2.get(i11));
                                }
                                JSONArraySortUtil jSONArraySortUtil = new JSONArraySortUtil();
                                jSONArraySortUtil.setCompareKey("page_start");
                                Collections.sort(arrayList, jSONArraySortUtil);
                                JSONArray jSONArray3 = new JSONArray();
                                Iterator it = arrayList.iterator();
                                while (it.hasNext()) {
                                    jSONArray3.put((JSONObject) it.next());
                                }
                                jSONObject3.put(j.f24333u, jSONArray3);
                                jSONObject3.remove(j.f24334v);
                            }
                            if (jSONObject3.has(j.f24333u)) {
                                JSONArray jSONArrayOptJSONArray3 = jSONObject3.optJSONArray(j.f24333u);
                                int i12 = 0;
                                while (i12 < jSONArrayOptJSONArray3.length()) {
                                    JSONObject jSONObject4 = jSONArrayOptJSONArray3.getJSONObject(i12);
                                    if (jSONObject4.has("page_start")) {
                                        c10 = 0;
                                        try {
                                            jSONObject4.put("ts", jSONObject4.getLong("page_start"));
                                            jSONObject4.remove("page_start");
                                        } catch (Exception e10) {
                                            e = e10;
                                            MLog.e("merge pages error");
                                            e.printStackTrace();
                                            r5 = A10;
                                            sharedPreferences = PreferenceWrapper.getDefault(f24492a);
                                            if (sharedPreferences != null) {
                                                string = sharedPreferences.getString("userlevel", "");
                                                if (!TextUtils.isEmpty(string)) {
                                                    r5.put("userlevel", string);
                                                }
                                            }
                                            strArrA = com.quick.qt.analytics.c.a(f24492a);
                                            if (strArrA != null) {
                                                jSONObject = new JSONObject();
                                                jSONObject.put(j.ag, strArrA[c10]);
                                                jSONObject.put("puid", strArrA[1]);
                                                if (jSONObject.length() > 0) {
                                                    r5.put(j.af, jSONObject);
                                                }
                                            }
                                            if (ABTest.getService(f24492a).isInTest()) {
                                                JSONObject jSONObject5 = new JSONObject();
                                                jSONObject5.put(ABTest.getService(f24492a).getTestName(), ABTest.getService(f24492a).getGroupInfo());
                                                r5.put(j.f24313ae, jSONObject5);
                                            }
                                            x.a().a(r5, f24492a);
                                            return r5;
                                        }
                                    }
                                    i12++;
                                    jSONArray = jSONArray;
                                }
                            }
                            jSONArray2.put(jSONObject3);
                            i3++;
                            jSONArray = jSONArray;
                        }
                        c10 = 0;
                        A10.put(j.f24326n, jSONArray2);
                        r5 = A10;
                    }
                } catch (Exception e11) {
                    e = e11;
                    c10 = 0;
                }
                sharedPreferences = PreferenceWrapper.getDefault(f24492a);
                if (sharedPreferences != null) {
                    string = sharedPreferences.getString("userlevel", "");
                    if (!TextUtils.isEmpty(string)) {
                        r5.put("userlevel", string);
                    }
                }
                strArrA = com.quick.qt.analytics.c.a(f24492a);
                if (strArrA != null && !TextUtils.isEmpty(strArrA[c10]) && !TextUtils.isEmpty(strArrA[1])) {
                    jSONObject = new JSONObject();
                    jSONObject.put(j.ag, strArrA[c10]);
                    jSONObject.put("puid", strArrA[1]);
                    if (jSONObject.length() > 0) {
                        r5.put(j.af, jSONObject);
                    }
                }
                if (ABTest.getService(f24492a).isInTest()) {
                    JSONObject jSONObject6 = new JSONObject();
                    jSONObject6.put(ABTest.getService(f24492a).getTestName(), ABTest.getService(f24492a).getGroupInfo());
                    r5.put(j.f24313ae, jSONObject6);
                }
                x.a().a(r5, f24492a);
                return r5;
            }
            c10 = 0;
            r5 = jSONObject2;
            sharedPreferences = PreferenceWrapper.getDefault(f24492a);
            if (sharedPreferences != null) {
                string = sharedPreferences.getString("userlevel", "");
                if (!TextUtils.isEmpty(string)) {
                    r5.put("userlevel", string);
                }
            }
            strArrA = com.quick.qt.analytics.c.a(f24492a);
            if (strArrA != null) {
                jSONObject = new JSONObject();
                jSONObject.put(j.ag, strArrA[c10]);
                jSONObject.put("puid", strArrA[1]);
                if (jSONObject.length() > 0) {
                    r5.put(j.af, jSONObject);
                }
            }
            if (ABTest.getService(f24492a).isInTest()) {
                JSONObject jSONObject7 = new JSONObject();
                jSONObject7.put(ABTest.getService(f24492a).getTestName(), ABTest.getService(f24492a).getGroupInfo());
                r5.put(j.f24313ae, jSONObject7);
            }
            x.a().a(r5, f24492a);
        } catch (Throwable unused) {
        }
        return r5;
    }

    public void a(Object obj, int i3) {
        JSONArray jSONArray;
        c cVarA;
        JSONObject jSONObjectOptJSONObject;
        if (!AnalyticsConfig.enable) {
            UMLog.mutlInfo(1, "您已关闭使用统计功能");
            UMRTLog.w(UMRTLog.RTLOG_TAG, "--->>> 已关闭使用统计功能");
            return;
        }
        try {
            if (i3 == 4118) {
                if (UMUtils.isMainProgress(f24492a) && (jSONArray = (JSONArray) obj) != null) {
                    for (int i10 = 0; i10 < jSONArray.length(); i10++) {
                        try {
                            JSONObject jSONObject = jSONArray.getJSONObject(i10);
                            if (jSONObject != null && (cVarA = a(jSONObject)) != null && !TextUtils.isEmpty(cVarA.f24544b) && cVarA.c != null) {
                                HashMap map = new HashMap();
                                map.put("$$_ignore", "1");
                                com.quick.qt.analytics.b.b().a(f24492a, cVarA.a(), map, -1L, cVarA.b(), null, null);
                            }
                        } catch (JSONException unused) {
                        }
                    }
                    return;
                }
                return;
            }
            if (i3 == 4121) {
                if (obj == null || !(obj instanceof String)) {
                    return;
                }
                com.quick.qt.analytics.b.b().b((String) obj);
                return;
            }
            if (i3 == 4356) {
                if (obj == null) {
                    return;
                }
                if (f24500t == null && f24501u == null) {
                    return;
                }
                UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> PROFILE_CHANGE_NOTIFY");
                String string = "";
                String string2 = "";
                if (obj instanceof JSONObject) {
                    JSONObject jSONObject2 = (JSONObject) obj;
                    if (jSONObject2.has("uid") && jSONObject2.has(j.ag)) {
                        string = jSONObject2.getString(j.ag);
                        string2 = jSONObject2.getString("uid");
                    }
                    a(string2, string);
                    b(string2, string);
                    return;
                }
                return;
            }
            if (i3 != 8213) {
                JSONObject jSONObject3 = null;
                switch (i3) {
                    case 4097:
                        if (obj != null) {
                            String strOptString = ((JSONObject) obj).optString("id");
                            if (c(f24492a) && !TextUtils.isEmpty(strOptString) && !"$$_app_start".equalsIgnoreCase(strOptString) && !ac.f23933a.equalsIgnoreCase(strOptString)) {
                                UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> 当前处于静默模式，忽略事件: " + strOptString);
                                return;
                            }
                        }
                        if (UMUtils.isMainProgress(f24492a)) {
                            if (obj != null) {
                                JSONObject jSONObject4 = (JSONObject) obj;
                                String strOptString2 = jSONObject4.optString("id");
                                String strOptString3 = jSONObject4.optString("page_name");
                                if (AutoTrackManager.needCheckSamplingRate() && !AutoTrackManager.shouldReportEvent(strOptString2, strOptString3)) {
                                    UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> 采样率判断命中，判定不上报事件: " + strOptString2);
                                    return;
                                }
                                if (j.f24288D.equals(strOptString2)) {
                                    if ("0".equalsIgnoreCase(jSONObject4.optString("track_type"))) {
                                        e(obj);
                                    } else {
                                        if (!f(f24492a)) {
                                            return;
                                        }
                                        if (a(f24492a, jSONObject4)) {
                                            e(obj);
                                        } else {
                                            UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> 自动页面路径数据不允许上报");
                                        }
                                    }
                                } else {
                                    JSONObject jSONObject5 = (JSONObject) obj;
                                    String strOptString4 = "";
                                    if (jSONObject5.has(j.ar)) {
                                        strOptString4 = jSONObject5.optString(j.ar);
                                    }
                                    if (TextUtils.isEmpty(strOptString4) || jSONObject5.has(j.bd)) {
                                        e(obj);
                                    } else if (g(f24492a)) {
                                        if (!b(f24492a, jSONObject5)) {
                                            e(obj);
                                        }
                                    } else {
                                        UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> 全埋点点击事件数据不允许上报");
                                    }
                                }
                            }
                            JSONObject jSONObject6 = (JSONObject) obj;
                            if (jSONObject6.has(j.bd)) {
                                UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> 主进程H5事件，不生成subp字段。");
                            } else {
                                jSONObject6.put(j.f24302R, 0);
                            }
                            if (k.equals(jSONObject6.optString("__i"))) {
                                return;
                            }
                            a(false);
                            return;
                        }
                        if (obj != null) {
                            jSONObject3 = (JSONObject) obj;
                            String strOptString5 = jSONObject3.optString(j.ar);
                            UMRTLog.i(UMRTLog.RTLOG_TAG, "子进程事件 eventTypeId = " + strOptString5);
                            jSONObject3.put("rank", 0L);
                            jSONObject3.put(j.f24301Q, UUID.randomUUID().toString());
                            if (jSONObject3.has(j.bd)) {
                                UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> 子进程H5事件，不生成subp、status字段。");
                            } else {
                                jSONObject3.put(j.f24302R, 1);
                                if (DeviceConfig.getGlobleActivity(f24492a) != null) {
                                    jSONObject3.put("status", 1);
                                } else {
                                    jSONObject3.put("status", 3);
                                }
                            }
                            if (com.quick.qt.analytics.b.a()) {
                                Map<String, Object> mapB = com.quick.qt.analytics.b.b(f24492a);
                                if (!com.quick.qt.analytics.autotrack.b.f23764s.equalsIgnoreCase(strOptString5) && !com.quick.qt.analytics.autotrack.b.f23765t.equalsIgnoreCase(strOptString5)) {
                                    b(mapB, jSONObject3);
                                }
                                return;
                            }
                        }
                        UMProcessDBHelper.getInstance(f24492a).insertEventsInSubProcess(UMFrUtils.getSubProcessName(f24492a), new JSONArray().put(jSONObject3));
                        return;
                    case 4098:
                        if (obj != null) {
                            e(obj);
                        }
                        if (k.equals(((JSONObject) obj).optString("__i"))) {
                            return;
                        }
                        a(false);
                        return;
                    case 4099:
                        ab.a(f24492a);
                        return;
                    case 4100:
                        r.d(f24492a);
                        return;
                    case 4101:
                        UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> PROFILE_SIGNIN");
                        a((Object) null, true);
                        g(obj);
                        return;
                    case 4102:
                        UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> PROFILE_SIGNOFF");
                        a((Object) null, true);
                        f(obj);
                        return;
                    case 4103:
                        UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> START_SESSION");
                        aa.a().a(f24492a, obj);
                        synchronized (this.f24510n) {
                            this.f24509m = true;
                            break;
                        }
                        return;
                    case 4104:
                        aa.a().c(f24492a, obj);
                        return;
                    case 4105:
                        f();
                        return;
                    case 4106:
                        h(obj);
                        return;
                    default:
                        switch (i3) {
                            case 4128:
                                if (obj == null || !(obj instanceof String)) {
                                    return;
                                }
                                com.quick.qt.analytics.b.b().d((String) obj);
                                return;
                            case a.f24532o /* 4129 */:
                                if (obj == null || !(obj instanceof JSONObject)) {
                                    return;
                                }
                                JSONObject jSONObject7 = (JSONObject) obj;
                                String strOptString6 = jSONObject7.optString("page_name");
                                JSONObject jSONObjectOptJSONObject2 = jSONObject7.optJSONObject(j.f24299O);
                                if (TextUtils.isEmpty(strOptString6) || jSONObjectOptJSONObject2 == null) {
                                    return;
                                }
                                HashMap map2 = new HashMap();
                                UMUtils.JSonObj2Map(jSONObjectOptJSONObject2, map2);
                                com.quick.qt.analytics.b.b().b(f24492a, strOptString6, (Map<String, Object>) map2);
                                return;
                            case a.f24533p /* 4130 */:
                                if (obj == null || !(obj instanceof JSONObject) || (jSONObjectOptJSONObject = ((JSONObject) obj).optJSONObject(j.ap)) == null) {
                                    return;
                                }
                                HashMap map3 = new HashMap();
                                UMUtils.JSonObj2Map(jSONObjectOptJSONObject, map3);
                                com.quick.qt.analytics.b.b().b(f24492a, map3);
                                return;
                            default:
                                switch (i3) {
                                    case 4352:
                                        UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> INSTANT_SESSION_START");
                                        aa.a().b(f24492a, obj);
                                        synchronized (this.f24510n) {
                                            this.f24508l = true;
                                            break;
                                        }
                                        return;
                                    case 4353:
                                        a(obj, true);
                                        return;
                                    case a.f24536s /* 4354 */:
                                        c();
                                        return;
                                    default:
                                        switch (i3) {
                                            case 8195:
                                                com.quick.qt.analytics.b.b().a(obj);
                                                return;
                                            case a.f24540y /* 8196 */:
                                                com.quick.qt.analytics.b.b().l();
                                                return;
                                            case a.f24541z /* 8197 */:
                                                com.quick.qt.analytics.b.b().j();
                                                return;
                                            default:
                                                switch (i3) {
                                                    case a.f24515D /* 8208 */:
                                                        UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> receive DELAY_BUILD_ENVELOPE event.");
                                                        Context context = f24492a;
                                                        UMWorkDispatch.sendEvent(context, a.f24516E, CoreProtocol.getInstance(context), null);
                                                        Context context2 = f24492a;
                                                        UMWorkDispatch.sendEvent(context2, a.f24536s, CoreProtocol.getInstance(context2), null);
                                                        return;
                                                    case a.f24516E /* 8209 */:
                                                        a(obj, false);
                                                        return;
                                                    case a.f24517F /* 8210 */:
                                                        UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> recv BUILD_ENVELOPE_IMMEDIATELY.");
                                                        if (UMUtils.isMainProgress(f24492a) && !(this.f24503b.c() instanceof ReportPolicy.ReportQuasiRealtime)) {
                                                            a(true);
                                                            return;
                                                        }
                                                        return;
                                                    default:
                                                        return;
                                                }
                                        }
                                }
                        }
                }
            }
            if (FieldManager.allow(com.quick.qt.commonsdk.utils.b.f25035E)) {
                if (DeviceConfig.getGlobleActivity(f24492a) != null) {
                    aa.b(f24492a);
                }
                Context context3 = f24492a;
                UMWorkDispatch.sendEventEx(context3, a.f24520I, CoreProtocol.getInstance(context3), null, 5000L);
            }
        } catch (Throwable unused2) {
        }
    }

    public void d(Object obj) {
        t();
        o();
        p();
        a(true);
    }

    private boolean d(boolean z10) {
        if (this.f24503b == null) {
            this.f24503b = new d();
        }
        ReportPolicy.ReportStrategy reportStrategyC = this.f24503b.c();
        if (!(reportStrategyC instanceof ReportPolicy.DefconPolicy)) {
            return true;
        }
        if (z10) {
            return ((ReportPolicy.DefconPolicy) reportStrategyC).shouldSendMessageByInstant();
        }
        return reportStrategyC.shouldSendMessage(false);
    }

    private void e(JSONObject jSONObject) {
        JSONObject jSONObject2;
        if (jSONObject == null) {
            return;
        }
        try {
            if (jSONObject.length() <= 0) {
                return;
            }
            JSONObject jSONObject3 = new JSONObject();
            if (jSONObject.has("analytics")) {
                JSONObject jSONObject4 = jSONObject.getJSONObject("analytics");
                if (jSONObject4.has(j.f24326n)) {
                    JSONArray jSONArray = jSONObject4.getJSONArray(j.f24326n);
                    JSONArray jSONArray2 = new JSONArray();
                    for (int i3 = 0; i3 < jSONArray.length(); i3++) {
                        JSONObject jSONObject5 = jSONArray.getJSONObject(i3);
                        if (jSONObject5 != null && jSONObject5.length() > 0) {
                            jSONArray2.put(jSONObject5);
                        }
                    }
                    jSONObject3.put(j.f24326n, jSONArray2);
                    if (jSONObject3.length() > 0) {
                        MLog.d("本次启动会话:" + jSONObject3.toString());
                        jSONObject3 = new JSONObject();
                    }
                }
                if (jSONObject4.has(j.af)) {
                    jSONObject3.put(j.af, jSONObject4.getJSONObject(j.af));
                    if (jSONObject3.length() > 0) {
                        MLog.d("本次启动账号:" + jSONObject3.toString());
                        jSONObject3 = new JSONObject();
                    }
                }
            }
            if (jSONObject.has("header") && jSONObject.has("header") && (jSONObject2 = jSONObject.getJSONObject("header")) != null && jSONObject2.length() > 0) {
                if (jSONObject2.has("sdk_version")) {
                    jSONObject3.put("sdk_version", jSONObject2.getString("sdk_version"));
                }
                if (jSONObject2.has("device_id")) {
                    jSONObject3.put("device_id", jSONObject2.getString("device_id"));
                }
                if (jSONObject2.has("device_model")) {
                    jSONObject3.put("device_model", jSONObject2.getString("device_model"));
                }
                if (jSONObject2.has("version_code")) {
                    jSONObject3.put("version", jSONObject2.getInt("version_code"));
                }
                if (jSONObject2.has("appkey")) {
                    jSONObject3.put("appkey", jSONObject2.getString("appkey"));
                }
                if (jSONObject2.has("channel")) {
                    jSONObject3.put("channel", jSONObject2.getString("channel"));
                }
                if (jSONObject3.length() > 0) {
                    MLog.d("本次启动基础信息:" + jSONObject3.toString());
                    jSONObject3 = new JSONObject();
                }
            }
            jSONObject3.length();
        } catch (Throwable th) {
            MLog.e(th);
        }
    }

    private void b(Map<String, Object> map, JSONObject jSONObject) {
        if (jSONObject == null || map == null || map.size() <= 0) {
            return;
        }
        Iterator<Map.Entry<String, Object>> it = map.entrySet().iterator();
        while (it.hasNext()) {
            String key = it.next().getKey();
            try {
                jSONObject.put(key, map.get(key));
            } catch (Throwable unused) {
            }
        }
    }

    public void b(Object obj) {
        if (obj != null) {
            try {
                JSONObject jSONObject = (JSONObject) obj;
                if (jSONObject.length() > 0) {
                    if (jSONObject.has("exception")) {
                        if (101 == jSONObject.getInt("exception")) {
                            return;
                        }
                        f(jSONObject);
                        return;
                    }
                    f(jSONObject);
                }
            } catch (Throwable unused) {
            }
        }
    }

    public void b(Context context) {
        try {
            o.a(context).d();
            s();
        } catch (Throwable unused) {
        }
    }

    public void a(boolean z10) {
        if (c(z10)) {
            if (!(this.f24503b.c() instanceof ReportPolicy.ReportQuasiRealtime)) {
                if (UMEnvelopeBuild.isReadyBuild(f24492a, UMLogDataProtocol.UMBusinessType.U_APP)) {
                    UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> constructMessage()");
                    l();
                    return;
                }
                return;
            }
            if (z10) {
                if (UMEnvelopeBuild.isOnline(f24492a)) {
                    UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> send session start in policy ReportQuasiRealtime.");
                    l();
                    return;
                }
                return;
            }
            if (UMEnvelopeBuild.isReadyBuild(f24492a, UMLogDataProtocol.UMBusinessType.U_APP)) {
                UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> send normal data in policy ReportQuasiRealtime.");
                l();
            }
        }
    }

    public JSONObject a(long j) {
        if (TextUtils.isEmpty(ah.a().d(f24492a))) {
            return null;
        }
        JSONObject jSONObjectB = b(false);
        int iA = x.a().a(f24492a);
        if (jSONObjectB.length() <= 0) {
            if (iA != 3) {
                return null;
            }
        } else if (jSONObjectB.length() == 1) {
            if (jSONObjectB.optJSONObject(j.af) != null && iA != 3) {
                return null;
            }
            if (!TextUtils.isEmpty(jSONObjectB.optString("userlevel")) && iA != 3) {
                return null;
            }
        } else if (jSONObjectB.length() == 2 && jSONObjectB.optJSONObject(j.af) != null && !TextUtils.isEmpty(jSONObjectB.optString("userlevel")) && iA != 3) {
            return null;
        }
        JSONObject jSONObjectN = n();
        if (jSONObjectN != null) {
            c(jSONObjectN);
        }
        JSONObject jSONObject = new JSONObject();
        try {
            JSONObject jSONObject2 = new JSONObject();
            if (iA == 3) {
                jSONObject2.put("analytics", new JSONObject());
            } else if (jSONObjectB.length() > 0) {
                jSONObject2.put("analytics", jSONObjectB);
            }
            if (jSONObjectN != null && jSONObjectN.length() > 0) {
                jSONObject.put("header", jSONObjectN);
            }
            if (jSONObject2.length() > 0) {
                jSONObject.put("content", jSONObject2);
            }
            return a(jSONObject, j);
        } catch (Throwable unused) {
            return jSONObject;
        }
    }

    private JSONObject a(JSONObject jSONObject, long j) {
        try {
            if (w.a(jSONObject) <= j) {
                return jSONObject;
            }
            JSONObject jSONObject2 = jSONObject.getJSONObject("header");
            jSONObject2.put(j.bj, w.a(jSONObject));
            jSONObject.put("header", jSONObject2);
            return w.a(f24492a, j, jSONObject);
        } catch (Throwable unused) {
            return jSONObject;
        }
    }

    private void a(Map<String, Object> map, JSONObject jSONObject) {
        if (jSONObject == null || map == null || map.size() <= 0) {
            return;
        }
        Iterator<Map.Entry<String, Object>> it = map.entrySet().iterator();
        while (it.hasNext()) {
            String key = it.next().getKey();
            Object obj = map.get(key);
            try {
                if (!jSONObject.has(key)) {
                    jSONObject.put(key, obj);
                }
            } catch (Throwable unused) {
            }
        }
    }

    public void a(Object obj) {
        if (obj != null) {
            try {
                JSONObject jSONObject = (JSONObject) obj;
                if (jSONObject.length() > 0) {
                    if (jSONObject.has("exception")) {
                        if (101 == jSONObject.getInt("exception")) {
                            return;
                        }
                        g(jSONObject);
                        return;
                    }
                    g(jSONObject);
                }
            } catch (Throwable unused) {
            }
        }
    }

    public void a(Object obj, boolean z10) {
        if (z10) {
            if (d(true)) {
                k();
            }
        } else if (UMEnvelopeBuild.isOnline(f24492a) && d(true)) {
            k();
        }
    }

    public void a(IUserIdChangeListener iUserIdChangeListener) {
        synchronized (x) {
            this.f24511y.add(iUserIdChangeListener);
        }
    }
}
