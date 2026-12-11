package com.baidu.mapapi.map;

import android.os.Bundle;
import com.baidu.mapapi.model.CoordUtil;
import com.baidu.mapapi.model.LatLng;
import com.baidu.platform.comapi.basestruct.GeoPoint;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class Dot extends Overlay {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    LatLng f17414a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f17415b;
    int c;

    public Dot() {
        this.type = com.baidu.mapsdkplatform.comapi.map.i.dot;
    }

    @Override // com.baidu.mapapi.map.Overlay
    public Bundle a(Bundle bundle) {
        super.a(bundle);
        GeoPoint geoPointLl2mc = CoordUtil.ll2mc(this.f17414a);
        bundle.putDouble("location_x", geoPointLl2mc.getLongitudeE6());
        bundle.putDouble("location_y", geoPointLl2mc.getLatitudeE6());
        bundle.putInt("radius", this.c);
        Overlay.a(this.f17415b, bundle);
        return bundle;
    }

    public LatLng getCenter() {
        return this.f17414a;
    }

    public int getColor() {
        return this.f17415b;
    }

    public int getRadius() {
        return this.c;
    }

    public void setCenter(LatLng latLng) {
        if (latLng == null) {
            throw new IllegalArgumentException("BDMapSDKException: dot center can not be null");
        }
        this.f17414a = latLng;
        this.listener.c(this);
    }

    public void setColor(int i3) {
        this.f17415b = i3;
        this.listener.c(this);
    }

    public void setRadius(int i3) {
        if (i3 > 0) {
            this.c = i3;
            this.listener.c(this);
        }
    }
}
