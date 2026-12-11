package com.baidu.mapapi.utils.poi;

import com.baidu.mapapi.model.LatLng;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class PoiParaOption {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    String f17983a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    String f17984b;
    LatLng c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int f17985d;

    public PoiParaOption center(LatLng latLng) {
        this.c = latLng;
        return this;
    }

    public LatLng getCenter() {
        return this.c;
    }

    public String getKey() {
        return this.f17984b;
    }

    public int getRadius() {
        return this.f17985d;
    }

    public String getUid() {
        return this.f17983a;
    }

    public PoiParaOption key(String str) {
        this.f17984b = str;
        return this;
    }

    public PoiParaOption radius(int i3) {
        this.f17985d = i3;
        return this;
    }

    public PoiParaOption uid(String str) {
        this.f17983a = str;
        return this;
    }
}
