package com.baidu.mapapi.map;

import com.yalantis.ucrop.view.CropImageView;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class MultiPointOption extends OverlayOptions {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private List<MultiPointItem> f17634a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private BitmapDescriptor f17635b;
    private int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f17636d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f17637e = 0.5f;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float f17638f = 0.5f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f17639g = true;

    @Override // com.baidu.mapapi.map.OverlayOptions
    public Overlay a() {
        MultiPoint multiPoint = new MultiPoint();
        multiPoint.f17628b = this.f17635b;
        List<MultiPointItem> list = this.f17634a;
        if (list == null) {
            throw new IllegalStateException("BDMapSDKException: when you add mMultiPointItems, you must set the mMultiPointItems");
        }
        multiPoint.f17627a = list;
        multiPoint.f17629d = this.f17636d;
        multiPoint.c = this.c;
        multiPoint.f17630e = this.f17637e;
        multiPoint.f17631f = this.f17638f;
        multiPoint.f17648I = this.f17639g;
        return multiPoint;
    }

    public float getAnchorX() {
        return this.f17637e;
    }

    public float getAnchorY() {
        return this.f17638f;
    }

    public BitmapDescriptor getIcon() {
        return this.f17635b;
    }

    public List<MultiPointItem> getMultiPointItems() {
        return this.f17634a;
    }

    public int getPointSizeHeight() {
        return this.f17636d;
    }

    public int getPointSizeWidth() {
        return this.c;
    }

    public boolean isVisible() {
        return this.f17639g;
    }

    public MultiPointOption setAnchor(float f10, float f11) {
        if (f10 >= CropImageView.DEFAULT_ASPECT_RATIO && f10 <= 1.0f && f11 >= CropImageView.DEFAULT_ASPECT_RATIO && f11 <= 1.0f) {
            this.f17637e = f10;
            this.f17638f = f11;
        }
        return this;
    }

    public MultiPointOption setIcon(BitmapDescriptor bitmapDescriptor) {
        if (bitmapDescriptor == null) {
            throw new IllegalArgumentException("BDMapSDKException: MultiPoint icon can not be null");
        }
        if (this.c == 0) {
            this.c = bitmapDescriptor.getBitmap().getWidth();
        }
        if (this.f17636d == 0) {
            this.f17636d = bitmapDescriptor.getBitmap().getHeight();
        }
        this.f17635b = bitmapDescriptor;
        return this;
    }

    public MultiPointOption setMultiPointItems(List<MultiPointItem> list) {
        if (list == null) {
            throw new IllegalArgumentException("BDMapSDKException: multiPointItems list can not be null");
        }
        if (list.contains(null)) {
            throw new IllegalArgumentException("BDMapSDKException: multiPointItems list can not contains null");
        }
        this.f17634a = list;
        return this;
    }

    public MultiPointOption setPointSize(int i3, int i10) {
        if (this.c <= 0 || this.f17636d <= 0) {
            throw new IllegalArgumentException("BDMapSDKException: MultiPoint setPointSize can not be 0 Or can't less than 0");
        }
        this.c = i3;
        this.f17636d = i10;
        return this;
    }

    public MultiPointOption visible(boolean z10) {
        this.f17639g = z10;
        return this;
    }
}
