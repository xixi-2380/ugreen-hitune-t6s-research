package com.ugreen.webview.refactor;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class s implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29989a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ WebViewUiManager f29990b;
    public final /* synthetic */ String c;

    public /* synthetic */ s(WebViewUiManager webViewUiManager, String str, int i3) {
        this.f29989a = i3;
        this.f29990b = webViewUiManager;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f29989a) {
            case 0:
                WebViewUiManager.postInfo$lambda$0(this.f29990b, this.c);
                break;
            default:
                WebViewUiManager.postBle$lambda$1(this.f29990b, this.c);
                break;
        }
    }
}
