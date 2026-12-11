package com.baidu.mapapi.map;

import android.graphics.Point;
import com.baidu.mapapi.model.LatLng;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class UiSettings {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private com.baidu.mapsdkplatform.comapi.map.d f17795a;

    public UiSettings(com.baidu.mapsdkplatform.comapi.map.d dVar) {
        this.f17795a = dVar;
    }

    public boolean isCompassEnabled() {
        return this.f17795a.t();
    }

    public boolean isOverlookingGesturesEnabled() {
        return this.f17795a.z();
    }

    public boolean isRotateGesturesEnabled() {
        return this.f17795a.y();
    }

    public boolean isScrollGesturesEnabled() {
        return this.f17795a.w();
    }

    public boolean isZoomGesturesEnabled() {
        return this.f17795a.x();
    }

    public void setAllGesturesEnabled(boolean z10) {
        setRotateGesturesEnabled(z10);
        setScrollGesturesEnabled(z10);
        setOverlookingGesturesEnabled(z10);
        setZoomGesturesEnabled(z10);
        setDoubleClickZoomEnabled(z10);
        setTwoTouchClickZoomEnabled(z10);
    }

    public void setCompassEnabled(boolean z10) {
        this.f17795a.n(z10);
    }

    public void setDoubleClickZoomEnabled(boolean z10) {
        this.f17795a.v(z10);
    }

    public void setEnlargeCenterWithDoubleClickEnable(boolean z10) {
        this.f17795a.x(z10);
    }

    public void setFlingEnable(boolean z10) {
        this.f17795a.y(z10);
    }

    public void setInertialAnimation(boolean z10) {
        this.f17795a.u(z10);
    }

    public void setLatLngGesturesCenter(LatLng latLng) {
        this.f17795a.a(latLng);
    }

    public void setOverlookingGesturesEnabled(boolean z10) {
        this.f17795a.A(z10);
    }

    public void setPointGesturesCenter(Point point) {
        this.f17795a.b(point);
    }

    public void setRotateGesturesEnabled(boolean z10) {
        this.f17795a.z(z10);
    }

    public void setScrollGesturesEnabled(boolean z10) {
        this.f17795a.s(z10);
    }

    public void setTwoTouchClickZoomEnabled(boolean z10) {
        this.f17795a.w(z10);
    }

    public void setZoomGesturesEnabled(boolean z10) {
        this.f17795a.t(z10);
    }
}
