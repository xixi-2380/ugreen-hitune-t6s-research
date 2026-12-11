package okhttp3.sse;

import com.quick.qt.analytics.pro.az;
import kotlin.Metadata;
import kotlin.jvm.internal.h;
import okhttp3.Response;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u0003\n\u0002\b\u0004\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ3\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\r\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u000e\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J+\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lokhttp3/sse/EventSourceListener;", "", "<init>", "()V", "Lokhttp3/sse/EventSource;", "eventSource", "Lokhttp3/Response;", "response", "Lkotlin/m;", "onOpen", "(Lokhttp3/sse/EventSource;Lokhttp3/Response;)V", "", "id", "type", "data", "onEvent", "(Lokhttp3/sse/EventSource;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "onClosed", "(Lokhttp3/sse/EventSource;)V", "", az.aH, "onFailure", "(Lokhttp3/sse/EventSource;Ljava/lang/Throwable;Lokhttp3/Response;)V", "okhttp-sse"}, k = 1, mv = {1, 9, 0}, xi = 48)
public abstract class EventSourceListener {
    public void onClosed(EventSource eventSource) {
        h.g(eventSource, "eventSource");
    }

    public void onEvent(EventSource eventSource, String id2, String type, String data) {
        h.g(eventSource, "eventSource");
        h.g(data, "data");
    }

    public void onFailure(EventSource eventSource, Throwable t3, Response response) {
        h.g(eventSource, "eventSource");
    }

    public void onOpen(EventSource eventSource, Response response) {
        h.g(eventSource, "eventSource");
        h.g(response, "response");
    }
}
