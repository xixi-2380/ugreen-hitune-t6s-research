package com.baidu.mapapi.utils.route;

import com.baidu.mapapi.model.LatLng;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class RouteParaOption {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    LatLng f17990a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    LatLng f17991b;
    String c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    String f17992d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    String f17993e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    EBusStrategyType f17994f = EBusStrategyType.bus_recommend_way;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public enum EBusStrategyType {
        bus_time_first,
        bus_transfer_little,
        bus_walk_little,
        bus_no_subway,
        bus_recommend_way
    }

    public RouteParaOption busStrategyType(EBusStrategyType eBusStrategyType) {
        this.f17994f = eBusStrategyType;
        return this;
    }

    public RouteParaOption cityName(String str) {
        this.f17993e = str;
        return this;
    }

    public RouteParaOption endName(String str) {
        this.f17992d = str;
        return this;
    }

    public RouteParaOption endPoint(LatLng latLng) {
        this.f17991b = latLng;
        return this;
    }

    public EBusStrategyType getBusStrategyType() {
        return this.f17994f;
    }

    public String getCityName() {
        return this.f17993e;
    }

    public String getEndName() {
        return this.f17992d;
    }

    public LatLng getEndPoint() {
        return this.f17991b;
    }

    public String getStartName() {
        return this.c;
    }

    public LatLng getStartPoint() {
        return this.f17990a;
    }

    public RouteParaOption startName(String str) {
        this.c = str;
        return this;
    }

    public RouteParaOption startPoint(LatLng latLng) {
        this.f17990a = latLng;
        return this;
    }
}
