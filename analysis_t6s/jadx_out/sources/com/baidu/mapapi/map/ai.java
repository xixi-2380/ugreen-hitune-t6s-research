package com.baidu.mapapi.map;

import android.view.View;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
class ai implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ WearMapView f17845a;

    public ai(WearMapView wearMapView) {
        this.f17845a = wearMapView;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        com.baidu.mapsdkplatform.comapi.map.x xVarD = this.f17845a.f17811f.getBaseMap().D();
        xVarD.f18274a -= 1.0f;
        this.f17845a.f17811f.getBaseMap().a(xVarD, 300);
    }
}
