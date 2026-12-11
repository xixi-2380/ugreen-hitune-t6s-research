package com.baidu.mapapi.map;

import android.graphics.Point;
import android.view.MotionEvent;
import android.view.View;
import com.baidu.mapapi.model.CoordUtil;
import com.baidu.mapapi.model.LatLng;
import com.baidu.platform.comapi.basestruct.GeoPoint;
import com.baidu.platform.comapi.map.MapBundleKey;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import javax.microedition.khronos.opengles.GL10;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
class d implements com.baidu.platform.comapi.map.ak {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ BaiduMap f17852a;

    public d(BaiduMap baiduMap) {
        this.f17852a = baiduMap;
    }

    @Override // com.baidu.platform.comapi.map.ak
    public void a() {
    }

    @Override // com.baidu.platform.comapi.map.ak
    public void b(com.baidu.mapsdkplatform.comapi.map.x xVar) {
        if (this.f17852a.f17366q != null) {
            this.f17852a.f17366q.onMapStatusChange(MapStatus.a(xVar));
        }
    }

    @Override // com.baidu.platform.comapi.map.ak
    public void c(com.baidu.mapsdkplatform.comapi.map.x xVar) {
        MapStatus mapStatusA = MapStatus.a(xVar);
        if (this.f17852a.f17366q != null) {
            this.f17852a.f17366q.onMapStatusChangeFinish(mapStatusA);
        }
        if (this.f17852a.f17368s != null) {
            this.f17852a.f17368s.onMapStatusChangeFinish(mapStatusA);
        }
        BaiduMap.mapStatusReason = 0;
    }

    @Override // com.baidu.platform.comapi.map.ak
    public boolean d(Point point, Point point2, com.baidu.mapsdkplatform.comapi.map.x xVar) {
        MapStatus mapStatusA = MapStatus.a(xVar);
        if (this.f17852a.f17368s == null) {
            return false;
        }
        BaiduMap.mapStatusReason = 1;
        return this.f17852a.f17368s.onMapTwoClick(point, point2, mapStatusA);
    }

    @Override // com.baidu.platform.comapi.map.ak
    public void e(GeoPoint geoPoint) {
        if (this.f17852a.f17344P == null || !this.f17852a.f17344P.f17584f) {
            return;
        }
        Point screenLocation = this.f17852a.f17357f.toScreenLocation(CoordUtil.mc2ll(geoPoint));
        this.f17852a.f17344P.setPosition(this.f17852a.f17357f.fromScreenLocation(new Point(screenLocation.x, screenLocation.y - 60)));
        if (this.f17852a.f17330B != null && this.f17852a.f17344P.f17584f) {
            this.f17852a.f17330B.onMarkerDragEnd(this.f17852a.f17344P);
        }
        this.f17852a.f17344P = null;
    }

    @Override // com.baidu.platform.comapi.map.ak
    public void a(com.baidu.mapsdkplatform.comapi.map.x xVar) {
        int i3;
        int i10 = BaiduMap.mapStatusReason;
        if ((i10 & 256) == 256) {
            i3 = 3;
        } else {
            i3 = (i10 & 16) == 16 ? 2 : 1;
        }
        if (this.f17852a.f17366q != null) {
            MapStatus mapStatusA = MapStatus.a(xVar);
            this.f17852a.f17366q.onMapStatusChangeStart(mapStatusA);
            this.f17852a.f17366q.onMapStatusChangeStart(mapStatusA, i3);
        }
        if (this.f17852a.f17337I != null) {
            this.f17852a.f17337I.onMapStatusChangeReason(i3);
        }
        BaiduMap.mapStatusReason = 0;
    }

    @Override // com.baidu.platform.comapi.map.ak
    public boolean b(Point point, Point point2, com.baidu.mapsdkplatform.comapi.map.x xVar) {
        MapStatus mapStatusA = MapStatus.a(xVar);
        if (this.f17852a.f17368s == null) {
            return false;
        }
        BaiduMap.mapStatusReason = 1;
        return this.f17852a.f17368s.onMapScroll(point, point2, mapStatusA);
    }

