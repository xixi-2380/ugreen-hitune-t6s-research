package R2;

import android.net.Uri;
import android.os.SystemClock;
import com.facebook.imagepipeline.backends.okhttp3.OkHttpNetworkFetcherException;
import com.facebook.imagepipeline.producers.AbstractC1079c;
import com.facebook.imagepipeline.producers.AbstractC1080d;
import com.facebook.imagepipeline.producers.AbstractC1100y;
import com.facebook.imagepipeline.producers.C1081e;
import com.facebook.imagepipeline.producers.InterfaceC1088l;
import com.facebook.imagepipeline.producers.Q;
import com.facebook.imagepipeline.producers.S;
import com.facebook.imagepipeline.producers.V;
import java.io.IOException;
import java.util.Arrays;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.collections.E;
import kotlin.jvm.internal.h;
import okhttp3.CacheControl;
import okhttp3.Call;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class d extends AbstractC1080d {
    private static final a Companion = new a();
    private static final String FETCH_TIME = "fetch_time";
    private static final String IMAGE_SIZE = "image_size";
    private static final String QUEUE_TIME = "queue_time";
    private static final String TOTAL_TIME = "total_time";
    private final CacheControl cacheControl;
    private final Call.Factory callFactory;
    private final Executor cancellationExecutor;

    public d(OkHttpClient okHttpClient) {
        ExecutorService executorService = okHttpClient.dispatcher().executorService();
        h.f(executorService, "executorService(...)");
        this.callFactory = okHttpClient;
        this.cancellationExecutor = executorService;
        this.cacheControl = new CacheControl.Builder().noStore().build();
    }

    public static final void access$handleException(d dVar, Call call, Exception exc, S s10) {
        dVar.getClass();
        if (!call.getCanceled()) {
            ((Q) s10).a(exc);
            return;
        }
        AbstractC1100y abstractC1100y = (AbstractC1100y) ((Q) s10).f20120a;
        abstractC1100y.a().g(abstractC1100y.f20211b, "NetworkFetchProducer");
        ((AbstractC1079c) abstractC1100y.f20210a).c();
    }

    public static final IOException access$makeExceptionFromResponse(d dVar, String str, Response response) {
        dVar.getClass();
        OkHttpNetworkFetcherException.Companion.getClass();
        return new IOException(str, e.a(response));
    }

    public void fetchWithRequest(b fetchState, S callback, Request request) {
        h.g(fetchState, "fetchState");
        h.g(callback, "callback");
        h.g(request, "request");
        Call callNewCall = this.callFactory.newCall(request);
        ((C1081e) fetchState.f20211b).a(new c(0, callNewCall, this));
        callNewCall.enqueue(new com.ugreen.unisdk.h6magic.jl.operate.c(4, fetchState, this, callback));
    }

    @Override // com.facebook.imagepipeline.producers.AbstractC1080d
    public b createFetchState(InterfaceC1088l consumer, V context) {
        h.g(consumer, "consumer");
        h.g(context, "context");
        return new b(consumer, context);
    }

    @Override // com.facebook.imagepipeline.producers.AbstractC1080d
    public void fetch(b fetchState, S s10) {
        h.g(fetchState, "fetchState");
        fetchState.f4434f = SystemClock.elapsedRealtime();
        V v3 = fetchState.f20211b;
        Uri sourceUri = ((C1081e) v3).f20151a.getSourceUri();
        h.f(sourceUri, "getUri(...)");
        try {
            Request.Builder builder = new Request.Builder().url(sourceUri.toString()).get();
            CacheControl cacheControl = this.cacheControl;
            if (cacheControl != null) {
                builder.cacheControl(cacheControl);
            }
            T2.a bytesRange = ((C1081e) v3).f20151a.getBytesRange();
            if (bytesRange != null) {
                Lazy lazy = T2.a.c;
                builder.addHeader("Range", String.format(null, "bytes=%s-%s", Arrays.copyOf(new Object[]{p206q2.a.j(bytesRange.f4810a), p206q2.a.j(bytesRange.f4811b)}, 2)));
            }
            Request requestBuild = builder.build();
            h.f(requestBuild, "build(...)");
            fetchWithRequest(fetchState, s10, requestBuild);
        } catch (Exception e10) {
            ((Q) s10).a(e10);
        }
    }

    @Override // com.facebook.imagepipeline.producers.AbstractC1080d
    public Map<String, String> getExtraMap(b fetchState, int i3) {
        h.g(fetchState, "fetchState");
        return E.O(new Pair(QUEUE_TIME, String.valueOf(fetchState.f4435g - fetchState.f4434f)), new Pair(FETCH_TIME, String.valueOf(fetchState.f4436h - fetchState.f4435g)), new Pair(TOTAL_TIME, String.valueOf(fetchState.f4436h - fetchState.f4434f)), new Pair(IMAGE_SIZE, String.valueOf(i3)));
    }

    @Override // com.facebook.imagepipeline.producers.AbstractC1080d
    public void onFetchCompletion(b fetchState, int i3) {
        h.g(fetchState, "fetchState");
        fetchState.f4436h = SystemClock.elapsedRealtime();
    }
}
