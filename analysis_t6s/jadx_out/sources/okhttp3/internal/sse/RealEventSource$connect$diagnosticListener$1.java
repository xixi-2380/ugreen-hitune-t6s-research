package okhttp3.internal.sse;

import android.util.Log;
import kotlin.Metadata;
import kotlin.jvm.internal.h;
import okhttp3.Response;
import okhttp3.sse.EventSource;
import okhttp3.sse.EventSourceListener;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000-\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u0003\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ3\u0010\r\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\t2\u0006\u0010\f\u001a\u00020\tH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J+\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"okhttp3/internal/sse/RealEventSource$connect$diagnosticListener$1", "Lokhttp3/sse/EventSourceListener;", "Lokhttp3/sse/EventSource;", "eventSource", "Lokhttp3/Response;", "response", "Lkotlin/m;", "onOpen", "(Lokhttp3/sse/EventSource;Lokhttp3/Response;)V", "", "id", "type", "data", "onEvent", "(Lokhttp3/sse/EventSource;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "onClosed", "(Lokhttp3/sse/EventSource;)V", "", "throwable", "onFailure", "(Lokhttp3/sse/EventSource;Ljava/lang/Throwable;Lokhttp3/Response;)V", "ai-vendor-joygem_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RealEventSource$connect$diagnosticListener$1 extends EventSourceListener {
    final /* synthetic */ RealEventSource this$0;

    public RealEventSource$connect$diagnosticListener$1(RealEventSource realEventSource) {
        this.this$0 = realEventSource;
    }

    @Override // okhttp3.sse.EventSourceListener
    public void onClosed(EventSource eventSource) {
        h.g(eventSource, "eventSource");
        Log.i(this.this$0.diagnosticTag, "event_source_closed");
        this.this$0.listener.onClosed(this.this$0);
    }

    @Override // okhttp3.sse.EventSourceListener
    public void onEvent(EventSource eventSource, String id2, String type, String data) {
        h.g(eventSource, "eventSource");
        h.g(data, "data");
        this.this$0.listener.onEvent(this.this$0, id2, type, data);
    }

    @Override // okhttp3.sse.EventSourceListener
    public void onFailure(EventSource eventSource, Throwable throwable, Response response) {
        h.g(eventSource, "eventSource");
        Log.w(this.this$0.diagnosticTag, "event_source_failure,errorType=" + (throwable != null ? throwable.getClass().getSimpleName() : "none") + ",responseCode=" + (response != null ? response.code() : 0));
        this.this$0.listener.onFailure(this.this$0, throwable, response);
    }

    @Override // okhttp3.sse.EventSourceListener
    public void onOpen(EventSource eventSource, Response response) {
        h.g(eventSource, "eventSource");
        h.g(response, "response");
        Log.i(this.this$0.diagnosticTag, "event_source_open,responseCode=" + response.code());
        this.this$0.listener.onOpen(this.this$0, response);
    }
}
