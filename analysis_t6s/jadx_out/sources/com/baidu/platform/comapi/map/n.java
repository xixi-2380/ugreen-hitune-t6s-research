package com.baidu.platform.comapi.map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
class n implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ MapController.b f18989a;

    public n(MapController.b bVar) {
        this.f18989a = bVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        com.baidu.mapsdkplatform.comapi.map.x mapStatusInner = MapController.this.getMapStatusInner();
        if (MapController.this.mListeners != null) {
            for (int i3 = 0; i3 < MapController.this.mListeners.size(); i3++) {
                ak akVar = MapController.this.mListeners.get(i3);
                if (akVar != null) {
                    akVar.b();
                    MapController.this.f18663R = true;
                    akVar.c(mapStatusInner);
                }
            }
        }
    }
}
