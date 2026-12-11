package okhttp3.internal;

import androidx.compose.foundation.text.o;
import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import com.startburst.sdk.common.okhttp.OkHttpUtils;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.t;
import kotlin.jvm.internal.h;
import kotlin.jvm.internal.n;
import kotlin.reflect.InterfaceC1944d;
import kotlin.text.x;
import okhttp3.CacheControl;
import okhttp3.Headers;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.internal.http.HttpMethod;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a\u001b\u0010\u0003\u001a\u0004\u0018\u00010\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u001f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0011\u0010\t\u001a\u00020\b*\u00020\u0000¢\u0006\u0004\b\t\u0010\n\u001a\u0011\u0010\f\u001a\u00020\u000b*\u00020\u0000¢\u0006\u0004\b\f\u0010\r\u001a\u0017\u0010\u000f\u001a\u00020\u00012\u0006\u0010\u000e\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u000f\u0010\u0010\u001a!\u0010\u0003\u001a\u00020\b*\u00020\b2\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0011\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0012\u001a!\u0010\u0013\u001a\u00020\b*\u00020\b2\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0011\u001a\u00020\u0001¢\u0006\u0004\b\u0013\u0010\u0012\u001a\u0019\u0010\u0014\u001a\u00020\b*\u00020\b2\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u0019\u0010\u0006\u001a\u00020\b*\u00020\b2\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0006\u0010\u0018\u001a\u0019\u0010\f\u001a\u00020\b*\u00020\b2\u0006\u0010\u0019\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\u001a\u001a\u0011\u0010\u001b\u001a\u00020\b*\u00020\b¢\u0006\u0004\b\u001b\u0010\u001c\u001a\u0011\u0010\u001d\u001a\u00020\b*\u00020\b¢\u0006\u0004\b\u001d\u0010\u001c\u001a\u0019\u0010 \u001a\u00020\b*\u00020\b2\u0006\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b \u0010!\u001a\u001b\u0010\"\u001a\u00020\b*\u00020\b2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e¢\u0006\u0004\b\"\u0010!\u001a\u0019\u0010#\u001a\u00020\b*\u00020\b2\u0006\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b#\u0010!\u001a\u0019\u0010$\u001a\u00020\b*\u00020\b2\u0006\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b$\u0010!\u001a#\u0010&\u001a\u00020\b*\u00020\b2\u0006\u0010%\u001a\u00020\u00012\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e¢\u0006\u0004\b&\u0010'\u001a3\u0010-\u001a\u00020\b\"\b\b\u0000\u0010)*\u00020(*\u00020\b2\f\u0010+\u001a\b\u0012\u0004\u0012\u00028\u00000*2\b\u0010,\u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\b-\u0010.\u001a\u0011\u0010/\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b/\u00100¨\u00061"}, d2 = {"Lokhttp3/Request;", "", "name", "commonHeader", "(Lokhttp3/Request;Ljava/lang/String;)Ljava/lang/String;", "", "commonHeaders", "(Lokhttp3/Request;Ljava/lang/String;)Ljava/util/List;", "Lokhttp3/Request$Builder;", "commonNewBuilder", "(Lokhttp3/Request;)Lokhttp3/Request$Builder;", "Lokhttp3/CacheControl;", "commonCacheControl", "(Lokhttp3/Request;)Lokhttp3/CacheControl;", "url", "canonicalUrl", "(Ljava/lang/String;)Ljava/lang/String;", TmpConstant.PROPERTY_VALUE, "(Lokhttp3/Request$Builder;Ljava/lang/String;Ljava/lang/String;)Lokhttp3/Request$Builder;", "commonAddHeader", "commonRemoveHeader", "(Lokhttp3/Request$Builder;Ljava/lang/String;)Lokhttp3/Request$Builder;", "Lokhttp3/Headers;", "headers", "(Lokhttp3/Request$Builder;Lokhttp3/Headers;)Lokhttp3/Request$Builder;", "cacheControl", "(Lokhttp3/Request$Builder;Lokhttp3/CacheControl;)Lokhttp3/Request$Builder;", "commonGet", "(Lokhttp3/Request$Builder;)Lokhttp3/Request$Builder;", "commonHead", "Lokhttp3/RequestBody;", "body", "commonPost", "(Lokhttp3/Request$Builder;Lokhttp3/RequestBody;)Lokhttp3/Request$Builder;", "commonDelete", "commonPut", "commonPatch", "method", "commonMethod", "(Lokhttp3/Request$Builder;Ljava/lang/String;Lokhttp3/RequestBody;)Lokhttp3/Request$Builder;", "", "T", "Lkotlin/reflect/d;", "type", "tag", "commonTag", "(Lokhttp3/Request$Builder;Lkotlin/reflect/d;Ljava/lang/Object;)Lokhttp3/Request$Builder;", "commonToString", "(Lokhttp3/Request;)Ljava/lang/String;", "okhttp"}, k = 2, mv = {1, 9, 0}, xi = 48)
public final class _RequestCommonKt {
    public static final String canonicalUrl(String url) {
        h.g(url, "url");
        if (x.v0(url, "ws:", true)) {
            String strSubstring = url.substring(3);
            h.f(strSubstring, "substring(...)");
            return "http:".concat(strSubstring);
        }
        if (!x.v0(url, "wss:", true)) {
            return url;
        }
        String strSubstring2 = url.substring(4);
        h.f(strSubstring2, "substring(...)");
        return "https:".concat(strSubstring2);
    }

