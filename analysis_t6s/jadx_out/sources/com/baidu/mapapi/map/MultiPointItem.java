package com.baidu.mapapi.map;

import com.baidu.mapapi.model.LatLng;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class MultiPointItem {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private LatLng f17632a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f17633b;

    public MultiPointItem(LatLng latLng) {
        if (latLng == null) {
            throw new IllegalArgumentException("BDMapSDKException: MultiPointItem point can not be null");
        }
        this.f17632a = latLng;
    }

    public LatLng getPoint() {
        return this.f17632a;
    }

    public String getTitle() {
        return this.f17633b;
    }

    public void setTitle(String str) {
        this.f17633b = str;
    }
}
