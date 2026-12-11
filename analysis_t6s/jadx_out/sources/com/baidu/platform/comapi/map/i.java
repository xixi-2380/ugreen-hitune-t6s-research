package com.baidu.platform.comapi.map;

import android.view.View;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
class i implements View.OnLayoutChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ h f18972a;

    public i(h hVar) {
        this.f18972a = hVar;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public void onLayoutChange(View view, int i3, int i10, int i11, int i12, int i13, int i14, int i15, int i16) {
        h hVar = this.f18972a;
        hVar.onSurfaceTextureSizeChanged(hVar.getSurfaceTexture(), i11 - i3, i12 - i10);
    }
}
