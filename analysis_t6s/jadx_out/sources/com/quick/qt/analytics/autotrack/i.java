package com.quick.qt.analytics.autotrack;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import com.quick.qt.analytics.CoreProtocol;
import com.quick.qt.commonsdk.debug.UMRTLog;
import com.quick.qt.commonsdk.framework.UMWorkDispatch;
import com.quick.qt.commonsdk.service.UMGlobalContext;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public class i implements n {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static JSONArray f23784b = new JSONArray();
    private static Object c = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final HashMap<Integer, a> f23785a = new HashMap<>();

    private void f(Object obj) {
        a aVar;
        try {
            String str = "";
            Context appContext = UMGlobalContext.getAppContext();
            int iHashCode = obj.hashCode();
            if (!this.f23785a.containsKey(Integer.valueOf(iHashCode)) || (aVar = this.f23785a.get(Integer.valueOf(iHashCode))) == null) {
                return;
            }
            String strH = aVar.h();
            UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> call offerManualPageUrl in trackAppPageLeave. url = " + strH);
            com.quick.qt.analytics.b.a(appContext, strH);
            long jA = aVar.a();
            String strG = aVar.g();
            Map<String, Object> mapD = com.quick.qt.analytics.b.d(appContext);
            if (mapD != null && mapD.containsKey(com.quick.qt.analytics.pro.j.f24293I)) {
                str = (String) mapD.get(com.quick.qt.analytics.pro.j.f24293I);
            }
            String strD = aVar.d();
            String strE = aVar.e();
            Map<String, String> mapF = aVar.f();
            long jCurrentTimeMillis = System.currentTimeMillis() - jA;
            this.f23785a.remove(Integer.valueOf(iHashCode));
            synchronized (c) {
                try {
                    JSONObject jSONObject = new JSONObject();
                    if (TextUtils.isEmpty(strD)) {
                        jSONObject.put("page_name", "");
                    } else {
                        jSONObject.put("page_name", strD);
                    }
                    jSONObject.put("url", strH);
                    jSONObject.put("duration", jCurrentTimeMillis);
                    jSONObject.put("page_start", jA);
                    jSONObject.put("track_type", Integer.toString(1));
                    jSONObject.put(com.quick.qt.analytics.pro.j.f24293I, str);
                    if (TextUtils.isEmpty(strE)) {
                        jSONObject.put(com.quick.qt.analytics.pro.j.f24291G, "");
                    } else {
                        jSONObject.put(com.quick.qt.analytics.pro.j.f24291G, strE);
                    }
                    jSONObject.put(com.quick.qt.analytics.pro.j.f24296L, strG);
                    jSONObject.put(com.quick.qt.analytics.pro.j.f24297M, "Fragment");
                    if (mapF != null && mapF.size() > 0) {
                        JSONObject jSONObject2 = new JSONObject();
                        Iterator<Map.Entry<String, String>> it = mapF.entrySet().iterator();
                        while (it.hasNext()) {
                            String key = it.next().getKey();
                            jSONObject2.put(key, mapF.get(key));
                        }
                        jSONObject.put(com.quick.qt.analytics.pro.j.ao, jSONObject2);
                    }
                    if (TextUtils.isEmpty(strD)) {
                        jSONObject.put("page_name", strH);
                    }
                    if (TextUtils.isEmpty(strE)) {
                        jSONObject.put(com.quick.qt.analytics.pro.j.f24291G, str);
                    }
                    f23784b.put(jSONObject);
                    if (TextUtils.isEmpty(strD)) {
                        e.d(strH);
                    } else {
                        e.d(strD);
                    }
                    e.c(strH);
                    if (f23784b.length() > 0) {
                        a();
                    }
                } catch (Throwable unused) {
                }
                try {
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    private void g(Object obj) {
        try {
            JSONObject jSONObject = new JSONObject();
            c.a(jSONObject, obj, (Activity) null);
            String strOptString = jSONObject.optString(b.f23760o);
            Context appContext = UMGlobalContext.getAppContext();
            UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> call offerManualEkvUrl in trackFragmentStart. url = " + strOptString);
            com.quick.qt.analytics.b.b(appContext, strOptString);
            String strOptString2 = jSONObject.optString(b.f23762q);
            a aVar = new a(System.currentTimeMillis(), e.b(), "");
            aVar.d(strOptString);
            aVar.c(strOptString2);
            if (obj instanceof PageAutoTracker) {
                PageAutoTracker pageAutoTracker = (PageAutoTracker) obj;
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
                this.f23785a.put(Integer.valueOf(obj.hashCode()), aVar);
                if (!TextUtils.isEmpty(pageName)) {
                    e.a(pageName);
                }
            } else {
                this.f23785a.put(Integer.valueOf(obj.hashCode()), aVar);
            }
            e.b(strOptString);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // com.quick.qt.analytics.autotrack.n
    public void a(Object obj) {
    }

    @Override // com.quick.qt.analytics.autotrack.n
    public void b(Object obj) {
    }

    @Override // com.quick.qt.analytics.autotrack.n
    public void c(Object obj) {
        if (j.a(obj)) {
            g(obj);
        }
    }

    @Override // com.quick.qt.analytics.autotrack.n
    public void d(Object obj) {
        try {
            if (this.f23785a.containsKey(Integer.valueOf(obj.hashCode()))) {
                f(obj);
            }
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    private static void b(Context context) {
        String string;
        if (context != null) {
            try {
                synchronized (c) {
                    string = f23784b.toString();
                    f23784b = new JSONArray();
                }
                if (string.length() > 0) {
                    JSONArray jSONArray = new JSONArray(string);
                    if (jSONArray.length() > 0) {
                        if (AutoTrackManager.getInstance().isFragmentPageCollectionEnabled()) {
                            UMWorkDispatch.sendEvent(context, 4118, CoreProtocol.getInstance(context), jSONArray);
                        } else {
                            UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> Fragment页面数据自动采集功能未使能，Fg Pv事件被忽略。");
                        }
                    }
                }
            } catch (Throwable unused) {
            }
        }
    }

    @Override // com.quick.qt.analytics.autotrack.n
    public void a(Object obj, View view, Bundle bundle) {
    }

    public static void a(Context context) {
        b(context);
    }

    @Override // com.quick.qt.analytics.autotrack.n
    public void a(Object obj, boolean z10) {
        if (j.a(obj)) {
            g(obj);
        } else {
            f(obj);
        }
    }

    private void a() {
        try {
            b(UMGlobalContext.getAppContext());
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // com.quick.qt.analytics.autotrack.n
    public void b(Object obj, boolean z10) {
        if (j.a(obj)) {
            g(obj);
        } else {
            f(obj);
        }
    }

    @Override // com.quick.qt.analytics.autotrack.n
    public void e(Object obj) {
    }
}
