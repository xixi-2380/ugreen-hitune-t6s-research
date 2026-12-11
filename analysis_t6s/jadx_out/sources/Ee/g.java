package Ee;

import com.startburst.sdk.api.ISplitRequestCallback;
import com.startburst.sdk.req.AsrSse;
import okhttp3.Response;
import okhttp3.sse.EventSource;
import okhttp3.sse.EventSourceListener;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class g extends EventSourceListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p f1459a;

    public g(p pVar) {
        this.f1459a = pVar;
    }

    @Override // okhttp3.sse.EventSourceListener
    public final void onClosed(EventSource eventSource) {
        p169n2.a.b("HttpRequestManager", "onClosed--");
        p pVar = this.f1459a;
        if (pVar.f1540e != null && pVar.f1541f != null && pVar.f1539d < pVar.c.size() - 1) {
            int i3 = pVar.f1539d + 1;
            pVar.f1539d = i3;
            String str = (String) pVar.c.get(i3);
            p058e3.a.c(D0.c.s("doTransLate ==> ", str, "==>"), pVar.f1539d, "HttpRequestManager");
            J.c.c(pVar.f1538b, new e(pVar, str));
            return;
        }
        ISplitRequestCallback iSplitRequestCallback = pVar.f1543h;
        if (iSplitRequestCallback != null) {
            iSplitRequestCallback.onClose();
        }
        pVar.f1539d = 0;
        pVar.c.clear();
        pVar.f1540e = null;
        pVar.f1541f = null;
    }

    @Override // okhttp3.sse.EventSourceListener
    public final void onEvent(EventSource eventSource, String str, String str2, String str3) {
        com.ugreen.unisdk.h6magic.custom.ota.a.c("onEvent--", str3, "HttpRequestManager");
        p pVar = this.f1459a;
        if (pVar.f1543h != null) {
            AsrSse asrSse = (AsrSse) Tb.b.b(AsrSse.class, str3);
            if (pVar.f1540e != null && pVar.f1541f != null && pVar.f1539d < pVar.c.size() - 1) {
                asrSse.setComplete(false);
            }
            pVar.f1543h.onResult(asrSse);
        }
    }

    @Override // okhttp3.sse.EventSourceListener
    public final void onFailure(EventSource eventSource, Throwable th, Response response) {
        p pVar = this.f1459a;
        ISplitRequestCallback iSplitRequestCallback = pVar.f1543h;
        if (iSplitRequestCallback != null) {
            iSplitRequestCallback.onError(10001, th == null ? "request fail" : th.getMessage());
        }
        p169n2.a.b("HttpRequestManager", "onFailure--" + response);
        pVar.f1539d = 0;
        pVar.c.clear();
        pVar.f1540e = null;
        pVar.f1541f = null;
    }

    @Override // okhttp3.sse.EventSourceListener
    public final void onOpen(EventSource eventSource, Response response) {
        p169n2.a.b("HttpRequestManager", "onOpen--");
    }
}
