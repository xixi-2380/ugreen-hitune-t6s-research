package com.baidu.mapapi.navi;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class WayPoint {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private List<WayPointInfo> f17933a;

    public WayPoint(List<WayPointInfo> list) {
        if (list == null) {
            return;
        }
        this.f17933a = list;
    }

    public List<WayPointInfo> getViaPoints() {
        return this.f17933a;
    }
}
