package com.baidu.mapapi.map;

import android.os.Bundle;
import com.baidu.mapapi.model.LatLng;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class ArcOptions extends OverlayOptions {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f17300d = "ArcOptions";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f17301a;
    Bundle c;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private LatLng f17305g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private LatLng f17306h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private LatLng f17307i;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f17303e = -16777216;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f17304f = 5;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    boolean f17302b = true;

    @Override // com.baidu.mapapi.map.OverlayOptions
    public Overlay a() {
        Arc arc = new Arc();
        arc.f17648I = this.f17302b;
        arc.f17647H = this.f17301a;
        arc.f17649J = this.c;
        arc.f17296a = this.f17303e;
        arc.f17297b = this.f17304f;
        arc.c = this.f17305g;
        arc.f17298d = this.f17306h;
        arc.f17299e = this.f17307i;
        return arc;
    }

    public ArcOptions color(int i3) {
        this.f17303e = i3;
        return this;
    }

    public ArcOptions extraInfo(Bundle bundle) {
        this.c = bundle;
        return this;
    }

    public int getColor() {
        return this.f17303e;
    }

    public LatLng getEndPoint() {
        return this.f17307i;
    }

    public Bundle getExtraInfo() {
        return this.c;
    }

    public LatLng getMiddlePoint() {
        return this.f17306h;
    }

    public LatLng getStartPoint() {
        return this.f17305g;
    }

    public int getWidth() {
        return this.f17304f;
    }

    public int getZIndex() {
        return this.f17301a;
    }

    public boolean isVisible() {
        return this.f17302b;
    }

    public ArcOptions points(LatLng latLng, LatLng latLng2, LatLng latLng3) {
        if (latLng == null || latLng2 == null || latLng3 == null) {
            throw new IllegalArgumentException("BDMapSDKException: start and middle and end points can not be null");
        }
        if (latLng == latLng2 || latLng == latLng3 || latLng2 == latLng3) {
            throw new IllegalArgumentException("BDMapSDKException: start and middle and end points can not be same");
        }
        this.f17305g = latLng;
        this.f17306h = latLng2;
        this.f17307i = latLng3;
        return this;
    }

    public ArcOptions visible(boolean z10) {
        this.f17302b = z10;
        return this;
    }

    public ArcOptions width(int i3) {
        if (i3 > 0) {
            this.f17304f = i3;
        }
        return this;
    }

    public ArcOptions zIndex(int i3) {
        this.f17301a = i3;
        return this;
    }
}
