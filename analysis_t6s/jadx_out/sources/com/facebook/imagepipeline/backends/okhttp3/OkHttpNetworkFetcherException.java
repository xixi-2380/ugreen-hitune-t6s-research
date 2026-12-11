package com.facebook.imagepipeline.backends.okhttp3;

import R2.e;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import okhttp3.Headers;
import okhttp3.Response;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u0000 \u000f2\u00060\u0001j\u0002`\u0002:\u0001\u0010B\u001f\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\f\u001a\u0004\b\r\u0010\u000e¨\u0006\u0011"}, d2 = {"Lcom/facebook/imagepipeline/backends/okhttp3/OkHttpNetworkFetcherException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "", "responseCode", "Lokhttp3/Headers;", "responseHeaders", "<init>", "(Ljava/lang/Integer;Lokhttp3/Headers;)V", "Ljava/lang/Integer;", "getResponseCode", "()Ljava/lang/Integer;", "Lokhttp3/Headers;", "getResponseHeaders", "()Lokhttp3/Headers;", "Companion", "R2/e", "imagepipeline-okhttp3_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class OkHttpNetworkFetcherException extends Exception {
    public static final e Companion = new e();
    private final Integer responseCode;
    private final Headers responseHeaders;

    /* JADX WARN: Multi-variable type inference failed */
    public OkHttpNetworkFetcherException() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public static final OkHttpNetworkFetcherException fromResponse(Response response) {
        Companion.getClass();
        return e.a(response);
    }

    public final Integer getResponseCode() {
        return this.responseCode;
    }

    public final Headers getResponseHeaders() {
        return this.responseHeaders;
    }

    public /* synthetic */ OkHttpNetworkFetcherException(Integer num, Headers headers, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? null : num, (i3 & 2) != 0 ? null : headers);
    }

    public OkHttpNetworkFetcherException(Integer num, Headers headers) {
        this.responseCode = num;
        this.responseHeaders = headers;
    }
}
