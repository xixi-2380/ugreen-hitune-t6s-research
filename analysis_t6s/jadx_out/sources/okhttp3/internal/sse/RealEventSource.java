package okhttp3.internal.sse;

import android.util.Log;
import androidx.media3.common.d;
import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import java.io.IOException;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.E;
import kotlin.collections.t;
import kotlin.collections.u;
import kotlin.jvm.internal.h;
import kotlin.text.q;
import kotlin.text.x;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.EventListener;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.internal.connection.RealConnection;
import okhttp3.sse.EventSource;
import okhttp3.sse.EventSourceListener;
import okhttp3.sse.EventSources;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0011R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0012R\u0014\u0010\u0014\u001a\u00020\u00138\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0018\u0010\u0017\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Lokhttp3/internal/sse/RealEventSource;", "Lokhttp3/sse/EventSource;", "Lokhttp3/Request;", "originalRequest", "Lokhttp3/sse/EventSourceListener;", "listener", "<init>", "(Lokhttp3/Request;Lokhttp3/sse/EventSourceListener;)V", "Lokhttp3/OkHttpClient;", "client", "Lkotlin/m;", "connect", "(Lokhttp3/OkHttpClient;)V", "request", "()Lokhttp3/Request;", "cancel", "()V", "Lokhttp3/Request;", "Lokhttp3/sse/EventSourceListener;", "", "diagnosticTag", "Ljava/lang/String;", "Lokhttp3/Call;", "delegateCall", "Lokhttp3/Call;", "ai-vendor-joygem_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RealEventSource implements EventSource {
    private volatile Call delegateCall;
    private final String diagnosticTag;
    private final EventSourceListener listener;
    private final Request originalRequest;

    public RealEventSource(Request originalRequest, EventSourceListener listener) {
        h.g(originalRequest, "originalRequest");
        h.g(listener, "listener");
        this.originalRequest = originalRequest;
        this.listener = listener;
        this.diagnosticTag = "JoyGemSseCompat";
    }

    @Override // okhttp3.sse.EventSource
    public void cancel() {
        Call call = this.delegateCall;
        if (call != null) {
            call.cancel();
        }
    }

    public final void connect(OkHttpClient client) {
        Long lValueOf;
        boolean z10;
        Long lX0;
        h.g(client, "client");
        String strHeader = this.originalRequest.header("timestamp");
        if (strHeader == null || (lX0 = x.x0(strHeader)) == null) {
            lValueOf = null;
        } else {
            long jLongValue = lX0.longValue();
            if (1 <= jLongValue && jLongValue < RealConnection.IDLE_CONNECTION_HEALTHY_NS) {
                jLongValue *= 1000;
            }
            lValueOf = Long.valueOf(jLongValue);
        }
        long jAbs = lValueOf != null ? Math.abs(System.currentTimeMillis() - lValueOf.longValue()) / 1000 : -1L;
        List listB0 = t.b0("appId", "token", "productKey", "deviceName", "timestamp", TmpConstant.KEY_SIGN_VALUE);
        int iM = E.M(u.h0(listB0));
        if (iM < 16) {
            iM = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iM);
        Iterator it = listB0.iterator();
        while (true) {
            z10 = false;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            String strHeader2 = this.originalRequest.header((String) next);
            if (strHeader2 == null || q.N0(strHeader2)) {
                z10 = true;
            }
            linkedHashMap.put(next, Boolean.valueOf(!z10));
        }
        String str = this.diagnosticTag;
        String strMethod = this.originalRequest.method();
        boolean z11 = this.originalRequest.body() != null;
        Collection collectionValues = linkedHashMap.values();
        if ((collectionValues instanceof Collection) && collectionValues.isEmpty()) {
            z10 = true;
        } else {
            Iterator it2 = collectionValues.iterator();
            while (it2.hasNext()) {
                if (!((Boolean) it2.next()).booleanValue()) {
                }
            }
            z10 = true;
        }
        StringBuilder sbP = d.p("event_source_connect,method=", strMethod, ",hasBody=", z11, ",headersComplete=");
        sbP.append(z10);
        sbP.append(",timestampSkewSeconds=");
        sbP.append(jAbs);
        Log.i(str, sbP.toString());
        final RealEventSource$connect$diagnosticListener$1 realEventSource$connect$diagnosticListener$1 = new RealEventSource$connect$diagnosticListener$1(this);
        Call callNewCall = client.newBuilder().eventListener(EventListener.NONE).build().newCall(this.originalRequest);
        this.delegateCall = callNewCall;
        callNewCall.enqueue(new Callback() { // from class: okhttp3.internal.sse.RealEventSource.connect.2
            @Override // okhttp3.Callback
            public void onFailure(Call call, IOException exception) {
                h.g(call, "call");
                h.g(exception, "exception");
                realEventSource$connect$diagnosticListener$1.onFailure(this, exception, null);
            }

            @Override // okhttp3.Callback
            public void onResponse(Call call, Response response) {
                h.g(call, "call");
                h.g(response, "response");
                EventSources.processResponse(response, realEventSource$connect$diagnosticListener$1);
            }
        });
    }

    @Override // okhttp3.sse.EventSource
    /* JADX INFO: renamed from: request, reason: from getter */
    public Request getOriginalRequest() {
        return this.originalRequest;
    }
}
