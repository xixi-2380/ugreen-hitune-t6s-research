package com.baidu.mapapi.map;

import android.os.Bundle;
import com.baidu.mapapi.model.LatLng;
import com.baidu.mapapi.model.LatLngBounds;
import com.yalantis.ucrop.view.CropImageView;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class GroundOverlayOptions extends OverlayOptions {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f17446a;
    Bundle c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private BitmapDescriptor f17448d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private LatLng f17449e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f17450f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f17451g;
    private LatLngBounds j;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private float f17452h = 0.5f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private float f17453i = 0.5f;
    private float k = 1.0f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    boolean f17447b = true;

    @Override // com.baidu.mapapi.map.OverlayOptions
    public Overlay a() {
        LatLng latLng;
        int i3;
        GroundOverlay groundOverlay = new GroundOverlay();
        groundOverlay.f17648I = this.f17447b;
        groundOverlay.f17647H = this.f17446a;
        groundOverlay.f17649J = this.c;
        BitmapDescriptor bitmapDescriptor = this.f17448d;
        if (bitmapDescriptor == null) {
            throw new IllegalStateException("BDMapSDKException: when you add ground overlay, you must set the image");
        }
        groundOverlay.f17439b = bitmapDescriptor;
        LatLngBounds latLngBounds = this.j;
        if (latLngBounds == null && (latLng = this.f17449e) != null) {
            int i10 = this.f17450f;
            if (i10 <= 0 || (i3 = this.f17451g) <= 0) {
                throw new IllegalArgumentException("BDMapSDKException: when you add ground overlay, the width and height must greater than 0");
            }
            groundOverlay.c = latLng;
            groundOverlay.f17442f = this.f17452h;
            groundOverlay.f17443g = this.f17453i;
            groundOverlay.f17440d = i10;
            groundOverlay.f17441e = i3;
            groundOverlay.f17438a = 2;
        } else {
            if (this.f17449e != null || latLngBounds == null) {
                throw new IllegalStateException("BDMapSDKException: when you add ground overlay, you must set one of position or bounds");
            }
            groundOverlay.f17444h = latLngBounds;
            groundOverlay.f17438a = 1;
        }
        groundOverlay.f17445i = this.k;
        return groundOverlay;
    }

    public GroundOverlayOptions anchor(float f10, float f11) {
        if (f10 >= CropImageView.DEFAULT_ASPECT_RATIO && f10 <= 1.0f && f11 >= CropImageView.DEFAULT_ASPECT_RATIO && f11 <= 1.0f) {
            this.f17452h = f10;
            this.f17453i = f11;
        }
        return this;
    }

    public GroundOverlayOptions dimensions(int i3) {
        this.f17450f = i3;
        this.f17451g = Integer.MAX_VALUE;
        return this;
    }

    public GroundOverlayOptions extraInfo(Bundle bundle) {
        this.c = bundle;
        return this;
    }

    public float getAnchorX() {
        return this.f17452h;
    }

    public float getAnchorY() {
        return this.f17453i;
    }

    public LatLngBounds getBounds() {
        return this.j;
    }

    public Bundle getExtraInfo() {
        return this.c;
    }

    public int getHeight() {
        int i3 = this.f17451g;
        if (i3 != Integer.MAX_VALUE) {
            return i3;
        }
        return (int) ((this.f17448d.f17383a.getHeight() * this.f17450f) / this.f17448d.f17383a.getWidth());
    }

    public BitmapDescriptor getImage() {
        return this.f17448d;
    }

    public LatLng getPosition() {
        return this.f17449e;
    }

    public float getTransparency() {
        return this.k;
    }

    public int getWidth() {
        return this.f17450f;
    }

    public int getZIndex() {
        return this.f17446a;
    }

    public GroundOverlayOptions image(BitmapDescriptor bitmapDescriptor) {
        if (bitmapDescriptor == null) {
            throw new IllegalArgumentException("BDMapSDKException: image can not be null");
        }
        this.f17448d = bitmapDescriptor;
        return this;
    }

    public boolean isVisible() {
        return this.f17447b;
    }

    public GroundOverlayOptions position(LatLng latLng) {
        if (latLng == null) {
            throw new IllegalArgumentException("BDMapSDKException: position can not be null");
        }
        this.f17449e = latLng;
        return this;
    }

    public GroundOverlayOptions positionFromBounds(LatLngBounds latLngBounds) {
        if (latLngBounds == null) {
            throw new IllegalArgumentException("BDMapSDKException: bounds can not be null");
        }
        this.j = latLngBounds;
        return this;
    }

    public GroundOverlayOptions transparency(float f10) {
        if (f10 <= 1.0f && f10 >= CropImageView.DEFAULT_ASPECT_RATIO) {
            this.k = f10;
        }
        return this;
    }

    public GroundOverlayOptions visible(boolean z10) {
        this.f17447b = z10;
        return this;
    }

    public GroundOverlayOptions zIndex(int i3) {
        this.f17446a = i3;
        return this;
    }

    public GroundOverlayOptions dimensions(int i3, int i10) {
        this.f17450f = i3;
        this.f17451g = i10;
        return this;
    }
}
