package com.baidu.mapapi.map;

import android.os.Bundle;
import com.baidu.mapapi.model.CoordUtil;
import com.baidu.mapapi.model.LatLng;
import com.baidu.platform.comapi.basestruct.GeoPoint;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class Polygon extends Overlay {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    Stroke f17651a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f17652b;
    List<LatLng> c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    List<HoleOptions> f17653d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    HoleOptions f17654e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    boolean f17655f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    String f17656g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    EncodePointType f17657h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    int f17658i = 0;

    public Polygon() {
        this.type = com.baidu.mapsdkplatform.comapi.map.i.polygon;
    }

    private void b(Bundle bundle) {
        BitmapDescriptor bitmapDescriptorFromAsset = BitmapDescriptorFactory.fromAsset(this.f17658i == 1 ? "CircleDashTexture.png" : "lineDashTexture.png");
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
        if (this.f17655f) {
            bundle.putInt("has_dotted_stroke", 1);
            b(bundle);
        } else {
            bundle.putInt("has_dotted_stroke", 0);
        }
        String str = this.f17656g;
        if (str == null || str.length() <= 0 || this.f17657h == null) {
            List<LatLng> list = this.c;
            if (list != null) {
                GeoPoint geoPointLl2mc = CoordUtil.ll2mc(list.get(0));
                bundle.putDouble("location_x", geoPointLl2mc.getLongitudeE6());
                bundle.putDouble("location_y", geoPointLl2mc.getLatitudeE6());
                Overlay.a(this.c, bundle);
                if (this.f17655f) {
                    bundle.putDouble("dotted_stroke_location_x", geoPointLl2mc.getLongitudeE6());
                    bundle.putDouble("dotted_stroke_location_y", geoPointLl2mc.getLatitudeE6());
                }
            }
        } else {
            bundle.putString("encodedPoints", this.f17656g);
            bundle.putInt("encodePointType", this.f17657h.ordinal());
        }
        Overlay.a(this.f17652b, bundle);
        if (this.f17651a == null) {
            bundle.putInt("has_stroke", 0);
        } else {
            bundle.putInt("has_stroke", 1);
            bundle.putBundle("stroke", this.f17651a.a(new Bundle()));
        }
        List<HoleOptions> list2 = this.f17653d;
        if (list2 != null && list2.size() != 0) {
            c(this.f17653d, bundle);
            return bundle;
        }
        if (this.f17654e == null) {
            bundle.putInt("has_holes", 0);
            return bundle;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(this.f17654e);
        c((List<HoleOptions>) arrayList, bundle);
        return bundle;
    }

    public String getEncodedPoint() {
        return this.f17656g;
    }

    public int getFillColor() {
        return this.f17652b;
    }

    public HoleOptions getHoleOption() {
        return this.f17654e;
    }

    public List<HoleOptions> getHoleOptions() {
        return this.f17653d;
    }

    public EncodePointType getPointType() {
        return this.f17657h;
    }

    public List<LatLng> getPoints() {
        return this.c;
    }

    public Stroke getStroke() {
        return this.f17651a;
    }

    public void setEncodeInfo(String str, EncodePointType encodePointType) {
        this.f17656g = str;
        this.f17657h = encodePointType;
        this.listener.c(this);
    }

    public void setFillColor(int i3) {
        this.f17652b = i3;
        this.listener.c(this);
    }

    public void setHoleOption(HoleOptions holeOptions) {
        this.f17654e = holeOptions;
        this.f17653d = null;
        this.listener.c(this);
    }

    public void setHoleOptions(List<HoleOptions> list) {
        this.f17653d = list;
        this.f17654e = null;
        this.listener.c(this);
    }

    public void setPoints(List<LatLng> list) {
        if (list == null) {
            throw new IllegalArgumentException("BDMapSDKException: points list can not be null");
        }
        if (list.size() <= 2) {
            throw new IllegalArgumentException("BDMapSDKException: points count can not less than three");
        }
        if (list.contains(null)) {
            throw new IllegalArgumentException("BDMapSDKException: points list can not contains null");
        }
        int i3 = 0;
        while (i3 < list.size()) {
            int i10 = i3 + 1;
            for (int i11 = i10; i11 < list.size(); i11++) {
                if (list.get(i3) == list.get(i11)) {
                    throw new IllegalArgumentException("BDMapSDKException: points list can not has same points");
                }
            }
            i3 = i10;
        }
        this.c = list;
        this.listener.c(this);
    }

    public void setStroke(Stroke stroke) {
        this.f17651a = stroke;
        this.listener.c(this);
    }
}
