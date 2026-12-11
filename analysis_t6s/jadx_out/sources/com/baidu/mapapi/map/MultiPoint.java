package com.baidu.mapapi.map;

import android.os.Bundle;
import com.baidu.mapapi.model.CoordUtil;
import com.baidu.platform.comapi.basestruct.GeoPoint;
import com.yalantis.ucrop.view.CropImageView;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class MultiPoint extends Overlay {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    List<MultiPointItem> f17627a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    BitmapDescriptor f17628b;
    int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int f17629d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    float f17630e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    float f17631f;

    public MultiPoint() {
        this.type = com.baidu.mapsdkplatform.comapi.map.i.multiPoint;
    }

    @Override // com.baidu.mapapi.map.Overlay
    public Bundle a(Bundle bundle) {
        super.a(bundle);
        List<MultiPointItem> list = this.f17627a;
        if (list != null && list.size() > 0) {
            GeoPoint geoPointLl2mc = CoordUtil.ll2mc(this.f17627a.get(0).getPoint());
            bundle.putDouble("location_x", geoPointLl2mc.getLongitudeE6());
            bundle.putDouble("location_y", geoPointLl2mc.getLatitudeE6());
            ArrayList arrayList = new ArrayList();
            for (int i3 = 0; i3 < this.f17627a.size(); i3++) {
                MultiPointItem multiPointItem = this.f17627a.get(i3);
                if (multiPointItem != null) {
                    arrayList.add(multiPointItem.getPoint());
                }
            }
            Overlay.a(arrayList, bundle);
        }
        BitmapDescriptor bitmapDescriptor = this.f17628b;
        if (bitmapDescriptor != null) {
            bundle.putBundle("image_info", bitmapDescriptor.b());
        }
        bundle.putInt("isClickable", 1);
        bundle.putFloat("anchor_x", this.f17630e);
        bundle.putFloat("anchor_y", this.f17631f);
        bundle.putFloat("pointsize_x", this.c);
        bundle.putFloat("pointsize_y", this.f17629d);
        return bundle;
    }

    public void anchor(float f10, float f11) {
        if (f10 < CropImageView.DEFAULT_ASPECT_RATIO || f10 > 1.0f || f11 < CropImageView.DEFAULT_ASPECT_RATIO || f11 > 1.0f) {
            return;
        }
        this.f17630e = f10;
        this.f17631f = f11;
        this.listener.c(this);
    }

    public float getAnchorX() {
        return this.f17630e;
    }

    public float getAnchorY() {
        return this.f17631f;
    }

    public BitmapDescriptor getIcon() {
        return this.f17628b;
    }

    public List<MultiPointItem> getMultiPointItems() {
        return this.f17627a;
    }

    public int getPointSizeHeight() {
        return this.f17629d;
    }

    public int getPointSizeWidth() {
        return this.c;
    }

    public void setIcon(BitmapDescriptor bitmapDescriptor) {
        if (bitmapDescriptor == null) {
            throw new IllegalArgumentException("BDMapSDKException: marker's icon can not be null");
        }
        this.f17628b = bitmapDescriptor;
        if (this.c == 0) {
            this.c = bitmapDescriptor.getBitmap().getWidth();
        }
        if (this.f17629d == 0) {
            this.f17629d = bitmapDescriptor.getBitmap().getHeight();
        }
        this.listener.c(this);
    }

    public void setMultiPointItems(List<MultiPointItem> list) {
        if (list == null) {
            throw new IllegalArgumentException("BDMapSDKException: multiPointItems list can not be null");
        }
        if (list.contains(null)) {
            throw new IllegalArgumentException("BDMapSDKException: multiPointItems list can not contains null");
        }
        this.f17627a = list;
        this.listener.c(this);
    }

    public void setPointSize(int i3, int i10) {
        if (this.c <= 0 || this.f17629d <= 0) {
            throw new IllegalArgumentException("BDMapSDKException: MultiPoint setPointSize can not be 0 Or can't less than 0");
        }
        this.c = i3;
        this.f17629d = i10;
        this.listener.c(this);
    }
}