    @Override // com.baidu.platform.comapi.map.ak
    public void d(GeoPoint geoPoint) {
        if (this.f17852a.f17344P == null || !this.f17852a.f17344P.f17584f) {
            return;
        }
        Point screenLocation = this.f17852a.f17357f.toScreenLocation(CoordUtil.mc2ll(geoPoint));
        this.f17852a.f17344P.setPosition(this.f17852a.f17357f.fromScreenLocation(new Point(screenLocation.x, screenLocation.y - 60)));
        if (this.f17852a.f17330B == null || !this.f17852a.f17344P.f17584f) {
            return;
        }
        this.f17852a.f17330B.onMarkerDrag(this.f17852a.f17344P);
    }

    @Override // com.baidu.platform.comapi.map.ak
    public boolean c(Point point, Point point2, com.baidu.mapsdkplatform.comapi.map.x xVar) {
        MapStatus mapStatusA = MapStatus.a(xVar);
        if (this.f17852a.f17368s == null) {
            return false;
        }
        BaiduMap.mapStatusReason = 1;
        return this.f17852a.f17368s.onMapOverLooking(point, point2, mapStatusA);
    }

    @Override // com.baidu.platform.comapi.map.ak
    public void b(GeoPoint geoPoint) {
        if (this.f17852a.w != null) {
            LatLng latLngMc2ll = CoordUtil.mc2ll(geoPoint);
            BaiduMap.mapStatusReason |= 1;
            this.f17852a.w.onMapDoubleClick(latLngMc2ll);
        }
    }

    @Override // com.baidu.platform.comapi.map.ak
    public void a(MotionEvent motionEvent) {
        if (this.f17852a.f17367r != null) {
            this.f17852a.f17367r.onTouch(motionEvent);
        }
    }

    @Override // com.baidu.platform.comapi.map.ak
    public void c(GeoPoint geoPoint) {
        if (this.f17852a.x != null) {
            this.f17852a.x.onMapLongClick(CoordUtil.mc2ll(geoPoint));
        }
    }

    @Override // com.baidu.platform.comapi.map.ak
    public boolean a(Point point, Point point2, com.baidu.mapsdkplatform.comapi.map.x xVar) {
        MapStatus mapStatusA = MapStatus.a(xVar);
        if (this.f17852a.f17368s == null) {
            return false;
        }
        BaiduMap.mapStatusReason = 1;
        return this.f17852a.f17368s.onMapKneading(point, point2, mapStatusA);
    }

    @Override // com.baidu.platform.comapi.map.ak
    public void b() {
        BaiduMap baiduMap = this.f17852a;
        baiduMap.f17357f = new Projection(baiduMap.j);
        this.f17852a.f17350W = true;
        if (this.f17852a.f17370u != null) {
            this.f17852a.f17370u.onMapLoaded();
        }
    }

    @Override // com.baidu.platform.comapi.map.ak
    public void d() {
        if (this.f17852a.j != null) {
            this.f17852a.j.c(false);
        }
        this.f17852a.f17340L.lock();
        try {
            if (this.f17852a.f17339K != null) {
                BaiduMap baiduMap = this.f17852a;
                baiduMap.a(baiduMap.f17339K);
            }
        } finally {
            this.f17852a.f17340L.unlock();
        }
    }

    @Override // com.baidu.platform.comapi.map.ak
    public void c() {
        if (this.f17852a.f17371v != null) {
            this.f17852a.f17371v.onMapRenderFinished();
        }
    }

    @Override // com.baidu.platform.comapi.map.ak
    public boolean a(MotionEvent motionEvent, float f10, float f11, com.baidu.mapsdkplatform.comapi.map.x xVar) {
        MapStatus mapStatusA = MapStatus.a(xVar);
        if (this.f17852a.f17368s == null) {
            return false;
        }
        BaiduMap.mapStatusReason = 1;
        return this.f17852a.f17368s.onMapFling(motionEvent, f10, f11, mapStatusA);
    }

