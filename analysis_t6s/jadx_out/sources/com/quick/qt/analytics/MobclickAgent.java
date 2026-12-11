package com.quick.qt.analytics;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import androidx.media3.common.d;
import com.quick.qt.analytics.autotrack.AutoTrackManager;
import com.quick.qt.analytics.exposure.QTExposureConfig;
import com.quick.qt.analytics.exposure.QTExposureData;
import com.quick.qt.analytics.login.IUserIdChangeListener;
import com.quick.qt.analytics.pro.ai;
import com.quick.qt.analytics.pro.j;
import com.quick.qt.analytics.pro.p;
import com.quick.qt.commonsdk.debug.UMLog;
import com.quick.qt.commonsdk.statistics.common.MLog;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public class MobclickAgent {

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public enum EScenarioType {
        E_UM_NORMAL(0),
        E_UM_GAME(1);


        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f23722a;

        EScenarioType(int i3) {
            this.f23722a = i3;
        }

        public int toValue() {
            return this.f23722a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public enum PageMode {
        AUTO,
        MANUAL
    }

    public static void addExposureView(View view, QTExposureData qTExposureData) {
        com.quick.qt.analytics.exposure.c.a().a(view, qTExposureData);
    }

    public static void addUserIdChangeListener(IUserIdChangeListener iUserIdChangeListener) {
        b.b().a(iUserIdChangeListener);
    }

    public static void clearGlobalProperties(Context context) {
        getAgent().k(context);
    }

    public static void clearSuperProperties(Context context) {
        getAgent().j(context);
    }

    public static synchronized JSONObject constructSystemParams(Context context) {
        return b.b().m(context);
    }

    public static void disableActivityPageCollection() {
        AnalyticsConfig.autoPageTrack = false;
    }

    private static void disableExceptionCatch() {
        b.b().a(false);
        AnalyticsConfig.CHANGE_CATCH_EXCEPTION_NOTALLOW = true;
    }

    public static void disableExposureCollection() {
        com.quick.qt.analytics.exposure.c.a().a(false);
    }

    public static void disableSDK() {
        AnalyticsConfig.enable = false;
    }

    public static void enableActivityPageCollection() {
        AnalyticsConfig.autoPageTrack = true;
    }

    public static void enableExposureCollection() {
        com.quick.qt.analytics.exposure.c.a().a(true);
    }

    public static void enableFragmentPageCollection(boolean z10) {
        AutoTrackManager.getInstance().enableFragmentPageCollection(z10);
    }

    public static void enableSDK() {
        AnalyticsConfig.enable = true;
    }

    public static void enableUrlFlat(Context context, boolean z10) {
        AnalyticsConfig.shouldIgnoreFgActivityUrl = z10;
    }

    public static void eventTimerEnd(String str) {
        ai.a().c(str);
    }

    public static void eventTimerPause(String str) {
        ai.a().a(str);
    }

    public static void eventTimerResume(String str) {
        ai.a().b(str);
    }

    public static String eventTimerStart(Context context, String str) {
        return ai.a().a(context, str);
    }

    public static b getAgent() {
        return b.b();
    }

    public static String getGlobalProperties(Context context) {
        return getAgent().l(context);
    }

    public static Object getGlobalProperty(Context context, String str) {
        return getAgent().i(context, str);
    }

    public static String getSuperProperties(Context context) {
        return getAgent().i(context);
    }

    public static Object getSuperProperty(Context context, String str) {
        return getAgent().g(context, str);
    }

    public static void ignoreView(View view) {
        AutoTrackManager.getInstance().ignoreView(view);
    }

    public static void ignoreViewType(Class cls) {
        AutoTrackManager.getInstance().ignoreViewType(cls);
    }

    private static void init(Context context) {
        b.b().e(context);
    }

    public static void onAutoEvent(Context context, String str, Map<String, Object> map, Map<String, Object> map2) {
        try {
            HashMap map3 = new HashMap();
            map3.put("track_type", "1");
            map3.put(j.ar, com.quick.qt.analytics.autotrack.b.f23764s);
            if (!map.isEmpty()) {
                for (Map.Entry<String, Object> entry : map.entrySet()) {
                    String key = entry.getKey();
                    if (Arrays.asList(j.by).contains(key)) {
                        map3.put(key, entry.getValue());
                    }
                }
            }
            HashMap map4 = new HashMap();
            if (map2 == null || map2.isEmpty()) {
                map4.put(j.f24304T, "1");
            } else {
                map4.putAll(map2);
            }
            b.b().a(context, str, map4, -1L, map3, null, null);
        } catch (Exception e10) {
            MLog.e("Flutter onAutoEvent Error" + e10.getMessage());
        }
    }

    public static void onEvent(Context context, String str) {
        b.b().a(context, str, null, -1L, 1);
    }

    private static void onEventInternal(Context context, String str, Map<String, Object> map, Map<String, Object> map2, Map<String, Object> map3) {
        if (map == null) {
            UMLog.aq(p.f24441a, 0, "\\|");
        } else {
            b.b().a(context, str, map, -1L, map2, map3, null);
        }
    }

    private static void onEventInternalV2(Context context, String str, Map<String, Object> map, Map<String, Object> map2, Map<String, Object> map3, Map<String, Object> map4) {
        if (map == null) {
            UMLog.aq(p.f24441a, 0, "\\|");
        } else {
            b.b().a(context, str, map, -1L, map2, map3, map4);
        }
    }

    public static void onEventObject(Context context, String str, Map<String, Object> map) {
        if (map == null) {
            map = new HashMap<>();
        }
        Map<String, Object> map2 = map;
        if (map2.size() == 0) {
            map2.put(j.f24304T, "1");
        }
        HashMap map3 = new HashMap();
        map3.put("track_type", Integer.toString(0));
        b.b().a(context, str, map2, -1L, map3, null, null);
    }

    public static void onKillProcess(Context context) throws InterruptedException {
        b.b().h(context);
    }

    public static void onPageEnd(String str) {
        if (TextUtils.isEmpty(str)) {
            UMLog.aq(p.f24419D, 0, "\\|");
        } else {
            b.b().c(str);
        }
    }

    public static void onPageStart(String str) {
        if (TextUtils.isEmpty(str)) {
            UMLog.aq(p.f24418C, 0, "\\|");
        } else {
            b.b().a(str);
        }
    }

    public static void onPause(Context context) {
        b.b().g(context);
    }

    public static void onProfileSignIn(String str) {
        onProfileSignIn("_adhoc", str);
    }

    public static void onProfileSignOff() {
        b.b().i();
    }

    public static void onResume(Context context) {
        if (context == null) {
            UMLog.aq(p.f24454n, 0, "\\|");
        } else {
            b.b().f(context);
        }
    }

    public static synchronized void registerABTestProperty(Context context, JSONArray jSONArray) {
        b.b().a(context, jSONArray);
    }

    public static void registerGlobalProperties(Context context, Map<String, Object> map) {
        getAgent().c(context, map);
    }

    public static void registerSuperProperty(Context context, String str, Object obj) {
        getAgent().a(context, str, obj);
    }

    public static void removeExposureView(View view, String str) {
        com.quick.qt.analytics.exposure.c.a().a(view, str);
    }

    public static void reportError(Context context, String str) {
        try {
            Class<?> cls = Class.forName("com.umeng.umcrash.UMCrash");
            Method declaredMethod = cls.getDeclaredMethod("generateCustomLog", String.class, String.class);
            if (declaredMethod != null) {
                declaredMethod.setAccessible(true);
                declaredMethod.invoke(cls, str, "DEFAULT");
            }
        } catch (Throwable unused) {
        }
    }

    public static void reportUserInfo(Context context, String str, String str2) {
        HashMap mapR = d.r("_user_email", str, "_user_mobile", str2);
        HashMap map = new HashMap();
        map.put("track_type", Integer.toString(1));
        b.b().a(context, "$$_user_profile", mapR, -1L, map, null, null);
    }

    public static void setAutoEventEnabled(boolean z10) {
        AutoTrackManager.getInstance().setAutoEventEnabled(z10);
    }

    public static void setExposureConfig(QTExposureConfig qTExposureConfig) {
        com.quick.qt.analytics.exposure.c.a().a(qTExposureConfig);
    }

    private static void setGameScenarioType(Context context) {
        b.b().a(context, EScenarioType.E_UM_GAME);
    }

    public static void setLocation(double d10, double d11) {
        b.b().a(d10, d11);
    }

    public static void setPageCollectionMode(PageMode pageMode) {
        b.b().a(pageMode);
    }

    public static void setPageProperty(Context context, String str, Map<String, Object> map) {
        b.b().a(context, str, map);
    }

    public static void setSecret(Context context, String str) {
        b.b().e(context, str);
    }

    public static void setTimerProperties(String str, Map<String, Object> map) {
        ai.a().a(str, map);
    }

    public static void setViewEventID(View view, String str) {
        AutoTrackManager.getInstance().setViewEventID(view, str);
    }

    public static void setViewProperties(View view, JSONObject jSONObject) {
        AutoTrackManager.getInstance().setViewProperties(view, jSONObject);
    }

    public static void skipMe(Context context, String str) {
        getAgent().j(context, str);
    }

    public static void unregisterGlobalProperty(Context context, String str) {
        getAgent().h(context, str);
    }

    public static void unregisterSuperProperty(Context context, String str) {
        getAgent().f(context, str);
    }

    public static void onEvent(Context context, String str, String str2) {
        b.b().a(context, str, str2, -1L, 1);
    }

    public static void onProfileSignIn(String str, String str2) {
        if (TextUtils.isEmpty(str2)) {
            UMLog.aq(p.f24460t, 0, "\\|");
            return;
        }
        if (str2.length() > 64) {
            UMLog.aq(p.f24461u, 0, "\\|");
            return;
        }
        if (TextUtils.isEmpty(str)) {
            b.b().a("_adhoc", str2);
        } else if (str.length() > 32) {
            UMLog.aq(p.f24462v, 0, "\\|");
        } else {
            b.b().a(str, str2);
        }
    }

    public static void onEvent(Context context, String str, Map<String, String> map) {
        if (map == null) {
            UMLog.aq(p.f24441a, 0, "\\|");
            return;
        }
        HashMap map2 = new HashMap();
        map2.put("track_type", Integer.toString(0));
        b.b().a(context, str, new HashMap(map), -1L, map2, null, null);
    }

    public static void reportError(Context context, Throwable th) {
        try {
            Class<?> cls = Class.forName("com.umeng.umcrash.UMCrash");
            Method declaredMethod = cls.getDeclaredMethod("generateCustomLog", Throwable.class, String.class);
            if (declaredMethod != null) {
                declaredMethod.setAccessible(true);
                declaredMethod.invoke(cls, th, "DEFAULT");
            }
        } catch (Throwable unused) {
        }
    }

    public static void onEventObject(Context context, String str, Map<String, Object> map, String str2) {
        if (map == null) {
            map = new HashMap<>();
        }
        Map<String, Object> map2 = map;
        if (map2.size() == 0) {
            map2.put(j.f24304T, "1");
        }
        HashMap map3 = new HashMap();
        map3.put("track_type", Integer.toString(0));
        if (!TextUtils.isEmpty(str2)) {
            map3.put(j.f24305U, str2);
        }
        b.b().a(context, str, map2, -1L, map3, null, null);
    }
}
