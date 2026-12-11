package com.ugreen.webview;

import android.app.Activity;
import android.content.Context;
import android.content.MutableContextWrapper;
import android.webkit.WebView;
import com.quick.qt.analytics.pro.j;
import kotlin.Metadata;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000e\u001a\u00020\u0006¢\u0006\u0004\b\u000e\u0010\u0003R\u0018\u0010\u000f\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0018\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/ugreen/webview/WebViewPreloader;", "", "<init>", "()V", "Landroid/content/Context;", j.al, "Lkotlin/m;", "preload", "(Landroid/content/Context;)V", "Landroid/app/Activity;", "activity", "Landroid/webkit/WebView;", "getPreloadedWebView", "(Landroid/app/Activity;)Landroid/webkit/WebView;", "release", "webView", "Landroid/webkit/WebView;", "Landroid/content/MutableContextWrapper;", "contextWrapper", "Landroid/content/MutableContextWrapper;", "webView_domesticRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class WebViewPreloader {
    public static final WebViewPreloader INSTANCE = new WebViewPreloader();
    private static MutableContextWrapper contextWrapper;
    private static WebView webView;

    private WebViewPreloader() {
    }

    public final WebView getPreloadedWebView(Activity activity) {
        h.g(activity, "activity");
        WebView webView2 = webView;
        if (webView2 == null) {
            return new WebView(activity);
        }
        MutableContextWrapper mutableContextWrapper = contextWrapper;
        if (mutableContextWrapper != null) {
            mutableContextWrapper.setBaseContext(activity);
        }
        return webView2;
    }

    public final void preload(Context context) {
        h.g(context, "context");
        if (webView == null) {
            contextWrapper = new MutableContextWrapper(context);
            MutableContextWrapper mutableContextWrapper = contextWrapper;
            h.d(mutableContextWrapper);
            WebView webView2 = new WebView(mutableContextWrapper);
            webView2.getSettings().setJavaScriptEnabled(true);
            webView2.loadUrl("about:blank");
            webView = webView2;
        }
    }

    public final void release() {
        WebView webView2 = webView;
        if (webView2 != null) {
            webView2.destroy();
        }
        webView = null;
    }
}
