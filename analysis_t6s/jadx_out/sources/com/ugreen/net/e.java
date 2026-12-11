package com.ugreen.net;

import kotlin.jvm.internal.h;
import okhttp3.Interceptor;
import okhttp3.Response;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class e implements Interceptor {
    @Override // okhttp3.Interceptor
    public final Response intercept(Interceptor.Chain chain) {
        h.g(chain, "chain");
        return chain.proceed(chain.request().newBuilder().addHeader("Accept-Encoding", "identity").build());
    }
}
