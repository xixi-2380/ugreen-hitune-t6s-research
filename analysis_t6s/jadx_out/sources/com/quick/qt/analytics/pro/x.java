package com.quick.qt.analytics.pro;

import android.content.Context;
import com.quick.qt.commonsdk.framework.UMEnvelopeBuild;
import com.quick.qt.commonsdk.service.UMGlobalContext;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int f24555a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int f24556b = 1;
    private static final int c = 2;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f24557d = 3;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f24558e;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final x f24559a = new x();

        private a() {
        }
    }

    public static x a() {
        return a.f24559a;
    }

    private JSONArray c() {
        JSONArray jSONArray = new JSONArray();
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("id", ah.a().d(UMGlobalContext.getAppContext(null)));
            jSONObject.put(j.f24328p, jCurrentTimeMillis);
            jSONArray.put(jSONObject);
        } catch (JSONException unused) {
        }
        return jSONArray;
    }

    public void b(JSONObject jSONObject, Context context) {
        int iA = a(context);
        if (iA == 1) {
            if (jSONObject.has(j.af)) {
                jSONObject.remove(j.af);
            }
            if (jSONObject.has(j.f24326n)) {
                try {
                    JSONArray jSONArray = jSONObject.getJSONArray(j.f24326n);
                    int length = jSONArray.length();
                    for (int i3 = 0; i3 < length; i3++) {
                        JSONObject jSONObject2 = jSONArray.getJSONObject(i3);
                        if (jSONObject2.has(j.aZ)) {
                            jSONObject2.remove(j.aZ);
                        }
                        if (jSONObject2.has(j.f24316bb)) {
                            jSONObject2.remove(j.f24316bb);
                        }
                    }
                } catch (JSONException unused) {
                }
            }
            o.a(context).a(false, true);
            return;
        }
        if (iA == 2) {
            if (jSONObject.has(j.af)) {
                jSONObject.remove(j.af);
            }
            if (jSONObject.has(j.f24326n)) {
                jSONObject.remove(j.f24326n);
            }
            try {
                jSONObject.put(j.f24326n, c());
            } catch (Exception unused2) {
            }
            o.a(context).a(false, true);
            return;
        }
        if (iA == 3) {
            if (jSONObject.has(j.af)) {
                jSONObject.remove(j.af);
            }
            jSONObject.remove(j.f24326n);
            o.a(context).a(false, true);
        }
    }

    private x() {
        this.f24558e = 60000L;
    }

    public int a(Context context) {
        return Integer.valueOf(UMEnvelopeBuild.imprintProperty(context, "defcon", String.valueOf(0))).intValue();
    }

    private void a(JSONObject jSONObject, boolean z10) {
        if (!z10 && jSONObject.has(j.f24326n)) {
            jSONObject.remove(j.f24326n);
        }
        if (jSONObject.has(j.af)) {
            jSONObject.remove(j.af);
        }
        if (jSONObject.has(j.ai)) {
            jSONObject.remove(j.ai);
        }
        if (jSONObject.has(j.am)) {
            jSONObject.remove(j.am);
        }
        if (jSONObject.has(j.ay)) {
            jSONObject.remove(j.ay);
        }
        if (jSONObject.has(j.af)) {
            jSONObject.remove(j.af);
        }
        if (jSONObject.has("userlevel")) {
            jSONObject.remove("userlevel");
        }
    }

    public void a(JSONObject jSONObject, Context context) {
        int iA = a(context);
        if (iA == 1) {
            a(jSONObject, true);
            o.a(context).b(false, true);
        } else {
            if (iA == 2) {
                jSONObject.remove(j.f24326n);
                try {
                    jSONObject.put(j.f24326n, b());
                } catch (Exception unused) {
                }
                a(jSONObject, true);
                o.a(context).b(false, true);
                return;
            }
            if (iA == 3) {
                a(jSONObject, false);
                o.a(context).b(false, true);
            }
        }
    }

    private JSONArray b() {
        JSONArray jSONArray = new JSONArray();
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("id", ah.a().a(UMGlobalContext.getAppContext(null)));
            jSONObject.put(j.f24328p, jCurrentTimeMillis);
            jSONObject.put(j.f24329q, jCurrentTimeMillis + 60000);
            jSONObject.put("duration", 60000L);
            jSONArray.put(jSONObject);
        } catch (JSONException unused) {
        }
        return jSONArray;
    }
}
