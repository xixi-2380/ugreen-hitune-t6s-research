package com.baidu.mapsdkplatform.comapi.util;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
class d implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ String f18325a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ c f18326b;

    public d(c cVar, String str) {
        this.f18326b = cVar;
        this.f18325a = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        int unused = c.f18322b = this.f18326b.f18323d.getSharedPreferences("ad_auth", 0).getInt(this.f18325a, 0);
    }
}