    @Override // com.baidu.platform.comapi.map.ak
    public boolean b(String str) {
        JSONObject jSONObjectOptJSONObject;
        try {
            JSONArray jSONArrayOptJSONArray = new JSONObject(str).optJSONArray("dataset");
            if (jSONArrayOptJSONArray != null && (jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(0)) != null && jSONObjectOptJSONObject.optInt(MapBundleKey.MapObjKey.OBJ_TYPE) == 90909) {
                String strOptString = jSONObjectOptJSONObject.optString("marker_id");
                Set setKeySet = this.f17852a.f17342N.keySet();
                if (setKeySet.isEmpty() || !setKeySet.contains(strOptString)) {
                    for (Overlay overlay : this.f17852a.k) {
                        if ((overlay instanceof Marker) && overlay.f17646G.equals(strOptString)) {
                            Marker marker = (Marker) overlay;
                            if (!marker.f17584f) {
                                break;
                            }
                            this.f17852a.f17344P = marker;
                            Point screenLocation = this.f17852a.f17357f.toScreenLocation(this.f17852a.f17344P.f17580a);
                            this.f17852a.f17344P.setPosition(this.f17852a.f17357f.fromScreenLocation(new Point(screenLocation.x, screenLocation.y - 60)));
                            if (this.f17852a.f17330B == null) {
                                return true;
                            }
                            this.f17852a.f17330B.onMarkerDragStart(this.f17852a.f17344P);
                            return true;
                        }
                    }
                }
            }
        } catch (Exception unused) {
        }
        return false;
    }

    @Override // com.baidu.platform.comapi.map.ak
    public boolean a(Point point, com.baidu.mapsdkplatform.comapi.map.x xVar) {
        MapStatus mapStatusA = MapStatus.a(xVar);
        if (this.f17852a.f17368s == null) {
            return false;
        }
        BaiduMap.mapStatusReason = 1;
        return this.f17852a.f17368s.onMapDoubleTouch(point, mapStatusA);
    }

    @Override // com.baidu.platform.comapi.map.ak
    public void a(GeoPoint geoPoint) {
        if (this.f17852a.f17369t != null) {
            this.f17852a.f17369t.onMapClick(CoordUtil.mc2ll(geoPoint));
        }
    }

