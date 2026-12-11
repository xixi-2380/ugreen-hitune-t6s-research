package com.baidu.mapapi.map;

import android.view.View;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
class ae implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ View f17836a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ TextureMapView f17837b;

    public ae(TextureMapView textureMapView, View view) {
        this.f17837b = textureMapView;
        this.f17836a = view;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f17837b.removeView(this.f17836a);
    }
}
