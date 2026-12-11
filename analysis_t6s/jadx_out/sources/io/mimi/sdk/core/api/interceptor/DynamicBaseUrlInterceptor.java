package io.mimi.sdk.core.api.interceptor;

import Qa.b;
import Xa.a;
import kotlin.Metadata;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.h;
import kotlin.jvm.internal.k;
import kotlin.reflect.y;
import okhttp3.HttpUrl;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;
import p031c5.e;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\rR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u000eR\u001b\u0010\u0014\u001a\u00020\u000f8BX\u0082\u0084\u0002¢\u0006\f\u001a\u0004\b\u0010\u0010\u0011*\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, d2 = {"Lio/mimi/sdk/core/api/interceptor/DynamicBaseUrlInterceptor;", "Lokhttp3/Interceptor;", "Lio/mimi/sdk/core/api/interceptor/BaseUrlRewriter;", "rewriter", "LXa/a;", "apiBaseUrlRepository", "<init>", "(Lio/mimi/sdk/core/api/interceptor/BaseUrlRewriter;LXa/a;)V", "Lokhttp3/Interceptor$Chain;", "chain", "Lokhttp3/Response;", "intercept", "(Lokhttp3/Interceptor$Chain;)Lokhttp3/Response;", "Lio/mimi/sdk/core/api/interceptor/BaseUrlRewriter;", "LXa/a;", "LQa/b;", "getLog", "()LQa/b;", "getLog$delegate", "(Lio/mimi/sdk/core/api/interceptor/DynamicBaseUrlInterceptor;)Ljava/lang/Object;", "log", "libcore_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class DynamicBaseUrlInterceptor implements Interceptor {
    static final /* synthetic */ y[] $$delegatedProperties = {k.f33897a.h(new PropertyReference1Impl(DynamicBaseUrlInterceptor.class, "log", "getLog()Lio/mimi/sdk/common/logging/MimiLog;", 0))};
    private final a apiBaseUrlRepository;
    private final BaseUrlRewriter rewriter;

    public DynamicBaseUrlInterceptor(BaseUrlRewriter rewriter, a apiBaseUrlRepository) {
        h.g(rewriter, "rewriter");
        h.g(apiBaseUrlRepository, "apiBaseUrlRepository");
        this.rewriter = rewriter;
        this.apiBaseUrlRepository = apiBaseUrlRepository;
        e eVar = b.f4319b;
    }

    private final b getLog() {
        e eVar = b.f4319b;
        return e.y(this, $$delegatedProperties[0]);
    }

    @Override // okhttp3.Interceptor
    public Response intercept(Interceptor.Chain chain) {
        HttpUrl httpUrlA;
        h.g(chain, "chain");
        b.d("DynamicBaseUrlInterceptor.intercept: request = " + chain.request(), getLog());
        synchronized (this) {
            httpUrlA = ((Xa.b) this.apiBaseUrlRepository).a();
        }
        Request request = chain.request();
        Request requestBuild = request.newBuilder().url(this.rewriter.rewrite(request.url(), httpUrlA)).build();
        b.d("DynamicBaseUrlInterceptor.intercept: rewrittenRequest = " + requestBuild, getLog());
        return chain.proceed(requestBuild);
    }
}