    @Override // com.baidu.platform.comapi.map.ak
    public void a(String str) {
        JSONObject jSONObjectOptJSONObject;
        InfoWindow.OnInfoWindowClickListener onInfoWindowClickListener;
        com.baidu.mapsdkplatform.comapi.map.x xVarD;
        try {
            JSONObject jSONObject = new JSONObject(str);
            GeoPoint geoPointB = this.f17852a.j.b(jSONObject.optInt("px"), jSONObject.optInt("py"));
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("dataset");
            int iOptInt = -1;
            if (jSONArrayOptJSONArray != null) {
                jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(0);
                if (jSONObjectOptJSONObject != null) {
                    iOptInt = jSONObjectOptJSONObject.optInt(MapBundleKey.MapObjKey.OBJ_TYPE);
                }
            } else {
                jSONObjectOptJSONObject = null;
            }
            if (iOptInt == 17) {
                if (this.f17852a.f17369t != null) {
                    MapPoi mapPoi = new MapPoi();
                    mapPoi.a(jSONObjectOptJSONObject);
                    this.f17852a.f17369t.onMapPoiClick(mapPoi);
                    return;
                }
                return;
            }
            if (iOptInt == 18) {
                if (this.f17852a.f17331C != null) {
                    this.f17852a.f17331C.onMyLocationClick();
                    return;
                } else {
                    a(geoPointB);
                    return;
                }
            }
            if (iOptInt == 19) {
                if (this.f17852a.j != null && (xVarD = this.f17852a.j.D()) != null) {
                    xVarD.c = 0;
                    xVarD.f18275b = 0;
                    BaiduMap.mapStatusReason |= 16;
                    this.f17852a.j.a(xVarD, 300);
                    return;
                }
                return;
            }
            String strOptString = "";
            if (iOptInt == 90909) {
                if (jSONObjectOptJSONObject != null) {
                    strOptString = jSONObjectOptJSONObject.optString("marker_id");
                }
                Set<String> setKeySet = this.f17852a.f17342N.keySet();
                if (setKeySet.isEmpty() || !setKeySet.contains(strOptString)) {
                    for (Overlay overlay : this.f17852a.k) {
                        if ((overlay instanceof Marker) && overlay.f17646G.equals(strOptString)) {
                            if (!this.f17852a.f17372y.isEmpty()) {
                                Iterator it = this.f17852a.f17372y.iterator();
                                while (it.hasNext()) {
                                    ((BaiduMap.OnMarkerClickListener) it.next()).onMarkerClick((Marker) overlay);
                                }
                                return;
                            }
                            a(geoPointB);
                        }
                    }
                    return;
                }
                for (String str2 : setKeySet) {
                    if (str2 != null && str2.equals(strOptString)) {
                        InfoWindow infoWindow = (InfoWindow) this.f17852a.f17342N.get(str2);
                        if (infoWindow != null && (onInfoWindowClickListener = infoWindow.f17493e) != null) {
                            onInfoWindowClickListener.onInfoWindowClick();
                            return;
                        } else {
                            a(geoPointB);
                            return;
                        }
                    }
                }
                return;
            }
            if (iOptInt == 90910) {
                if (jSONObjectOptJSONObject != null) {
                    strOptString = jSONObjectOptJSONObject.optString("polyline_id");
                }
                for (Overlay overlay2 : this.f17852a.k) {
                    if ((overlay2 instanceof Polyline) && overlay2.f17646G.equals(strOptString)) {
                        if (!this.f17852a.f17373z.isEmpty()) {
                            Iterator it2 = this.f17852a.f17373z.iterator();
                            while (it2.hasNext()) {
                                ((BaiduMap.OnPolylineClickListener) it2.next()).onPolylineClick((Polyline) overlay2);
                            }
                        } else {
                            a(geoPointB);
                        }
                    }
                }
                return;
            }
            if (iOptInt == 90911) {
                if (jSONObjectOptJSONObject != null) {
                    strOptString = jSONObjectOptJSONObject.optString("multipoint_id");
                }
                for (Overlay overlay3 : this.f17852a.k) {
                    if ((overlay3 instanceof MultiPoint) && overlay3.f17646G.equals(strOptString)) {
                        if (!this.f17852a.f17329A.isEmpty()) {
                            for (BaiduMap.OnMultiPointClickListener onMultiPointClickListener : this.f17852a.f17329A) {
                                MultiPoint multiPoint = (MultiPoint) overlay3;
                                List<MultiPointItem> multiPointItems = multiPoint.getMultiPointItems();
                                if (jSONObjectOptJSONObject != null) {
                                    int iOptInt2 = jSONObjectOptJSONObject.optInt("multipoint_index");
                                    if (multiPointItems != null && iOptInt2 >= 0 && multiPointItems.size() > iOptInt2) {
                                        onMultiPointClickListener.onMultiPointClick(multiPoint, multiPointItems.get(iOptInt2));
                                    }
                                }
                            }
                        } else {
                            a(geoPointB);
                        }
                    }
                }
            }
        } catch (Exception unused) {
        }
    }

    @Override // com.baidu.platform.comapi.map.ak
    public void a(GL10 gl10, com.baidu.mapsdkplatform.comapi.map.x xVar) {
        View view;
        if (this.f17852a.f17342N != null && !this.f17852a.f17342N.values().isEmpty()) {
            for (InfoWindow infoWindow : this.f17852a.f17342N.values()) {
                if (infoWindow != null && (view = infoWindow.c) != null) {
                    view.post(new e(this, infoWindow));
                }
            }
        }
        if (this.f17852a.f17333E != null) {
            this.f17852a.f17333E.onMapDrawFrame(MapStatus.a(xVar));
        }
    }

    @Override // com.baidu.platform.comapi.map.ak
    public void a(boolean z10) {
        if (this.f17852a.f17334F != null) {
            this.f17852a.f17334F.onBaseIndoorMapMode(z10, this.f17852a.getFocusedBaseIndoorMapInfo());
        }
    }

    @Override // com.baidu.platform.comapi.map.ak
    public void a(boolean z10, int i3) {
        if (this.f17852a.f17335G != null) {
            this.f17852a.f17335G.onMapRenderValidData(z10, i3, this.f17852a.a(i3));
        }
    }
}
