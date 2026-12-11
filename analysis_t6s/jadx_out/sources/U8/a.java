package U8;

import java.io.IOException;
import kotlin.jvm.internal.h;
import okhttp3.Interceptor;
import okhttp3.Response;
import okhttp3.ResponseBody;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a implements Interceptor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final org.bouncycastle.jcajce.util.a f5240a;

    public a(org.bouncycastle.jcajce.util.a aVar) {
        this.f5240a = aVar;
    }

    @Override // okhttp3.Interceptor
    public final Response intercept(Interceptor.Chain chain) throws IOException {
        h.g(chain, "chain");
        Response responseProceed = chain.proceed(chain.request());
        Response.Builder builderNewBuilder = responseProceed.newBuilder();
        ResponseBody responseBodyBody = responseProceed.body();
        h.d(responseBodyBody);
        return builderNewBuilder.body(new c(responseBodyBody, this.f5240a)).build();
    }
}
