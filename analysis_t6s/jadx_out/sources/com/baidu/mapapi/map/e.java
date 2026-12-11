package com.baidu.mapapi.map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
class e implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ InfoWindow f17853a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ d f17854b;

    public e(d dVar, InfoWindow infoWindow) {
        this.f17854b = dVar;
        this.f17853a = infoWindow;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f17853a.c.setLayoutParams(new MapViewLayoutParams.Builder().layoutMode(MapViewLayoutParams.ELayoutMode.mapMode).position(this.f17853a.f17492d).yOffset(this.f17853a.f17495g).build());
    }
}
