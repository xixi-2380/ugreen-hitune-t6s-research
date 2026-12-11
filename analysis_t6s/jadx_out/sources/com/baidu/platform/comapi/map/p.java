package com.baidu.platform.comapi.map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
class p implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ MapSurfaceView f19009a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ o f19010b;

    public p(o oVar, MapSurfaceView mapSurfaceView) {
        this.f19010b = oVar;
        this.f19009a = mapSurfaceView;
    }

    @Override // java.lang.Runnable
    public void run() {
        MapSurfaceView mapSurfaceView = this.f19009a;
        if (mapSurfaceView != null) {
            mapSurfaceView.setBackgroundResource(0);
        }
    }
}
