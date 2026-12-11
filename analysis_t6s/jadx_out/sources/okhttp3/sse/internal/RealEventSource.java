package okhttp3.sse.internal;

import R5.a;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.h;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.MediaType;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okhttp3.internal._ResponseCommonKt;
import okhttp3.sse.EventSource;
import okhttp3.sse.EventSourceListener;
import okio.Timeout;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\t\b\u0000\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0017\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0013\u0010\f\u001a\u00020\u000b*\u00020\nH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0017\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u0019\u001a\u00020\u00102\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0019\u0010\u001aJ\u001f\u0010\u001d\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u001fJ\u000f\u0010 \u001a\u00020\u0010H\u0016¢\u0006\u0004\b \u0010!J+\u0010&\u001a\u00020\u00102\b\u0010#\u001a\u0004\u0018\u00010\"2\b\u0010$\u001a\u0004\u0018\u00010\"2\u0006\u0010%\u001a\u00020\"H\u0016¢\u0006\u0004\b&\u0010'J\u0017\u0010*\u001a\u00020\u00102\u0006\u0010)\u001a\u00020(H\u0016¢\u0006\u0004\b*\u0010+R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010,R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010-R\u0018\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010.R\u0016\u0010/\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100¨\u00061"}, d2 = {"Lokhttp3/sse/internal/RealEventSource;", "Lokhttp3/sse/EventSource;", "Lokhttp3/sse/internal/ServerSentEventReader$Callback;", "Lokhttp3/Callback;", "Lokhttp3/Request;", "request", "Lokhttp3/sse/EventSourceListener;", "listener", "<init>", "(Lokhttp3/Request;Lokhttp3/sse/EventSourceListener;)V", "Lokhttp3/ResponseBody;", "", "isEventStream", "(Lokhttp3/ResponseBody;)Z", "Lokhttp3/Call$Factory;", "callFactory", "Lkotlin/m;", "connect", "(Lokhttp3/Call$Factory;)V", "Lokhttp3/Call;", "call", "Lokhttp3/Response;", "response", "onResponse", "(Lokhttp3/Call;Lokhttp3/Response;)V", "processResponse", "(Lokhttp3/Response;)V", "Ljava/io/IOException;", "e", "onFailure", "(Lokhttp3/Call;Ljava/io/IOException;)V", "()Lokhttp3/Request;", "cancel", "()V", "", "id", "type", "data", "onEvent", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "", "timeMs", "onRetryChange", "(J)V", "Lokhttp3/Request;", "Lokhttp3/sse/EventSourceListener;", "Lokhttp3/Call;", "canceled", "Z", "okhttp-sse"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class RealEventSource implements EventSource, ServerSentEventReader.Callback, Callback {
    private Call call;
    private volatile boolean canceled;
    private final EventSourceListener listener;
    private final Request request;

    public RealEventSource(Request request, EventSourceListener listener) {
        h.g(request, "request");
        h.g(listener, "listener");
        this.request = request;
        this.listener = listener;
    }

    private final boolean isEventStream(ResponseBody responseBody) {
        MediaType mediaType = responseBody.getMediaType();
        return mediaType != null && h.b(mediaType.type(), "text") && h.b(mediaType.subtype(), "event-stream");
    }

    @Override // okhttp3.sse.EventSource
    public void cancel() {
        this.canceled = true;
        Call call = this.call;
        if (call != null) {
            call.cancel();
        }
    }

    public final void connect(Call.Factory callFactory) {
        h.g(callFactory, "callFactory");
        Call callNewCall = callFactory.newCall(this.request);
        callNewCall.enqueue(this);
        this.call = callNewCall;
    }

    @Override // okhttp3.sse.internal.ServerSentEventReader.Callback
    public void onEvent(String id2, String type, String data) {
        h.g(data, "data");
        this.listener.onEvent(this, id2, type, data);
    }

    @Override // okhttp3.Callback
    public void onFailure(Call call, IOException e10) {
        h.g(call, "call");
        h.g(e10, "e");
        this.listener.onFailure(this, e10, null);
    }

    @Override // okhttp3.Callback
    public void onResponse(Call call, Response response) {
        h.g(call, "call");
        h.g(response, "response");
        processResponse(response);
    }

    public final void processResponse(Response response) {
        Timeout timeout;
        h.g(response, "response");
        try {
            if (!response.getIsSuccessful()) {
                this.listener.onFailure(this, null, response);
                response.close();
                return;
            }
            ResponseBody responseBodyBody = response.body();
            if (!isEventStream(responseBodyBody)) {
                this.listener.onFailure(this, new IllegalStateException("Invalid content-type: " + responseBodyBody.getMediaType()), response);
                response.close();
                return;
            }
            Call call = this.call;
            if (call != null && (timeout = call.timeout()) != null) {
                timeout.cancel();
            }
            Response responseStripBody = _ResponseCommonKt.stripBody(response);
            ServerSentEventReader serverSentEventReader = new ServerSentEventReader(responseBodyBody.getBodySource(), this);
            try {
                if (!this.canceled) {
                    this.listener.onOpen(this, responseStripBody);
                    while (!this.canceled && serverSentEventReader.processNextEvent()) {
                    }
                }
                if (this.canceled) {
                    this.listener.onFailure(this, new IOException("canceled"), responseStripBody);
                } else {
                    this.listener.onClosed(this);
                }
                response.close();
            } catch (Exception e10) {
                e = e10;
                if (this.canceled) {
                    e = new IOException("canceled", e);
                }
                this.listener.onFailure(this, e, responseStripBody);
                response.close();
            }
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                a.k(response, th);
                throw th2;
            }
        }
    }

    @Override // okhttp3.sse.EventSource
    /* JADX INFO: renamed from: request, reason: from getter */
    public Request getRequest() {
        return this.request;
    }

    @Override // okhttp3.sse.internal.ServerSentEventReader.Callback
    public void onRetryChange(long timeMs) {
    }
}
