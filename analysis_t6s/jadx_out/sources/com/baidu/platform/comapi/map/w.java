package com.baidu.platform.comapi.map;

import com.baidu.platform.comjni.map.basemap.AppBaseMap;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
class w implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ boolean f19019a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ MapSurfaceView f19020b;

    public w(MapSurfaceView mapSurfaceView, boolean z10) {
        this.f19020b = mapSurfaceView;
        this.f19019a = z10;
    }

    @Override // java.lang.Runnable
    public void run() {
        AppBaseMap baseMap;
        MapController mapController = this.f19020b.f18717a;
        if (mapController == null || (baseMap = mapController.getBaseMap()) == null) {
            return;
        }
        baseMap.ShowBaseIndoorMap(this.f19019a);
    }
}
