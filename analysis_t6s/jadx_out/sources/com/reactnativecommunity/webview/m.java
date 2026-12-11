package com.reactnativecommunity.webview;

import android.app.Activity;
import android.webkit.WebSettings;
import com.facebook.react.bridge.ReadableMap;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f25187a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f25188b;
    public String c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f25189d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f25190e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ReadableMap f25191f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f25192g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f25193h;

    public final void a(r rVar) {
        g webView = rVar.getWebView();
        if (this.f25192g != null) {
            webView.getSettings().setUserAgentString(this.f25192g);
        } else if (this.f25193h != null) {
            webView.getSettings().setUserAgentString(this.f25193h);
        } else {
            webView.getSettings().setUserAgentString(WebSettings.getDefaultUserAgent(webView.getContext()));
        }
    }

    public final void b(g gVar) {
        Activity currentActivity = gVar.getThemedReactContext().getCurrentActivity();
        if (this.f25187a && currentActivity != null) {
            l lVar = new l(gVar, currentActivity, currentActivity.getRequestedOrientation());
            lVar.k = this.f25188b;
            lVar.f25159l = this.f25190e;
            gVar.setWebChromeClient(lVar);
            return;
        }
        c cVar = (c) gVar.getWebChromeClient();
        if (cVar != null) {
            cVar.onHideCustomView();
        }
        k kVar = new k(gVar);
        kVar.k = this.f25188b;
        kVar.f25159l = this.f25190e;
        gVar.setWebChromeClient(kVar);
    }
}
