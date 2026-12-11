package com.quick.qt.analytics.pro;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import com.quick.qt.analytics.AnalyticsConfig;
import com.quick.qt.analytics.CoreProtocol;
import com.quick.qt.analytics.MobclickAgent;
import com.quick.qt.analytics.autotrack.PageAutoTracker;
import com.quick.qt.analytics.vshelper.PageNameMonitor;
import com.quick.qt.commonsdk.config.FieldManager;
import com.quick.qt.commonsdk.debug.UMRTLog;
import com.quick.qt.commonsdk.framework.UMWorkDispatch;
import com.quick.qt.commonsdk.service.UMGlobalContext;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static String f24465a;
    boolean c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    Application.ActivityLifecycleCallbacks f24476d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Map<String, com.quick.qt.analytics.autotrack.a> f24477e;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Handler f24478i;
    private boolean j;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private com.quick.qt.analytics.vshelper.a f24479q;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static JSONArray f24467f = new JSONArray();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static Object f24468g = new Object();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static Application f24469h = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static MobclickAgent.PageMode f24466b = MobclickAgent.PageMode.AUTO;
    private static boolean k = true;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static Object f24470l = new Object();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static bf f24471m = new com.quick.qt.analytics.vshelper.b();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static bf f24472n = new ae();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static bf f24473o = new com.quick.qt.analytics.share.c();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static bg f24474p = bg.a();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static HashSet<String> f24475r = new HashSet<>();

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final r f24484a = new r();

        private a() {
        }
    }

    private void i() {
        if (this.j) {
            return;
        }
        this.j = true;
        if (f24469h != null) {
            f24469h.registerActivityLifecycleCallbacks(this.f24476d);
            f24474p.a(ac.d());
            f24474p.a(ad.d());
            f24469h.registerActivityLifecycleCallbacks(f24474p);
        }
    }

    public void c(Context context) {
    }

    private r() {
        this.f24477e = new HashMap();
        this.f24478i = null;
        this.j = false;
        this.c = false;
        this.f24479q = PageNameMonitor.getInstance();
        this.f24476d = new Application.ActivityLifecycleCallbacks() { // from class: com.quick.qt.analytics.pro.r.1
            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityCreated(Activity activity, Bundle bundle) {
                r.f24472n.a(activity, bundle);
                r.f24473o.a(activity, bundle);
                r.f24471m.a(activity, bundle);
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityPaused(final Activity activity) {
                if (FieldManager.allow(com.quick.qt.commonsdk.utils.b.f25036F)) {
                    UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> onActivityPaused: FirstResumeTrigger enabled.");
                    synchronized (r.f24470l) {
                        try {
                            if (r.k) {
                                return;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                } else {
                    UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> onActivityPaused: FirstResumeTrigger disabled.");
                }
                if (r.f24466b != MobclickAgent.PageMode.AUTO) {
                    return;
                }
                final String str = activity.getPackageName() + "." + activity.getLocalClassName();
                final Context applicationContext = activity.getApplicationContext();
                if (r.this.f24478i != null) {
                    r.this.f24478i.post(new Runnable() { // from class: com.quick.qt.analytics.pro.r.1.1
                        @Override // java.lang.Runnable
                        public void run() {
                            UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> call offerManualPageUrl in onActivityPaused. url = " + r.f24465a);
                            if (AnalyticsConfig.shouldIgnoreFgActivityUrl) {
                                Map<String, Object> mapD = com.quick.qt.analytics.b.d(applicationContext);
                                if (mapD != null && mapD.containsKey("url")) {
                                    String str2 = (String) mapD.get("url");
                                    if (!TextUtils.isEmpty(str2) && str2.contains("|")) {
                                        if (!str.equalsIgnoreCase(str2.substring(0, str2.indexOf("|")))) {
                                            com.quick.qt.analytics.b.a(applicationContext, r.f24465a);
                                        }
                                    } else {
                                        com.quick.qt.analytics.b.a(applicationContext, r.f24465a);
                                    }
                                }
                            } else {
                                com.quick.qt.analytics.b.a(applicationContext, r.f24465a);
                            }
                            r.this.c(activity);
                            com.quick.qt.analytics.b.b().h();
                            r.this.c = false;
                            r.f24472n.d(activity);
                            r.f24473o.d(activity);
                            r.f24471m.d(activity);
                        }
                    });
                }
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityResumed(Activity activity) {
                if (FieldManager.allow(com.quick.qt.commonsdk.utils.b.f25036F)) {
                    UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> onActivityResumed: FirstResumeTrigger enabled.");
                    synchronized (r.f24470l) {
                        try {
                            if (r.k) {
                                boolean unused = r.k = false;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    r.this.a(activity);
                } else {
                    UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> onActivityResumed: FirstResumeTrigger disabled.");
                    r.this.a(activity);
                }
                r.f24472n.c(activity);
                r.f24473o.c(activity);
                r.f24471m.c(activity);
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityStopped(Activity activity) {
                String str = r.f24465a;
                MobclickAgent.PageMode pageMode = MobclickAgent.PageMode.AUTO;
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityDestroyed(Activity activity) {
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityStarted(Activity activity) {
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
            }
        };
        synchronized (this) {
            try {
                if (f24469h != null) {
                    if (this.f24478i == null) {
                        this.f24478i = new Handler();
                    }
                    i();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void b(Context context) {
        if (context != null) {
            try {
                String str = "";
                if (context instanceof Activity) {
                    str = context.getPackageName() + "." + ((Activity) context).getLocalClassName();
                }
                if (TextUtils.isEmpty(str)) {
                    return;
                }
                f24475r.add(str);
            } catch (Throwable unused) {
            }
        }
    }

    public static void d(Context context) {
        String string;
        if (context != null) {
            try {
                synchronized (f24468g) {
                    string = f24467f.toString();
                    f24467f = new JSONArray();
                }
                if (string.length() > 0) {
                    JSONArray jSONArray = new JSONArray(string);
                    if (jSONArray.length() > 0) {
                        UMWorkDispatch.sendEvent(context, 4118, CoreProtocol.getInstance(context), jSONArray);
                    }
                }
            } catch (Throwable unused) {
            }
        }
    }

    public void c() {
        c((Activity) null);
        b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c(Activity activity) {
        long j;
        Map<String, String> mapF;
        long jCurrentTimeMillis;
        com.quick.qt.analytics.autotrack.a aVar;
        try {
            String str = "";
            String str2 = "";
            String str3 = "";
            String str4 = "";
            Context appContext = UMGlobalContext.getAppContext();
            synchronized (this.f24477e) {
                try {
                    if (f24465a == null && activity != null) {
                        f24465a = activity.getPackageName() + "." + activity.getLocalClassName();
                    }
                    if (f24475r.contains(f24465a)) {
                        UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> onPageEnd:自动页面采集 忽略页面: " + f24465a);
                        this.f24477e.remove(f24465a);
                        return;
                    }
                    if (TextUtils.isEmpty(f24465a) || !this.f24477e.containsKey(f24465a) || (aVar = this.f24477e.get(f24465a)) == null) {
                        j = 0;
                        mapF = null;
                        jCurrentTimeMillis = 0;
                    } else {
                        long jA = aVar.a();
                        String strD = aVar.d();
                        String strE = aVar.e();
                        mapF = aVar.f();
                        jCurrentTimeMillis = System.currentTimeMillis() - jA;
                        this.f24477e.remove(f24465a);
                        str3 = strD;
                        str4 = strE;
                        j = jA;
                    }
                    synchronized (f24468g) {
                        try {
                            JSONObject jSONObject = new JSONObject();
                            if (!TextUtils.isEmpty(str3)) {
                                jSONObject.put("page_name", str3);
                            } else {
                                jSONObject.put("page_name", "");
                            }
                            jSONObject.put("duration", jCurrentTimeMillis);
                            jSONObject.put("page_start", j);
                            jSONObject.put("track_type", Integer.toString(1));
                            String currentActivityName = PageNameMonitor.getInstance().getCurrentActivityName();
                            if (!TextUtils.isEmpty(currentActivityName)) {
                                jSONObject.put("url", currentActivityName);
                            }
                            jSONObject.put(j.f24293I, "");
                            if (!TextUtils.isEmpty(str4)) {
                                jSONObject.put(j.f24291G, str4);
                            } else {
                                jSONObject.put(j.f24291G, "");
                            }
                            String strC = com.quick.qt.analytics.autotrack.c.c(activity);
                            if (TextUtils.isEmpty(strC)) {
                                jSONObject.put(j.f24296L, "");
                            } else {
                                jSONObject.put(j.f24296L, strC);
                            }
                            jSONObject.put(j.f24297M, "Activity");
                            if (mapF != null && mapF.size() > 0) {
                                JSONObject jSONObject2 = new JSONObject();
                                Iterator<Map.Entry<String, String>> it = mapF.entrySet().iterator();
                                while (it.hasNext()) {
                                    String key = it.next().getKey();
                                    jSONObject2.put(key, mapF.get(key));
                                }
                                jSONObject.put(j.ao, jSONObject2);
                            }
                            Map<String, Object> mapD = com.quick.qt.analytics.b.d(appContext);
                            if (mapD != null) {
                                if (mapD.containsKey(j.f24293I)) {
                                    str2 = (String) mapD.get(j.f24293I);
                                }
                                if (mapD.containsKey("url")) {
                                    str = (String) mapD.get("url");
                                }
                            }
                            if (TextUtils.isEmpty(str)) {
                                str = str2;
                                str2 = "";
                            }
                            jSONObject.put(j.f24293I, str2);
                            jSONObject.put("url", str);
                            if (TextUtils.isEmpty(str3)) {
                                jSONObject.put("page_name", str);
                            }
                            if (TextUtils.isEmpty(str4)) {
                                jSONObject.put(j.f24291G, str2);
                            }
                            f24467f.put(jSONObject);
                            if (!TextUtils.isEmpty(str3)) {
                                com.quick.qt.analytics.autotrack.e.d(str3);
                            } else {
                                com.quick.qt.analytics.autotrack.e.d(f24465a);
                            }
                            com.quick.qt.analytics.autotrack.e.c(currentActivityName);
                        } catch (Throwable unused) {
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (Throwable unused2) {
        }
    }

    public boolean a() {
        return this.j;
    }

    public static synchronized r a(Context context) {
        try {
            if (f24469h == null && context != null) {
                if (context instanceof Activity) {
                    f24469h = ((Activity) context).getApplication();
                } else if (context instanceof Application) {
                    f24469h = (Application) context;
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return a.f24484a;
    }

    public void b() {
        this.j = false;
        if (f24469h != null) {
            f24469h.unregisterActivityLifecycleCallbacks(this.f24476d);
            f24469h = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Activity activity) {
        if (f24466b == MobclickAgent.PageMode.AUTO && activity != null) {
            String str = activity.getPackageName() + "." + activity.getLocalClassName();
            UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> call offerManualEkvUrl in onActivityResumedInner. url = " + str);
            com.quick.qt.analytics.b.b(activity.getApplicationContext(), str);
            this.f24479q.activityResume(str);
            if (this.c) {
                this.c = false;
                if (!TextUtils.isEmpty(f24465a)) {
                    if (f24465a.equals(str)) {
                        return;
                    }
                    b(activity);
                    synchronized (f24470l) {
                        com.quick.qt.analytics.b.b().g();
                    }
                    return;
                }
                f24465a = str;
                return;
            }
            b(activity);
            synchronized (f24470l) {
                com.quick.qt.analytics.b.b().g();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void b(Activity activity) {
        String str = activity.getPackageName() + "." + activity.getLocalClassName();
        f24465a = str;
        if (f24475r.contains(str)) {
            UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> onPageStart:自动页面采集 忽略页面: " + f24465a);
            return;
        }
        synchronized (this.f24477e) {
            try {
                com.quick.qt.analytics.autotrack.a aVar = new com.quick.qt.analytics.autotrack.a(System.currentTimeMillis(), com.quick.qt.analytics.autotrack.e.b(), "");
                if (activity instanceof PageAutoTracker) {
                    PageAutoTracker pageAutoTracker = (PageAutoTracker) activity;
                    String pageName = pageAutoTracker.getPageName();
                    String refPageName = pageAutoTracker.getRefPageName();
                    Map<String, String> trackProperties = pageAutoTracker.getTrackProperties();
                    if (!TextUtils.isEmpty(pageName)) {
                        aVar.a(pageName);
                    }
                    if (!TextUtils.isEmpty(refPageName)) {
                        aVar.b(refPageName);
                    }
                    if (trackProperties != null && trackProperties.size() > 0) {
                        HashMap map = new HashMap();
                        map.putAll(trackProperties);
                        aVar.a(map);
                    }
                    this.f24477e.put(f24465a, aVar);
                    if (!TextUtils.isEmpty(pageName)) {
                        com.quick.qt.analytics.autotrack.e.a(pageName);
                    }
                    com.quick.qt.analytics.autotrack.e.b(f24465a);
                } else {
                    this.f24477e.put(f24465a, aVar);
                    com.quick.qt.analytics.autotrack.e.b(f24465a);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
