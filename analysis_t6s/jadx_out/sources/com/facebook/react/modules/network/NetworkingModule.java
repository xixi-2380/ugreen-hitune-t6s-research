package com.facebook.react.modules.network;

import android.content.Context;
import android.net.Uri;
import android.util.Base64;
import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import com.aliyun.alink.linksdk.tools.ut.AUserTrack;
import com.facebook.fbreact.specs.NativeNetworkingAndroidSpec;
import com.facebook.react.bridge.Callback;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.common.network.OkHttpCallUtil;
import com.facebook.react.module.annotations.ReactModule;
import com.quick.qt.analytics.pro.j;
import com.startburst.sdk.common.okhttp.OkHttpUtils;
import io.netty.handler.codec.http.HttpHeaders;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.h;
import kotlin.text.c;
import kotlin.text.x;
import okhttp3.Call;
import okhttp3.CookieJar;
import okhttp3.Headers;
import okhttp3.Interceptor;
import okhttp3.JavaNetCookieJar;
import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.OkHttpClient;
import okhttp3.Protocol;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okio.ByteString;
import okio.DeprecatedUpgrade;
import okio.GzipSource;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
@ReactModule(name = "Networking")
@Metadata(d1 = {"\u0000²\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010#\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\f\b\u0007\u0018\u0000 q2\u00020\u0001:\u0005rstuqB1\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b¢\u0006\u0004\b\u000b\u0010\fB#\b\u0010\u0012\u0006\u0010\r\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\u000eB\u0011\b\u0016\u0012\u0006\u0010\r\u001a\u00020\u0002¢\u0006\u0004\b\u000b\u0010\u000fB!\b\u0016\u0012\u0006\u0010\r\u001a\u00020\u0002\u0012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b¢\u0006\u0004\b\u000b\u0010\u0010B\u001b\b\u0016\u0012\u0006\u0010\r\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u000b\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0015\u0010\u0014J\u0017\u0010\u001a\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\u0016H\u0000¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001e\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\u001bH\u0000¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\"\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\u001fH\u0000¢\u0006\u0004\b \u0010!J\u0017\u0010$\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\u0016H\u0000¢\u0006\u0004\b#\u0010\u0019J\u0017\u0010&\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\u001bH\u0000¢\u0006\u0004\b%\u0010\u001dJ\u0017\u0010(\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\u001fH\u0000¢\u0006\u0004\b'\u0010!J[\u00106\u001a\u00020\u00122\u0006\u0010)\u001a\u00020\u00042\u0006\u0010*\u001a\u00020\u00042\u0006\u0010,\u001a\u00020+2\b\u0010.\u001a\u0004\u0018\u00010-2\b\u00100\u001a\u0004\u0018\u00010/2\u0006\u00101\u001a\u00020\u00042\u0006\u00103\u001a\u0002022\u0006\u00104\u001a\u00020+2\u0006\u00105\u001a\u000202H\u0016¢\u0006\u0004\b6\u00107J[\u0010;\u001a\u00020\u00122\u0006\u0010)\u001a\u00020\u00042\b\u0010*\u001a\u0004\u0018\u00010\u00042\u0006\u00109\u001a\u0002082\b\u0010.\u001a\u0004\u0018\u00010-2\b\u00100\u001a\u0004\u0018\u00010/2\u0006\u00101\u001a\u00020\u00042\u0006\u00103\u001a\u0002022\u0006\u0010:\u001a\u0002082\u0006\u00105\u001a\u000202¢\u0006\u0004\b;\u0010<J\u0017\u0010=\u001a\u00020\u00122\u0006\u0010,\u001a\u00020+H\u0016¢\u0006\u0004\b=\u0010>J\u0017\u0010A\u001a\u00020\u00122\u0006\u0010@\u001a\u00020?H\u0017¢\u0006\u0004\bA\u0010BJ\u0019\u0010D\u001a\u00020\u00122\b\u0010C\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\bD\u0010EJ\u0017\u0010G\u001a\u00020\u00122\u0006\u0010F\u001a\u00020+H\u0016¢\u0006\u0004\bG\u0010>J#\u0010J\u001a\u0004\u0018\u00010H2\b\u0010I\u001a\u0004\u0018\u00010H2\u0006\u00109\u001a\u000208H\u0002¢\u0006\u0004\bJ\u0010KJ\u001f\u0010N\u001a\u00020\u00122\u0006\u00109\u001a\u0002082\u0006\u0010M\u001a\u00020LH\u0002¢\u0006\u0004\bN\u0010OJ\u0017\u0010P\u001a\u00020\u00122\u0006\u00109\u001a\u000208H\u0002¢\u0006\u0004\bP\u0010QJ\u0017\u0010R\u001a\u00020\u00122\u0006\u00109\u001a\u000208H\u0002¢\u0006\u0004\bR\u0010QJ\u000f\u0010S\u001a\u00020\u0012H\u0002¢\u0006\u0004\bS\u0010\u0014J\u0017\u0010T\u001a\u00020\u00122\u0006\u00109\u001a\u000208H\u0002¢\u0006\u0004\bT\u0010QJ)\u0010X\u001a\u0004\u0018\u00010W2\u0006\u0010U\u001a\u00020-2\u0006\u0010V\u001a\u00020\u00042\u0006\u00109\u001a\u000208H\u0002¢\u0006\u0004\bX\u0010YJ%\u0010]\u001a\u0004\u0018\u00010\\2\b\u0010Z\u001a\u0004\u0018\u00010-2\b\u0010[\u001a\u0004\u0018\u00010/H\u0002¢\u0006\u0004\b]\u0010^R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010_R\u0014\u0010a\u001a\u00020`8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\ba\u0010bR\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010cR\u0018\u0010e\u001a\u0004\u0018\u00010d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\be\u0010fR\u001a\u0010h\u001a\b\u0012\u0004\u0012\u0002080g8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bh\u0010iR\u001a\u0010k\u001a\b\u0012\u0004\u0012\u00020\u001b0j8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bk\u0010lR\u001a\u0010m\u001a\b\u0012\u0004\u0012\u00020\u00160j8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bm\u0010lR\u001a\u0010n\u001a\b\u0012\u0004\u0012\u00020\u001f0j8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bn\u0010lR\u0016\u0010o\u001a\u0002028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bo\u0010p¨\u0006v"}, d2 = {"Lcom/facebook/react/modules/network/NetworkingModule;", "Lcom/facebook/fbreact/specs/NativeNetworkingAndroidSpec;", "Lcom/facebook/react/bridge/ReactApplicationContext;", "reactContext", "", "defaultUserAgent", "Lokhttp3/OkHttpClient;", "client", "", "Lcom/facebook/react/modules/network/NetworkInterceptorCreator;", "networkInterceptorCreators", "<init>", "(Lcom/facebook/react/bridge/ReactApplicationContext;Ljava/lang/String;Lokhttp3/OkHttpClient;Ljava/util/List;)V", j.al, "(Lcom/facebook/react/bridge/ReactApplicationContext;Ljava/lang/String;Lokhttp3/OkHttpClient;)V", "(Lcom/facebook/react/bridge/ReactApplicationContext;)V", "(Lcom/facebook/react/bridge/ReactApplicationContext;Ljava/util/List;)V", "(Lcom/facebook/react/bridge/ReactApplicationContext;Ljava/lang/String;)V", "Lkotlin/m;", "initialize", "()V", "invalidate", "Lcom/facebook/react/modules/network/NetworkingModule$UriHandler;", "handler", "addUriHandler$ReactAndroid_release", "(Lcom/facebook/react/modules/network/NetworkingModule$UriHandler;)V", "addUriHandler", "Lcom/facebook/react/modules/network/NetworkingModule$RequestBodyHandler;", "addRequestBodyHandler$ReactAndroid_release", "(Lcom/facebook/react/modules/network/NetworkingModule$RequestBodyHandler;)V", "addRequestBodyHandler", "Lcom/facebook/react/modules/network/NetworkingModule$ResponseHandler;", "addResponseHandler$ReactAndroid_release", "(Lcom/facebook/react/modules/network/NetworkingModule$ResponseHandler;)V", "addResponseHandler", "removeUriHandler$ReactAndroid_release", "removeUriHandler", "removeRequestBodyHandler$ReactAndroid_release", "removeRequestBodyHandler", "removeResponseHandler$ReactAndroid_release", "removeResponseHandler", "method", "url", "", "requestIdAsDouble", "Lcom/facebook/react/bridge/ReadableArray;", "headers", "Lcom/facebook/react/bridge/ReadableMap;", "data", "responseType", "", "useIncrementalUpdates", "timeoutAsDouble", "withCredentials", "sendRequest", "(Ljava/lang/String;Ljava/lang/String;DLcom/facebook/react/bridge/ReadableArray;Lcom/facebook/react/bridge/ReadableMap;Ljava/lang/String;ZDZ)V", "", "requestId", "timeout", "sendRequestInternal", "(Ljava/lang/String;Ljava/lang/String;ILcom/facebook/react/bridge/ReadableArray;Lcom/facebook/react/bridge/ReadableMap;Ljava/lang/String;ZIZ)V", "abortRequest", "(D)V", "Lcom/facebook/react/bridge/Callback;", "callback", "clearCookies", "(Lcom/facebook/react/bridge/Callback;)V", AUserTrack.UTKEY_EVENT_NAME, "addListener", "(Ljava/lang/String;)V", "count", "removeListeners", "Lokhttp3/RequestBody;", "requestBody", "wrapRequestBodyWithProgressEmitter", "(Lokhttp3/RequestBody;I)Lokhttp3/RequestBody;", "Lokhttp3/ResponseBody;", "responseBody", "readWithProgress", "(ILokhttp3/ResponseBody;)V", "addRequest", "(I)V", "removeRequest", "cancelAllRequests", "cancelRequest", "body", "contentType", "Lokhttp3/MultipartBody$Builder;", "constructMultipartBody", "(Lcom/facebook/react/bridge/ReadableArray;Ljava/lang/String;I)Lokhttp3/MultipartBody$Builder;", "headersArray", "requestData", "Lokhttp3/Headers;", "extractHeaders", "(Lcom/facebook/react/bridge/ReadableArray;Lcom/facebook/react/bridge/ReadableMap;)Lokhttp3/Headers;", "Lokhttp3/OkHttpClient;", "Lcom/facebook/react/modules/network/ForwardingCookieHandler;", "cookieHandler", "Lcom/facebook/react/modules/network/ForwardingCookieHandler;", "Ljava/lang/String;", "Lcom/facebook/react/modules/network/CookieJarContainer;", "cookieJarContainer", "Lcom/facebook/react/modules/network/CookieJarContainer;", "", "requestIds", "Ljava/util/Set;", "", "requestBodyHandlers", "Ljava/util/List;", "uriHandlers", "responseHandlers", "shuttingDown", "Z", "Companion", "UriHandler", "RequestBodyHandler", "ResponseHandler", "CustomClientBuilder", "ReactAndroid_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class NetworkingModule extends NativeNetworkingAndroidSpec {
    private static final int CHUNK_TIMEOUT_NS = 100000000;
    private static final String CONTENT_ENCODING_HEADER_NAME = "content-encoding";
    private static final String CONTENT_TYPE_HEADER_NAME = "content-type";

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final int MAX_CHUNK_SIZE_BETWEEN_FLUSHES = 8192;
    public static final String NAME = "Networking";
    private static final String REQUEST_BODY_KEY_BASE64 = "base64";
    private static final String REQUEST_BODY_KEY_FORMDATA = "formData";
    private static final String REQUEST_BODY_KEY_STRING = "string";
    private static final String REQUEST_BODY_KEY_URI = "uri";
    private static final String TAG = "Networking";
    private static final String USER_AGENT_HEADER_NAME = "user-agent";
    private static com.facebook.react.modules.network.CustomClientBuilder customClientBuilder;
    private final OkHttpClient client;
    private final ForwardingCookieHandler cookieHandler;
    private CookieJarContainer cookieJarContainer;
    private final String defaultUserAgent;
    private final List<RequestBodyHandler> requestBodyHandlers;
    private final Set<Integer> requestIds;
    private final List<ResponseHandler> responseHandlers;
    private boolean shuttingDown;
    private final List<UriHandler> uriHandlers;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\tH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0011\u001a\u00020\u00062\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0007¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0014\u001a\u00020\u00138\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0016\u001a\u00020\u00138\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0016\u0010\u0015R\u0014\u0010\u0017\u001a\u00020\u00138\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0017\u0010\u0015R\u0014\u0010\u0018\u001a\u00020\u00138\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0018\u0010\u0015R\u0014\u0010\u0019\u001a\u00020\u00138\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0019\u0010\u0015R\u0014\u0010\u001a\u001a\u00020\u00138\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001a\u0010\u0015R\u0014\u0010\u001b\u001a\u00020\u00138\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001b\u0010\u0015R\u0014\u0010\u001c\u001a\u00020\u00138\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001c\u0010\u0015R\u0014\u0010\u001d\u001a\u00020\u00138\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001d\u0010\u0015R\u0014\u0010\u001f\u001a\u00020\u001e8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0014\u0010!\u001a\u00020\u001e8\u0002X\u0082T¢\u0006\u0006\n\u0004\b!\u0010 R\u0018\u0010\"\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#¨\u0006$"}, d2 = {"Lcom/facebook/react/modules/network/NetworkingModule$Companion;", "", "<init>", "()V", "Lokhttp3/OkHttpClient$Builder;", "builder", "Lkotlin/m;", "applyCustomBuilder", "(Lokhttp3/OkHttpClient$Builder;)V", "", "now", "last", "", "shouldDispatch", "(JJ)Z", "Lcom/facebook/react/modules/network/CustomClientBuilder;", "ccb", "setCustomClientBuilder", "(Lcom/facebook/react/modules/network/CustomClientBuilder;)V", "", "NAME", "Ljava/lang/String;", "TAG", "CONTENT_ENCODING_HEADER_NAME", "CONTENT_TYPE_HEADER_NAME", "REQUEST_BODY_KEY_STRING", "REQUEST_BODY_KEY_URI", "REQUEST_BODY_KEY_FORMDATA", "REQUEST_BODY_KEY_BASE64", "USER_AGENT_HEADER_NAME", "", "CHUNK_TIMEOUT_NS", "I", "MAX_CHUNK_SIZE_BETWEEN_FLUSHES", "customClientBuilder", "Lcom/facebook/react/modules/network/CustomClientBuilder;", "ReactAndroid_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void applyCustomBuilder(OkHttpClient.Builder builder) {
            com.facebook.react.modules.network.CustomClientBuilder customClientBuilder = NetworkingModule.customClientBuilder;
            if (customClientBuilder != null) {
                customClientBuilder.apply(builder);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean shouldDispatch(long now, long last) {
            return last + ((long) NetworkingModule.CHUNK_TIMEOUT_NS) < now;
        }

        public final void setCustomClientBuilder(com.facebook.react.modules.network.CustomClientBuilder ccb) {
            NetworkingModule.customClientBuilder = ccb;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0002À\u0006\u0001"}, d2 = {"Lcom/facebook/react/modules/network/NetworkingModule$CustomClientBuilder;", "Lcom/facebook/react/modules/network/CustomClientBuilder;", "ReactAndroid_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface CustomClientBuilder extends com.facebook.react.modules.network.CustomClientBuilder {
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b`\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\tH&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\nÀ\u0006\u0001"}, d2 = {"Lcom/facebook/react/modules/network/NetworkingModule$RequestBodyHandler;", "", "supports", "", "map", "Lcom/facebook/react/bridge/ReadableMap;", "toRequestBody", "Lokhttp3/RequestBody;", "contentType", "", "ReactAndroid_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface RequestBodyHandler {
        boolean supports(ReadableMap map);

        RequestBody toRequestBody(ReadableMap map, String contentType);
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\b`\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\nÀ\u0006\u0001"}, d2 = {"Lcom/facebook/react/modules/network/NetworkingModule$ResponseHandler;", "", "supports", "", "responseType", "", "toResponseData", "Lcom/facebook/react/bridge/WritableMap;", "data", "", "ReactAndroid_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface ResponseHandler {
        boolean supports(String responseType);

        WritableMap toResponseData(byte[] data) throws IOException;
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0000\b`\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&J\u001c\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t2\u0006\u0010\u0004\u001a\u00020\u0005H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\fÀ\u0006\u0001"}, d2 = {"Lcom/facebook/react/modules/network/NetworkingModule$UriHandler;", "", "supports", "", NetworkingModule.REQUEST_BODY_KEY_URI, "Landroid/net/Uri;", "responseType", "", "fetch", "Lkotlin/Pair;", "Lcom/facebook/react/bridge/WritableMap;", "", "ReactAndroid_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface UriHandler {
        Pair<WritableMap, byte[]> fetch(Uri uri) throws IOException;

        boolean supports(Uri uri, String responseType);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NetworkingModule(ReactApplicationContext reactContext, String str, OkHttpClient client, List<? extends NetworkInterceptorCreator> list) {
        super(reactContext);
        h.g(reactContext, "reactContext");
        h.g(client, "client");
        this.cookieHandler = new ForwardingCookieHandler();
        this.requestIds = new HashSet();
        this.requestBodyHandlers = new ArrayList();
        this.uriHandlers = new ArrayList();
        this.responseHandlers = new ArrayList();
        if (list != null) {
            OkHttpClient.Builder builderNewBuilder = client.newBuilder();
            Iterator<? extends NetworkInterceptorCreator> it = list.iterator();
            while (it.hasNext()) {
                builderNewBuilder.addNetworkInterceptor(it.next().create());
            }
            client = builderNewBuilder.build();
        }
        this.client = client;
        CookieJar cookieJar = client.getCookieJar();
        this.cookieJarContainer = cookieJar instanceof CookieJarContainer ? (CookieJarContainer) cookieJar : null;
        this.defaultUserAgent = str;
    }

    private final synchronized void addRequest(int requestId) {
        this.requestIds.add(Integer.valueOf(requestId));
    }

    private final synchronized void cancelAllRequests() {
        try {
            Iterator<Integer> it = this.requestIds.iterator();
            while (it.hasNext()) {
                cancelRequest(it.next().intValue());
            }
            this.requestIds.clear();
        } catch (Throwable th) {
            throw th;
        }
    }

    private final void cancelRequest(int requestId) {
        OkHttpCallUtil.cancelTag(this.client, Integer.valueOf(requestId));
    }

    private final MultipartBody.Builder constructMultipartBody(ReadableArray body, String contentType, int requestId) {
        MediaType mediaTypeM814deprecated_parse;
        ReactApplicationContext reactApplicationContextIfActiveOrWarn = getReactApplicationContextIfActiveOrWarn();
        MultipartBody.Builder builder = new MultipartBody.Builder(null, 1, null);
        MediaType mediaTypeM814deprecated_parse2 = MediaType.INSTANCE.m814deprecated_parse(contentType);
        if (mediaTypeM814deprecated_parse2 == null) {
            NetworkEventUtil.onRequestError(reactApplicationContextIfActiveOrWarn, requestId, "Invalid media type.", null);
            return null;
        }
        builder.setType(mediaTypeM814deprecated_parse2);
        int size = body.size();
        for (int i3 = 0; i3 < size; i3++) {
            ReadableMap map = body.getMap(i3);
            if (map == null) {
                NetworkEventUtil.onRequestError(reactApplicationContextIfActiveOrWarn, requestId, "Unrecognized FormData part.", null);
                return null;
            }
            Headers headersExtractHeaders = extractHeaders(map.getArray("headers"), null);
            if (headersExtractHeaders == null) {
                NetworkEventUtil.onRequestError(reactApplicationContextIfActiveOrWarn, requestId, "Missing or invalid header format for FormData part.", null);
                return null;
            }
            String str = headersExtractHeaders.get(CONTENT_TYPE_HEADER_NAME);
            if (str != null) {
                mediaTypeM814deprecated_parse = MediaType.INSTANCE.m814deprecated_parse(str);
                headersExtractHeaders = headersExtractHeaders.newBuilder().removeAll(CONTENT_TYPE_HEADER_NAME).build();
            } else {
                mediaTypeM814deprecated_parse = null;
            }
            if (map.hasKey("string") && map.getString("string") != null) {
                String string = map.getString("string");
                if (string == null) {
                    string = "";
                }
                builder.addPart(headersExtractHeaders, RequestBody.INSTANCE.create(mediaTypeM814deprecated_parse, string));
            } else if (!map.hasKey(REQUEST_BODY_KEY_URI) || map.getString(REQUEST_BODY_KEY_URI) == null) {
                NetworkEventUtil.onRequestError(reactApplicationContextIfActiveOrWarn, requestId, "Unrecognized FormData part.", null);
            } else {
                if (mediaTypeM814deprecated_parse == null) {
                    NetworkEventUtil.onRequestError(reactApplicationContextIfActiveOrWarn, requestId, "Binary FormData part needs a content-type header.", null);
                    return null;
                }
                String string2 = map.getString(REQUEST_BODY_KEY_URI);
                if (string2 == null) {
                    NetworkEventUtil.onRequestError(reactApplicationContextIfActiveOrWarn, requestId, "Body must have a valid file uri", null);
                    return null;
                }
                ReactApplicationContext reactApplicationContext = getReactApplicationContext();
                h.f(reactApplicationContext, "getReactApplicationContext(...)");
                InputStream fileInputStream = RequestBodyUtil.getFileInputStream(reactApplicationContext, string2);
                if (fileInputStream == null) {
                    NetworkEventUtil.onRequestError(reactApplicationContextIfActiveOrWarn, requestId, "Could not retrieve file for uri ".concat(string2), null);
                    return null;
                }
                builder.addPart(headersExtractHeaders, RequestBodyUtil.create(mediaTypeM814deprecated_parse, fileInputStream));
            }
        }
        return builder;
    }

    private final Headers extractHeaders(ReadableArray headersArray, ReadableMap requestData) {
        String str;
        if (headersArray == null) {
            return null;
        }
        Headers.Builder builder = new Headers.Builder();
        int size = headersArray.size();
        for (int i3 = 0; i3 < size; i3++) {
            ReadableArray array = headersArray.getArray(i3);
            if (array != null && array.size() == 2) {
                String string = array.getString(0);
                if (string != null) {
                    string = HeaderUtil.INSTANCE.stripHeaderName(string);
                }
                String string2 = array.getString(1);
                if (string != null && string2 != null) {
                    builder.addUnsafeNonAscii(string, string2);
                }
            }
            return null;
        }
        if (builder.get(USER_AGENT_HEADER_NAME) == null && (str = this.defaultUserAgent) != null) {
            builder.add(USER_AGENT_HEADER_NAME, str);
        }
        if (requestData == null || !requestData.hasKey("string")) {
            builder.removeAll(CONTENT_ENCODING_HEADER_NAME);
        }
        return builder.build();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void readWithProgress(int requestId, ResponseBody responseBody) throws IOException {
        long totalBytesRead;
        Charset charset;
        long contentLength = -1;
        try {
            h.e(responseBody, "null cannot be cast to non-null type com.facebook.react.modules.network.ProgressResponseBody");
            ProgressResponseBody progressResponseBody = (ProgressResponseBody) responseBody;
            totalBytesRead = progressResponseBody.getTotalBytesRead();
            try {
                contentLength = progressResponseBody.getContentLength();
            } catch (ClassCastException unused) {
            }
        } catch (ClassCastException unused2) {
            totalBytesRead = -1;
        }
        long j = contentLength;
        long j2 = totalBytesRead;
        if (responseBody.getMediaType() == null) {
            charset = StandardCharsets.UTF_8;
        } else {
            MediaType mediaType = responseBody.getMediaType();
            charset = mediaType != null ? mediaType.charset(StandardCharsets.UTF_8) : null;
            if (charset == null) {
                throw new IllegalStateException(("Null character set for Content-Type: " + responseBody.getMediaType()).toString());
            }
        }
        h.d(charset);
        ProgressiveStringDecoder progressiveStringDecoder = new ProgressiveStringDecoder(charset);
        InputStream inputStreamByteStream = responseBody.byteStream();
        try {
            byte[] bArr = new byte[8192];
            ReactApplicationContext reactApplicationContextIfActiveOrWarn = getReactApplicationContextIfActiveOrWarn();
            while (true) {
                int i3 = inputStreamByteStream.read(bArr);
                if (i3 == -1) {
                    inputStreamByteStream.close();
                    return;
                } else {
                    int i10 = requestId;
                    NetworkEventUtil.onIncrementalDataReceived(reactApplicationContextIfActiveOrWarn, i10, progressiveStringDecoder.decodeNext(bArr, i3), j2, j);
                    requestId = i10;
                }
            }
        } catch (Throwable th) {
            inputStreamByteStream.close();
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final synchronized void removeRequest(int requestId) {
        this.requestIds.remove(Integer.valueOf(requestId));
    }

    public static final void setCustomClientBuilder(com.facebook.react.modules.network.CustomClientBuilder customClientBuilder2) {
        INSTANCE.setCustomClientBuilder(customClientBuilder2);
    }

    private final RequestBody wrapRequestBodyWithProgressEmitter(RequestBody requestBody, final int requestId) {
        if (requestBody == null) {
            return null;
        }
        final ReactApplicationContext reactApplicationContextIfActiveOrWarn = getReactApplicationContextIfActiveOrWarn();
        return RequestBodyUtil.createProgressRequest(requestBody, new ProgressListener() { // from class: com.facebook.react.modules.network.NetworkingModule.wrapRequestBodyWithProgressEmitter.1
            private long last = System.nanoTime();

            public final long getLast() {
                return this.last;
            }

            @Override // com.facebook.react.modules.network.ProgressListener
            public void onProgress(long bytesWritten, long contentLength, boolean done) {
                long jNanoTime = System.nanoTime();
                if (done || NetworkingModule.INSTANCE.shouldDispatch(jNanoTime, this.last)) {
                    NetworkEventUtil.onDataSend(reactApplicationContextIfActiveOrWarn, requestId, bytesWritten, contentLength);
                    this.last = jNanoTime;
                }
            }

            public final void setLast(long j) {
                this.last = j;
            }
        });
    }

    @Override // com.facebook.fbreact.specs.NativeNetworkingAndroidSpec
    public void abortRequest(double requestIdAsDouble) {
        int i3 = (int) requestIdAsDouble;
        cancelRequest(i3);
        removeRequest(i3);
    }

    public final void addRequestBodyHandler$ReactAndroid_release(RequestBodyHandler handler) {
        h.g(handler, "handler");
        this.requestBodyHandlers.add(handler);
    }

    public final void addResponseHandler$ReactAndroid_release(ResponseHandler handler) {
        h.g(handler, "handler");
        this.responseHandlers.add(handler);
    }

    public final void addUriHandler$ReactAndroid_release(UriHandler handler) {
        h.g(handler, "handler");
        this.uriHandlers.add(handler);
    }

    @Override // com.facebook.fbreact.specs.NativeNetworkingAndroidSpec
    @ReactMethod
    public void clearCookies(Callback callback) {
        h.g(callback, "callback");
        this.cookieHandler.clearCookies(callback);
    }

    @Override // com.facebook.react.bridge.BaseJavaModule, com.facebook.react.bridge.NativeModule, com.facebook.react.turbomodule.core.interfaces.TurboModule
    public void initialize() {
        CookieJarContainer cookieJarContainer = this.cookieJarContainer;
        if (cookieJarContainer != null) {
            cookieJarContainer.setCookieJar(new JavaNetCookieJar(this.cookieHandler));
        }
    }

    @Override // com.facebook.react.bridge.BaseJavaModule, com.facebook.react.bridge.NativeModule, com.facebook.react.turbomodule.core.interfaces.TurboModule
    public void invalidate() {
        this.shuttingDown = true;
        cancelAllRequests();
        this.cookieHandler.destroy();
        CookieJarContainer cookieJarContainer = this.cookieJarContainer;
        if (cookieJarContainer != null) {
            cookieJarContainer.removeCookieJar();
        }
        this.requestBodyHandlers.clear();
        this.responseHandlers.clear();
        this.uriHandlers.clear();
    }

    public final void removeRequestBodyHandler$ReactAndroid_release(RequestBodyHandler handler) {
        h.g(handler, "handler");
        this.requestBodyHandlers.remove(handler);
    }

    public final void removeResponseHandler$ReactAndroid_release(ResponseHandler handler) {
        h.g(handler, "handler");
        this.responseHandlers.remove(handler);
    }

    public final void removeUriHandler$ReactAndroid_release(UriHandler handler) {
        h.g(handler, "handler");
        this.uriHandlers.remove(handler);
    }

    @Override // com.facebook.fbreact.specs.NativeNetworkingAndroidSpec
    public void sendRequest(String method, String url, double requestIdAsDouble, ReadableArray headers, ReadableMap data, String responseType, boolean useIncrementalUpdates, double timeoutAsDouble, boolean withCredentials) {
        h.g(method, "method");
        h.g(url, "url");
        h.g(responseType, "responseType");
        int i3 = (int) requestIdAsDouble;
        try {
            sendRequestInternal(method, url, i3, headers, data, responseType, useIncrementalUpdates, (int) timeoutAsDouble, withCredentials);
        } catch (Throwable th) {
            p252u2.a.g("Networking", "Failed to send url request: ".concat(url), th);
            NetworkEventUtil.onRequestError(getReactApplicationContextIfActiveOrWarn(), i3, th.getMessage(), th);
        }
    }

    /* JADX WARN: Code duplicated, block: B:122:0x0264  */
    public final void sendRequestInternal(String method, final String url, final int requestId, ReadableArray headers, ReadableMap data, final String responseType, final boolean useIncrementalUpdates, int timeout, boolean withCredentials) {
        String str;
        RequestBodyHandler next;
        RequestBody emptyBody;
        Charset charset;
        UriHandler next2;
        h.g(method, "method");
        h.g(responseType, "responseType");
        final ReactApplicationContext reactApplicationContextIfActiveOrWarn = getReactApplicationContextIfActiveOrWarn();
        try {
            Uri uri = Uri.parse(url);
            Iterator<UriHandler> it = this.uriHandlers.iterator();
            do {
                str = "";
                if (!it.hasNext()) {
                    try {
                        Request.Builder builder = new Request.Builder();
                        if (url != null) {
                            str = url;
                        }
                        Request.Builder builderUrl = builder.url(str);
                        if (requestId != 0) {
                            builderUrl.tag(Integer.valueOf(requestId));
                        }
                        OkHttpClient.Builder builderNewBuilder = this.client.newBuilder();
                        INSTANCE.applyCustomBuilder(builderNewBuilder);
                        if (!withCredentials) {
                            builderNewBuilder.cookieJar(CookieJar.NO_COOKIES);
                        }
                        if (useIncrementalUpdates) {
                            builderNewBuilder.addNetworkInterceptor(new Interceptor() { // from class: com.facebook.react.modules.network.NetworkingModule$sendRequestInternal$$inlined$-addNetworkInterceptor$1
                                @Override // okhttp3.Interceptor
                                public final Response intercept(Interceptor.Chain chain) throws IOException {
                                    h.g(chain, "chain");
                                    Response responseProceed = chain.proceed(chain.request());
                                    ResponseBody body = responseProceed.getBody();
                                    if (body == null) {
                                        throw new IllegalStateException("Required value was null.");
                                    }
                                    final String str2 = responseType;
                                    final ReactApplicationContext reactApplicationContext = reactApplicationContextIfActiveOrWarn;
                                    final int i3 = requestId;
                                    return responseProceed.newBuilder().body(new ProgressResponseBody(body, new ProgressListener() { // from class: com.facebook.react.modules.network.NetworkingModule$sendRequestInternal$1$responseBody$1
                                        private long last = System.nanoTime();

                                        public final long getLast() {
                                            return this.last;
                                        }

                                        @Override // com.facebook.react.modules.network.ProgressListener
                                        public void onProgress(long bytesWritten, long contentLength, boolean done) {
                                            long jNanoTime = System.nanoTime();
                                            if ((done || NetworkingModule.INSTANCE.shouldDispatch(jNanoTime, this.last)) && !h.b(str2, "text")) {
                                                NetworkEventUtil.onDataReceivedProgress(reactApplicationContext, i3, bytesWritten, contentLength);
                                                this.last = jNanoTime;
                                            }
                                        }

                                        public final void setLast(long j) {
                                            this.last = j;
                                        }
                                    })).build();
                                }
                            });
                        }
                        if (timeout != this.client.getCallTimeoutMillis()) {
                            builderNewBuilder.callTimeout(timeout, TimeUnit.MILLISECONDS);
                        }
                        OkHttpClient okHttpClientBuild = builderNewBuilder.build();
                        Headers headersExtractHeaders = extractHeaders(headers, data);
                        if (headersExtractHeaders == null) {
                            NetworkEventUtil.onRequestError(reactApplicationContextIfActiveOrWarn, requestId, "Unrecognized headers format", null);
                            return;
                        }
                        String str2 = headersExtractHeaders.get(CONTENT_TYPE_HEADER_NAME);
                        String str3 = headersExtractHeaders.get(CONTENT_ENCODING_HEADER_NAME);
                        builderUrl.headers(headersExtractHeaders);
                        if (data == null) {
                            next = null;
                            break;
                        }
                        Iterator<RequestBodyHandler> it2 = this.requestBodyHandlers.iterator();
                        do {
                            if (!it2.hasNext()) {
                                next = null;
                                break;
                            }
                            next = it2.next();
                        } while (!next.supports(data));
                        if (data != null) {
                            Locale locale = Locale.ROOT;
                            String lowerCase = method.toLowerCase(locale);
                            h.f(lowerCase, "toLowerCase(...)");
                            if (lowerCase.equals(TmpConstant.PROPERTY_IDENTIFIER_GET)) {
                                emptyBody = RequestBodyUtil.getEmptyBody(method);
                            } else {
                                String lowerCase2 = method.toLowerCase(locale);
                                h.f(lowerCase2, "toLowerCase(...)");
                                if (lowerCase2.equals("head")) {
                                    emptyBody = RequestBodyUtil.getEmptyBody(method);
                                } else if (next != null) {
                                    emptyBody = next.toRequestBody(data, str2);
                                } else if (data.hasKey("string")) {
                                    if (str2 == null) {
                                        NetworkEventUtil.onRequestError(reactApplicationContextIfActiveOrWarn, requestId, "Payload is set but no content-type header specified", null);
                                        return;
                                    }
                                    String string = data.getString("string");
                                    MediaType mediaTypeM814deprecated_parse = MediaType.INSTANCE.m814deprecated_parse(str2);
                                    if (RequestBodyUtil.isGzipEncoding(str3)) {
                                        emptyBody = (mediaTypeM814deprecated_parse == null || string == null) ? null : RequestBodyUtil.createGzip(mediaTypeM814deprecated_parse, string);
                                        if (emptyBody == null) {
                                            NetworkEventUtil.onRequestError(reactApplicationContextIfActiveOrWarn, requestId, "Failed to gzip request body", null);
                                            return;
                                        }
                                    } else {
                                        if (mediaTypeM814deprecated_parse == null) {
                                            charset = StandardCharsets.UTF_8;
                                        } else {
                                            charset = mediaTypeM814deprecated_parse.charset(StandardCharsets.UTF_8);
                                            if (charset == null) {
                                                throw new IllegalStateException("Required value was null.");
                                            }
                                        }
                                        if (string == null) {
                                            NetworkEventUtil.onRequestError(reactApplicationContextIfActiveOrWarn, requestId, "Received request but body was empty", null);
                                            return;
                                        }
                                        RequestBody.Companion companion = RequestBody.INSTANCE;
                                        h.d(charset);
                                        byte[] bytes = string.getBytes(charset);
                                        h.f(bytes, "getBytes(...)");
                                        emptyBody = RequestBody.Companion.create$default(companion, mediaTypeM814deprecated_parse, bytes, 0, 0, 12, (Object) null);
                                    }
                                } else if (data.hasKey("base64")) {
                                    if (str2 == null) {
                                        NetworkEventUtil.onRequestError(reactApplicationContextIfActiveOrWarn, requestId, "Payload is set but no content-type header specified", null);
                                        return;
                                    }
                                    String string2 = data.getString("base64");
                                    if (string2 == null) {
                                        throw new IllegalStateException("Required value was null.");
                                    }
                                    MediaType mediaTypeM814deprecated_parse2 = MediaType.INSTANCE.m814deprecated_parse(str2);
                                    if (mediaTypeM814deprecated_parse2 == null) {
                                        NetworkEventUtil.onRequestError(reactApplicationContextIfActiveOrWarn, requestId, "Invalid content type specified: ".concat(str2), null);
                                        return;
                                    }
                                    ByteString byteStringM904deprecated_decodeBase64 = ByteString.INSTANCE.m904deprecated_decodeBase64(string2);
                                    if (byteStringM904deprecated_decodeBase64 == null) {
                                        NetworkEventUtil.onRequestError(reactApplicationContextIfActiveOrWarn, requestId, "Request body base64 string was invalid", null);
                                        return;
                                    }
                                    emptyBody = RequestBody.INSTANCE.create(mediaTypeM814deprecated_parse2, byteStringM904deprecated_decodeBase64);
                                } else if (data.hasKey(REQUEST_BODY_KEY_URI)) {
                                    if (str2 == null) {
                                        NetworkEventUtil.onRequestError(reactApplicationContextIfActiveOrWarn, requestId, "Payload is set but no content-type header specified", null);
                                        return;
                                    }
                                    String string3 = data.getString(REQUEST_BODY_KEY_URI);
                                    if (string3 == null) {
                                        NetworkEventUtil.onRequestError(reactApplicationContextIfActiveOrWarn, requestId, "Request body URI field was set but null", null);
                                        return;
                                    }
                                    ReactApplicationContext reactApplicationContext = getReactApplicationContext();
                                    h.f(reactApplicationContext, "getReactApplicationContext(...)");
                                    InputStream fileInputStream = RequestBodyUtil.getFileInputStream(reactApplicationContext, string3);
                                    if (fileInputStream == null) {
                                        NetworkEventUtil.onRequestError(reactApplicationContextIfActiveOrWarn, requestId, "Could not retrieve file for uri ".concat(string3), null);
                                        return;
                                    }
                                    emptyBody = RequestBodyUtil.create(MediaType.INSTANCE.m814deprecated_parse(str2), fileInputStream);
                                } else if (data.hasKey(REQUEST_BODY_KEY_FORMDATA)) {
                                    if (str2 == null) {
                                        str2 = HttpHeaders.Values.MULTIPART_FORM_DATA;
                                    }
                                    ReadableArray array = data.getArray(REQUEST_BODY_KEY_FORMDATA);
                                    if (array == null) {
                                        NetworkEventUtil.onRequestError(reactApplicationContextIfActiveOrWarn, requestId, "Received request but form data was empty", null);
                                        return;
                                    }
                                    MultipartBody.Builder builderConstructMultipartBody = constructMultipartBody(array, str2, requestId);
                                    if (builderConstructMultipartBody == null) {
                                        return;
                                    } else {
                                        emptyBody = builderConstructMultipartBody.build();
                                    }
                                } else {
                                    emptyBody = RequestBodyUtil.getEmptyBody(method);
                                }
                            }
                        } else {
                            emptyBody = RequestBodyUtil.getEmptyBody(method);
                        }
                        builderUrl.method(method, wrapRequestBodyWithProgressEmitter(emptyBody, requestId));
                        addRequest(requestId);
                        Request requestBuild = builderUrl.build();
                        NetworkEventUtil.onCreateRequest(requestId, requestBuild);
                        okHttpClientBuild.newCall(requestBuild).enqueue(new okhttp3.Callback() { // from class: com.facebook.react.modules.network.NetworkingModule.sendRequestInternal.2
                            @Override // okhttp3.Callback
                            public void onFailure(Call call, IOException e10) {
                                h.g(call, "call");
                                h.g(e10, "e");
                                if (NetworkingModule.this.shuttingDown) {
                                    return;
                                }
                                NetworkingModule.this.removeRequest(requestId);
                                String message = e10.getMessage();
                                if (message == null) {
                                    message = "Error while executing request: ".concat(e10.getClass().getSimpleName());
                                }
                                NetworkEventUtil.onRequestError(reactApplicationContextIfActiveOrWarn, requestId, message, e10);
                            }

                            @Override // okhttp3.Callback
                            public void onResponse(Call call, Response response) throws IOException {
                                h.g(call, "call");
                                h.g(response, "response");
                                if (NetworkingModule.this.shuttingDown) {
                                    return;
                                }
                                NetworkingModule.this.removeRequest(requestId);
                                NetworkEventUtil.onResponseReceived(reactApplicationContextIfActiveOrWarn, requestId, url, response);
                                try {
                                    ResponseBody body = response.getBody();
                                    if (body == null) {
                                        NetworkEventUtil.onRequestError(reactApplicationContextIfActiveOrWarn, requestId, "Response body is null", null);
                                        return;
                                    }
                                    if ("gzip".equalsIgnoreCase(Response.header$default(response, "Content-Encoding", null, 2, null))) {
                                        GzipSource gzipSource = new GzipSource(body.getSource());
                                        String strHeader$default = Response.header$default(response, "Content-Type", null, 2, null);
                                        body = ResponseBody.INSTANCE.create(strHeader$default != null ? MediaType.INSTANCE.m814deprecated_parse(strHeader$default) : null, -1L, DeprecatedUpgrade.getOkio().buffer(gzipSource));
                                    }
                                    if (body == null) {
                                        throw new IllegalStateException("Required value was null.");
                                    }
                                    for (ResponseHandler responseHandler : NetworkingModule.this.responseHandlers) {
                                        if (responseHandler.supports(responseType)) {
                                            byte[] bArrBytes = body.bytes();
                                            NetworkEventUtil.onDataReceived(reactApplicationContextIfActiveOrWarn, requestId, responseHandler.toResponseData(bArrBytes), bArrBytes);
                                            NetworkEventUtil.onRequestSuccess(reactApplicationContextIfActiveOrWarn, requestId, body.getContentLength());
                                            return;
                                        }
                                    }
                                    if (useIncrementalUpdates && h.b(responseType, "text")) {
                                        NetworkingModule.this.readWithProgress(requestId, body);
                                        NetworkEventUtil.onRequestSuccess(reactApplicationContextIfActiveOrWarn, requestId, body.getContentLength());
                                        return;
                                    }
                                    String strString = "";
                                    if (h.b(responseType, "text")) {
                                        try {
                                            strString = body.string();
                                        } catch (IOException e10) {
                                            if (!x.n0(response.getRequest().getMethod(), OkHttpUtils.METHOD.HEAD, true)) {
                                                NetworkEventUtil.onRequestError(reactApplicationContextIfActiveOrWarn, requestId, e10.getMessage(), e10);
                                            }
                                        }
                                    } else if (h.b(responseType, "base64")) {
                                        strString = Base64.encodeToString(body.bytes(), 2);
                                    }
                                    NetworkEventUtil.onDataReceived(reactApplicationContextIfActiveOrWarn, requestId, strString, responseType);
                                    NetworkEventUtil.onRequestSuccess(reactApplicationContextIfActiveOrWarn, requestId, body.getContentLength());
                                } catch (IOException e11) {
                                    NetworkEventUtil.onRequestError(reactApplicationContextIfActiveOrWarn, requestId, e11.getMessage(), e11);
                                }
                            }
                        });
                        return;
                    } catch (Exception e10) {
                        NetworkEventUtil.onRequestError(reactApplicationContextIfActiveOrWarn, requestId, e10.getMessage(), e10);
                        return;
                    }
                }
                next2 = it.next();
                h.d(uri);
            } while (!next2.supports(uri, responseType));
            Pair<WritableMap, byte[]> pairFetch = next2.fetch(uri);
            WritableMap writableMapComponent1 = pairFetch.component1();
            byte[] bArrComponent2 = pairFetch.component2();
            byte[] bytes2 = writableMapComponent1.toString().getBytes(c.f35000a);
            h.f(bytes2, "getBytes(...)");
            int length = bytes2.length;
            Response.Builder builderProtocol = new Response.Builder().protocol(Protocol.HTTP_1_1);
            Request.Builder builder2 = new Request.Builder();
            if (url != null) {
                str = url;
            }
            NetworkEventUtil.onResponseReceived(reactApplicationContextIfActiveOrWarn, requestId, url, builderProtocol.request(builder2.url(str).build()).code(200).message("OK").build());
            NetworkEventUtil.onDataReceived(reactApplicationContextIfActiveOrWarn, requestId, writableMapComponent1, bArrComponent2);
            NetworkEventUtil.onRequestSuccess(reactApplicationContextIfActiveOrWarn, requestId, length);
        } catch (IOException e11) {
            NetworkEventUtil.onRequestError(reactApplicationContextIfActiveOrWarn, requestId, e11.getMessage(), e11);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public NetworkingModule(ReactApplicationContext context, String str, OkHttpClient client) {
        this(context, str, client, null);
        h.g(context, "context");
        h.g(client, "client");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public NetworkingModule(ReactApplicationContext context) {
        h.g(context, "context");
        Context applicationContext = context.getApplicationContext();
        h.f(applicationContext, "getApplicationContext(...)");
        this(context, null, OkHttpClientProvider.createClient(applicationContext), null);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public NetworkingModule(ReactApplicationContext context, List<? extends NetworkInterceptorCreator> list) {
        h.g(context, "context");
        Context applicationContext = context.getApplicationContext();
        h.f(applicationContext, "getApplicationContext(...)");
        this(context, null, OkHttpClientProvider.createClient(applicationContext), list);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public NetworkingModule(ReactApplicationContext context, String str) {
        h.g(context, "context");
        Context applicationContext = context.getApplicationContext();
        h.f(applicationContext, "getApplicationContext(...)");
        this(context, str, OkHttpClientProvider.createClient(applicationContext), null);
    }

    @Override // com.facebook.fbreact.specs.NativeNetworkingAndroidSpec
    public void addListener(String eventName) {
    }

    @Override // com.facebook.fbreact.specs.NativeNetworkingAndroidSpec
    public void removeListeners(double count) {
    }
}
