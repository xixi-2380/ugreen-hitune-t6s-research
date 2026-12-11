package com.baidu.platform.comapi.map.b;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
class c implements com.baidu.platform.comapi.map.b.a.a.InterfaceC0107a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ b f18857a;

    public c(b bVar) {
        this.f18857a = bVar;
    }

    @Override // com.baidu.platform.comapi.map.b.a.a.InterfaceC0107a
    public boolean a(com.baidu.platform.comapi.map.b.a.a aVar) {
        if (!this.f18857a.f18838b.isTwoTouchClickZoomEnabled()) {
            return false;
        }
        this.f18857a.f18838b.setActingTwoClickZoom(true);
        this.f18857a.f18838b.getGestureMonitor().c(this.f18857a.f18838b.getZoomLevel() - 1.0f);
        this.f18857a.f18838b.mapStatusChangeStart();
        this.f18857a.f18838b.MapMsgProc(8193, 4, 0);
        if (this.f18857a.f18838b.isNaviMode() && this.f18857a.f18838b.getNaviMapViewListener() != null) {
            this.f18857a.f18838b.getNaviMapViewListener().onAction(521, null);
        }
        return true;
    }
}
