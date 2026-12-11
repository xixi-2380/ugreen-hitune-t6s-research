package com.quick.qt.spm.ext;

import android.text.TextUtils;
import com.quick.qt.analytics.pro.j;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public class e implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f25124a = "{\"result\":{},\"msg\":\"UA_SUCCESS\",\"code\":0}";

    @Override // com.quick.qt.spm.ext.b
    public JSONObject a(String str, String str2, JSONObject jSONObject) {
        return a();
    }

    public Map<String, Object> b(JSONObject jSONObject) {
        Map<String, Object> mapE = null;
        JSONObject jSONObjectOptJSONObject = jSONObject.has(j.ao) ? jSONObject.optJSONObject(j.ao) : null;
        if (jSONObjectOptJSONObject != null) {
            try {
                mapE = e(jSONObjectOptJSONObject);
            } catch (Throwable unused) {
            }
        }
        if (mapE != null && mapE.size() == 0) {
            mapE.put("$$_ignore", "1");
        }
        return mapE;
    }

    public Map<String, Object> c(JSONObject jSONObject) {
        if (!jSONObject.has(j.ap)) {
            return d.a().i();
        }
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(j.ap);
        if (jSONObjectOptJSONObject == null) {
            return null;
        }
        try {
            return e(jSONObjectOptJSONObject);
        } catch (Throwable unused) {
            return null;
        }
    }

    public Map<String, Object> d(JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject = jSONObject.has(j.aq) ? jSONObject.optJSONObject(j.aq) : null;
        if (jSONObjectOptJSONObject != null) {
            try {
                return e(jSONObjectOptJSONObject);
            } catch (Throwable unused) {
            }
        }
        return null;
    }

    public Map<String, Object> e(JSONObject jSONObject) {
        Object obj;
        HashMap map = new HashMap();
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            try {
                String strValueOf = String.valueOf(itKeys.next());
                if (!TextUtils.isEmpty(strValueOf) && (obj = jSONObject.get(strValueOf)) != null) {
                    if (obj instanceof JSONObject) {
                        map.put(strValueOf, obj.toString());
                    } else {
                        map.put(strValueOf, obj);
                    }
                }
            } catch (Exception unused) {
            }
        }
        return map;
    }

    public JSONObject a() {
        try {
            return new JSONObject(f25124a);
        } catch (JSONException unused) {
            return null;
        }
    }

    public Map<String, Object> a(JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject;
        if (jSONObject.has("sdkArgs")) {
            jSONObjectOptJSONObject = jSONObject.optJSONObject("sdkArgs");
            try {
                if (jSONObject.has("_bridgeName")) {
                    jSONObjectOptJSONObject.put("_bridgeName", jSONObject.optString("_bridgeName"));
                }
                if (jSONObject.has("_bridgeVersion")) {
                    jSONObjectOptJSONObject.put("_bridgeVersion", jSONObject.optString("_bridgeVersion"));
                }
            } catch (Throwable unused) {
            }
        } else {
            jSONObjectOptJSONObject = null;
        }
        if (jSONObjectOptJSONObject == null) {
            return null;
        }
        try {
            return e(jSONObjectOptJSONObject);
        } catch (Throwable unused2) {
            return null;
        }
    }
}
