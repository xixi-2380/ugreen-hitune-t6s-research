package com.baidu.mapsdkplatform.comapi.util;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
class e implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ String f18327a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ int f18328b;
    final /* synthetic */ c c;

    public e(c cVar, String str, int i3) {
        this.c = cVar;
        this.f18327a = str;
        this.f18328b = i3;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.c.f18323d.getSharedPreferences("ad_auth", 0).edit().putInt(this.f18327a, this.f18328b).apply();
    }
}
