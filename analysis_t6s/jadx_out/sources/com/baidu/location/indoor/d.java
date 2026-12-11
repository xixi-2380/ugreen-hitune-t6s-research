package com.baidu.location.indoor;

import android.content.SharedPreferences;
import android.text.TextUtils;
import android.util.Base64;
import java.util.ArrayList;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public CopyOnWriteArrayList<c> f16962a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public CopyOnWriteArrayList<x> f16963b;
    private SharedPreferences c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private a f16964d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f16965e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private c f16966f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f16967g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private String f16968h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private x f16969i;

    public class a extends com.baidu.location.e.g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f16970a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ d f16971b;

        @Override // com.baidu.location.e.g
        public void a(boolean z10) throws Throwable {
            if (z10 && !TextUtils.isEmpty(this.j)) {
                try {
                    byte[] bArrB = com.baidu.location.e.o.b(Base64.decode(new JSONObject(this.j).optString("data").getBytes(), 0));
                    String str = bArrB != null ? new String(bArrB, "UTF-8") : "";
                    JSONObject jSONObject = new JSONObject(str);
                    if (this.f16971b.c != null) {
                        this.f16971b.c.getString("Indoor-> BleWalkNavConfig_ver", "0");
                        String string = jSONObject.has("ver") ? jSONObject.getString("ver") : null;
                        SharedPreferences.Editor editorEdit = this.f16971b.c.edit();
                        editorEdit.putString("Indoor-> BleWalkNavConfig_data", str);
                        editorEdit.putString("Indoor-> BleWalkNavConfig_ver", string);
                        editorEdit.apply();
                        this.f16971b.a(str);
                        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
                        this.f16971b.f16967g = jCurrentTimeMillis;
                        editorEdit.putLong("Indoor-> BleWalkNavConfig_lastCheckTime", jCurrentTimeMillis);
                        editorEdit.putString("Indoor-> BleWalkNavConfig_cityCode", this.f16971b.f16968h);
                        editorEdit.apply();
                    }
                } catch (Exception unused) {
                }
            }
            Map<String, Object> map = this.k;
            if (map != null) {
                map.clear();
            }
            this.f16970a = false;
        }

        @Override // com.baidu.location.e.g
        public void b() {
            this.f16843i = 2;
            this.f16971b.c.getString("Indoor-> BleWalkNavConfig_ver", "0");
            this.k.put("ver", "0");
            this.k.put("newIn", "newIn");
            this.k.put("sdk", Float.valueOf(9.401f));
            this.k.put("stp", 1);
            this.k.put("city_code", this.f16971b.f16968h);
        }
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final d f16972a = new d(null);
    }

    private d() {
        this.c = null;
        this.f16964d = null;
        this.f16965e = false;
        this.f16966f = null;
        this.f16967g = 0L;
        this.f16968h = "";
        this.f16969i = null;
        this.f16968h = com.baidu.location.b.s.a().a("mapcity", "");
    }

    public synchronized c b() {
        return this.f16966f;
    }

    public /* synthetic */ d(e eVar) {
        this();
    }

    public static d a() {
        return b.f16972a;
    }

    private void b(ArrayList<x> arrayList) {
        CopyOnWriteArrayList<x> copyOnWriteArrayList = this.f16963b;
        if (copyOnWriteArrayList == null) {
            this.f16963b = new CopyOnWriteArrayList<>();
        } else if (copyOnWriteArrayList.size() > 0) {
            this.f16963b.clear();
        }
        if (arrayList.size() > 0) {
            this.f16963b.addAll(arrayList);
        }
    }

    private void b(JSONObject jSONObject, ArrayList<x> arrayList) {
        JSONArray jSONArrayOptJSONArray;
        if (!jSONObject.has("outdoor_loc_rect_info") || (jSONArrayOptJSONArray = jSONObject.optJSONArray("outdoor_loc_rect_info")) == null) {
            return;
        }
        for (int i3 = 0; i3 < jSONArrayOptJSONArray.length(); i3++) {
            arrayList.add(new x(jSONArrayOptJSONArray.optJSONObject(i3)));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.has("city_indoor_loc_rects")) {
                JSONArray jSONArray = jSONObject.getJSONArray("city_indoor_loc_rects");
                if (jSONArray.length() > 0) {
                    ArrayList<c> arrayList = new ArrayList<>();
                    ArrayList<x> arrayList2 = new ArrayList<>();
                    for (int i3 = 0; i3 < jSONArray.length(); i3++) {
                        JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i3);
                        if (jSONObjectOptJSONObject != null) {
                            if (jSONObjectOptJSONObject.has("city_code")) {
                                jSONObjectOptJSONObject.optString("city_code");
                            }
                            a(jSONObjectOptJSONObject, arrayList);
                            b(jSONObjectOptJSONObject, arrayList2);
                        }
                    }
                    a(arrayList);
                    b(arrayList2);
                }
            }
        } catch (Exception unused) {
        }
    }

    private void a(ArrayList<c> arrayList) {
        CopyOnWriteArrayList<c> copyOnWriteArrayList = this.f16962a;
        if (copyOnWriteArrayList == null) {
            this.f16962a = new CopyOnWriteArrayList<>();
        } else if (copyOnWriteArrayList.size() > 0) {
            this.f16962a.clear();
        }
        if (arrayList.size() > 0) {
            this.f16962a.addAll(arrayList);
        }
    }

    private void a(JSONObject jSONObject, ArrayList<c> arrayList) {
        JSONArray jSONArrayOptJSONArray;
        if (!jSONObject.has("indoor_loc_rect_info") || (jSONArrayOptJSONArray = jSONObject.optJSONArray("indoor_loc_rect_info")) == null) {
            return;
        }
        for (int i3 = 0; i3 < jSONArrayOptJSONArray.length(); i3++) {
            arrayList.add(new c(jSONArrayOptJSONArray.optJSONObject(i3)));
        }
    }
}
