package com.ugreen.webview.refactor;

import android.webkit.JavascriptInterface;
import com.google.gson.Gson;
import com.ugreen.webview.WebEvent;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\u0018\u00002\u00020\u0001B)\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\u000e\u0010\u000fR \u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0010R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/ugreen/webview/refactor/WebJsBridge;", "", "Lkotlin/Function1;", "Lcom/ugreen/webview/WebEvent;", "Lkotlin/m;", "onPostMessage", "Lkotlin/Function0;", "", "onGetWasm", "<init>", "(Lkotlin/jvm/functions/Function1;Ldc/a;)V", "getWasmData", "()Ljava/lang/String;", "json", "postMessage", "(Ljava/lang/String;)V", "Lkotlin/jvm/functions/Function1;", "Ldc/a;", "webView_domesticRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class WebJsBridge {
    private final p051dc.a onGetWasm;
    private final Function1 onPostMessage;

    public WebJsBridge(Function1 onPostMessage, p051dc.a onGetWasm) {
        kotlin.jvm.internal.h.g(onPostMessage, "onPostMessage");
        kotlin.jvm.internal.h.g(onGetWasm, "onGetWasm");
        this.onPostMessage = onPostMessage;
        this.onGetWasm = onGetWasm;
    }

    @JavascriptInterface
    public final String getWasmData() {
        return (String) this.onGetWasm.invoke();
    }

    @JavascriptInterface
    public final void postMessage(String json) {
        Object objM708constructorimpl;
        kotlin.jvm.internal.h.g(json, "json");
        try {
            WebEvent webEvent = (WebEvent) new Gson().fromJson(json, WebEvent.class);
            Function1 function1 = this.onPostMessage;
            kotlin.jvm.internal.h.d(webEvent);
            function1.invoke(webEvent);
            objM708constructorimpl = Result.m708constructorimpl(kotlin.m.f33901a);
        } catch (Throwable th) {
            objM708constructorimpl = Result.m708constructorimpl(kotlin.f.a(th));
        }
        Result.m711exceptionOrNullimpl(objM708constructorimpl);
    }
}
