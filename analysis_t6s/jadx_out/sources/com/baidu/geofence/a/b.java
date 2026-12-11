package com.baidu.geofence.a;

import android.content.Context;
import android.text.TextUtils;
import com.baidu.geofence.GeoFenceClient;
import com.baidu.geofence.GeoFenceListener;
import com.baidu.lbsapi.auth.LBSAuthManager;
import com.baidu.lbsapi.auth.LBSAuthManagerListener;
import com.baidu.location.b.x;
import com.baidu.location.e.o;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.concurrent.ExecutorService;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class b extends com.baidu.location.e.g implements LBSAuthManagerListener {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f15950b;
    private String c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private GeoFenceListener f15952e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private a f15953f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f15949a = "https://api.map.baidu.com/sdkproxy/v2/lbs_locsdk/geocoding/v3/";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f15951d = false;

    public interface a {
        void a(int i3);
    }

    public b(String str, Context context) {
        this.c = str;
        LBSAuthManager.getInstance(context).authenticate(false, "lbs_locsdk", null, this);
    }

    @Override // com.baidu.lbsapi.auth.LBSAuthManagerListener
    public void onAuthResult(int i3, String str) {
        GeoFenceListener geoFenceListener;
        if (i3 != 0 && (geoFenceListener = this.f15952e) != null) {
            geoFenceListener.onGeoFenceCreateFinished(null, 11, null);
        }
        if (str != null) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                if (jSONObject.has("token")) {
                    this.f15950b = jSONObject.optString("token");
                    if (o.b() || TextUtils.isEmpty(this.f15950b)) {
                        return;
                    }
                    a();
                }
            } catch (Exception unused) {
            }
        }
    }

    public void a() {
        if (this.f15951d) {
            return;
        }
        this.f15951d = true;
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
        try {
            stringBuffer.append("address=");
            stringBuffer.append(URLEncoder.encode(this.c, "UTF-8"));
            stringBuffer.append("&token=");
            stringBuffer.append(URLEncoder.encode(this.f15950b, "UTF-8"));
            stringBuffer.append("&output=");
            stringBuffer.append(URLEncoder.encode("json", "UTF-8"));
        } catch (UnsupportedEncodingException e10) {
            e10.printStackTrace();
        }
        HashMap map = new HashMap();
        map.put("address", this.c);
        map.put("token", this.f15950b);
        map.put("output", "json");
        String strA = com.baidu.geofence.a.a.a(map, "&");
        stringBuffer.append("&sign=");
        stringBuffer.append(strA);
        this.f16842h = "https://api.map.baidu.com/sdkproxy/v2/lbs_locsdk/geocoding/v3/?" + stringBuffer.toString();
    }

    public void a(GeoFenceListener geoFenceListener) {
        this.f15952e = geoFenceListener;
    }

    public void a(a aVar) {
        this.f15953f = aVar;
    }

    @Override // com.baidu.location.e.g
    public void a(boolean z10) {
        if (z10 && TextUtils.isEmpty(this.j)) {
            GeoFenceClient.getHandlerInstance().post(new c(this));
            return;
        }
        if (!z10) {
            GeoFenceClient.getHandlerInstance().post(new d(this));
            return;
        }
        if (z10 && this.j != null) {
            try {
                JSONObject jSONObject = new JSONObject(this.j);
                if (jSONObject.has("status")) {
                    GeoFenceClient.getHandlerInstance().post(new e(this, jSONObject.optInt("status")));
                }
            } catch (JSONException unused) {
                GeoFenceListener geoFenceListener = this.f15952e;
                if (geoFenceListener != null) {
                    geoFenceListener.onGeoFenceCreateFinished(null, 10, null);
                }
            }
        }
        this.f15951d = false;
    }
}
