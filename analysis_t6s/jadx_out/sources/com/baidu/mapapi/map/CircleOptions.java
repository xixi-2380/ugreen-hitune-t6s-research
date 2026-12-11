package com.baidu.mapapi.map;

import android.os.Bundle;
import com.baidu.mapapi.model.LatLng;
import com.yalantis.ucrop.view.CropImageView;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class CircleOptions extends OverlayOptions {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f17400d = "CircleOptions";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f17401a;
    Bundle c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private LatLng f17403e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f17405g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Stroke f17406h;
    private List<HoleOptions> k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private HoleOptions f17408l;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f17410n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f17411o;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f17404f = -16777216;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f17407i = false;
    private int j = 0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f17409m = false;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private float f17412p = 0.5f;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private float f17413q = 0.2f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    boolean f17402b = true;

    @Override // com.baidu.mapapi.map.OverlayOptions
    public Overlay a() {
        Circle circle = new Circle();
        circle.f17648I = this.f17402b;
        circle.f17647H = this.f17401a;
        circle.f17649J = this.c;
        circle.f17388b = this.f17404f;
        circle.f17387a = this.f17403e;
        circle.c = this.f17405g;
        circle.f17389d = this.f17406h;
        circle.f17390e = this.f17407i;
        circle.f17391f = this.j;
        circle.f17392g = this.k;
        circle.f17393h = this.f17408l;
        circle.f17394i = this.f17409m;
        circle.j = this.f17410n;
        circle.k = this.f17411o;
        circle.f17395l = this.f17412p;
        circle.f17396m = this.f17413q;
        return circle;
    }

    public CircleOptions addHoleOption(HoleOptions holeOptions) {
        this.f17408l = holeOptions;
        return this;
    }

    public CircleOptions addHoleOptions(List<HoleOptions> list) {
        this.k = list;
        return this;
    }

    public CircleOptions center(LatLng latLng) {
        if (latLng == null) {
            throw new IllegalArgumentException("BDMapSDKException: circle center can not be null");
        }
        this.f17403e = latLng;
        return this;
    }

    public CircleOptions dottedStroke(boolean z10) {
        this.f17407i = z10;
        return this;
    }

    public CircleOptions dottedStrokeType(CircleDottedStrokeType circleDottedStrokeType) {
        this.j = circleDottedStrokeType.ordinal();
        return this;
    }

    public CircleOptions extraInfo(Bundle bundle) {
        this.c = bundle;
        return this;
    }

    public CircleOptions fillColor(int i3) {
        this.f17404f = i3;
        return this;
    }

    public LatLng getCenter() {
        return this.f17403e;
    }

    public int getCenterColor() {
        return this.f17410n;
    }

    public float getColorWeight() {
        return this.f17413q;
    }

    public Bundle getExtraInfo() {
        return this.c;
    }

    public int getFillColor() {
        return this.f17404f;
    }

    public int getRadius() {
        return this.f17405g;
    }

    public float getRadiusWeight() {
        return this.f17412p;
    }

    public int getSideColor() {
        return this.f17411o;
    }

    public Stroke getStroke() {
        return this.f17406h;
    }

    public int getZIndex() {
        return this.f17401a;
    }

    public boolean isIsGradientCircle() {
        return this.f17409m;
    }

    public boolean isVisible() {
        return this.f17402b;
    }

    public CircleOptions radius(int i3) {
        this.f17405g = i3;
        return this;
    }

    public CircleOptions setCenterColor(int i3) {
        this.f17410n = i3;
        return this;
    }

    public CircleOptions setColorWeight(float f10) {
        if (f10 > CropImageView.DEFAULT_ASPECT_RATIO && f10 < 1.0f) {
            this.f17413q = f10;
        }
        return this;
    }

    public CircleOptions setIsGradientCircle(boolean z10) {
        this.f17409m = z10;
        return this;
    }

    public CircleOptions setRadiusWeight(float f10) {
        if (f10 > CropImageView.DEFAULT_ASPECT_RATIO && f10 < 1.0f) {
            this.f17412p = f10;
        }
        return this;
    }

    public CircleOptions setSideColor(int i3) {
        this.f17411o = i3;
        return this;
    }

    public CircleOptions stroke(Stroke stroke) {
        this.f17406h = stroke;
        return this;
    }

    public CircleOptions visible(boolean z10) {
        this.f17402b = z10;
        return this;
    }

    public CircleOptions zIndex(int i3) {
        this.f17401a = i3;
        return this;
    }
}
