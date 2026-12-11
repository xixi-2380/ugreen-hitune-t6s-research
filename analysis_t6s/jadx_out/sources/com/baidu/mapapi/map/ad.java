package com.baidu.mapapi.map;

import android.view.View;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
class ad implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ TextureMapView f17835a;

    public ad(TextureMapView textureMapView) {
        this.f17835a = textureMapView;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        float zoomLevel = this.f17835a.f17763b.getZoomLevel();
        float fCeil = 1.0f + zoomLevel;
        double d10 = zoomLevel;
        if (((int) Math.ceil(d10)) != ((int) zoomLevel)) {
            fCeil = (float) Math.ceil(d10);
        }
        float fMin = Math.min(fCeil, this.f17835a.f17763b.getController().mMaxZoomLevel);
        BaiduMap.mapStatusReason |= 16;
        this.f17835a.f17763b.setZoomLevel(fMin);
    }
}
