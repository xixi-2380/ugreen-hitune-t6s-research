package com.baidu.mapapi.map;

import android.os.Bundle;
import com.baidu.mapapi.model.LatLng;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class DotOptions extends OverlayOptions {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f17416a;
    Bundle c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private LatLng f17418d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f17419e = -16777216;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f17420f = 5;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    boolean f17417b = true;

    @Override // com.baidu.mapapi.map.OverlayOptions
    public Overlay a() {
        Dot dot = new Dot();
        dot.f17648I = this.f17417b;
        dot.f17647H = this.f17416a;
        dot.f17649J = this.c;
        dot.f17415b = this.f17419e;
        dot.f17414a = this.f17418d;
        dot.c = this.f17420f;
        return dot;
    }

    public DotOptions center(LatLng latLng) {
        if (latLng == null) {
            throw new IllegalArgumentException("BDMapSDKException: dot center can not be null");
        }
        this.f17418d = latLng;
        return this;
    }

    public DotOptions color(int i3) {
        this.f17419e = i3;
        return this;
    }

    public DotOptions extraInfo(Bundle bundle) {
        this.c = bundle;
        return this;
    }

    public LatLng getCenter() {
        return this.f17418d;
    }

    public int getColor() {
        return this.f17419e;
    }

    public Bundle getExtraInfo() {
        return this.c;
    }

    public int getRadius() {
        return this.f17420f;
    }

    public int getZIndex() {
        return this.f17416a;
    }

    public boolean isVisible() {
        return this.f17417b;
    }

    public DotOptions radius(int i3) {
        if (i3 > 0) {
            this.f17420f = i3;
        }
        return this;
    }

    public DotOptions visible(boolean z10) {
        this.f17417b = z10;
        return this;
    }

    public DotOptions zIndex(int i3) {
        this.f17416a = i3;
        return this;
    }
}
