package com.baidu.lbsapi.auth;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
class n implements g.a<String> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ String f16021a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ LBSAuthManager f16022b;

    public n(LBSAuthManager lBSAuthManager, String str) {
        this.f16022b = lBSAuthManager;
        this.f16021a = str;
    }

    @Override // com.baidu.lbsapi.auth.g.a
    public void a(String str) {
        this.f16022b.a(str, this.f16021a);
    }
}
