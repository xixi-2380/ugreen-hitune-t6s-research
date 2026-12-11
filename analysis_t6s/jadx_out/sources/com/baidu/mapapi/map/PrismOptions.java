package com.baidu.mapapi.map;

import com.baidu.mapapi.model.LatLng;
import com.baidu.mapapi.search.core.BuildingInfo;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class PrismOptions extends OverlayOptions {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float f17715b;
    private List<LatLng> c;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private BuildingInfo f17718f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private BitmapDescriptor f17719g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f17720h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f17721i;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f17716d = -16777216;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f17717e = -16777216;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    boolean f17714a = true;
    private boolean j = true;

    @Override // com.baidu.mapapi.map.OverlayOptions
    public Overlay a() {
        List<LatLng> list;
        Prism prism = new Prism();
        prism.f17648I = this.f17714a;
        prism.f17711g = this.f17719g;
        prism.f17706a = this.f17715b;
        prism.f17710f = this.f17720h;
        prism.f17713i = this.j;
        prism.f17712h = this.f17721i;
        if (this.f17718f == null && ((list = this.c) == null || list.size() <= 3)) {
            throw new IllegalStateException("BDMapSDKException: when you add prism, you must at least supply 4 points");
        }
        prism.f17707b = this.c;
        prism.f17708d = this.f17717e;
        prism.c = this.f17716d;
        prism.f17709e = this.f17718f;
        return prism;
    }

    public PrismOptions customSideImage(BitmapDescriptor bitmapDescriptor) {
        this.f17719g = bitmapDescriptor;
        return this;
    }

    public BuildingInfo getBuildingInfo() {
        return this.f17718f;
    }

    public BitmapDescriptor getCustomSideImage() {
        return this.f17719g;
    }

    public float getHeight() {
        return this.f17715b;
    }

    public List<LatLng> getPoints() {
        return this.c;
    }

    public int getShowLevel() {
        return this.f17721i;
    }

    public int getSideFaceColor() {
        return this.f17717e;
    }

    public int getTopFaceColor() {
        return this.f17716d;
    }

    public boolean isAnimation() {
        return this.j;
    }

    public boolean isVisible() {
        return this.f17714a;
    }

    public PrismOptions setAnimation(boolean z10) {
        this.j = z10;
        return this;
    }

    public PrismOptions setBuildingInfo(BuildingInfo buildingInfo) {
        this.f17718f = buildingInfo;
        return this;
    }

    public PrismOptions setHeight(float f10) {
        this.f17715b = f10;
        return this;
    }

    public PrismOptions setPoints(List<LatLng> list) {
        this.c = list;
        return this;
    }

    public PrismOptions setShowLevel(int i3) {
        this.f17721i = i3;
        return this;
    }

    public PrismOptions setSideFaceColor(int i3) {
        this.f17717e = i3;
        return this;
    }

    public PrismOptions setTopFaceColor(int i3) {
        this.f17716d = i3;
        return this;
    }

    public PrismOptions showMarker(boolean z10) {
        this.f17720h = z10;
        return this;
    }

    public PrismOptions visible(boolean z10) {
        this.f17714a = z10;
        return this;
    }
}
