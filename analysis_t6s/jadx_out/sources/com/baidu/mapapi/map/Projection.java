package com.baidu.mapapi.map;

import android.graphics.Point;
import android.graphics.PointF;
import com.baidu.mapapi.model.CoordUtil;
import com.baidu.mapapi.model.LatLng;
import com.baidu.platform.comapi.basestruct.GeoPoint;
import com.yalantis.ucrop.view.CropImageView;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class Projection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private com.baidu.mapsdkplatform.comapi.map.d f17722a;

    public Projection(com.baidu.mapsdkplatform.comapi.map.d dVar) {
        this.f17722a = dVar;
    }

    public LatLng fromScreenLocation(Point point) {
        com.baidu.mapsdkplatform.comapi.map.d dVar;
        if (point == null || (dVar = this.f17722a) == null) {
            return null;
        }
        return CoordUtil.mc2ll(dVar.b(point.x, point.y));
    }

    public Point geoPoint3toScreenLocation(LatLng latLng, int i3) {
        if (latLng == null || this.f17722a == null || i3 < 0) {
            return null;
        }
        return this.f17722a.a(CoordUtil.ll2mc(latLng), i3);
    }

    public float metersToEquatorPixels(float f10) {
        return f10 <= CropImageView.DEFAULT_ASPECT_RATIO ? CropImageView.DEFAULT_ASPECT_RATIO : (float) (((double) f10) / this.f17722a.K());
    }

    public PointF toOpenGLLocation(LatLng latLng, MapStatus mapStatus) {
        if (latLng == null || mapStatus == null) {
            return null;
        }
        GeoPoint geoPointLl2mc = CoordUtil.ll2mc(latLng);
        com.baidu.mapsdkplatform.comapi.map.x xVar = mapStatus.f17514a;
        return new PointF((float) (geoPointLl2mc.getLongitudeE6() - xVar.f18276d), (float) (geoPointLl2mc.getLatitudeE6() - xVar.f18277e));
    }

    public PointF toOpenGLNormalization(LatLng latLng, MapStatus mapStatus) {
        if (latLng == null || mapStatus == null) {
            return null;
        }
        GeoPoint geoPointLl2mc = CoordUtil.ll2mc(latLng);
        com.baidu.mapsdkplatform.comapi.map.x.a aVar = mapStatus.f17514a.k;
        return new PointF((float) ((((geoPointLl2mc.getLongitudeE6() - aVar.f18290a) * 2.0d) / Math.abs(aVar.f18291b - aVar.f18290a)) - 1.0d), (float) ((((geoPointLl2mc.getLatitudeE6() - aVar.f18292d) * 2.0d) / Math.abs(aVar.c - aVar.f18292d)) - 1.0d));
    }

    public Point toScreenLocation(LatLng latLng) {
        if (latLng == null || this.f17722a == null) {
            return null;
        }
        return this.f17722a.a(CoordUtil.ll2mc(latLng));
    }
}
