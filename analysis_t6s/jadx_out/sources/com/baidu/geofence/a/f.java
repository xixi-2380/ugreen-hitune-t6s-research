package com.baidu.geofence.a;

import android.content.Context;
import android.text.TextUtils;
import com.baidu.geofence.GeoFence;
import com.baidu.geofence.GeoFenceClient;
import com.baidu.geofence.GeoFenceListener;
import com.baidu.geofence.PoiItem;
import com.baidu.geofence.model.DPoint;
import com.baidu.lbsapi.auth.LBSAuthManager;
import com.baidu.lbsapi.auth.LBSAuthManagerListener;
import com.baidu.location.b.x;
import com.baidu.location.e.o;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.ExecutorService;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class f extends com.baidu.location.e.g implements LBSAuthManagerListener {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f15959b;
    private String c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f15960d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f15961e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private DPoint f15962f;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private float f15963r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f15964s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private String f15965t;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private GeoFenceListener f15967v;
    private String w;
    private ArrayList<GeoFence> x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private Context f15968y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private a f15969z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f15958a = "https://api.map.baidu.com/sdkproxy/v2/lbs_locsdk/place/v2/search";

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f15966u = false;

    public interface a {
        void a(int i3, ArrayList<PoiItem> arrayList);
    }

    public f(Context context, boolean z10, GeoFenceListener geoFenceListener, ArrayList<GeoFence> arrayList) {
        this.k = new HashMap();
        this.f15961e = z10;
        this.x = arrayList;
        this.f15967v = geoFenceListener;
        this.f15968y = context;
        LBSAuthManager.getInstance(context).authenticate(false, "lbs_locsdk", null, this);
    }

    public void d(String str) {
        this.f15965t = str;
    }

    @Override // com.baidu.lbsapi.auth.LBSAuthManagerListener
    public void onAuthResult(int i3, String str) {
        GeoFenceListener geoFenceListener;
        if (i3 != 0 && (geoFenceListener = this.f15967v) != null) {
            geoFenceListener.onGeoFenceCreateFinished(null, 11, this.w);
        }
        if (str != null) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                if (jSONObject.has("token")) {
                    this.c = jSONObject.optString("token");
                    if (o.b() || TextUtils.isEmpty(this.c)) {
                        return;
                    }
                    a();
                }
            } catch (Exception e10) {
                e10.printStackTrace();
            }
        }
    }

    private void a() {
        if (this.f15966u) {
            return;
        }
        this.f15966u = true;
        ExecutorService executorServiceC = x.a().c();
        if (executorServiceC != null) {
            a(executorServiceC);
        } else {
            b(false);
        }
    }

    @Override // com.baidu.location.e.g
    public void b() {
        StringBuffer stringBuffer = new StringBuffer(128);
        HashMap map = new HashMap();
        map.put("query", this.f15959b);
        map.put("token", this.c);
        map.put("tag", this.f15960d);
        map.put("output", "json");
        map.put("page_size", "20");
        map.put("ret_coordtype", "gcj02ll");
        try {
            stringBuffer.append("query=");
            stringBuffer.append(URLEncoder.encode(this.f15959b, "UTF-8"));
            stringBuffer.append("&output=");
            stringBuffer.append(URLEncoder.encode("json", "UTF-8"));
            stringBuffer.append("&ret_coordtype=");
            stringBuffer.append(URLEncoder.encode("gcj02ll", "UTF-8"));
            stringBuffer.append("&token=");
            stringBuffer.append(URLEncoder.encode(this.c, "UTF-8"));
            stringBuffer.append("&tag=");
            stringBuffer.append(URLEncoder.encode(this.f15960d, "UTF-8"));
            stringBuffer.append("&page_size=");
            stringBuffer.append(URLEncoder.encode("20", "UTF-8"));
        } catch (UnsupportedEncodingException e10) {
            e10.printStackTrace();
        }
        if (this.f15961e) {
            try {
                stringBuffer.append("&location=");
                stringBuffer.append(URLEncoder.encode(this.f15962f.getLatitude() + "," + this.f15962f.getLongitude(), "UTF-8"));
                stringBuffer.append("&coord_type=");
                stringBuffer.append(URLEncoder.encode(String.valueOf(2), "UTF-8"));
                stringBuffer.append("&radius=");
                stringBuffer.append(URLEncoder.encode(String.valueOf(this.f15963r), "UTF-8"));
            } catch (UnsupportedEncodingException e11) {
                e11.printStackTrace();
            }
            map.put("location", this.f15962f.getLatitude() + "," + this.f15962f.getLongitude());
            map.put("coord_type", String.valueOf(2));
            map.put("radius", String.valueOf(this.f15963r));
        } else {
            stringBuffer.append("&region=");
            try {
                stringBuffer.append(URLEncoder.encode(this.f15965t, "UTF-8"));
            } catch (UnsupportedEncodingException e12) {
                e12.printStackTrace();
            }
            map.put("region", this.f15965t);
        }
        String strA = com.baidu.geofence.a.a.a(map, "&");
        stringBuffer.append("&sign=");
        stringBuffer.append(strA);
        this.f16842h = "https://api.map.baidu.com/sdkproxy/v2/lbs_locsdk/place/v2/search?" + stringBuffer.toString();
    }

    public void c(String str) {
        this.f15960d = str;
    }

    public void a(float f10) {
        this.f15963r = f10;
    }

    public void b(String str) {
        this.f15959b = str;
    }

    public void a(int i3) {
        this.f15964s = i3;
    }

    public void a(a aVar) {
        this.f15969z = aVar;
    }

    public void a(DPoint dPoint) {
        this.f15962f = dPoint;
    }

    public void a(String str) {
        this.w = str;
    }

    /* JADX WARN: Code duplicated, block: B:51:0x0180 A[Catch: JSONException -> 0x00d2, LOOP:0: B:21:0x005c->B:51:0x0180, LOOP_END, TryCatch #0 {JSONException -> 0x00d2, blocks: (B:12:0x0034, B:14:0x003f, B:16:0x0049, B:18:0x0054, B:21:0x005c, B:23:0x0062, B:25:0x006e, B:28:0x0094, B:30:0x009a, B:31:0x00a0, B:33:0x00a6, B:35:0x00b8, B:37:0x00c4, B:48:0x017b, B:53:0x018a, B:51:0x0180, B:43:0x00da, B:44:0x0123, B:45:0x0129, B:54:0x0199, B:56:0x019d), top: B:65:0x0034 }] */
    /* JADX WARN: Code duplicated, block: B:67:0x017f A[SYNTHETIC] */
    @Override // com.baidu.location.e.g
    public void a(boolean z10) {
        String str;
        int i3;
        JSONArray jSONArray;
        int i10;
        int i11;
        PoiItem poiItem;
        if (z10 && TextUtils.isEmpty(this.j)) {
            GeoFenceClient.getHandlerInstance().post(new g(this));
        }
        if (!z10) {
            GeoFenceClient.getHandlerInstance().post(new h(this));
        }
        if (z10 && (str = this.j) != null) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                if (jSONObject.has("status")) {
                    int iOptInt = jSONObject.optInt("status");
                    if (jSONObject.has("results")) {
                        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("results");
                        ArrayList arrayList = new ArrayList();
                        if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() <= 0) {
                            GeoFenceListener geoFenceListener = this.f15967v;
                            if (geoFenceListener != null) {
                                geoFenceListener.onGeoFenceCreateFinished(null, 10, this.w);
                                return;
                            }
                            return;
                        }
                        int i12 = 0;
                        int i13 = 0;
                        while (true) {
                            if (i12 >= jSONArrayOptJSONArray.length()) {
                                i3 = iOptInt;
                                break;
                            }
                            JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i12);
                            JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("location");
                            if (jSONObjectOptJSONObject2 != null) {
                                double dOptDouble = jSONObjectOptJSONObject2.optDouble(com.quick.qt.analytics.pro.j.f24306W);
                                double dOptDouble2 = jSONObjectOptJSONObject2.optDouble(com.quick.qt.analytics.pro.j.f24307X);
                                ArrayList<GeoFence> arrayList2 = this.x;
                                jSONArray = jSONArrayOptJSONArray;
                                i10 = i12;
                                i11 = i13;
                                i3 = iOptInt;
                                if (arrayList2 == null || arrayList2.isEmpty()) {
                                    poiItem = new PoiItem();
                                    poiItem.setLatitude(dOptDouble);
                                    poiItem.setLongitude(dOptDouble2);
                                    poiItem.setCity(jSONObjectOptJSONObject.optString("city"));
                                    poiItem.setProvince(jSONObjectOptJSONObject.optString("province"));
                                    poiItem.setPoiName(jSONObjectOptJSONObject.optString("name"));
                                    poiItem.setAdName(jSONObjectOptJSONObject.optString("area"));
                                    poiItem.setAddress(jSONObjectOptJSONObject.optString("address"));
                                    poiItem.setPoiId(jSONObjectOptJSONObject.optString("uid"));
                                    poiItem.setPoiType(this.f15960d);
                                    poiItem.setTel(jSONObjectOptJSONObject.optString("telephone"));
                                } else {
                                    Iterator<GeoFence> it = this.x.iterator();
                                    while (true) {
                                        if (it.hasNext()) {
                                            GeoFence next = it.next();
                                            Iterator<GeoFence> it2 = it;
                                            double d10 = dOptDouble;
                                            if (next.getType() != 22 || next.getPoiItem().getLatitude() != d10 || next.getPoiItem().getLongitude() != dOptDouble2) {
                                                it = it2;
                                                dOptDouble = d10;
                                            }
                                        } else {
                                            poiItem = new PoiItem();
                                            poiItem.setLatitude(jSONObjectOptJSONObject2.optDouble(com.quick.qt.analytics.pro.j.f24306W));
                                            poiItem.setLongitude(jSONObjectOptJSONObject2.optDouble(com.quick.qt.analytics.pro.j.f24307X));
                                            poiItem.setCity(jSONObjectOptJSONObject.optString("city"));
                                            poiItem.setProvince(jSONObjectOptJSONObject.optString("province"));
                                            poiItem.setPoiName(jSONObjectOptJSONObject.optString("name"));
                                            poiItem.setAdName(jSONObjectOptJSONObject.optString("area"));
                                            poiItem.setAddress(jSONObjectOptJSONObject.optString("address"));
                                            poiItem.setPoiId(jSONObjectOptJSONObject.optString("uid"));
                                            poiItem.setPoiType(this.f15960d);
                                            poiItem.setTel(jSONObjectOptJSONObject.optString("telephone"));
                                        }
                                    }
                                }
                                arrayList.add(poiItem);
                                i13 = i11 + 1;
                                if (i13 == this.f15964s) {
                                    break;
                                }
                                i12 = i10 + 1;
                                jSONArrayOptJSONArray = jSONArray;
                                iOptInt = i3;
                            } else {
                                jSONArray = jSONArrayOptJSONArray;
                                i3 = iOptInt;
                                i10 = i12;
                                i11 = i13;
                            }
                            i13 = i11;
                            if (i13 == this.f15964s) {
                                break;
                                break;
                            } else {
                                i12 = i10 + 1;
                                jSONArrayOptJSONArray = jSONArray;
                                iOptInt = i3;
                            }
                        }
                        GeoFenceClient.getHandlerInstance().post(new i(this, i3, arrayList));
                    }
                }
            } catch (JSONException e10) {
                GeoFenceListener geoFenceListener2 = this.f15967v;
                if (geoFenceListener2 != null) {
                    geoFenceListener2.onGeoFenceCreateFinished(null, 10, this.w);
                }
                e10.printStackTrace();
            }
        }
        this.f15966u = false;
    }
}
