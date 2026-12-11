package com.reactnativecommunity.webview;

import C4.C0168c;
import android.graphics.Bitmap;
import android.net.http.SslError;
import android.os.Build;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import android.webkit.CookieManager;
import android.webkit.HttpAuthHandler;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.SslErrorHandler;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.bridge.WritableNativeMap;
import com.facebook.react.uimanager.UIManagerHelper;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class h extends WebViewClient {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f25180a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public C0168c f25181b;
    public a c;

    public final WritableMap a(WebView webView, String str) {
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putDouble("target", r.a(webView));
        writableMapCreateMap.putString("url", str);
        writableMapCreateMap.putBoolean("loading", (this.f25180a || webView.getProgress() == 100) ? false : true);
        writableMapCreateMap.putString("title", webView.getTitle());
        writableMapCreateMap.putBoolean("canGoBack", webView.canGoBack());
        writableMapCreateMap.putBoolean("canGoForward", webView.canGoForward());
        return writableMapCreateMap;
    }

    @Override // android.webkit.WebViewClient
    public final void doUpdateVisitedHistory(WebView webView, String str, boolean z10) {
        super.doUpdateVisitedHistory(webView, str, z10);
        ((g) webView).a(webView, new De.a(r.a(webView), a(webView, str), 12, false));
    }

    @Override // android.webkit.WebViewClient
    public final void onPageFinished(WebView webView, String str) {
        String str2;
        super.onPageFinished(webView, str);
        if (CookieManager.getInstance().getCookie(str) != null) {
            CookieManager.getInstance().flush();
        }
        if (this.f25180a) {
            return;
        }
        g gVar = (g) webView;
        if (gVar.getSettings().getJavaScriptEnabled() && (str2 = gVar.f25167a) != null && !TextUtils.isEmpty(str2)) {
            gVar.evaluateJavascript("(function() {\n" + gVar.f25167a + ";\n})();", null);
            gVar.b();
        }
        int iA = r.a(webView);
        UIManagerHelper.getEventDispatcherForReactTag((ReactContext) webView.getContext(), iA).dispatchEvent(new De.a(iA, a(webView, str), 10, false));
    }

    @Override // android.webkit.WebViewClient
    public final void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        String str2;
        super.onPageStarted(webView, str, bitmap);
        this.f25180a = false;
        g gVar = (g) webView;
        if (!gVar.getSettings().getJavaScriptEnabled() || (str2 = gVar.f25168b) == null || TextUtils.isEmpty(str2)) {
            return;
        }
        gVar.evaluateJavascript("(function() {\n" + gVar.f25168b + ";\n})();", null);
        gVar.b();
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedError(WebView webView, int i3, String str, String str2) {
        super.onReceivedError(webView, i3, str, str2);
        this.f25180a = true;
        int iA = r.a(webView);
        UIManagerHelper.getEventDispatcherForReactTag((ReactContext) webView.getContext(), iA).dispatchEvent(new De.a(iA, a(webView, str2), 10, false));
        WritableMap writableMapA = a(webView, str2);
        writableMapA.putDouble(TmpConstant.PAYLOAD_CODE, i3);
        writableMapA.putString("description", str);
        int iA2 = r.a(webView);
        UIManagerHelper.getEventDispatcherForReactTag((ReactContext) webView.getContext(), iA2).dispatchEvent(new De.a(iA2, writableMapA, 9, false));
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedHttpAuthRequest(WebView webView, HttpAuthHandler httpAuthHandler, String str, String str2) {
        a aVar = this.c;
        if (aVar != null) {
            httpAuthHandler.proceed(aVar.f25146a, aVar.f25147b);
        } else {
            super.onReceivedHttpAuthRequest(webView, httpAuthHandler, str, str2);
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
        super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
        if (webResourceRequest.isForMainFrame()) {
            WritableMap writableMapA = a(webView, webResourceRequest.getUrl().toString());
            writableMapA.putInt("statusCode", webResourceResponse.getStatusCode());
            writableMapA.putString("description", webResourceResponse.getReasonPhrase());
            int iA = r.a(webView);
            UIManagerHelper.getEventDispatcherForReactTag((ReactContext) webView.getContext(), iA).dispatchEvent(new De.a(iA, writableMapA, 8, false));
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
        String str;
        String url = webView.getUrl();
        String url2 = sslError.getUrl();
        sslErrorHandler.cancel();
        int primaryError = sslError.getPrimaryError();
        if (primaryError == 0) {
            str = "The certificate is not yet valid";
        } else if (primaryError == 1) {
            str = "The certificate has expired";
        } else if (primaryError == 2) {
            str = "Hostname mismatch";
        } else if (primaryError == 3) {
            str = "The certificate authority is not trusted";
        } else if (primaryError != 4) {
            str = primaryError != 5 ? "Unknown SSL Error" : "A generic error occurred";
        } else {
            str = "The date of the certificate is invalid";
        }
        String strConcat = "SSL error: ".concat(str);
        if (url.equalsIgnoreCase(url2)) {
            onReceivedError(webView, primaryError, strConcat, url2);
            return;
        }
        Log.w("RNCWebViewClient", "Resource blocked from loading due to SSL error. Blocked URL: " + url2);
        WritableMap writableMapA = a(webView, url2);
        writableMapA.putDouble(TmpConstant.PAYLOAD_CODE, (double) primaryError);
        writableMapA.putString("description", strConcat);
        int iA = r.a(webView);
        UIManagerHelper.getEventDispatcherForReactTag((ReactContext) webView.getContext(), iA).dispatchEvent(new De.a(iA, writableMapA, 6, false));
    }

    @Override // android.webkit.WebViewClient
    public final boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        if (Build.VERSION.SDK_INT < 26) {
            return false;
        }
        super.onRenderProcessGone(webView, renderProcessGoneDetail);
        if (renderProcessGoneDetail.didCrash()) {
            Log.e("RNCWebViewClient", "The WebView rendering process crashed.");
        } else {
            Log.w("RNCWebViewClient", "The WebView rendering process was killed by the system.");
        }
        if (webView == null) {
            return true;
        }
        WritableMap writableMapA = a(webView, webView.getUrl());
        writableMapA.putBoolean("didCrash", renderProcessGoneDetail.didCrash());
        int iA = r.a(webView);
        UIManagerHelper.getEventDispatcherForReactTag((ReactContext) webView.getContext(), iA).dispatchEvent(new De.a(iA, writableMapA, 15, false));
        return true;
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView, String str) {
        double d10;
        AtomicReference atomicReference;
        Double dValueOf;
        g gVar = (g) webView;
        if (gVar.getReactApplicationContext().getJavaScriptContextHolder().getContext() == 0 || gVar.f25172g == null) {
            p252u2.a.t("RNCWebViewClient", "Couldn't use blocking synchronous call for onShouldStartLoadWithRequest due to debugging or missing Catalyst instance, falling back to old event-and-load.");
            this.f25181b.f591a = true;
            int iA = r.a(webView);
            UIManagerHelper.getEventDispatcherForReactTag((ReactContext) webView.getContext(), iA).dispatchEvent(new De.a(a(webView, str), iA, 16));
            return true;
        }
        p pVar = q.f25198g;
        synchronized (pVar) {
            d10 = pVar.f25196a;
            pVar.f25196a = 1.0d + d10;
            atomicReference = new AtomicReference(RNCWebViewModuleImpl$ShouldOverrideUrlLoadingLock$ShouldOverrideCallbackState.UNDECIDED);
            pVar.f25197b.put(Double.valueOf(d10), atomicReference);
            dValueOf = Double.valueOf(d10);
        }
        WritableMap writableMapA = a(webView, str);
        writableMapA.putDouble("lockIdentifier", d10);
        WritableNativeMap writableNativeMap = new WritableNativeMap();
        writableNativeMap.putMap("nativeEvent", writableMapA);
        writableNativeMap.putString("messagingModuleName", gVar.f25171f);
        gVar.f25172g.onShouldStartLoadWithRequest(writableNativeMap);
        try {
            synchronized (atomicReference) {
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                while (atomicReference.get() == RNCWebViewModuleImpl$ShouldOverrideUrlLoadingLock$ShouldOverrideCallbackState.UNDECIDED) {
                    if (SystemClock.elapsedRealtime() - jElapsedRealtime > 250) {
                        p252u2.a.t("RNCWebViewClient", "Did not receive response to shouldOverrideUrlLoading in time, defaulting to allow loading.");
                        p pVar2 = q.f25198g;
                        synchronized (pVar2) {
                            pVar2.f25197b.remove(dValueOf);
                        }
                        return false;
                    }
                    atomicReference.wait(250L);
                }
                boolean z10 = atomicReference.get() == RNCWebViewModuleImpl$ShouldOverrideUrlLoadingLock$ShouldOverrideCallbackState.SHOULD_OVERRIDE;
                p pVar3 = q.f25198g;
                synchronized (pVar3) {
                    pVar3.f25197b.remove(dValueOf);
                }
                return z10;
            }
        } catch (InterruptedException e10) {
            p252u2.a.g("RNCWebViewClient", "shouldOverrideUrlLoading was interrupted while waiting for result.", e10);
            p pVar4 = q.f25198g;
            synchronized (pVar4) {
                pVar4.f25197b.remove(dValueOf);
                return false;
            }
        }
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
        return shouldOverrideUrlLoading(webView, webResourceRequest.getUrl().toString());
    }
}
