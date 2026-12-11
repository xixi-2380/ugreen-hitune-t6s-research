package com.baidu.mapapi.map;

import android.os.Bundle;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
class f implements com.baidu.mapsdkplatform.comapi.map.m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ BaiduMap f17855a;

    public f(BaiduMap baiduMap) {
        this.f17855a = baiduMap;
    }

    @Override // com.baidu.mapsdkplatform.comapi.map.m
    public Bundle a(int i3, int i10) {
        this.f17855a.f17340L.lock();
        try {
            if (this.f17855a.f17339K != null) {
                if (this.f17855a.f17336H != null) {
                    this.f17855a.f17336H.frameIndex(i3);
                }
                HeatMapData data = this.f17855a.f17339K.getData(i3, i10);
                if (data != null) {
                    return data.toBundle();
                }
            }
            return null;
        } finally {
            this.f17855a.f17340L.unlock();
        }
    }
}
