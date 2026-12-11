package com.ugreen.webview.refactor;

import android.annotation.SuppressLint;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.facebook.react.views.textinput.ReactEditTextInputConnectionWrapper;
import com.ugreen.iot.R;
import kotlin.Metadata;
import kotlin.text.x;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u0011¢\u0006\u0004\b\u0016\u0010\u0014J\u0015\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u0011¢\u0006\u0004\b\u0017\u0010\u0014J\u0015\u0010\u0019\u001a\u00020\u000b2\u0006\u0010\u0018\u001a\u00020\u0011¢\u0006\u0004\b\u0019\u0010\u0014J\r\u0010\u001a\u001a\u00020\u000b¢\u0006\u0004\b\u001a\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001bR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001cR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001dR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u001eR\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u001fR\u0016\u0010!\u001a\u00020 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\"¨\u0006#"}, d2 = {"Lcom/ugreen/webview/refactor/WebViewUiManager;", "", "Landroid/webkit/WebView;", "webView", "Lcom/ugreen/webview/refactor/WebJsBridge;", "bridge", "", "pageType", "Lcom/ugreen/webview/refactor/WebLogService;", "log", "Lkotlin/Function0;", "Lkotlin/m;", "onFirstPageFinished", "<init>", "(Landroid/webkit/WebView;Lcom/ugreen/webview/refactor/WebJsBridge;ILcom/ugreen/webview/refactor/WebLogService;Ldc/a;)V", "init", "()V", "", "url", "load", "(Ljava/lang/String;)V", "json", "postInfo", "postBle", "raw", "postRaw", "destroy", "Landroid/webkit/WebView;", "Lcom/ugreen/webview/refactor/WebJsBridge;", "I", "Lcom/ugreen/webview/refactor/WebLogService;", "Ldc/a;", "", "firstFinished", "Z", "webView_domesticRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class WebViewUiManager {
    private final WebJsBridge bridge;
    private boolean firstFinished;
    private final WebLogService log;
    private final p051dc.a onFirstPageFinished;
    private final int pageType;
    private final WebView webView;

    public WebViewUiManager(WebView webView, WebJsBridge bridge, int i3, WebLogService log, p051dc.a onFirstPageFinished) {
        kotlin.jvm.internal.h.g(webView, "webView");
        kotlin.jvm.internal.h.g(bridge, "bridge");
        kotlin.jvm.internal.h.g(log, "log");
        kotlin.jvm.internal.h.g(onFirstPageFinished, "onFirstPageFinished");
        this.webView = webView;
        this.bridge = bridge;
        this.pageType = i3;
        this.log = log;
        this.onFirstPageFinished = onFirstPageFinished;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void postBle$lambda$1(WebViewUiManager webViewUiManager, String json) {
        webViewUiManager.log.d("ble postInfo to web: " + json);
        WebView webView = webViewUiManager.webView;
        kotlin.jvm.internal.h.g(json, "json");
        webView.evaluateJavascript(kotlin.text.r.i0("\n            (function() {\n                try {\n                    if (typeof uniAppBleFeedback === 'function') {\n                        uniAppBleFeedback(" + json + ");\n                    } else {\n                        console.error('未找到消息接收函数');\n                    }\n                } catch(e) {\n                    console.error('蓝牙消息发送失败:', e);\n                }\n            })();\n        "), null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void postInfo$lambda$0(WebViewUiManager webViewUiManager, String json) {
        webViewUiManager.log.d("postInfo to web: " + json);
        WebView webView = webViewUiManager.webView;
        kotlin.jvm.internal.h.g(json, "json");
        webView.evaluateJavascript(kotlin.text.r.i0("\n        (function() {\n            var maxRetry = 10;\n            var retryCount = 0;\n            \n            function tryCall() {\n                try {\n                    if (typeof uniAppInfo === 'function') {\n                        uniAppInfo(" + x.s0(json, ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE, "\\n") + ");\n                        return 'success';\n                    } else if (retryCount < maxRetry) {\n                        console.error('重试次数:', retryCount);\n                        retryCount++;\n                        setTimeout(tryCall, 100);  // 100ms 后重试\n                        return 'retrying';\n                    } else {\n                        console.error('uniAppInfo 函数未定义，已重试 ' + maxRetry + ' 次');\n                        return 'uniAppInfo not found';\n                    }\n                } catch(e) {\n                    console.error('通知消息发送失败:', e);\n                    return 'error: ' + e.message;\n                }\n            }\n            \n            return tryCall();\n        })();\n    "), null);
    }

    public final void destroy() {
        this.webView.stopLoading();
        this.webView.clearHistory();
        this.webView.clearCache(true);
        ViewParent parent = this.webView.getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup != null) {
            viewGroup.removeView(this.webView);
        }
        this.webView.destroy();
    }

    @SuppressLint({"SetJavaScriptEnabled"})
    public final void init() {
        this.webView.setWebChromeClient(new WebChromeClient());
        this.webView.getSettings().setJavaScriptEnabled(true);
        this.webView.getSettings().setAllowUniversalAccessFromFileURLs(true);
        if (Build.VERSION.SDK_INT >= 26) {
            try {
                this.webView.getSettings().setSafeBrowsingEnabled(false);
            } catch (AbstractMethodError e10) {
                this.log.d("setSafeBrowsingEnabled unsupported: " + e10.getMessage());
            }
        }
        this.webView.getSettings().setDomStorageEnabled(true);
        this.webView.getSettings().setAllowFileAccess(true);
        this.webView.setBackgroundResource(R.color.white);
        this.webView.addJavascriptInterface(this.bridge, "androidBridge");
        this.webView.setWebViewClient(new WebViewClient() { // from class: com.ugreen.webview.refactor.WebViewUiManager.init.1
            @Override // android.webkit.WebViewClient
            public void onPageFinished(WebView view, String url) {
                WebViewUiManager.this.log.d("onPageFinished url=" + url);
                if (WebViewUiManager.this.pageType == 1) {
                    WebViewUiManager.this.webView.evaluateJavascript("\n        (function() {\n            window.plus = window.plus || {};\n            window.plus.webview = window.plus.webview || {};\n            \n            window.plus.webview.currentWebview = function() {\n                return {\n                    id: '__FAKE_WEBVIEW_ID__',\n                    parent: function() {\n                        return { id: '__FAKE_PARENT_ID__' };\n                    }\n                };\n            };\n            \n            window.plus.webview.getWebviewById = function(id) {\n                return {\n                    evalJS: function(js) {\n                        console.log('evalJS called with:', js);\n                    }\n                };\n            };\n            \n            window.plus.webview.postMessageToUniNView = function(message,id) {\n                \n                console.log('JS桥接触发:', JSON.stringify(message, null, 2));\n                if (window.androidBridge) {\n                    androidBridge.postMessage(JSON.stringify(message, null, 2));\n                } else {\n                    console.error('未找到androidBridge');\n                }\n            };\n        })();\n    ", null);
                } else {
                    if (WebViewUiManager.this.firstFinished) {
                        return;
                    }
                    WebViewUiManager.this.log.d("onPageFinished start onInitConnect...");
                    WebViewUiManager.this.firstFinished = true;
                    WebViewUiManager.this.webView.evaluateJavascript("\n        (function() {\n            window.plus = window.plus || {};\n            window.plus.webview = window.plus.webview || {};\n            \n            window.plus.webview.currentWebview = function() {\n                return {\n                    id: '__FAKE_WEBVIEW_ID__',\n                    parent: function() {\n                        return { id: '__FAKE_PARENT_ID__' };\n                    }\n                };\n            };\n            \n            window.plus.webview.getWebviewById = function(id) {\n                return {\n                    evalJS: function(js) {\n                        console.log('evalJS called with:', js);\n                    }\n                };\n            };\n            \n            window.plus.webview.postMessageToUniNView = function(message,id) {\n                \n                console.log('JS桥接触发:', JSON.stringify(message, null, 2));\n                if (window.androidBridge) {\n                    androidBridge.postMessage(JSON.stringify(message, null, 2));\n                } else {\n                    console.error('未找到androidBridge');\n                }\n            };\n        })();\n    ", null);
                    WebViewUiManager.this.onFirstPageFinished.invoke();
                }
            }
        });
    }

    public final void load(String url) {
        kotlin.jvm.internal.h.g(url, "url");
        this.webView.loadUrl(url);
    }

    public final void postBle(String json) {
        kotlin.jvm.internal.h.g(json, "json");
        new Handler(Looper.getMainLooper()).post(new s(this, json, 1));
    }

    public final void postInfo(String json) {
        kotlin.jvm.internal.h.g(json, "json");
        new Handler(Looper.getMainLooper()).post(new s(this, json, 0));
    }

    public final void postRaw(String raw) {
        kotlin.jvm.internal.h.g(raw, "raw");
        this.webView.evaluateJavascript(raw, null);
    }
}
