package com.baidu.mapapi.utils.poi;

import android.content.Context;
import android.util.Log;
import com.baidu.mapapi.http.HttpClient;
import com.baidu.platform.comapi.pano.c;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
final class a implements com.baidu.platform.comapi.pano.a.InterfaceC0110a<c> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Context f17986a;

    public a(Context context) {
        this.f17986a = context;
    }

    @Override // com.baidu.platform.comapi.pano.a.InterfaceC0110a
    public void a(c cVar) {
        if (cVar == null) {
            Log.d("baidumapsdk", "pano info is null");
            return;
        }
        int i3 = b.f17987a[cVar.a().ordinal()];
        if (i3 == 1) {
            Log.d("baidumapsdk", "pano uid is error, please check param poi uid");
            return;
        }
        if (i3 == 2) {
            Log.d("baidumapsdk", "pano id not found for this poi point");
            return;
        }
        if (i3 == 3) {
            Log.d("baidumapsdk", "please check ak for permission");
            return;
        }
        if (i3 != 4) {
            return;
        }
        if (cVar.c() != 1) {
            Log.d("baidumapsdk", "this point do not support for pano show");
            return;
        }
        try {
            BaiduMapPoiSearch.b(cVar.b(), this.f17986a);
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    @Override // com.baidu.platform.comapi.pano.a.InterfaceC0110a
    public void a(HttpClient.HttpStateError httpStateError) {
        int i3 = b.f17988b[httpStateError.ordinal()];
        if (i3 == 1) {
            Log.d("baidumapsdk", "current network is not available");
        } else {
            if (i3 != 2) {
                return;
            }
            Log.d("baidumapsdk", "network inner error, please check network");
        }
    }
}
