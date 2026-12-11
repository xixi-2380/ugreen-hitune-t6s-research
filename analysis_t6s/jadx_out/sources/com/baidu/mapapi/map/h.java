package com.baidu.mapapi.map;

import android.graphics.Bitmap;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
class h implements com.baidu.platform.comapi.map.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ BaiduMap f17857a;

    public h(BaiduMap baiduMap) {
        this.f17857a = baiduMap;
    }

    @Override // com.baidu.platform.comapi.map.c
    public void a(Bitmap bitmap) {
        this.f17857a.f17332D.onSnapshotReady(bitmap);
    }
}