    public static final Request.Builder commonAddHeader(Request.Builder builder, String name, String value) {
        h.g(builder, "<this>");
        h.g(name, "name");
        h.g(value, "value");
        builder.getHeaders().add(name, value);
        return builder;
    }

    public static final CacheControl commonCacheControl(Request request) {
        h.g(request, "<this>");
        CacheControl lazyCacheControl = request.getLazyCacheControl();
        if (lazyCacheControl != null) {
            return lazyCacheControl;
        }
        CacheControl cacheControl = CacheControl.INSTANCE.parse(request.headers());
        request.setLazyCacheControl$okhttp(cacheControl);
        return cacheControl;
    }

    public static final Request.Builder commonDelete(Request.Builder builder, RequestBody requestBody) {
        h.g(builder, "<this>");
        return builder.method(OkHttpUtils.METHOD.DELETE, requestBody);
    }

    public static final Request.Builder commonGet(Request.Builder builder) {
        h.g(builder, "<this>");
        return builder.method("GET", null);
    }

    public static final Request.Builder commonHead(Request.Builder builder) {
        h.g(builder, "<this>");
        return builder.method(OkHttpUtils.METHOD.HEAD, null);
    }

    public static final String commonHeader(Request request, String name) {
        h.g(request, "<this>");
        h.g(name, "name");
        return request.headers().get(name);
    }

    public static final List<String> commonHeaders(Request request, String name) {
        h.g(request, "<this>");
        h.g(name, "name");
        return request.headers().values(name);
    }

    public static final Request.Builder commonMethod(Request.Builder builder, String method, RequestBody requestBody) {
        h.g(builder, "<this>");
        h.g(method, "method");
        if (method.length() <= 0) {
            throw new IllegalArgumentException("method.isEmpty() == true");
        }
        if (requestBody == null) {
            if (HttpMethod.requiresRequestBody(method)) {
                throw new IllegalArgumentException(o.C("method ", method, " must have a request body.").toString());
            }
        } else if (!HttpMethod.permitsRequestBody(method)) {
            throw new IllegalArgumentException(o.C("method ", method, " must not have a request body.").toString());
        }
        builder.setMethod$okhttp(method);
        builder.setBody$okhttp(requestBody);
        return builder;
    }

    public static final Request.Builder commonNewBuilder(Request request) {
        h.g(request, "<this>");
        return new Request.Builder(request);
    }

    public static final Request.Builder commonPatch(Request.Builder builder, RequestBody body) {
        h.g(builder, "<this>");
        h.g(body, "body");
        return builder.method(OkHttpUtils.METHOD.PATCH, body);
    }

