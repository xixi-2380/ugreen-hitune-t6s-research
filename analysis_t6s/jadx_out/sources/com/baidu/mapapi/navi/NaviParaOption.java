package com.baidu.mapapi.navi;

import android.text.TextUtils;
import com.baidu.mapapi.CoordType;
import com.baidu.mapapi.SDKInitializer;
import com.baidu.mapapi.model.LatLng;
import com.baidu.mapsdkplatform.comapi.util.CoordTrans;
import com.quick.qt.analytics.pro.j;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class NaviParaOption {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    LatLng f17915a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    String f17916b;
    LatLng c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    String f17917d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    WayPoint f17918e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    NaviRoutePolicy f17919f = NaviRoutePolicy.DEFAULT;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public enum NaviRoutePolicy {
        BLK,
        TIME,
        DIS,
        FEE,
        HIGHWAY,
        DEFAULT
    }

    public NaviParaOption endName(String str) {
        this.f17917d = str;
        return this;
    }

    public NaviParaOption endPoint(LatLng latLng) {
        this.c = latLng;
        return this;
    }

    public String getEndName() {
        return this.f17917d;
    }

    public LatLng getEndPoint() {
        return this.c;
    }

    public String getNaviRoutePolicy() {
        int i3 = a.f17936a[this.f17919f.ordinal()];
        if (i3 == 1) {
            return "BLK";
        }
        if (i3 == 2) {
            return "TIME";
        }
        if (i3 == 3) {
            return "DIS";
        }
        if (i3 != 4) {
            return i3 != 5 ? "DEFAULT" : "HIGHWAY";
        }
        return "FEE";
    }

    public String getStartName() {
        return this.f17916b;
    }

    public LatLng getStartPoint() {
        return this.f17915a;
    }

    public JSONArray getWayPoint() {
        WayPoint wayPoint = this.f17918e;
        JSONArray jSONArray = null;
        if (wayPoint == null) {
            return null;
        }
        List<WayPointInfo> viaPoints = wayPoint.getViaPoints();
        if (viaPoints != null && viaPoints.size() != 0) {
            jSONArray = new JSONArray();
            JSONObject jSONObject = new JSONObject();
            for (int i3 = 0; i3 < viaPoints.size(); i3++) {
                WayPointInfo wayPointInfo = viaPoints.get(i3);
                if (wayPointInfo != null) {
                    try {
                        if (!TextUtils.isEmpty(wayPointInfo.getWayPointName())) {
                            jSONObject.put("name", wayPointInfo.getWayPointName());
                        }
                        LatLng latLng = wayPointInfo.getLatLng();
                        if (latLng != null) {
                            if (SDKInitializer.getCoordType() == CoordType.GCJ02) {
                                latLng = CoordTrans.gcjToBaidu(latLng);
                            }
                            jSONObject.put(j.f24307X, latLng.longitude);
                            jSONObject.put(j.f24306W, latLng.latitude);
                            jSONArray.put(jSONObject);
                        }
                    } catch (JSONException e10) {
                        e10.printStackTrace();
                    }
                }
            }
        }
        return jSONArray;
    }

    public NaviParaOption setNaviRoutePolicy(NaviRoutePolicy naviRoutePolicy) {
        this.f17919f = naviRoutePolicy;
        return this;
    }

    public NaviParaOption setWayPoint(WayPoint wayPoint) {
        if (wayPoint == null) {
            return null;
        }
        this.f17918e = wayPoint;
        return this;
    }

    public NaviParaOption startName(String str) {
        this.f17916b = str;
        return this;
    }

    public NaviParaOption startPoint(LatLng latLng) {
        this.f17915a = latLng;
        return this;
    }
}
