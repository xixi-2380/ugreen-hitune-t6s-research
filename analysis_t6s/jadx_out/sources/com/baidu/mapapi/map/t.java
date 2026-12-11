package com.baidu.mapapi.map;

import android.view.View;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
class t implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ MapView f17876a;

    public t(MapView mapView) {
        this.f17876a = mapView;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        float zoomLevel = this.f17876a.f17543e.getZoomLevel();
        float fCeil = 1.0f + zoomLevel;
        double d10 = zoomLevel;
        if (((int) Math.ceil(d10)) != ((int) zoomLevel)) {
            fCeil = (float) Math.ceil(d10);
        }
        if (this.f17876a.f17543e.getController() == null) {
            return;
        }
        float fMin = Math.min(fCeil, this.f17876a.f17543e.getController().mMaxZoomLevel);
        BaiduMap.mapStatusReason |= 16;
        this.f17876a.f17543e.setZoomLevel(fMin);
    }
}
