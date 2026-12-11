package com.baidu.mapapi.map;

import android.view.View;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
class s implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ MapView f17875a;

    public s(MapView mapView) {
        this.f17875a = mapView;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        float zoomLevel = this.f17875a.f17543e.getZoomLevel();
        float fFloor = zoomLevel - 1.0f;
        double d10 = zoomLevel;
        if (Math.floor(d10) != d10) {
            fFloor = (float) Math.floor(d10);
        }
        if (this.f17875a.f17543e.getController() == null) {
            return;
        }
        float fMax = Math.max(fFloor, this.f17875a.f17543e.getController().mMinZoomLevel);
        BaiduMap.mapStatusReason |= 16;
        this.f17875a.f17543e.setZoomLevel(fMax);
    }
}