    public static final Request.Builder commonPost(Request.Builder builder, RequestBody body) {
        h.g(builder, "<this>");
        h.g(body, "body");
        return builder.method("POST", body);
    }

    public static final Request.Builder commonPut(Request.Builder builder, RequestBody body) {
        h.g(builder, "<this>");
        h.g(body, "body");
        return builder.method(OkHttpUtils.METHOD.PUT, body);
    }

    public static final Request.Builder commonRemoveHeader(Request.Builder builder, String name) {
        h.g(builder, "<this>");
        h.g(name, "name");
        builder.getHeaders().removeAll(name);
        return builder;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final <T> Request.Builder commonTag(Request.Builder builder, InterfaceC1944d type, T t3) {
        Map<InterfaceC1944d, ? extends Object> mapC;
        h.g(builder, "<this>");
        h.g(type, "type");
        if (t3 == 0) {
            if (!builder.getTags$okhttp().isEmpty()) {
                Map<InterfaceC1944d, Object> tags$okhttp = builder.getTags$okhttp();
                h.e(tags$okhttp, "null cannot be cast to non-null type kotlin.collections.MutableMap<kotlin.reflect.KClass<*>, kotlin.Any>");
                n.c(tags$okhttp).remove(type);
            }
            return builder;
        }
        if (builder.getTags$okhttp().isEmpty()) {
            mapC = new LinkedHashMap<>();
            builder.setTags$okhttp(mapC);
        } else {
            Map<InterfaceC1944d, Object> tags$okhttp2 = builder.getTags$okhttp();
            h.e(tags$okhttp2, "null cannot be cast to non-null type kotlin.collections.MutableMap<kotlin.reflect.KClass<*>, kotlin.Any>");
            mapC = n.c(tags$okhttp2);
        }
        mapC.put(type, t3);
        return builder;
    }

    public static final String commonToString(Request request) {
        h.g(request, "<this>");
        StringBuilder sb2 = new StringBuilder("Request{method=");
        sb2.append(request.method());
        sb2.append(", url=");
        sb2.append(request.url());
        if (request.headers().size() != 0) {
            sb2.append(", headers=[");
            int i3 = 0;
            for (Pair<? extends String, ? extends String> pair : request.headers()) {
                int i10 = i3 + 1;
                if (i3 < 0) {
                    t.g0();
                    throw null;
                }
                Pair<? extends String, ? extends String> pair2 = pair;
                String strComponent1 = pair2.component1();
                String strComponent2 = pair2.component2();
                if (i3 > 0) {
                    sb2.append(", ");
                }
                sb2.append(strComponent1);
                sb2.append(':');
                if (_UtilCommonKt.isSensitiveHeader(strComponent1)) {
                    strComponent2 = "██";
                }
                sb2.append(strComponent2);
                i3 = i10;
            }
            sb2.append(']');
        }
        if (!request.getTags$okhttp().isEmpty()) {
            sb2.append(", tags=");
            sb2.append(request.getTags$okhttp());
        }
        sb2.append('}');
        String string = sb2.toString();
        h.f(string, "toString(...)");
        return string;
    }

    public static final Request.Builder commonHeader(Request.Builder builder, String name, String value) {
        h.g(builder, "<this>");
        h.g(name, "name");
        h.g(value, "value");
        builder.getHeaders().set(name, value);
        return builder;
    }

    public static final Request.Builder commonHeaders(Request.Builder builder, Headers headers) {
        h.g(builder, "<this>");
        h.g(headers, "headers");
        builder.setHeaders$okhttp(headers.newBuilder());
        return builder;
    }

    public static final Request.Builder commonCacheControl(Request.Builder builder, CacheControl cacheControl) {
        h.g(builder, "<this>");
        h.g(cacheControl, "cacheControl");
        String string = cacheControl.toString();
        return string.length() == 0 ? builder.removeHeader("Cache-Control") : builder.header("Cache-Control", string);
    }
}
