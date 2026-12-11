package com.baidu.mapapi.map;

import com.baidu.mapapi.model.CoordUtil;
import com.baidu.mapapi.model.LatLng;
import com.baidu.platform.comapi.map.MapBundleKey;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class MapPoi {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f17511d = "MapPoi";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    String f17512a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    LatLng f17513b;
    String c;

    public void a(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        String strOptString = jSONObject.optString(MapBundleKey.MapObjKey.OBJ_TEXT);
        this.f17512a = strOptString;
        if (strOptString != null && !strOptString.equals("")) {
            this.f17512a = this.f17512a.replaceAll("\\\\", "").replaceAll("/?[a-zA-Z]{1,10};", "").replaceAll("<[^>]*>", "").replaceAll("[(/>)<]", "");
        }
        this.f17513b = CoordUtil.decodeNodeLocation(jSONObject.optString(MapBundleKey.MapObjKey.OBJ_GEO));
        this.c = jSONObject.optString("ud");
    }

    public String getName() {
        return this.f17512a;
    }

    public LatLng getPosition() {
        return this.f17513b;
    }

    public String getUid() {
        return this.c;
    }
}
