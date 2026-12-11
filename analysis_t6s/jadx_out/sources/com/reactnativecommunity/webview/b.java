package com.reactnativecommunity.webview;

import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.net.Uri;
import android.net.http.SslError;
import android.webkit.SslErrorHandler;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.LinearLayout;
import androidx.core.view.AbstractC0872f0;
import androidx.core.view.U;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableMap;
import com.google.android.exoplayer2.AbstractC1141j;
import com.tencent.mars.xlog.Log;
import com.ugreen.iot.R;
import com.ugreen.iot.ui.user.UserWebViewActivity;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class b extends WebViewClient {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f25148a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f25149b;

    public /* synthetic */ b(Object obj, int i3) {
        this.f25148a = i3;
        this.f25149b = obj;
    }

    @Override // android.webkit.WebViewClient
    public void doUpdateVisitedHistory(WebView webView, String str, boolean z10) {
        switch (this.f25148a) {
            case 2:
                UserWebViewActivity userWebViewActivity = (UserWebViewActivity) this.f25149b;
                super.doUpdateVisitedHistory(webView, str, z10);
                if (str == null || !kotlin.text.q.z0(str, "feedback-h5/feedback", false)) {
                    Eb.f fVar = userWebViewActivity.f28958i;
                    if (fVar == null) {
                        kotlin.jvm.internal.h.n("binding");
                        throw null;
                    }
                    LinearLayout linearLayout = (LinearLayout) fVar.c;
                    Resources resources = userWebViewActivity.getResources();
                    ThreadLocal threadLocal = p081g0.k.f30444a;
                    linearLayout.setBackgroundColor(resources.getColor(R.color.bg_background, null));
                    return;
                }
                Eb.f fVar2 = userWebViewActivity.f28958i;
                if (fVar2 == null) {
                    kotlin.jvm.internal.h.n("binding");
                    throw null;
                }
                LinearLayout linearLayout2 = (LinearLayout) fVar2.c;
                Resources resources2 = userWebViewActivity.getResources();
                ThreadLocal threadLocal2 = p081g0.k.f30444a;
                linearLayout2.setBackgroundColor(resources2.getColor(R.color.white, null));
                return;
            default:
                super.doUpdateVisitedHistory(webView, str, z10);
                return;
        }
    }

    @Override // android.webkit.WebViewClient
    public void onPageFinished(WebView webView, String str) {
        int i3 = this.f25148a;
        Object obj = this.f25149b;
        switch (i3) {
            case 1:
                super.onPageFinished(webView, str);
                boolean z10 = com.ugreen.common.l.f27667a;
                com.ugreen.common.dbmigr.j jVar = (com.ugreen.common.dbmigr.j) obj;
                Log.d(jVar.f27578d, "H5 页面加载完成: " + str);
                jVar.f27577b.evaluateJavascript("\n        (function() {\n            window.plus = window.plus || {};\n            window.plus.webview = window.plus.webview || {};\n            \n            window.plus.webview.currentWebview = function() {\n                return {\n                    id: '__FAKE_WEBVIEW_ID__',\n                    parent: function() {\n                        return { id: '__FAKE_PARENT_ID__' };\n                    }\n                };\n            };\n            \n            window.plus.webview.getWebviewById = function(id) {\n                return {\n                    evalJS: function(js) {\n                        console.log('evalJS called with:', js);\n                    }\n                };\n            };\n            \n            window.plus.webview.postMessageToUniNView = function(message,id) {\n                \n                console.log('JS桥接触发:', JSON.stringify(message, null, 2));\n                if (window.androidBridge) {\n                    androidBridge.postMessage(JSON.stringify(message, null, 2));\n                } else {\n                    console.error('未找到androidBridge');\n                }\n            };\n        })();\n    ", null);
                return;
            case 2:
                UserWebViewActivity userWebViewActivity = (UserWebViewActivity) obj;
                if (userWebViewActivity.f28964q) {
                    return;
                }
                userWebViewActivity.f28967t = true;
                if (userWebViewActivity.A()) {
                    Eb.f fVar = userWebViewActivity.f28958i;
                    if (fVar == null) {
                        kotlin.jvm.internal.h.n("binding");
                        throw null;
                    }
                    LinearLayout linearLayout = (LinearLayout) fVar.f1379b;
                    WeakHashMap weakHashMap = AbstractC0872f0.f12745a;
                    U.c(linearLayout);
                }
                Eb.f fVar2 = userWebViewActivity.f28958i;
                if (fVar2 != null) {
                    ((WebView) fVar2.f1382f).evaluateJavascript("\n        (function() {\n            window.plus = window.plus || {};\n            window.plus.webview = window.plus.webview || {};\n            \n            window.plus.webview.currentWebview = function() {\n                return {\n                    id: '__FAKE_WEBVIEW_ID__',\n                    parent: function() {\n                        return { id: '__FAKE_PARENT_ID__' };\n                    }\n                };\n            };\n            \n            window.plus.webview.getWebviewById = function(id) {\n                return {\n                    evalJS: function(js) {\n                        console.log('evalJS called with:', js);\n                    }\n                };\n            };\n            \n            window.plus.webview.postMessageToUniNView = function(message,id) {\n                \n                console.log('JS桥接触发:', JSON.stringify(message, null, 2));\n                if (window.androidBridge) {\n                    androidBridge.postMessage(JSON.stringify(message, null, 2));\n                } else {\n                    console.error('未找到androidBridge');\n                }\n            };\n        })();\n    ", null);
                    return;
                } else {
                    kotlin.jvm.internal.h.n("binding");
                    throw null;
                }
            default:
                super.onPageFinished(webView, str);
                return;
        }
    }

    @Override // android.webkit.WebViewClient
    public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        switch (this.f25148a) {
            case 2:
                super.onPageStarted(webView, str, bitmap);
                ((UserWebViewActivity) this.f25149b).f28964q = false;
                break;
            default:
                super.onPageStarted(webView, str, bitmap);
                break;
        }
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        int i3 = this.f25148a;
        Object obj = this.f25149b;
        switch (i3) {
            case 1:
                super.onReceivedError(webView, webResourceRequest, webResourceError);
                boolean z10 = com.ugreen.common.l.f27667a;
                Log.e(((com.ugreen.common.dbmigr.j) obj).f27578d, "H5 错误: " + ((Object) (webResourceError != null ? webResourceError.getDescription() : null)));
                break;
            case 2:
                UserWebViewActivity userWebViewActivity = (UserWebViewActivity) obj;
                super.onReceivedError(webView, webResourceRequest, webResourceError);
                if (webResourceRequest != null && webResourceRequest.isForMainFrame()) {
                    userWebViewActivity.f28964q = true;
                    boolean z11 = com.ugreen.common.l.f27667a;
                    Log.e("UserWebViewActivity", "WebView load error: " + ((Object) (webResourceError != null ? webResourceError.getDescription() : null)));
                    userWebViewActivity.E();
                    break;
                }
                break;
            default:
                super.onReceivedError(webView, webResourceRequest, webResourceError);
                break;
        }
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
        switch (this.f25148a) {
            case 1:
                super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
                boolean z10 = com.ugreen.common.l.f27667a;
                AbstractC1141j.z("H5 错误: ", webResourceResponse != null ? webResourceResponse.getReasonPhrase() : null, ((com.ugreen.common.dbmigr.j) this.f25149b).f27578d);
                break;
            default:
                super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
                break;
        }
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
        switch (this.f25148a) {
            case 1:
                super.onReceivedSslError(webView, sslErrorHandler, sslError);
                boolean z10 = com.ugreen.common.l.f27667a;
                Log.e(((com.ugreen.common.dbmigr.j) this.f25149b).f27578d, "H5 错误: " + (sslError != null ? Integer.valueOf(sslError.getPrimaryError()) : null));
                break;
            default:
                super.onReceivedSslError(webView, sslErrorHandler, sslError);
                break;
        }
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView webView, String str) {
        int i3 = this.f25148a;
        Object obj = this.f25149b;
        switch (i3) {
            case 0:
                WritableMap writableMapCreateMap = Arguments.createMap();
                writableMapCreateMap.putString("targetUrl", str);
                WebView webView2 = (WebView) obj;
                ((g) webView2).a(webView2, new De.a(r.a(webView2), writableMapCreateMap, 14, false));
                return true;
            case 1:
            default:
                return super.shouldOverrideUrlLoading(webView, str);
            case 2:
                boolean z10 = com.ugreen.common.l.f27667a;
                Log.e("shouldOverrideUrlLoading", str);
                if (!kotlin.jvm.internal.h.b(str, "https://privacy.qq.com/document/preview/fc748b3d96224fdb825ea79e132c1a56")) {
                    return false;
                }
                ((UserWebViewActivity) obj).startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)));
                return true;
        }
    }
}
