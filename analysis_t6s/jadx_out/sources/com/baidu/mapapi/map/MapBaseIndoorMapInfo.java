package com.baidu.mapapi.map;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class MapBaseIndoorMapInfo {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f17501d = "MapBaseIndoorMapInfo";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    String f17502a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    String f17503b;
    ArrayList<String> c;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public enum SwitchFloorError {
        SWITCH_OK,
        FLOOR_INFO_ERROR,
        FLOOR_OVERLFLOW,
        FOCUSED_ID_ERROR,
        SWITCH_ERROR
    }

    public MapBaseIndoorMapInfo() {
    }

    public String getCurFloor() {
        return this.f17503b;
    }

    public ArrayList<String> getFloors() {
        return this.c;
    }

    public String getID() {
        return this.f17502a;
    }

    public MapBaseIndoorMapInfo(String str, String str2, ArrayList<String> arrayList) {
        this.f17502a = str;
        this.f17503b = str2;
        this.c = arrayList;
    }

    public MapBaseIndoorMapInfo(MapBaseIndoorMapInfo mapBaseIndoorMapInfo) {
        this.f17502a = mapBaseIndoorMapInfo.f17502a;
        this.f17503b = mapBaseIndoorMapInfo.f17503b;
        this.c = mapBaseIndoorMapInfo.c;
    }
}
