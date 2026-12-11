package com.facebook.react.devsupport;

import com.alibaba.fastjson.support.spring.FastJsonJsonView;
import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import com.facebook.react.common.DebugServerException;
import com.facebook.react.common.ReactConstants;
import com.facebook.react.devsupport.interfaces.DevBundleDownloadListener;
import io.netty.handler.codec.http.HttpHeaders;
import io.netty.handler.codec.http.multipart.DiskFileUpload;
import java.io.File;
import java.io.IOException;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.Headers;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okio.Buffer;
import okio.BufferedSource;
import okio.DeprecatedUpgrade;
import okio.Sink;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 %2\u00020\u0001:\u0002&%B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005JA\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013JI\u0010\u001a\u001a\u00020\u00112\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ=\u0010\u001f\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u00062\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010\u001e\u001a\u00020\u001dH\u0007¢\u0006\u0004\b\u001f\u0010 R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010!R\u0018\u0010#\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$¨\u0006'"}, d2 = {"Lcom/facebook/react/devsupport/BundleDownloader;", "", "Lokhttp3/OkHttpClient;", "client", "<init>", "(Lokhttp3/OkHttpClient;)V", "", "url", "Lokhttp3/Response;", "response", HttpHeaders.Values.BOUNDARY, "Ljava/io/File;", "outputFile", "Lcom/facebook/react/devsupport/BundleDownloader$BundleInfo;", "bundleInfo", "Lcom/facebook/react/devsupport/interfaces/DevBundleDownloadListener;", "callback", "Lkotlin/m;", "processMultipartResponse", "(Ljava/lang/String;Lokhttp3/Response;Ljava/lang/String;Ljava/io/File;Lcom/facebook/react/devsupport/BundleDownloader$BundleInfo;Lcom/facebook/react/devsupport/interfaces/DevBundleDownloadListener;)V", "", "statusCode", "Lokhttp3/Headers;", "headers", "Lokio/BufferedSource;", "body", "processBundleResult", "(Ljava/lang/String;ILokhttp3/Headers;Lokio/BufferedSource;Ljava/io/File;Lcom/facebook/react/devsupport/BundleDownloader$BundleInfo;Lcom/facebook/react/devsupport/interfaces/DevBundleDownloadListener;)V", "bundleURL", "Lokhttp3/Request$Builder;", "requestBuilder", "downloadBundleFromURL", "(Lcom/facebook/react/devsupport/interfaces/DevBundleDownloadListener;Ljava/io/File;Ljava/lang/String;Lcom/facebook/react/devsupport/BundleDownloader$BundleInfo;Lokhttp3/Request$Builder;)V", "Lokhttp3/OkHttpClient;", "Lokhttp3/Call;", "downloadBundleFromURLCall", "Lokhttp3/Call;", "Companion", "BundleInfo", "ReactAndroid_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class BundleDownloader {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final int FILES_CHANGED_COUNT_NOT_BUILT_BY_BUNDLER = -2;
    private static final String TAG = "BundleDownloader";
    private final OkHttpClient client;
    private Call downloadBundleFromURLCall;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\b\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0013\u001a\u0004\u0018\u00010\u0005R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u0011\u0010\n\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\u0007R$\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\r@@X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012¨\u0006\u0015"}, d2 = {"Lcom/facebook/react/devsupport/BundleDownloader$BundleInfo;", "", "<init>", "()V", "_url", "", "get_url$ReactAndroid_release", "()Ljava/lang/String;", "set_url$ReactAndroid_release", "(Ljava/lang/String;)V", "url", "getUrl", TmpConstant.PROPERTY_VALUE, "", "filesChangedCount", "getFilesChangedCount", "()I", "setFilesChangedCount$ReactAndroid_release", "(I)V", "toJSONString", "Companion", "ReactAndroid_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class BundleInfo {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private String _url;
        private int filesChangedCount;

        /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0007¨\u0006\b"}, d2 = {"Lcom/facebook/react/devsupport/BundleDownloader$BundleInfo$Companion;", "", "<init>", "()V", "fromJSONString", "Lcom/facebook/react/devsupport/BundleDownloader$BundleInfo;", "jsonStr", "", "ReactAndroid_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final BundleInfo fromJSONString(String jsonStr) {
                if (jsonStr == null) {
                    return null;
                }
                try {
                    JSONObject jSONObject = new JSONObject(jsonStr);
                    BundleInfo bundleInfo = new BundleInfo();
                    bundleInfo.set_url$ReactAndroid_release(jSONObject.getString("url"));
                    bundleInfo.setFilesChangedCount$ReactAndroid_release(jSONObject.getInt("filesChangedCount"));
                    return bundleInfo;
                } catch (JSONException e10) {
                    p252u2.a.g(BundleDownloader.TAG, "Invalid bundle info: ", e10);
                    return null;
                }
            }

            private Companion() {
            }
        }

        public static final BundleInfo fromJSONString(String str) {
            return INSTANCE.fromJSONString(str);
        }

        public final int getFilesChangedCount() {
            return this.filesChangedCount;
        }

        public final String getUrl() {
            String str = this._url;
            return str == null ? "unknown" : str;
        }

        /* JADX INFO: renamed from: get_url$ReactAndroid_release, reason: from getter */
        public final String get_url() {
            return this._url;
        }

        public final void setFilesChangedCount$ReactAndroid_release(int i3) {
            this.filesChangedCount = i3;
        }

        public final void set_url$ReactAndroid_release(String str) {
            this._url = str;
        }

        public final String toJSONString() {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("url", this._url);
                jSONObject.put("filesChangedCount", this.filesChangedCount);
                return jSONObject.toString();
            } catch (JSONException e10) {
                p252u2.a.g(BundleDownloader.TAG, "Can't serialize bundle info: ", e10);
                return null;
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ'\u0010\u0012\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0014\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0017\u001a\u00020\u00168\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Lcom/facebook/react/devsupport/BundleDownloader$Companion;", "", "<init>", "()V", "Lokio/BufferedSource;", "body", "Ljava/io/File;", "outputFile", "", "storePlainJSInFile", "(Lokio/BufferedSource;Ljava/io/File;)Z", "", "url", "Lokhttp3/Headers;", "headers", "Lcom/facebook/react/devsupport/BundleDownloader$BundleInfo;", "bundleInfo", "Lkotlin/m;", "populateBundleInfo", "(Ljava/lang/String;Lokhttp3/Headers;Lcom/facebook/react/devsupport/BundleDownloader$BundleInfo;)V", "TAG", "Ljava/lang/String;", "", "FILES_CHANGED_COUNT_NOT_BUILT_BY_BUNDLER", "I", "ReactAndroid_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void populateBundleInfo(String url, Headers headers, BundleInfo bundleInfo) {
            bundleInfo.set_url$ReactAndroid_release(url);
            String str = headers.get("X-Metro-Files-Changed-Count");
            if (str != null) {
                try {
                    bundleInfo.setFilesChangedCount$ReactAndroid_release(Integer.parseInt(str));
                } catch (NumberFormatException e10) {
                    bundleInfo.setFilesChangedCount$ReactAndroid_release(-2);
                    p252u2.a.g(BundleDownloader.TAG, "Can't populate bundle info: ", e10);
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean storePlainJSInFile(BufferedSource body, File outputFile) throws IOException {
            Sink sink = DeprecatedUpgrade.getOkio().sink(outputFile);
            try {
                body.readAll(sink);
                R5.a.k(sink, null);
                return true;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    R5.a.k(sink, th);
                    throw th2;
                }
            }
        }

        private Companion() {
        }
    }

    public BundleDownloader(OkHttpClient client) {
        kotlin.jvm.internal.h.g(client, "client");
        this.client = client;
    }

    public static /* synthetic */ void downloadBundleFromURL$default(BundleDownloader bundleDownloader, DevBundleDownloadListener devBundleDownloadListener, File file, String str, BundleInfo bundleInfo, Request.Builder builder, int i3, Object obj) {
        if ((i3 & 16) != 0) {
            builder = new Request.Builder();
        }
        bundleDownloader.downloadBundleFromURL(devBundleDownloadListener, file, str, bundleInfo, builder);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void processBundleResult(String url, int statusCode, Headers headers, BufferedSource body, File outputFile, BundleInfo bundleInfo, DevBundleDownloadListener callback) throws IOException {
        if (statusCode != 200) {
            String utf8 = body.readUtf8();
            DebugServerException debugServerException = DebugServerException.INSTANCE.parse(url, utf8);
            if (debugServerException != null) {
                callback.onFailure(debugServerException);
                return;
            }
            StringBuilder sbN = androidx.media3.common.d.n("The development server returned response error code: ", statusCode, "\n\nURL: ", url, "\n\nBody:\n");
            sbN.append(utf8);
            String string = sbN.toString();
            kotlin.jvm.internal.h.f(string, "toString(...)");
            callback.onFailure(new DebugServerException(string));
            return;
        }
        if (bundleInfo != null) {
            INSTANCE.populateBundleInfo(url, headers, bundleInfo);
        }
        File file = new File(androidx.compose.foundation.text.o.m(outputFile.getPath(), DiskFileUpload.postfix));
        if (!INSTANCE.storePlainJSInFile(body, file) || file.renameTo(outputFile)) {
            callback.onSuccess();
            return;
        }
        throw new IOException("Couldn't rename " + file + " to " + outputFile);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void processMultipartResponse(final String url, final Response response, String boundary, final File outputFile, final BundleInfo bundleInfo, final DevBundleDownloadListener callback) throws IOException {
        if (response.getBody() == null) {
            callback.onFailure(new DebugServerException(kotlin.text.r.i0("\n                    Error while reading multipart response.\n                    \n                    Response body was empty: " + response.getCode() + "\n                    \n                    URL: " + url + "\n                    \n                    \n                    ")));
            return;
        }
        ResponseBody body = response.getBody();
        BufferedSource bodySource = body != null ? body.getSource() : null;
        if (bodySource == null) {
            throw new IllegalStateException("Required value was null.");
        }
        if (new MultipartStreamReader(bodySource, boundary).readAllParts(new MultipartStreamReader.ChunkListener() { // from class: com.facebook.react.devsupport.BundleDownloader$processMultipartResponse$completed$1
            @Override // com.facebook.react.devsupport.MultipartStreamReader.ChunkListener
            public void onChunkComplete(Map<String, String> headers, Buffer body2, boolean isLastChunk) throws IOException {
                kotlin.jvm.internal.h.g(headers, "headers");
                kotlin.jvm.internal.h.g(body2, "body");
                if (isLastChunk) {
                    int code = response.getCode();
                    if (headers.containsKey("X-Http-Status")) {
                        code = Integer.parseInt(headers.getOrDefault("X-Http-Status", "0"));
                    }
                    this.processBundleResult(url, code, Headers.INSTANCE.m786deprecated_of(headers), body2, outputFile, bundleInfo, callback);
                    return;
                }
                if (headers.containsKey("Content-Type") && kotlin.jvm.internal.h.b(headers.get("Content-Type"), HttpHeaders.Values.APPLICATION_JSON)) {
                    try {
                        JSONObject jSONObject = new JSONObject(body2.readUtf8());
                        callback.onProgress(jSONObject.has("status") ? jSONObject.getString("status") : "Bundling", jSONObject.has("done") ? Integer.valueOf(jSONObject.getInt("done")) : null, jSONObject.has("total") ? Integer.valueOf(jSONObject.getInt("total")) : null);
                    } catch (JSONException e10) {
                        p252u2.a.f(ReactConstants.TAG, "Error parsing progress JSON. " + e10);
                    }
                }
            }

            @Override // com.facebook.react.devsupport.MultipartStreamReader.ChunkListener
            public void onChunkProgress(Map<String, String> headers, long loaded, long total) {
                kotlin.jvm.internal.h.g(headers, "headers");
                if (FastJsonJsonView.DEFAULT_JSONP_CONTENT_TYPE.equals(headers.get("Content-Type"))) {
                    long j = 1024;
                    callback.onProgress("Downloading", Integer.valueOf((int) (loaded / j)), Integer.valueOf((int) (total / j)));
                }
            }
        })) {
            return;
        }
        callback.onFailure(new DebugServerException(kotlin.text.r.i0("\n                    Error while reading multipart response.\n                    \n                    Response code: " + response.getCode() + "\n                    \n                    URL: " + url + "\n                    \n                    \n                    ")));
    }

    public final void downloadBundleFromURL(DevBundleDownloadListener callback, File outputFile, String str, BundleInfo bundleInfo) {
        kotlin.jvm.internal.h.g(callback, "callback");
        kotlin.jvm.internal.h.g(outputFile, "outputFile");
        downloadBundleFromURL$default(this, callback, outputFile, str, bundleInfo, null, 16, null);
    }

    public final void downloadBundleFromURL(final DevBundleDownloadListener callback, final File outputFile, String bundleURL, final BundleInfo bundleInfo, Request.Builder requestBuilder) {
        kotlin.jvm.internal.h.g(callback, "callback");
        kotlin.jvm.internal.h.g(outputFile, "outputFile");
        kotlin.jvm.internal.h.g(requestBuilder, "requestBuilder");
        if (bundleURL == null) {
            throw new IllegalStateException("Required value was null.");
        }
        Call callNewCall = this.client.newCall(requestBuilder.url(bundleURL).addHeader("Accept", "multipart/mixed").build());
        this.downloadBundleFromURLCall = callNewCall;
        if (callNewCall == null) {
            throw new IllegalStateException("Required value was null.");
        }
        callNewCall.enqueue(new Callback() { // from class: com.facebook.react.devsupport.BundleDownloader.downloadBundleFromURL.1
            @Override // okhttp3.Callback
            public void onFailure(Call call, IOException e10) {
                Call call2;
                kotlin.jvm.internal.h.g(call, "call");
                kotlin.jvm.internal.h.g(e10, "e");
                if (BundleDownloader.this.downloadBundleFromURLCall == null || ((call2 = BundleDownloader.this.downloadBundleFromURLCall) != null && call2.getCanceled())) {
                    BundleDownloader.this.downloadBundleFromURLCall = null;
                    return;
                }
                BundleDownloader.this.downloadBundleFromURLCall = null;
                String string = call.request().getUrl().toString();
                callback.onFailure(DebugServerException.INSTANCE.makeGeneric(string, "Could not connect to development server.", D0.c.k("URL: ", string), e10));
            }

            /* JADX WARN: Code restructure failed: missing block: B:9:0x0024, code lost:
            
                if (r11.getCanceled() == true) goto L10;
             */
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r11v10 */
            /* JADX WARN: Type inference failed for: r11v15, types: [okhttp3.Response] */
            /* JADX WARN: Type inference failed for: r11v16, types: [java.io.Closeable] */
            /* JADX WARN: Type inference failed for: r11v17 */
            /* JADX WARN: Type inference failed for: r11v18 */
            /* JADX WARN: Type inference failed for: r11v19 */
            /* JADX WARN: Type inference failed for: r11v2 */
            /* JADX WARN: Type inference failed for: r11v20 */
            /* JADX WARN: Type inference failed for: r11v21 */
            /* JADX WARN: Type inference failed for: r11v3, types: [java.io.Closeable] */
            /* JADX WARN: Type inference failed for: r11v4 */
            /* JADX WARN: Type inference failed for: r11v5, types: [okhttp3.Call] */
            /* JADX WARN: Type inference failed for: r11v6 */
            @Override // okhttp3.Callback
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public void onResponse(okhttp3.Call r11, okhttp3.Response r12) throws java.io.IOException {
                /*
                    r10 = this;
                    java.lang.String r0 = "call"
                    kotlin.jvm.internal.h.g(r11, r0)
                    java.lang.String r11 = "response"
                    kotlin.jvm.internal.h.g(r12, r11)
                    com.facebook.react.devsupport.BundleDownloader r0 = com.facebook.react.devsupport.BundleDownloader.this
                    java.io.File r4 = r3
                    com.facebook.react.devsupport.BundleDownloader$BundleInfo r5 = r4
                    com.facebook.react.devsupport.interfaces.DevBundleDownloadListener r6 = r2
                    okhttp3.Call r11 = com.facebook.react.devsupport.BundleDownloader.access$getDownloadBundleFromURLCall$p(r0)     // Catch: java.lang.Throwable -> L72
                    r8 = 0
                    if (r11 == 0) goto L26
                    okhttp3.Call r11 = com.facebook.react.devsupport.BundleDownloader.access$getDownloadBundleFromURLCall$p(r0)     // Catch: java.lang.Throwable -> L72
                    r1 = 1
                    if (r11 == 0) goto L30
                    boolean r11 = r11.getCanceled()     // Catch: java.lang.Throwable -> L29
                    if (r11 != r1) goto L30
                L26:
                    r11 = r12
                    goto La1
                L29:
                    r0 = move-exception
                    r11 = r0
                    r9 = r12
                    r12 = r11
                    r11 = r9
                    goto La8
                L30:
                    com.facebook.react.devsupport.BundleDownloader.access$setDownloadBundleFromURLCall$p(r0, r8)     // Catch: java.lang.Throwable -> L72
                    okhttp3.Request r11 = r12.getRequest()     // Catch: java.lang.Throwable -> L72
                    okhttp3.HttpUrl r11 = r11.getUrl()     // Catch: java.lang.Throwable -> L72
                    java.lang.String r11 = r11.toString()     // Catch: java.lang.Throwable -> L72
                    java.lang.String r2 = "content-type"
                    r3 = 2
                    java.lang.String r2 = okhttp3.Response.header$default(r12, r2, r8, r3, r8)     // Catch: java.lang.Throwable -> L72
                    if (r2 != 0) goto L4a
                    java.lang.String r2 = ""
                L4a:
                    java.lang.String r3 = "multipart/mixed;.*boundary=\"([^\"]+)\""
                    java.util.regex.Pattern r3 = java.util.regex.Pattern.compile(r3)     // Catch: java.lang.Throwable -> L72
                    java.util.regex.Matcher r3 = r3.matcher(r2)     // Catch: java.lang.Throwable -> L72
                    int r2 = r2.length()     // Catch: java.lang.Throwable -> L72
                    if (r2 <= 0) goto L75
                    boolean r2 = r3.find()     // Catch: java.lang.Throwable -> L72
                    if (r2 == 0) goto L75
                    java.lang.String r3 = r3.group(r1)     // Catch: java.lang.Throwable -> L72
                    R5.a.h(r3)     // Catch: java.lang.Throwable -> L72
                    r1 = r11
                    r2 = r12
                    com.facebook.react.devsupport.BundleDownloader.access$processMultipartResponse(r0, r1, r2, r3, r4, r5, r6)     // Catch: java.lang.Throwable -> L6e
                    r11 = r2
                    goto L9d
                L6e:
                    r0 = move-exception
                    r11 = r2
                L70:
                    r12 = r0
                    goto La8
                L72:
                    r0 = move-exception
                    r11 = r12
                    goto L70
                L75:
                    r1 = r11
                    r11 = r12
                    okhttp3.ResponseBody r12 = r11.getBody()     // Catch: java.lang.Throwable -> L98
                    if (r12 == 0) goto L9a
                    int r2 = r11.getCode()     // Catch: java.lang.Throwable -> L90
                    okhttp3.Headers r3 = r11.getHeaders()     // Catch: java.lang.Throwable -> L90
                    r7 = r6
                    r6 = r5
                    r5 = r4
                    okio.BufferedSource r4 = r12.getSource()     // Catch: java.lang.Throwable -> L90
                    com.facebook.react.devsupport.BundleDownloader.access$processBundleResult(r0, r1, r2, r3, r4, r5, r6, r7)     // Catch: java.lang.Throwable -> L90
                    goto L9a
                L90:
                    r0 = move-exception
                    r1 = r0
                    throw r1     // Catch: java.lang.Throwable -> L93
                L93:
                    r0 = move-exception
                    R5.a.k(r12, r1)     // Catch: java.lang.Throwable -> L98
                    throw r0     // Catch: java.lang.Throwable -> L98
                L98:
                    r0 = move-exception
                    goto L70
                L9a:
                    R5.a.k(r12, r8)     // Catch: java.lang.Throwable -> L98
                L9d:
                    r11.close()
                    return
                La1:
                    com.facebook.react.devsupport.BundleDownloader.access$setDownloadBundleFromURLCall$p(r0, r8)     // Catch: java.lang.Throwable -> L98
                    r11.close()
                    return
                La8:
                    throw r12     // Catch: java.lang.Throwable -> La9
                La9:
                    r0 = move-exception
                    R5.a.k(r11, r12)
                    throw r0
                */
                throw new UnsupportedOperationException("Method not decompiled: com.facebook.react.devsupport.BundleDownloader.AnonymousClass1.onResponse(okhttp3.Call, okhttp3.Response):void");
            }
        });
    }
}
