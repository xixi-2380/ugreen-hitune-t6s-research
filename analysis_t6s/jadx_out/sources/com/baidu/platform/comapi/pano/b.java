package com.baidu.platform.comapi.pano;

import com.baidu.mapapi.http.HttpClient;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
class b extends HttpClient.ProtoResultCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ a.InterfaceC0110a f19027a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ a f19028b;

    public b(a aVar, a.InterfaceC0110a interfaceC0110a) {
        this.f19028b = aVar;
        this.f19027a = interfaceC0110a;
    }

    @Override // com.baidu.mapapi.http.HttpClient.ProtoResultCallback
    public void onFailed(HttpClient.HttpStateError httpStateError) {
        this.f19027a.a(httpStateError);
    }

    @Override // com.baidu.mapapi.http.HttpClient.ProtoResultCallback
    public void onSuccess(String str) {
        this.f19027a.a(this.f19028b.a(str));
    }
}
