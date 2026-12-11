package R2;

import com.facebook.imagepipeline.backends.okhttp3.OkHttpNetworkFetcherException;
import kotlin.jvm.internal.h;
import okhttp3.Response;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class e {
    public static OkHttpNetworkFetcherException a(Response response) {
        h.g(response, "response");
        Response responseNetworkResponse = response.networkResponse();
        Integer numValueOf = responseNetworkResponse != null ? Integer.valueOf(responseNetworkResponse.code()) : null;
        Response responseNetworkResponse2 = response.networkResponse();
        return new OkHttpNetworkFetcherException(numValueOf, responseNetworkResponse2 != null ? responseNetworkResponse2.headers() : null);
    }
}
