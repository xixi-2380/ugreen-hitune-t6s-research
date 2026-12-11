package com.quick.qt.analytics.exposure;

import android.app.Activity;
import android.text.TextUtils;
import android.view.View;
import com.quick.qt.analytics.autotrack.ClickTracker;
import com.quick.qt.analytics.autotrack.o;
import com.quick.qt.analytics.autotrack.s;
import com.quick.qt.analytics.autotrack.t;
import com.quick.qt.analytics.autotrack.u;
import com.quick.qt.commonsdk.debug.UMRTLog;
import com.quick.qt.commonsdk.service.UMGlobalContext;
import com.quick.qt.commonsdk.statistics.common.MLog;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public class i implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f23899b = "StayDurationRunnable";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final d f23900a;

    public i(d dVar) {
        this.f23900a = dVar;
    }

    private static void a(String str, JSONObject jSONObject, Map<String, Object> map) {
        HashMap map2;
        if (jSONObject == null) {
            return;
        }
        if (map == null || map.size() == 0) {
            map2 = new HashMap();
        } else {
            map2 = new HashMap(map);
            if (map.containsKey(com.quick.qt.analytics.autotrack.b.f23763r)) {
                map2.remove(com.quick.qt.analytics.autotrack.b.f23763r);
            }
        }
        HashMap map3 = map2;
        map3.put("$$_ignore", "2");
        HashMap map4 = new HashMap();
        JSONObject jSONObject2 = new JSONObject();
        ClickTracker.transferProtocolKey(jSONObject, jSONObject2);
        o.a(jSONObject2, map4);
        com.quick.qt.analytics.b.b().a(UMGlobalContext.getAppContext(), str, map3, -1L, map4, null, null);
    }

    private void b(d dVar) {
        dVar.a(true);
        dVar.b(true);
        dVar.d(false);
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            try {
                if (c.a().b()) {
                    HashMap map = this.f23900a.b().getProperties() != null ? new HashMap(this.f23900a.b().getProperties()) : new HashMap();
                    JSONObject jSONObject = new JSONObject();
                    View viewE = this.f23900a.e();
                    if (viewE != null) {
                        String event = this.f23900a.b().getEvent();
                        Object canonicalName = viewE.getClass().getCanonicalName();
                        Object objF = u.f(viewE);
                        Object objC = com.quick.qt.analytics.autotrack.e.c();
                        jSONObject.put(com.quick.qt.analytics.autotrack.b.c, Integer.toString(1));
                        jSONObject.put(com.quick.qt.analytics.autotrack.b.f23751d, com.quick.qt.analytics.autotrack.b.f23765t);
                        jSONObject.put(com.quick.qt.analytics.autotrack.b.f23761p, objC);
                        jSONObject.put(com.quick.qt.analytics.autotrack.b.f23757l, canonicalName);
                        jSONObject.put(com.quick.qt.analytics.autotrack.b.f23756i, objF);
                        Activity activityA = u.a(viewE.getContext(), viewE);
                        Object objA = com.quick.qt.analytics.autotrack.c.a(viewE, activityA);
                        if (activityA != null) {
                            MLog.i(f23899b, "activity is not null.");
                            com.quick.qt.analytics.autotrack.c.a(com.quick.qt.analytics.autotrack.c.a(activityA), jSONObject);
                            String string = jSONObject.getString(com.quick.qt.analytics.autotrack.b.f23758m);
                            String string2 = jSONObject.getString(com.quick.qt.analytics.autotrack.b.f23760o);
                            if (TextUtils.isEmpty(string)) {
                                jSONObject.put(com.quick.qt.analytics.autotrack.b.f23758m, string2);
                            }
                            if (TextUtils.isEmpty(jSONObject.getString(com.quick.qt.analytics.autotrack.b.f23759n))) {
                                jSONObject.put(com.quick.qt.analytics.autotrack.b.f23759n, objC);
                            }
                            if (viewE.getId() != -1) {
                                String resourceEntryName = activityA.getResources().getResourceEntryName(viewE.getId());
                                if (!TextUtils.isEmpty(resourceEntryName)) {
                                    jSONObject.put(com.quick.qt.analytics.autotrack.b.f23752e, resourceEntryName);
                                }
                            }
                            if (objA != null) {
                                com.quick.qt.analytics.autotrack.c.a(jSONObject, objA, activityA);
                            }
                        }
                        s sVarA = t.a().a(viewE);
                        if (sVarA != null) {
                            a(jSONObject, sVarA);
                            String strD = sVarA.d();
                            if (!TextUtils.isEmpty(strD)) {
                                jSONObject.put(com.quick.qt.analytics.autotrack.b.f23754g, strD);
                            }
                            jSONObject.put(com.quick.qt.analytics.autotrack.b.f23753f, sVarA.e());
                        }
                        s sVarG = u.g(viewE);
                        jSONObject.put(com.quick.qt.analytics.autotrack.b.f23754g, sVarG.d());
                        jSONObject.put(com.quick.qt.analytics.autotrack.b.f23753f, sVarG.e());
                        UMRTLog.i(f23899b, "StayDurationRunnable ----------- need Exp JSON :" + jSONObject.toString());
                        a(event, jSONObject, map);
                        a(this.f23900a);
                    }
                }
            } catch (Exception e10) {
                MLog.e(e10);
            }
        } finally {
            b(this.f23900a);
        }
    }

    private void a(final d dVar) {
        try {
            final QTExposureConfig.ExposureCallback callback = dVar.b().getExposureConfig().getCallback();
            if (callback == null || com.quick.qt.analytics.autotrack.f.a().c() == null) {
                return;
            }
            com.quick.qt.analytics.autotrack.f.a().c().post(new Runnable() { // from class: com.quick.qt.analytics.exposure.i.1
                @Override // java.lang.Runnable
                public void run() {
                    callback.onExposure(dVar.e());
                }
            });
        } catch (Exception e10) {
            MLog.e(e10);
        }
    }

    private void a(JSONObject jSONObject, s sVar) throws JSONException {
        if (!TextUtils.isEmpty(sVar.c())) {
            jSONObject.put(com.quick.qt.analytics.autotrack.b.j, sVar.c());
        }
        if (TextUtils.isEmpty(sVar.a())) {
            return;
        }
        jSONObject.put(com.quick.qt.analytics.autotrack.b.f23755h, sVar.a());
    }
}
