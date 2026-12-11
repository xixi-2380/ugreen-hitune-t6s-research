package com.baidu.mapapi.map;

import android.os.Bundle;
import com.baidu.mapapi.model.CoordUtil;
import com.baidu.mapapi.model.LatLng;
import com.baidu.mapapi.model.LatLngBounds;
import com.baidu.platform.comapi.basestruct.GeoPoint;
import com.yalantis.ucrop.view.CropImageView;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class GroundOverlay extends Overlay {
    private static final String j = "GroundOverlay";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f17438a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    BitmapDescriptor f17439b;
    LatLng c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    double f17440d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    double f17441e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    float f17442f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    float f17443g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    LatLngBounds f17444h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    float f17445i;

    public GroundOverlay() {
        this.type = com.baidu.mapsdkplatform.comapi.map.i.ground;
    }

    @Override // com.baidu.mapapi.map.Overlay
    public Bundle a(Bundle bundle) {
        super.a(bundle);
        bundle.putBundle("image_info", this.f17439b.b());
        if (this.f17438a == 1) {
            GeoPoint geoPointLl2mc = CoordUtil.ll2mc(this.f17444h.southwest);
            double longitudeE6 = geoPointLl2mc.getLongitudeE6();
            double latitudeE6 = geoPointLl2mc.getLatitudeE6();
            GeoPoint geoPointLl2mc2 = CoordUtil.ll2mc(this.f17444h.northeast);
            double longitudeE7 = geoPointLl2mc2.getLongitudeE6();
            double latitudeE7 = geoPointLl2mc2.getLatitudeE6();
            double d10 = longitudeE7 - longitudeE6;
            this.f17440d = d10;
            double d11 = latitudeE7 - latitudeE6;
            this.f17441e = d11;
            this.c = CoordUtil.mc2ll(new GeoPoint((d11 / 2.0d) + latitudeE6, (d10 / 2.0d) + longitudeE6));
            this.f17442f = 0.5f;
            this.f17443g = 0.5f;
        }
        double d12 = this.f17440d;
        if (d12 <= 0.0d || this.f17441e <= 0.0d) {
            throw new IllegalStateException("BDMapSDKException: when you add ground overlay, the width and height must greater than 0");
        }
        bundle.putDouble("x_distance", d12);
        if (this.f17441e == 2.147483647E9d) {
            this.f17441e = (int) ((this.f17440d * ((double) this.f17439b.f17383a.getHeight())) / ((double) this.f17439b.f17383a.getWidth()));
        }
        bundle.putDouble("y_distance", this.f17441e);
        GeoPoint geoPointLl2mc3 = CoordUtil.ll2mc(this.c);
        bundle.putDouble("location_x", geoPointLl2mc3.getLongitudeE6());
        bundle.putDouble("location_y", geoPointLl2mc3.getLatitudeE6());
        bundle.putFloat("anchor_x", this.f17442f);
        bundle.putFloat("anchor_y", this.f17443g);
        bundle.putFloat("transparency", this.f17445i);
        return bundle;
    }

    public float getAnchorX() {
        return this.f17442f;
    }

    public float getAnchorY() {
        return this.f17443g;
    }

    public LatLngBounds getBounds() {
        return this.f17444h;
    }

    public double getHeight() {
        return this.f17441e;
    }

    public BitmapDescriptor getImage() {
        return this.f17439b;
    }

    public LatLng getPosition() {
        return this.c;
    }

    public float getTransparency() {
        return this.f17445i;
    }

    public double getWidth() {
        return this.f17440d;
    }

    public void setAnchor(float f10, float f11) {
        if (f10 < CropImageView.DEFAULT_ASPECT_RATIO || f10 > 1.0f || f11 < CropImageView.DEFAULT_ASPECT_RATIO || f11 > 1.0f) {
            return;
        }
        this.f17442f = f10;
        this.f17443g = f11;
        this.listener.c(this);
    }

    public void setDimensions(int i3) {
        this.f17440d = i3;
        this.f17441e = 2.147483647E9d;
        this.listener.c(this);
    }

    public void setImage(BitmapDescriptor bitmapDescriptor) {
        if (bitmapDescriptor == null) {
            throw new IllegalArgumentException("BDMapSDKException: image can not be null");
        }
        this.f17439b = bitmapDescriptor;
        this.listener.c(this);
    }

    public void setPosition(LatLng latLng) {
        if (latLng == null) {
            throw new IllegalArgumentException("BDMapSDKException: position can not be null");
        }
        this.f17438a = 2;
        this.c = latLng;
        this.listener.c(this);
    }

    public void setPositionFromBounds(LatLngBounds latLngBounds) {
        if (latLngBounds == null) {
            throw new IllegalArgumentException("BDMapSDKException: bounds can not be null");
        }
        this.f17438a = 1;
        this.f17444h = latLngBounds;
        this.listener.c(this);
    }

    public void setTransparency(float f10) {
        if (f10 > 1.0f || f10 < CropImageView.DEFAULT_ASPECT_RATIO) {
            return;
        }
        this.f17445i = f10;
        this.listener.c(this);
    }

    public void setDimensions(int i3, int i10) {
        this.f17440d = i3;
        this.f17441e = i10;
        this.listener.c(this);
    }
}
