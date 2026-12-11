package com.ugreen.webview.refactor;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class p implements p051dc.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29984a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ WebCommandDispatcher f29985b;

    public /* synthetic */ p(WebCommandDispatcher webCommandDispatcher, int i3) {
        this.f29984a = i3;
        this.f29985b = webCommandDispatcher;
    }

    @Override // p051dc.a
    public final Object invoke() {
        switch (this.f29984a) {
            case 0:
                return WebCommandDispatcher.dispatch$lambda$4(this.f29985b);
            default:
                return WebCommandDispatcher.envInfo_delegate$lambda$0(this.f29985b);
        }
    }
}
