package com.baidu.platform.comapi.map;

import com.baidu.platform.comapi.basestruct.GeoPoint;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
class m implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ MapStatus f18987a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ MapController.b f18988b;

    public m(MapController.b bVar, MapStatus mapStatus) {
        this.f18988b = bVar;
        this.f18987a = mapStatus;
    }

    @Override // java.lang.Runnable
    public void run() {
        GeoPoint geoPointFromPixels;
        if (MapController.this.getMapView() == null || MapController.this.getMapView().getProjection() == null) {
            geoPointFromPixels = null;
        } else {
            geoPointFromPixels = MapController.this.f18679i.get().getProjection().fromPixels((MapController.this.getScreenWidth() / 2) + this.f18987a.winRound.left, (MapController.this.getScreenHeight() / 2) + this.f18987a.winRound.top);
        }
        if (geoPointFromPixels != null) {
            MapController.CleanAfterDBClick(MapController.this.w, (float) geoPointFromPixels.getLongitudeE6(), (float) geoPointFromPixels.getLatitudeE6());
        }
        MapController.this.f18664S = false;
    }
}
