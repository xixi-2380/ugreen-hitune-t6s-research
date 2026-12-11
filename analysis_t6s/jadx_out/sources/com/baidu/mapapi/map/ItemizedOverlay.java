package com.baidu.mapapi.map;

import android.graphics.drawable.Drawable;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class ItemizedOverlay extends Overlay {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    MapView f17499a;

    public ItemizedOverlay(Drawable drawable, MapView mapView) {
        this.type = com.baidu.mapsdkplatform.comapi.map.i.marker;
        this.f17499a = mapView;
    }

    public void addItem(OverlayOptions overlayOptions) {
        if (overlayOptions != null) {
            this.f17499a.getMap().addOverlay(overlayOptions);
        }
    }

    public void removeAll() {
        this.f17499a.getMap().clear();
    }

    public void reAddAll() {
    }
}
