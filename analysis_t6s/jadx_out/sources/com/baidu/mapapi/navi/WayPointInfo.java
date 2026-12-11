package com.baidu.mapapi.navi;

import com.baidu.mapapi.model.LatLng;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class WayPointInfo {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f17934a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private LatLng f17935b;

    public LatLng getLatLng() {
        return this.f17935b;
    }

    public String getWayPointName() {
        return this.f17934a;
    }

    public WayPointInfo setLatLng(LatLng latLng) {
        if (latLng == null) {
            throw new IllegalStateException("BDMapSDKException: The latitude and longitude of the waypoint cannot be null");
        }
        this.f17935b = latLng;
        return this;
    }

    public WayPointInfo setWayPointName(String str) {
        this.f17934a = str;
        return this;
    }
}
