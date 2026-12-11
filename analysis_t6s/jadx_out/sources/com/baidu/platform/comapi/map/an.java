package com.baidu.platform.comapi.map;

import com.baidu.platform.comjni.map.basemap.AppBaseMap;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class an extends InnerOverlay {
    public an() {
        super(30);
    }

    @Override // com.baidu.platform.comapi.map.InnerOverlay
    public boolean addedToMapView() {
        AppBaseMap appBaseMap = this.mBaseMap;
        if (appBaseMap == null) {
            return false;
        }
        long jAddLayer = appBaseMap.AddLayer(2, 0, MapController.STREETPOPUP_LAYER_TAG);
        this.mLayerID = jAddLayer;
        if (jAddLayer == 0) {
            return false;
        }
        this.mBaseMap.SetLayersClickable(jAddLayer, true);
        this.mBaseMap.ShowLayers(this.mLayerID, false);
        return true;
    }
}
