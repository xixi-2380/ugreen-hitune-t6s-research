package com.quick.qt.analytics.pro;

import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import com.aliyun.alink.linksdk.tools.ut.AUserTrack;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.UUID;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public class aj {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f23968a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f23969b;
    public long c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f23970d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f23971e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f23972f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Map<String, Object> f23973g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Map<String, Object> f23974h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f23975i;
    public long j;

    public aj() {
        this.f23968a = "";
        this.f23969b = "";
        this.c = 0L;
        this.f23970d = 0L;
        this.f23971e = 0L;
        this.f23972f = false;
        this.f23973g = new HashMap();
        this.f23974h = new HashMap();
        this.f23975i = 0L;
        this.j = 0L;
    }

    public JSONObject a() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(j.f24301Q, this.f23968a);
        jSONObject.put(AUserTrack.UTKEY_EVENT_NAME, this.f23969b);
        jSONObject.put(AUserTrack.UTKEY_START_TIME, this.c);
        jSONObject.put("lastPauseTime", this.f23970d);
        jSONObject.put("lastResumeTime", this.f23971e);
        jSONObject.put("isPaused", this.f23972f);
        jSONObject.put("createTime", this.f23975i);
        jSONObject.put("duration", this.j);
        JSONObject jSONObject2 = new JSONObject();
        Map<String, Object> map = this.f23973g;
        if (map != null) {
            for (Map.Entry<String, Object> entry : map.entrySet()) {
                if (entry.getValue() != null) {
                    jSONObject2.put(entry.getKey(), entry.getValue());
                }
            }
        }
        jSONObject.put(TmpConstant.DEVICE_MODEL_PROPERTIES, jSONObject2);
        JSONObject jSONObject3 = new JSONObject();
        Map<String, Object> map2 = this.f23974h;
        if (map2 != null) {
            for (Map.Entry<String, Object> entry2 : map2.entrySet()) {
                if (entry2.getValue() != null) {
                    jSONObject3.put(entry2.getKey(), entry2.getValue());
                }
            }
        }
        jSONObject.put(j.aq, jSONObject3);
        return jSONObject;
    }

    public void b() {
        if (this.f23972f) {
            return;
        }
        this.f23972f = true;
        this.j = (System.currentTimeMillis() - this.f23971e) + this.j;
        this.f23970d = System.currentTimeMillis();
    }

    public void c() {
        if (this.f23972f) {
            this.f23972f = false;
            this.f23971e = System.currentTimeMillis();
        }
    }

    public void d() {
        if (this.f23972f) {
            return;
        }
        this.j = (System.currentTimeMillis() - this.f23971e) + this.j;
    }

    public aj(String str) {
        this.f23968a = UUID.randomUUID().toString().replace("-", "");
        this.f23969b = str;
        this.c = System.currentTimeMillis();
        this.f23970d = System.currentTimeMillis();
        this.f23971e = System.currentTimeMillis();
        this.f23972f = false;
        this.f23973g = new HashMap();
        this.f23974h = new HashMap();
        this.f23975i = System.currentTimeMillis();
        this.j = 0L;
    }

    public static aj a(JSONObject jSONObject) throws JSONException {
        aj ajVar = new aj();
        ajVar.f23968a = jSONObject.optString(j.f24301Q);
        ajVar.f23969b = jSONObject.optString(AUserTrack.UTKEY_EVENT_NAME);
        ajVar.c = jSONObject.optLong(AUserTrack.UTKEY_START_TIME);
        ajVar.f23970d = jSONObject.optLong("lastPauseTime");
        ajVar.f23971e = jSONObject.optLong("lastResumeTime");
        ajVar.f23972f = jSONObject.optBoolean("isPaused");
        ajVar.f23975i = jSONObject.optLong("createTime");
        ajVar.j = jSONObject.optLong("duration");
        ajVar.f23973g = new HashMap();
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(TmpConstant.DEVICE_MODEL_PROPERTIES);
        if (jSONObjectOptJSONObject != null) {
            Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                Object objOpt = jSONObjectOptJSONObject.opt(next);
                if (objOpt != null) {
                    ajVar.f23973g.put(next, objOpt);
                }
            }
        }
        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject(j.aq);
        if (jSONObjectOptJSONObject2 != null) {
            Iterator<String> itKeys2 = jSONObjectOptJSONObject2.keys();
            while (itKeys2.hasNext()) {
                String next2 = itKeys2.next();
                Object objOpt2 = jSONObjectOptJSONObject2.opt(next2);
                if (objOpt2 != null) {
                    ajVar.f23974h.put(next2, objOpt2);
                }
            }
        }
        return ajVar;
    }
}
