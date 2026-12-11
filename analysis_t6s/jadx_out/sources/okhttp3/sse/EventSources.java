package okhttp3.sse;

import D4.k;
import kotlin.Metadata;
import kotlin.jvm.internal.h;
import okhttp3.Call;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.sse.internal.RealEventSource;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\u0007\u0010\u000bJ\u001f\u0010\u0011\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0007¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lokhttp3/sse/EventSources;", "", "<init>", "()V", "Lokhttp3/OkHttpClient;", "client", "Lokhttp3/sse/EventSource$Factory;", "createFactory", "(Lokhttp3/OkHttpClient;)Lokhttp3/sse/EventSource$Factory;", "Lokhttp3/Call$Factory;", "callFactory", "(Lokhttp3/Call$Factory;)Lokhttp3/sse/EventSource$Factory;", "Lokhttp3/Response;", "response", "Lokhttp3/sse/EventSourceListener;", "listener", "Lkotlin/m;", "processResponse", "(Lokhttp3/Response;Lokhttp3/sse/EventSourceListener;)V", "okhttp-sse"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class EventSources {
    public static final EventSources INSTANCE = new EventSources();

    private EventSources() {
    }

    public static final /* synthetic */ EventSource.Factory createFactory(OkHttpClient client) {
        h.g(client, "client");
        return createFactory((Call.Factory) client);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final EventSource createFactory$lambda$1(Call.Factory callFactory, Request request, EventSourceListener listener) {
        h.g(callFactory, "$callFactory");
        h.g(request, "request");
        h.g(listener, "listener");
        if (request.header("Accept") == null) {
            request = request.newBuilder().addHeader("Accept", "text/event-stream").build();
        }
        RealEventSource realEventSource = new RealEventSource(request, listener);
        realEventSource.connect(callFactory);
        return realEventSource;
    }

    public static final void processResponse(Response response, EventSourceListener listener) {
        h.g(response, "response");
        h.g(listener, "listener");
        new RealEventSource(response.request(), listener).processResponse(response);
    }

    public static final EventSource.Factory createFactory(Call.Factory callFactory) {
        h.g(callFactory, "callFactory");
        return new k(callFactory, 9);
    }
}
