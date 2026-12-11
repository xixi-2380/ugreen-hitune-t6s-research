package com.baidu.mapapi.map;

import android.graphics.Point;
import android.util.Log;
import com.baidu.mapapi.common.SysOSUtil;
import com.baidu.mapapi.model.CoordUtil;
import com.baidu.mapapi.model.LatLng;
import com.baidu.mapapi.model.LatLngBounds;
import com.baidu.platform.comapi.basestruct.GeoPoint;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class MapStatusUpdate {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final String f17524o = "MapStatusUpdate";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    MapStatus f17525a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    LatLng f17526b;
    LatLngBounds c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int f17527d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    int f17528e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    float f17529f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    int f17530g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    int f17531h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    float f17532i;
    Point j;
    int k = 0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    int f17533l = 0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    int f17534m = 0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    int f17535n = 0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f17536p;

    private MapStatusUpdate() {
    }

    public MapStatus a(com.baidu.mapsdkplatform.comapi.map.d dVar, MapStatus mapStatus) {
        if (dVar == null || mapStatus == null) {
            return null;
        }
        switch (this.f17536p) {
            case 1:
                return this.f17525a;
            case 2:
                return new MapStatus(mapStatus.rotate, this.f17526b, mapStatus.overlook, mapStatus.zoom, mapStatus.targetScreen, null);
            case 3:
                LatLngBounds latLngBounds = this.c;
                if (latLngBounds == null) {
                    return null;
                }
                GeoPoint geoPointLl2mc = CoordUtil.ll2mc(latLngBounds.southwest);
                GeoPoint geoPointLl2mc2 = CoordUtil.ll2mc(this.c.northeast);
                double longitudeE6 = geoPointLl2mc.getLongitudeE6();
                double latitudeE6 = geoPointLl2mc2.getLatitudeE6();
                double longitudeE7 = geoPointLl2mc2.getLongitudeE6();
                int latitudeE7 = (int) geoPointLl2mc.getLatitudeE6();
                WinRound winRound = mapStatus.f17514a.j;
                float fA = dVar.a((int) longitudeE6, (int) latitudeE6, (int) longitudeE7, latitudeE7, winRound.right - winRound.left, winRound.bottom - winRound.top);
                return new MapStatus(mapStatus.rotate, this.c.getCenter(), mapStatus.overlook, fA, mapStatus.targetScreen, null);
            case 4:
                return new MapStatus(mapStatus.rotate, this.f17526b, mapStatus.overlook, this.f17529f, mapStatus.targetScreen, null);
            case 5:
                GeoPoint geoPointB = dVar.b((dVar.H() / 2) + this.f17530g, (dVar.I() / 2) + this.f17531h);
                return new MapStatus(mapStatus.rotate, CoordUtil.mc2ll(geoPointB), mapStatus.overlook, mapStatus.zoom, mapStatus.targetScreen, geoPointB.getLongitudeE6(), geoPointB.getLatitudeE6(), null);
            case 6:
                return new MapStatus(mapStatus.rotate, mapStatus.target, mapStatus.overlook, mapStatus.zoom + this.f17532i, mapStatus.targetScreen, mapStatus.a(), mapStatus.b(), null);
            case 7:
                Point point = this.j;
                LatLng latLngMc2ll = CoordUtil.mc2ll(dVar.b(point.x, point.y));
                return new MapStatus(mapStatus.rotate, latLngMc2ll, mapStatus.overlook, this.f17532i + mapStatus.zoom, this.j, null);
            case 8:
                return new MapStatus(mapStatus.rotate, mapStatus.target, mapStatus.overlook, this.f17529f, mapStatus.targetScreen, mapStatus.a(), mapStatus.b(), null);
            case 9:
                LatLngBounds latLngBounds2 = this.c;
                if (latLngBounds2 == null) {
                    return null;
                }
                GeoPoint geoPointLl2mc3 = CoordUtil.ll2mc(latLngBounds2.southwest);
                GeoPoint geoPointLl2mc4 = CoordUtil.ll2mc(this.c.northeast);
                float fA2 = dVar.a((int) geoPointLl2mc3.getLongitudeE6(), (int) geoPointLl2mc4.getLatitudeE6(), (int) geoPointLl2mc4.getLongitudeE6(), (int) geoPointLl2mc3.getLatitudeE6(), this.f17527d, this.f17528e);
                return new MapStatus(mapStatus.rotate, this.c.getCenter(), mapStatus.overlook, fA2, mapStatus.targetScreen, null);
            case 10:
                if (this.c == null) {
                    return null;
                }
                int iH = (dVar.H() - this.k) - this.f17534m;
                if (iH < 0) {
                    iH = dVar.H();
                    Log.e(f17524o, "Bound paddingLeft or paddingRight too larger, please check");
                }
                int I10 = (dVar.I() - this.f17533l) - this.f17535n;
                if (I10 < 0) {
                    I10 = dVar.I();
                    Log.e(f17524o, "Bound paddingTop or paddingBottom too larger, please check");
                }
                float fA3 = a(this.c, dVar, iH, I10);
                LatLng latLngA = a(this.c, dVar, a(fA3));
                if (latLngA == null) {
                    Log.e(f17524o, "Bound center error");
                    return null;
                }
                boolean zA = a(this.c, dVar);
                boolean zA2 = a(this.k, this.f17533l, this.f17534m, this.f17535n, dVar);
                if (zA || zA2) {
                    MapStatus mapStatus2 = new MapStatus(mapStatus.rotate, latLngA, mapStatus.overlook, fA3, null, null);
                    dVar.a(a(mapStatus2));
                    return mapStatus2;
                }
                if (dVar.F() != null) {
                    return dVar.F().f17525a;
                }
                return null;
            case 11:
                if (this.c == null) {
                    return null;
                }
                int iH2 = (dVar.H() - this.k) - this.f17534m;
                if (iH2 < 0) {
                    iH2 = dVar.H();
                    Log.e(f17524o, "Bound paddingLeft or paddingRight too larger, please check");
                }
                int i3 = iH2;
                int I11 = (dVar.I() - this.f17533l) - this.f17535n;
                if (I11 < 0) {
                    I11 = dVar.I();
                    Log.e(f17524o, "Bound paddingTop or paddingBottom too larger, please check");
                }
                int i10 = I11;
                GeoPoint geoPointLl2mc5 = CoordUtil.ll2mc(this.c.southwest);
                GeoPoint geoPointLl2mc6 = CoordUtil.ll2mc(this.c.northeast);
                float fA4 = dVar.a((int) geoPointLl2mc5.getLongitudeE6(), (int) geoPointLl2mc6.getLatitudeE6(), (int) geoPointLl2mc6.getLongitudeE6(), (int) geoPointLl2mc5.getLatitudeE6(), i3, i10);
                Point point2 = new Point((i3 / 2) + this.k, (i10 / 2) + this.f17533l);
                return new MapStatus(mapStatus.rotate, this.c.getCenter(), mapStatus.overlook, fA4, point2, null);
            default:
                return null;
        }
    }

    public MapStatusUpdate(int i3) {
        this.f17536p = i3;
    }

    private float a(LatLngBounds latLngBounds, com.baidu.mapsdkplatform.comapi.map.d dVar, int i3, int i10) {
        GeoPoint geoPointLl2mc = CoordUtil.ll2mc(latLngBounds.southwest);
        GeoPoint geoPointLl2mc2 = CoordUtil.ll2mc(latLngBounds.northeast);
        int longitudeE6 = (int) geoPointLl2mc.getLongitudeE6();
        int latitudeE6 = (int) geoPointLl2mc.getLatitudeE6();
        return dVar.a(longitudeE6, (int) geoPointLl2mc2.getLatitudeE6(), (int) geoPointLl2mc2.getLongitudeE6(), latitudeE6, i3, i10);
    }

    private boolean a(LatLngBounds latLngBounds, com.baidu.mapsdkplatform.comapi.map.d dVar) {
        MapStatusUpdate mapStatusUpdateF = dVar.F();
        if (mapStatusUpdateF == null) {
            return true;
        }
        LatLng latLng = latLngBounds.southwest;
        double d10 = latLng.latitude;
        double d11 = latLng.longitude;
        LatLng latLng2 = latLngBounds.northeast;
        double d12 = latLng2.latitude;
        double d13 = latLng2.longitude;
        LatLngBounds latLngBounds2 = mapStatusUpdateF.c;
        LatLng latLng3 = latLngBounds2.southwest;
        double d14 = latLng3.latitude;
        double d15 = latLng3.longitude;
        LatLng latLng4 = latLngBounds2.northeast;
        return (d10 == d14 && d11 == d15 && d12 == latLng4.latitude && d13 == latLng4.longitude) ? false : true;
    }

    private boolean a(int i3, int i10, int i11, int i12, com.baidu.mapsdkplatform.comapi.map.d dVar) {
        MapStatusUpdate mapStatusUpdateF = dVar.F();
        return (mapStatusUpdateF != null && i3 == mapStatusUpdateF.k && i10 == mapStatusUpdateF.f17533l && i11 == mapStatusUpdateF.f17534m && i12 == mapStatusUpdateF.f17535n) ? false : true;
    }

    private LatLng a(LatLngBounds latLngBounds, com.baidu.mapsdkplatform.comapi.map.d dVar, float f10) {
        double longitudeE6;
        double latitudeE6;
        double latitudeE7;
        if (latLngBounds == null || dVar == null) {
            return null;
        }
        GeoPoint geoPointLl2mc = CoordUtil.ll2mc(latLngBounds.getCenter());
        int i3 = this.k;
        double d10 = i3 * f10;
        int i10 = this.f17534m;
        double d11 = i10 * f10;
        double d12 = this.f17533l * f10;
        double d13 = this.f17535n * f10;
        if (i3 > i10) {
            longitudeE6 = geoPointLl2mc.getLongitudeE6() - ((d10 - d11) / 2.0d);
        } else if (i3 < i10) {
            longitudeE6 = geoPointLl2mc.getLongitudeE6() + ((d11 - d10) / 2.0d);
        } else {
            longitudeE6 = geoPointLl2mc.getLongitudeE6();
        }
        int i11 = this.f17533l;
        int i12 = this.f17535n;
        if (i11 < i12) {
            latitudeE7 = geoPointLl2mc.getLatitudeE6() - ((d13 - d12) / 2.0d);
        } else {
            if (i11 > i12) {
                latitudeE7 = geoPointLl2mc.getLatitudeE6();
                d12 -= d13;
            } else {
                latitudeE6 = geoPointLl2mc.getLatitudeE6();
            }
            return CoordUtil.mc2ll(new GeoPoint(latitudeE6, longitudeE6));
        }
        latitudeE6 = (d12 / 2.0d) + latitudeE7;
        return CoordUtil.mc2ll(new GeoPoint(latitudeE6, longitudeE6));
    }

    private MapStatusUpdate a(MapStatus mapStatus) {
        MapStatusUpdate mapStatusUpdate = new MapStatusUpdate();
        synchronized (this) {
            mapStatusUpdate.f17525a = mapStatus;
            mapStatusUpdate.c = this.c;
            mapStatusUpdate.k = this.k;
            mapStatusUpdate.f17533l = this.f17533l;
            mapStatusUpdate.f17534m = this.f17534m;
            mapStatusUpdate.f17535n = this.f17535n;
        }
        return mapStatusUpdate;
    }

    private float a(float f10) {
        return (float) (Math.pow(2.0d, 18.0f - f10) / ((double) (SysOSUtil.getDensityDpi() / 310.0f)));
    }
}
