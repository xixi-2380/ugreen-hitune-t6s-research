package com.baidu.mapapi.map;

import android.content.Context;
import android.os.Bundle;
import android.util.Log;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
class g implements com.baidu.mapsdkplatform.comapi.map.ab {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ BaiduMap f17856a;

    public g(BaiduMap baiduMap) {
        this.f17856a = baiduMap;
    }

    @Override // com.baidu.mapsdkplatform.comapi.map.ab
    public Bundle a(int i3, int i10, int i11, Context context) {
        this.f17856a.f17341M.lock();
        try {
            if (this.f17856a.f17338J != null) {
                Tile tileA = this.f17856a.f17338J.a(i3, i10, i11);
                StringBuilder sb2 = new StringBuilder("mapLayerDataReq tile t == null = ");
                sb2.append(tileA == null);
                Log.e("SDKTileLayer", sb2.toString());
                if (tileA != null) {
                    return tileA.toBundle();
                }
            }
            return null;
        } finally {
            this.f17856a.f17341M.unlock();
        }
    }
}
