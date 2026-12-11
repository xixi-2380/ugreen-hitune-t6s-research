package com.baidu.mapapi.map;

import android.os.Bundle;
import com.baidu.mapapi.model.CoordUtil;
import com.baidu.mapapi.model.LatLng;
import com.baidu.platform.comapi.basestruct.GeoPoint;
import com.yalantis.ucrop.view.CropImageView;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class Circle extends Overlay {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    LatLng f17387a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f17388b;
    int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    Stroke f17389d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    boolean f17390e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    List<HoleOptions> f17392g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    HoleOptions f17393h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    boolean f17394i;
    int j;
    int k;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    int f17391f = 0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    float f17395l = 0.5f;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    float f17396m = 0.2f;

    public Circle() {
        this.type = com.baidu.mapsdkplatform.comapi.map.i.circle;
    }

    private void b(Bundle bundle) {
        BitmapDescriptor bitmapDescriptorFromAsset = BitmapDescriptorFactory.fromAsset(this.f17391f == 1 ? "CircleDashTexture.png" : "lineDashTexture.png");
        if (bitmapDescriptorFromAsset != null) {
            bundle.putBundle("image_info", bitmapDescriptorFromAsset.b());
        }
    }

    private void c(List<HoleOptions> list, Bundle bundle) {
        Bundle bundle2 = new Bundle();
        boolean zB = Overlay.b(list, bundle2);
        bundle.putInt("has_holes", zB ? 1 : 0);
        if (zB) {
            bundle.putBundle("holes", bundle2);
        }
    }

    @Override // com.baidu.mapapi.map.Overlay
    public Bundle a(Bundle bundle) {
        super.a(bundle);
        GeoPoint geoPointLl2mc = CoordUtil.ll2mc(this.f17387a);
        bundle.putDouble("location_x", geoPointLl2mc.getLongitudeE6());
        bundle.putDouble("location_y", geoPointLl2mc.getLatitudeE6());
        if (this.f17394i) {
            bundle.putInt("m_isGradientCircle", 1);
            Overlay.d(this.j, bundle);
            Overlay.e(this.k, bundle);
            bundle.putFloat("m_color_weight", this.f17396m);
            bundle.putFloat("m_radius_weight", this.f17395l);
        } else {
            bundle.putInt("m_isGradientCircle", 0);
        }
        if (this.f17390e) {
            bundle.putDouble("dotted_stroke_location_x", geoPointLl2mc.getLongitudeE6());
            bundle.putDouble("dotted_stroke_location_y", geoPointLl2mc.getLatitudeE6());
            bundle.putInt("has_dotted_stroke", 1);
            b(bundle);
        } else {
            bundle.putInt("has_dotted_stroke", 0);
        }
        bundle.putInt("radius", CoordUtil.getMCDistanceByOneLatLngAndRadius(this.f17387a, this.c));
        Overlay.a(this.f17388b, bundle);
        if (this.f17389d == null) {
            bundle.putInt("has_stroke", 0);
        } else {
            bundle.putInt("has_stroke", 1);
            bundle.putBundle("stroke", this.f17389d.a(new Bundle()));
        }
        List<HoleOptions> list = this.f17392g;
        if (list != null && list.size() != 0) {
            c(this.f17392g, bundle);
            return bundle;
        }
        if (this.f17393h == null) {
            bundle.putInt("has_holes", 0);
            return bundle;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(this.f17393h);
        c((List<HoleOptions>) arrayList, bundle);
        return bundle;
    }

    public LatLng getCenter() {
        return this.f17387a;
    }

    public int getCenterColor() {
        return this.j;
    }

    public float getColorWeight() {
        return this.f17396m;
    }

    public int getDottedStrokeType() {
        return this.f17391f;
    }

    public int getFillColor() {
        return this.f17388b;
    }

    public HoleOptions getHoleOption() {
        return this.f17393h;
    }

    public List<HoleOptions> getHoleOptions() {
        return this.f17392g;
    }

    public int getRadius() {
        return this.c;
    }

    public float getRadiusWeight() {
        return this.f17395l;
    }

    public int getSideColor() {
        return this.k;
    }

    public Stroke getStroke() {
        return this.f17389d;
    }

    public boolean isDottedStroke() {
        return this.f17390e;
    }

    public boolean isIsGradientCircle() {
        return this.f17394i;
    }

    public void setCenter(LatLng latLng) {
        if (latLng == null) {
            throw new IllegalArgumentException("BDMapSDKException: circle center can not be null");
        }
        this.f17387a = latLng;
        this.listener.c(this);
    }

    public void setCenterColor(int i3) {
        this.j = i3;
        this.listener.c(this);
    }

    public void setColorWeight(float f10) {
        if (f10 <= CropImageView.DEFAULT_ASPECT_RATIO || f10 >= 1.0f) {
            return;
        }
        this.f17396m = f10;
        this.listener.c(this);
    }

    public void setDottedStroke(boolean z10) {
        this.f17390e = z10;
        this.listener.c(this);
    }

    public void setDottedStrokeType(CircleDottedStrokeType circleDottedStrokeType) {
        this.f17391f = circleDottedStrokeType.ordinal();
        this.listener.c(this);
    }

    public void setFillColor(int i3) {
        this.f17388b = i3;
        this.listener.c(this);
    }

    public void setHoleOption(HoleOptions holeOptions) {
        this.f17393h = holeOptions;
        this.f17392g = null;
        this.listener.c(this);
    }

    public void setHoleOptions(List<HoleOptions> list) {
        this.f17392g = list;
        this.f17393h = null;
        this.listener.c(this);
    }

    public void setIsGradientCircle(boolean z10) {
        this.f17394i = z10;
        this.listener.c(this);
    }

    public void setRadius(int i3) {
        this.c = i3;
        this.listener.c(this);
    }

    public void setRadiusWeight(float f10) {
        if (f10 <= CropImageView.DEFAULT_ASPECT_RATIO || f10 >= 1.0f) {
            return;
        }
        this.f17395l = f10;
        this.listener.c(this);
    }

    public void setSideColor(int i3) {
        this.k = i3;
        this.listener.c(this);
    }

    public void setStroke(Stroke stroke) {
        this.f17389d = stroke;
        this.listener.c(this);
    }
}
