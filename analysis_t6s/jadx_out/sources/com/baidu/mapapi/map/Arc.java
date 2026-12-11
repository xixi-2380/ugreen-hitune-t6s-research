package com.baidu.mapapi.map;

import android.os.Bundle;
import com.baidu.mapapi.model.CoordUtil;
import com.baidu.mapapi.model.LatLng;
import com.baidu.platform.comapi.basestruct.GeoPoint;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class Arc extends Overlay {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f17295f = "Arc";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f17296a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f17297b;
    LatLng c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    LatLng f17298d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    LatLng f17299e;

    public Arc() {
        this.type = com.baidu.mapsdkplatform.comapi.map.i.arc;
    }

    @Override // com.baidu.mapapi.map.Overlay
    public Bundle a(Bundle bundle) {
        super.a(bundle);
        ArrayList arrayList = new ArrayList();
        arrayList.clear();
        arrayList.add(this.c);
        arrayList.add(this.f17298d);
        arrayList.add(this.f17299e);
        GeoPoint geoPointLl2mc = CoordUtil.ll2mc((LatLng) arrayList.get(0));
        bundle.putDouble("location_x", geoPointLl2mc.getLongitudeE6());
        bundle.putDouble("location_y", geoPointLl2mc.getLatitudeE6());
        bundle.putInt("width", this.f17297b);
        Overlay.a(arrayList, bundle);
        Overlay.a(this.f17296a, bundle);
        return bundle;
    }

    public int getColor() {
        return this.f17296a;
    }

    public LatLng getEndPoint() {
        return this.f17299e;
    }

    public LatLng getMiddlePoint() {
        return this.f17298d;
    }

    public LatLng getStartPoint() {
        return this.c;
    }

    public int getWidth() {
        return this.f17297b;
    }

    public void setColor(int i3) {
        this.f17296a = i3;
        this.listener.c(this);
    }

    public void setPoints(LatLng latLng, LatLng latLng2, LatLng latLng3) {
        if (latLng == null || latLng2 == null || latLng3 == null) {
            throw new IllegalArgumentException("BDMapSDKException:start and middle and end points can not be null");
        }
        if (latLng == latLng2 || latLng == latLng3 || latLng2 == latLng3) {
            throw new IllegalArgumentException("BDMapSDKException: start and middle and end points can not be same");
        }
        this.c = latLng;
        this.f17298d = latLng2;
        this.f17299e = latLng3;
        this.listener.c(this);
    }

    public void setWidth(int i3) {
        if (i3 > 0) {
            this.f17297b = i3;
            this.listener.c(this);
        }
    }
}
