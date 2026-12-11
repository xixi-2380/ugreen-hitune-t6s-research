package com.baidu.mapapi.map;

import android.text.TextUtils;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
class ag implements com.baidu.mapsdkplatform.comapi.map.f.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ CustomMapStyleCallBack f17842a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ MapCustomStyleOptions f17843b;
    final /* synthetic */ WearMapView c;

    public ag(WearMapView wearMapView, CustomMapStyleCallBack customMapStyleCallBack, MapCustomStyleOptions mapCustomStyleOptions) {
        this.c = wearMapView;
        this.f17842a = customMapStyleCallBack;
        this.f17843b = mapCustomStyleOptions;
    }

    @Override // com.baidu.mapsdkplatform.comapi.map.f.a
    public void a(String str) {
        CustomMapStyleCallBack customMapStyleCallBack = this.f17842a;
        if (customMapStyleCallBack == null || !customMapStyleCallBack.onPreLoadLastCustomMapStyle(str)) {
            this.c.f17809H = true;
            this.c.a(str, this.f17843b);
        }
    }

    @Override // com.baidu.mapsdkplatform.comapi.map.f.a
    public void a(boolean z10, String str) {
        CustomMapStyleCallBack customMapStyleCallBack = this.f17842a;
        if ((customMapStyleCallBack == null || !customMapStyleCallBack.onCustomMapStyleLoadSuccess(z10, str)) && !TextUtils.isEmpty(str)) {
            this.c.a(str, "");
            this.c.setMapCustomStyleEnable(true);
        }
    }

    @Override // com.baidu.mapsdkplatform.comapi.map.f.a
    public void a(int i3, String str, String str2) {
        CustomMapStyleCallBack customMapStyleCallBack = this.f17842a;
        if ((customMapStyleCallBack == null || !customMapStyleCallBack.onCustomMapStyleLoadFailed(i3, str, str2)) && !this.c.f17809H) {
            this.c.a(str2, this.f17843b);
        }
    }
}
