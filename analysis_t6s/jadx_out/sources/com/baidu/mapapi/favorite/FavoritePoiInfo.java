package com.baidu.mapapi.favorite;

import com.baidu.mapapi.model.LatLng;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class FavoritePoiInfo {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    String f17279a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    String f17280b;
    LatLng c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    String f17281d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    String f17282e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    String f17283f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    long f17284g;

    public FavoritePoiInfo addr(String str) {
        this.f17281d = str;
        return this;
    }

    public FavoritePoiInfo cityName(String str) {
        this.f17282e = str;
        return this;
    }

    public String getAddr() {
        return this.f17281d;
    }

    public String getCityName() {
        return this.f17282e;
    }

    public String getID() {
        return this.f17279a;
    }

    public String getPoiName() {
        return this.f17280b;
    }

    public LatLng getPt() {
        return this.c;
    }

    public long getTimeStamp() {
        return this.f17284g;
    }

    public String getUid() {
        return this.f17283f;
    }

    public FavoritePoiInfo poiName(String str) {
        this.f17280b = str;
        return this;
    }

    public FavoritePoiInfo pt(LatLng latLng) {
        this.c = latLng;
        return this;
    }

    public FavoritePoiInfo uid(String str) {
        this.f17283f = str;
        return this;
    }
}
