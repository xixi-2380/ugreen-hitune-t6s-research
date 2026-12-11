package com.reactnativecommunity.webview;

import android.webkit.JavascriptInterface;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public g f25166a;

    @JavascriptInterface
    public void postMessage(String str) {
        g gVar = this.f25166a;
        if (gVar.getMessagingEnabled()) {
            gVar.post(new com.jieli.jl_bt_ota.impl.e(5, this, str));
        } else {
            p252u2.a.t("RNCWebViewBridge", "ReactNativeWebView.postMessage method was called but messaging is disabled. Pass an onMessage handler to the WebView.");
        }
    }
}
