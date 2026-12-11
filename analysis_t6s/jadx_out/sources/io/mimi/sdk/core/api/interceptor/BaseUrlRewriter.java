package io.mimi.sdk.core.api.interceptor;

import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.s;
import kotlin.jvm.internal.h;
import okhttp3.HttpUrl;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\n\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\b\u001a\u00020\u0007*\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\r\u001a\u00020\u000b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n*\b\u0012\u0004\u0012\u00020\u000b0\nH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001d\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0004¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lio/mimi/sdk/core/api/interceptor/BaseUrlRewriter;", "", "<init>", "()V", "Lokhttp3/HttpUrl;", "Lokhttp3/HttpUrl$Builder;", "builder", "Lkotlin/m;", "removeAllPathSegments", "(Lokhttp3/HttpUrl;Lokhttp3/HttpUrl$Builder;)V", "", "", "pathSegments", "combinePathSegmentsAsString", "(Ljava/util/List;)Ljava/lang/String;", "removeTrailingSlash", "(Ljava/util/List;)Ljava/util/List;", "original", "baseUrl", "rewrite", "(Lokhttp3/HttpUrl;Lokhttp3/HttpUrl;)Lokhttp3/HttpUrl;", "libcore_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class BaseUrlRewriter {
    private final String combinePathSegmentsAsString(List<String> pathSegments) {
        return s.I0(pathSegments, "/", null, null, null, 62);
    }

    private final void removeAllPathSegments(HttpUrl httpUrl, HttpUrl.Builder builder) {
        for (String str : httpUrl.pathSegments()) {
            builder.removePathSegment(0).build();
        }
    }

    private final List<String> removeTrailingSlash(List<String> list) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((String) obj).length() != 0) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public final HttpUrl rewrite(HttpUrl original, HttpUrl baseUrl) {
        h.g(original, "original");
        h.g(baseUrl, "baseUrl");
        ArrayList arrayListP0 = s.P0(original.pathSegments(), removeTrailingSlash(baseUrl.pathSegments()));
        HttpUrl.Builder builderNewBuilder = original.newBuilder();
        removeAllPathSegments(original, builderNewBuilder);
        return builderNewBuilder.scheme(baseUrl.scheme()).host(baseUrl.host()).port(baseUrl.port()).addPathSegments(combinePathSegmentsAsString(arrayListP0)).build();
    }
}
