package com.baidu.mapsdkplatform.comapi.map;

import android.content.Context;
import com.baidu.mapapi.OpenLogUtil;
import com.baidu.mapapi.http.HttpClient;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
class g extends HttpClient.ProtoResultCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Context f18217a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ String f18218b;
    final /* synthetic */ f.a c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ f f18219d;

    public g(f fVar, Context context, String str, f.a aVar) {
        this.f18219d = fVar;
        this.f18217a = context;
        this.f18218b = str;
        this.c = aVar;
    }

    @Override // com.baidu.mapapi.http.HttpClient.ProtoResultCallback
    public void onFailed(HttpClient.HttpStateError httpStateError) {
        String strA = this.f18219d.a(this.f18217a, this.f18218b);
        if (!this.f18219d.a(strA)) {
            strA = null;
        }
        f.a aVar = this.c;
        if (aVar != null) {
            aVar.a(httpStateError.ordinal(), httpStateError.name(), strA);
        }
        if (OpenLogUtil.isMapLogEnable()) {
            com.baidu.mapsdkplatform.comapi.commonutils.b.a().a("CustomMap failed error = " + httpStateError.ordinal());
        }
    }

    @Override // com.baidu.mapapi.http.HttpClient.ProtoResultCallback
    public void onSuccess(String str) {
        this.f18219d.b(this.f18217a, str, this.f18218b, this.c);
        if (OpenLogUtil.isMapLogEnable()) {
            com.baidu.mapsdkplatform.comapi.commonutils.b.a().a("CustomMap result = " + str);
        }
    }
}
