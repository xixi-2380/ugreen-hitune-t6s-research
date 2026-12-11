package com.quick.qt.analytics;

import android.content.Context;
import android.text.TextUtils;
import com.quick.qt.analytics.pro.p;
import com.quick.qt.commonsdk.debug.UMLog;
import com.quick.qt.commonsdk.statistics.common.MLog;
import com.quick.qt.commonsdk.utils.UMUtils;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public class AnalyticsConfig {
    public static boolean CATCH_EXCEPTION = false;
    public static boolean CHANGE_CATCH_EXCEPTION_NOTALLOW = true;
    public static boolean CLEAR_EKV_BL = false;
    public static boolean CLEAR_EKV_WL = false;
    public static final String DEBUG_KEY = "debugkey";
    public static String GPU_RENDERER = "";
    public static String GPU_VENDER = "";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static double[] f23709a = null;
    public static boolean autoPageTrack = true;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static String f23710b = null;
    private static String c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static String f23711d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static int f23712e = 0;
    public static boolean enable = true;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static Object f23713f = new Object();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static boolean f23714g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static String f23715h = "";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static volatile String f23716i = "";
    private static volatile int j = 0;
    public static long kContinueSessionMillis = 30000;
    public static String mWrapperType = null;
    public static String mWrapperVersion = null;
    public static volatile boolean shouldIgnoreFgActivityUrl = true;

    public static void a(String str) {
        c = str;
    }

    public static String getAppkey(Context context) {
        return UMUtils.getAppkey(context);
    }

    public static String getChannel(Context context) {
        return UMUtils.getChannel(context);
    }

    public static int getCustomAppVersionCode() {
        return j;
    }

    public static String getCustomAppVersionName() {
        return f23716i;
    }

    public static String getGameSdkVersion(Context context) {
        return "1.9.2.PX";
    }

    public static double[] getLocation() {
        return f23709a;
    }

    public static String getRealTimeDebugKey() {
        String str;
        synchronized (f23713f) {
            str = f23715h;
        }
        return str;
    }

    public static String getSecretKey(Context context) {
        if (TextUtils.isEmpty(f23711d)) {
            f23711d = com.quick.qt.common.b.a(context).c();
        }
        return f23711d;
    }

    public static int getVerticalType(Context context) {
        if (f23712e == 0) {
            f23712e = com.quick.qt.common.b.a(context).d();
        }
        return f23712e;
    }

    public static void setCustomAppVersion(String str, int i3) {
        if (TextUtils.isEmpty(f23716i)) {
            f23716i = str;
        }
        if (j == 0) {
            j = i3;
        }
    }

    public static void turnOffRealTimeDebug() {
        synchronized (f23713f) {
            f23714g = false;
            f23715h = "";
        }
    }

    public static void turnOnRealTimeDebug(Map<String, String> map) {
        synchronized (f23713f) {
            try {
                f23714g = true;
                if (map != null && map.containsKey(DEBUG_KEY)) {
                    f23715h = map.get(DEBUG_KEY);
                    MLog.i("已切换到集成测试模式: debugKey = " + f23715h);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void a(Context context, String str) {
        if (TextUtils.isEmpty(str)) {
            UMLog.aq(p.f24416A, 0, "\\|");
        } else {
            f23711d = str;
            com.quick.qt.common.b.a(context).a(f23711d);
        }
    }

    public static void a(Context context, int i3) {
        f23712e = i3;
        com.quick.qt.common.b.a(context).a(f23712e);
    }
}
