package com.baidu.mapapi.map;

import android.os.Bundle;
import com.baidu.mapapi.model.CoordUtil;
import com.baidu.mapapi.model.LatLng;
import com.baidu.mapapi.search.core.BuildingInfo;
import com.baidu.platform.comapi.basestruct.GeoPoint;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class Prism extends Overlay {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    float f17706a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    List<LatLng> f17707b;
    int c = -16777216;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int f17708d = -16711936;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    BuildingInfo f17709e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    boolean f17710f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    BitmapDescriptor f17711g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    int f17712h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    boolean f17713i;

    public Prism() {
        this.type = com.baidu.mapsdkplatform.comapi.map.i.prism;
    }

    @Override // com.baidu.mapapi.map.Overlay
    public Bundle a(Bundle bundle) {
        super.a(bundle);
        Overlay.b(this.c, bundle);
        Overlay.c(this.f17708d, bundle);
        BitmapDescriptor bitmapDescriptor = this.f17711g;
        if (bitmapDescriptor != null) {
            bundle.putBundle("image_info", bitmapDescriptor.b());
        }
        BuildingInfo buildingInfo = this.f17709e;
        if (buildingInfo != null) {
            bundle.putDouble("m_height", buildingInfo.getHeight());
            bundle.putString("encodedPoints", this.f17709e.getGeom());
            bundle.putInt("encodePointType", EncodePointType.BUILDINGINFO.ordinal());
            bundle.putInt("m_showLevel", this.f17712h);
            bundle.putInt("m_isAnimation", this.f17713i ? 1 : 0);
        } else {
            List<LatLng> list = this.f17707b;
            if (list != null) {
                GeoPoint geoPointLl2mc = CoordUtil.ll2mc(list.get(0));
                bundle.putDouble("location_x", geoPointLl2mc.getLongitudeE6());
                bundle.putDouble("location_y", geoPointLl2mc.getLatitudeE6());
                Overlay.a(this.f17707b, bundle);
                bundle.putDouble("m_height", this.f17706a);
            }
        }
        bundle.putInt("m_isBuilding", this.f17709e != null ? 1 : 0);
        return bundle;
    }

    public BuildingInfo getBuildingInfo() {
        return this.f17709e;
    }

    public BitmapDescriptor getCustomSideImage() {
        return this.f17711g;
    }

    public float getHeight() {
        return this.f17706a;
    }

    public List<LatLng> getPoints() {
        return this.f17707b;
    }

    public int getShowLevel() {
        return this.f17712h;
    }

    public int getSideFaceColor() {
        return this.f17708d;
    }

    public int getTopFaceColor() {
        return this.c;
    }

    public boolean isAnimation() {
        return this.f17713i;
    }

    public void setAnimation(boolean z10) {
        this.f17713i = z10;
    }

    public void setBuildingInfo(BuildingInfo buildingInfo) {
        this.f17709e = buildingInfo;
        this.listener.c(this);
    }

    public void setCustomSideImage(BitmapDescriptor bitmapDescriptor) {
        this.f17711g = bitmapDescriptor;
        this.listener.c(this);
    }

    public void setHeight(float f10) {
        this.f17706a = f10;
        this.listener.c(this);
    }

    public void setPoints(List<LatLng> list) {
        if (list == null) {
            throw new IllegalArgumentException("BDMapSDKException: points list can not be null");
        }
        if (list.size() <= 3) {
            throw new IllegalArgumentException("BDMapSDKException: points count can not less than four");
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
        this.f17707b = list;
        this.listener.c(this);
    }

    public void setShowLevel(int i3) {
        this.f17712h = i3;
    }

    public void setSideFaceColor(int i3) {
        this.f17708d = i3;
        this.listener.c(this);
    }

    public void setTopFaceColor(int i3) {
        this.c = i3;
        this.listener.c(this);
    }
}
