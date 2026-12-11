package com.baidu.mapapi.map;

import android.text.TextUtils;
import com.aliyun.alink.linksdk.tmp.storage.TmpStorage;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
class q implements com.baidu.mapsdkplatform.comapi.map.f.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ CustomMapStyleCallBack f17872a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ MapCustomStyleOptions f17873b;
    final /* synthetic */ MapView c;

    public q(MapView mapView, CustomMapStyleCallBack customMapStyleCallBack, MapCustomStyleOptions mapCustomStyleOptions) {
        this.c = mapView;
        this.f17872a = customMapStyleCallBack;
        this.f17873b = mapCustomStyleOptions;
    }

    @Override // com.baidu.mapsdkplatform.comapi.map.f.a
    public void a(int i3, String str, String str2) {
        com.baidu.platform.comapi.a.h.a().a("B", "CS", "0", androidx.media3.common.d.r("O", TmpStorage.FLAG_LOCAL, "E", "0"));
        CustomMapStyleCallBack customMapStyleCallBack = this.f17872a;
        if ((customMapStyleCallBack == null || !customMapStyleCallBack.onCustomMapStyleLoadFailed(i3, str, str2)) && !this.c.f17542B) {
            this.c.a(str2, this.f17873b);
        }
    }

    @Override // com.baidu.mapsdkplatform.comapi.map.f.a
    public void a(String str) {
        CustomMapStyleCallBack customMapStyleCallBack = this.f17872a;
        if (customMapStyleCallBack == null || !customMapStyleCallBack.onPreLoadLastCustomMapStyle(str)) {
            this.c.a(str, this.f17873b);
            this.c.f17542B = true;
        }
    }

    @Override // com.baidu.mapsdkplatform.comapi.map.f.a
    public void a(boolean z10, String str) {
        com.baidu.platform.comapi.a.h.a().a("B", "CS", "0", androidx.media3.common.d.r("O", "online", "E", "1"));
        CustomMapStyleCallBack customMapStyleCallBack = this.f17872a;
        if ((customMapStyleCallBack == null || !customMapStyleCallBack.onCustomMapStyleLoadSuccess(z10, str)) && z10 && !TextUtils.isEmpty(str)) {
            this.c.a(str, "");
            this.c.setMapCustomStyleEnable(true);
        }
    }
}
