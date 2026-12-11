package com.baidu.mapapi.map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class MapCustomStyleOptions {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f17505a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f17506b;

    public MapCustomStyleOptions customStyleId(String str) {
        this.f17506b = str;
        return this;
    }

    public String getCustomMapStyleId() {
        return this.f17506b;
    }

    public String getLocalCustomStyleFilePath() {
        return this.f17505a;
    }

    public MapCustomStyleOptions localCustomStylePath(String str) {
        this.f17505a = str;
        return this;
    }
}
