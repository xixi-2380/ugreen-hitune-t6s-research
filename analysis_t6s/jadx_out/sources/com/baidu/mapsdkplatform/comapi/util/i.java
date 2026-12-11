package com.baidu.mapsdkplatform.comapi.util;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.content.pm.SigningInfo;
import android.os.Build;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.WindowManager;
import com.baidu.lbsapi.auth.LBSAuthManager;
import com.baidu.mapapi.VersionInfo;
import com.baidu.mapsdkplatform.comjni.util.AppMD5;
import com.baidu.mshield.MH;
import com.baidu.mshield.x6.EngineImpl;
import com.baidu.platform.comapi.util.JsonBuilder;
import com.quick.qt.analytics.pro.az;
import com.quick.qt.commonsdk.statistics.AnalyticsConstants;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class i {

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private static String f18342E = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static Context f18343a = null;
    public static String c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f18345d = "i";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static String f18348g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static String f18349h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static String f18350i;
    private static String j;
    private static String k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static String f18351l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static int f18352m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static int f18353n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static int f18354o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static int f18355p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static int f18356q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static int f18357r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static String f18358s;
    private static String x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static String f18362y;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static com.baidu.mapsdkplatform.comjni.util.a f18346e = new com.baidu.mapsdkplatform.comjni.util.a();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static String f18347f = "02";

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static String f18359t = "baidu";

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static String f18360u = "";

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static String f18361v = "";
    private static String w = "";

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static String f18363z = "-1";

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private static String f18338A = "-1";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static float f18344b = 1.0f;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private static String f18339B = "";

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private static Map<String, String> f18340C = new HashMap();

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private static String f18341D = "";

    public static void a() {
        c = null;
    }

    public static void b(Context context) {
        f18343a = context;
    }

    public static void c(Context context) {
        f18343a = context;
        if (context.getFilesDir() != null) {
            x = context.getFilesDir().getAbsolutePath();
        }
        if (context.getCacheDir() != null) {
            f18362y = context.getCacheDir().getAbsolutePath();
        }
        if (com.baidu.mapsdkplatform.comapi.b.c()) {
            f18350i = AnalyticsConstants.SDK_TYPE + Build.VERSION.SDK;
            j = Build.VERSION.RELEASE;
            f18349h = Build.MODEL;
            k = String.valueOf(Build.VERSION.SDK_INT);
        } else {
            f18350i = AnalyticsConstants.SDK_TYPE;
            j = "";
            f18349h = "";
            k = "";
        }
        f18348g = context.getPackageName();
        d(context);
        e(context);
        s();
        f18339B = r();
        t();
        f18340C.put(az.al, u());
        f18340C.put("resid", AppMD5.encodeUrlParamsValue(f18347f));
        f18340C.put("channel", AppMD5.encodeUrlParamsValue(o()));
        f18340C.put("mb", AppMD5.encodeUrlParamsValue(i()));
        f18340C.put("sv", AppMD5.encodeUrlParamsValue(k()));
        f18340C.put(az.x, AppMD5.encodeUrlParamsValue(m()));
        f18340C.put("dpi", AppMD5.encodeUrlParamsValue(String.format("%d,%d", Integer.valueOf(n()), Integer.valueOf(n()))));
        f18340C.put(EngineImpl.KEY_CUID, AppMD5.encodeUrlParamsValue(f18339B));
        f18340C.put("pcn", AppMD5.encodeUrlParamsValue(f18343a.getPackageName()));
        f18340C.put("screen", AppMD5.encodeUrlParamsValue(String.format("%d,%d", Integer.valueOf(j()), Integer.valueOf(l()))));
        com.baidu.mapsdkplatform.comjni.util.a aVar = f18346e;
        if (aVar != null) {
            aVar.a();
        }
    }

    private static void d(Context context) {
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
            String apiVersion = VersionInfo.getApiVersion();
            f18351l = apiVersion;
            if (apiVersion != null && !apiVersion.equals("")) {
                f18351l = f18351l.replace('_', '.');
            }
            f18352m = packageInfo.versionCode;
        } catch (PackageManager.NameNotFoundException unused) {
            f18351l = "1.0.0";
            f18352m = 1;
        }
    }

    private static void e(Context context) {
        WindowManager windowManager = (WindowManager) context.getSystemService("window");
        DisplayMetrics displayMetrics = new DisplayMetrics();
        Display defaultDisplay = windowManager != null ? windowManager.getDefaultDisplay() : null;
        if (defaultDisplay != null) {
            f18353n = defaultDisplay.getWidth();
            f18354o = defaultDisplay.getHeight();
            defaultDisplay.getMetrics(displayMetrics);
        }
        f18344b = displayMetrics.density;
        f18355p = (int) displayMetrics.xdpi;
        f18356q = (int) displayMetrics.ydpi;
        int i3 = displayMetrics.densityDpi;
        f18357r = i3;
        if (i3 == 0) {
            f18357r = 160;
        }
    }

    public static void f() {
        com.baidu.mapsdkplatform.comjni.util.a aVar = f18346e;
        if (aVar != null) {
            aVar.b();
        }
    }

    public static String g() {
        return f18358s;
    }

    public static void h() {
        f18340C.put("net", AppMD5.encodeUrlParamsValue(g()));
        f18340C.put("appid", AppMD5.encodeUrlParamsValue(f18363z));
        f18340C.put("bduid", "");
        JsonBuilder jsonBuilder = new JsonBuilder();
        jsonBuilder.object();
        if (com.baidu.mapsdkplatform.comapi.b.c()) {
            f18350i = AnalyticsConstants.SDK_TYPE + Build.VERSION.SDK;
            j = Build.VERSION.RELEASE;
            f18349h = Build.MODEL;
            k = String.valueOf(Build.VERSION.SDK_INT);
        } else {
            f18350i = AnalyticsConstants.SDK_TYPE;
            j = "";
            f18349h = "";
            k = "";
        }
        HashMap map = new HashMap();
        map.put("arv", j);
        map.put("arl", k);
        map.put("mod", f18349h);
        map.put("ws", f18358s);
        a((HashMap<String, String>) map);
        jsonBuilder.putStringValue(az.w, f18360u);
        jsonBuilder.putStringValue("resid", f18347f);
        jsonBuilder.putStringValue("channel", f18359t);
        jsonBuilder.putStringValue("glr", f18361v);
        jsonBuilder.putStringValue("glv", w);
        jsonBuilder.putStringValue("mb", i());
        jsonBuilder.putStringValue("sv", k());
        jsonBuilder.putStringValue(az.x, m());
        jsonBuilder.key("dpi_x").value(n());
        jsonBuilder.key("dpi_y").value(n());
        jsonBuilder.putStringValue("net", f18358s);
        jsonBuilder.putStringValue(EngineImpl.KEY_CUID, f18339B);
        jsonBuilder.putStringValue("pcn", f18343a.getPackageName());
        jsonBuilder.key("screen_x").value(j());
        jsonBuilder.key("screen_y").value(l());
        jsonBuilder.putStringValue("appid", f18363z);
        jsonBuilder.putStringValue("duid", f18338A);
        jsonBuilder.putStringValue(az.al, u());
        if (!TextUtils.isEmpty(c)) {
            jsonBuilder.putStringValue("token", c);
        }
        jsonBuilder.endObject();
        SysUpdateObservable.getInstance().updatePhoneInfo(jsonBuilder.getJson());
    }

    public static String i() {
        return f18349h;
    }

    public static int j() {
        return f18353n;
    }

    public static String k() {
        return f18351l;
    }

    public static int l() {
        return f18354o;
    }

    public static String m() {
        return f18350i;
    }

    public static int n() {
        return f18357r;
    }

    public static String o() {
        return f18359t;
    }

    public static String p() {
        return f18348g;
    }

    public static String q() {
        return x;
    }

    public static String r() {
        String cuid;
        try {
            cuid = LBSAuthManager.getInstance(f18343a).getCUID();
        } catch (Exception unused) {
            cuid = "";
        }
        return cuid == null ? "" : cuid;
    }

    private static void s() {
        f18358s = "0";
    }

    private static boolean t() {
        if (f18343a == null) {
            return false;
        }
        HashMap map = new HashMap();
        JsonBuilder jsonBuilder = new JsonBuilder();
        jsonBuilder.arrayValue();
        byte[] bArrA = a(f18343a);
        if (bArrA != null) {
            for (byte b10 : bArrA) {
                jsonBuilder.value((int) b10);
            }
        }
        jsonBuilder.endArrayValue();
        map.put(EngineImpl.KEY_CUID, f18339B);
        map.put("p", f18343a.getPackageName());
        map.put("s", jsonBuilder.getJson());
        map.put("arv", j);
        map.put("arl", k);
        map.put("mod", f18349h);
        map.put("ws", f18358s);
        if (com.baidu.mapsdkplatform.comapi.b.b() != null) {
            map.put(EngineImpl.KEY_OAID, com.baidu.mapsdkplatform.comapi.b.b().a());
        }
        MH.init(f18343a, map);
        return true;
    }

    private static String u() {
        String strGzfi;
        Context context = f18343a;
        if (context == null || (strGzfi = MH.gzfi(context, null, 3041, null, null)) == null || strGzfi.length() <= 0) {
            return "";
        }
        if (!strGzfi.equals(f18342E)) {
            f18342E = strGzfi;
            SysUpdateObservable.getInstance().updateZid(f18342E);
        }
        return strGzfi;
    }

    public static byte[] a(Context context) {
        Signature[] apkContentsSigners;
        try {
            if (Build.VERSION.SDK_INT >= 28) {
                SigningInfo signingInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 134217728).signingInfo;
                if (signingInfo == null) {
                    return null;
                }
                apkContentsSigners = signingInfo.hasMultipleSigners() ? context.getPackageManager().getPackageInfo(context.getPackageName(), 134217728).signingInfo.getApkContentsSigners() : context.getPackageManager().getPackageInfo(context.getPackageName(), 134217728).signingInfo.getSigningCertificateHistory();
            } else {
                apkContentsSigners = context.getPackageManager().getPackageInfo(context.getPackageName(), 64).signatures;
            }
            if (apkContentsSigners != null && apkContentsSigners.length > 0) {
                return apkContentsSigners[0].toByteArray();
            }
        } catch (Exception e10) {
            e10.printStackTrace();
        }
        return null;
    }

    public static void b() {
        f();
    }

    public static String d() {
        return f18341D;
    }

    public static String e() {
        Map<String, String> map = f18340C;
        if (map == null) {
            return null;
        }
        map.put(az.al, u());
        Date date = new Date();
        long time = date.getTime() + ((long) (date.getSeconds() * 1000));
        f18340C.put("ctm", AppMD5.encodeUrlParamsValue(String.format("%f", Double.valueOf(((time % 1000) / 1000.0d) + (time / 1000)))));
        StringBuilder sb2 = new StringBuilder();
        for (Map.Entry<String, String> entry : f18340C.entrySet()) {
            sb2.append("&");
            sb2.append(entry.getKey());
            sb2.append("=");
            sb2.append(entry.getValue());
        }
        return sb2.toString();
    }

    private static boolean a(HashMap<String, String> map) {
        Context context = f18343a;
        if (context == null) {
            return false;
        }
        MH.ud(context, map);
        return true;
    }

    public static void a(String str) {
        f18358s = str;
        h();
    }

    public static void a(String str, String str2) {
        f18363z = str2;
        f18338A = str;
        h();
    }

    public static String c() {
        JsonBuilder jsonBuilder = new JsonBuilder();
        jsonBuilder.object();
        jsonBuilder.putStringValue(az.w, f18360u);
        jsonBuilder.putStringValue("resid", f18347f);
        jsonBuilder.putStringValue("channel", f18359t);
        jsonBuilder.putStringValue("glr", f18361v);
        jsonBuilder.putStringValue("glv", w);
        jsonBuilder.putStringValue("mb", i());
        jsonBuilder.putStringValue("sv", k());
        jsonBuilder.putStringValue(az.x, m());
        jsonBuilder.key("dpi_x").value(n());
        jsonBuilder.key("dpi_y").value(n());
        jsonBuilder.putStringValue("net", f18358s);
        jsonBuilder.putStringValue(EngineImpl.KEY_CUID, f18339B);
        jsonBuilder.putStringValue(az.al, u());
        jsonBuilder.putStringValue("pcn", f18343a.getPackageName());
        jsonBuilder.key("screen_x").value(j());
        jsonBuilder.key("screen_y").value(l());
        jsonBuilder.endObject();
        String json = jsonBuilder.getJson();
        f18341D = json;
        return json;
    }
}
