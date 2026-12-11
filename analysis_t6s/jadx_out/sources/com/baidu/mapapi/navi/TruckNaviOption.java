package com.baidu.mapapi.navi;

import com.baidu.mapapi.model.LatLng;
import org.json.JSONArray;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class TruckNaviOption extends NaviParaOption {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    int f17921g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    double f17922h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    double f17923i;
    double j;
    double k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    double f17924l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    int f17925m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    boolean f17926n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    String f17927o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    int f17928p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    int f17929q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    int f17930r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    int f17931s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    int f17932t;

    public int getAxleCount() {
        return this.f17925m;
    }

    public double getAxleWeight() {
        return this.f17924l;
    }

    public int getDisplacement() {
        return this.f17929q;
    }

    public int getEmissionLimit() {
        return this.f17931s;
    }

    @Override // com.baidu.mapapi.navi.NaviParaOption
    public String getEndName() {
        return super.getEndName();
    }

    @Override // com.baidu.mapapi.navi.NaviParaOption
    public LatLng getEndPoint() {
        return super.getEndPoint();
    }

    public double getHeight() {
        return this.f17922h;
    }

    public boolean getIsTrailer() {
        return this.f17926n;
    }

    public double getLength() {
        return this.k;
    }

    public int getLoadWeight() {
        return this.f17932t;
    }

    @Override // com.baidu.mapapi.navi.NaviParaOption
    public String getNaviRoutePolicy() {
        return super.getNaviRoutePolicy();
    }

    public int getPlateColor() {
        return this.f17928p;
    }

    public String getPlateNumber() {
        return this.f17927o;
    }

    public int getPowerType() {
        return this.f17930r;
    }

    public int getTruckType() {
        return this.f17921g;
    }

    @Override // com.baidu.mapapi.navi.NaviParaOption
    public JSONArray getWayPoint() {
        return super.getWayPoint();
    }

    public double getWeight() {
        return this.j;
    }

    public double getWidth() {
        return this.f17923i;
    }

    public TruckNaviOption setAxleCount(int i3) {
        this.f17925m = i3;
        return this;
    }

    public TruckNaviOption setAxleWeight(double d10) {
        this.f17924l = d10;
        return this;
    }

    public TruckNaviOption setDisplacement(int i3) {
        this.f17929q = i3;
        return this;
    }

    public TruckNaviOption setEmissionLimit(int i3) {
        this.f17931s = i3;
        return this;
    }

    public TruckNaviOption setHeight(double d10) {
        this.f17922h = d10;
        return this;
    }

    public TruckNaviOption setIsTrailer(boolean z10) {
        this.f17926n = z10;
        return this;
    }

    public TruckNaviOption setLength(double d10) {
        this.k = d10;
        return this;
    }

    public TruckNaviOption setLoadWeight(int i3) {
        this.f17932t = i3;
        return this;
    }

    public TruckNaviOption setPlateColor(int i3) {
        this.f17928p = i3;
        return this;
    }

    public TruckNaviOption setPlateNumber(String str) {
        this.f17927o = str;
        return this;
    }

    public TruckNaviOption setPowerType(int i3) {
        this.f17930r = i3;
        return this;
    }

    public TruckNaviOption setTruckType(int i3) {
        this.f17921g = i3;
        return this;
    }

    public TruckNaviOption setWeight(double d10) {
        this.j = d10;
        return this;
    }

    public TruckNaviOption setWidth(double d10) {
        this.f17923i = d10;
        return this;
    }

    @Override // com.baidu.mapapi.navi.NaviParaOption
    public TruckNaviOption endName(String str) {
        return (TruckNaviOption) super.endName(str);
    }

    @Override // com.baidu.mapapi.navi.NaviParaOption
    public TruckNaviOption endPoint(LatLng latLng) {
        return (TruckNaviOption) super.endPoint(latLng);
    }

    @Override // com.baidu.mapapi.navi.NaviParaOption
    public TruckNaviOption setNaviRoutePolicy(NaviParaOption.NaviRoutePolicy naviRoutePolicy) {
        return (TruckNaviOption) super.setNaviRoutePolicy(naviRoutePolicy);
    }

    @Override // com.baidu.mapapi.navi.NaviParaOption
    public TruckNaviOption setWayPoint(WayPoint wayPoint) {
        return (TruckNaviOption) super.setWayPoint(wayPoint);
    }
}
