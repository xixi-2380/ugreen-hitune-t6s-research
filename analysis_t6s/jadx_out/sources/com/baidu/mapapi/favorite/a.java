package com.baidu.mapapi.favorite;

import com.baidu.mapapi.model.LatLng;
import com.baidu.mapsdkplatform.comapi.favrite.FavSyncPoi;
import com.baidu.platform.comapi.basestruct.Point;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
class a {
    public static FavSyncPoi a(FavoritePoiInfo favoritePoiInfo) {
        String str;
        if (favoritePoiInfo == null || favoritePoiInfo.c == null || (str = favoritePoiInfo.f17280b) == null || str.equals("")) {
            return null;
        }
        FavSyncPoi favSyncPoi = new FavSyncPoi();
        favSyncPoi.f18116b = favoritePoiInfo.f17280b;
        LatLng latLng = favoritePoiInfo.c;
        favSyncPoi.c = new Point((int) (latLng.longitude * 1000000.0d), (int) (latLng.latitude * 1000000.0d));
        favSyncPoi.f18117d = favoritePoiInfo.f17281d;
        favSyncPoi.f18118e = favoritePoiInfo.f17282e;
        favSyncPoi.f18119f = favoritePoiInfo.f17283f;
        favSyncPoi.f18122i = false;
        return favSyncPoi;
    }

    public static FavoritePoiInfo a(FavSyncPoi favSyncPoi) {
        if (favSyncPoi == null || favSyncPoi.c == null || favSyncPoi.f18116b.equals("")) {
            return null;
        }
        FavoritePoiInfo favoritePoiInfo = new FavoritePoiInfo();
        favoritePoiInfo.f17279a = favSyncPoi.f18115a;
        favoritePoiInfo.f17280b = favSyncPoi.f18116b;
        Point point = favSyncPoi.c;
        favoritePoiInfo.c = new LatLng(((double) point.f18612y) / 1000000.0d, ((double) point.x) / 1000000.0d);
        favoritePoiInfo.f17282e = favSyncPoi.f18118e;
        favoritePoiInfo.f17283f = favSyncPoi.f18119f;
        favoritePoiInfo.f17281d = favSyncPoi.f18117d;
        favoritePoiInfo.f17284g = Long.parseLong(favSyncPoi.f18121h);
        return favoritePoiInfo;
    }

    public static FavoritePoiInfo a(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        FavoritePoiInfo favoritePoiInfo = new FavoritePoiInfo();
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("pt");
        if (jSONObjectOptJSONObject != null) {
            favoritePoiInfo.c = new LatLng(((double) jSONObjectOptJSONObject.optInt("y")) / 1000000.0d, ((double) jSONObjectOptJSONObject.optInt("x")) / 1000000.0d);
        }
        favoritePoiInfo.f17280b = jSONObject.optString("uspoiname");
        favoritePoiInfo.f17284g = Long.parseLong(jSONObject.optString("addtimesec"));
        favoritePoiInfo.f17281d = jSONObject.optString("addr");
        favoritePoiInfo.f17283f = jSONObject.optString("uspoiuid");
        favoritePoiInfo.f17282e = jSONObject.optString("ncityid");
        favoritePoiInfo.f17279a = jSONObject.optString("key");
        return favoritePoiInfo;
    }
}
