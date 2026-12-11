package com.facebook.react.devsupport.inspector;

import R5.a;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.h;
import kotlin.text.c;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.Headers;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\nR\u0016\u0010\f\u001a\u00020\u000b8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/facebook/react/devsupport/inspector/InspectorNetworkHelper;", "", "<init>", "()V", "", "url", "Lcom/facebook/react/devsupport/inspector/InspectorNetworkRequestListener;", "listener", "Lkotlin/m;", "loadNetworkResource", "(Ljava/lang/String;Lcom/facebook/react/devsupport/inspector/InspectorNetworkRequestListener;)V", "Lokhttp3/OkHttpClient;", "client", "Lokhttp3/OkHttpClient;", "ReactAndroid_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class InspectorNetworkHelper {
    public static final InspectorNetworkHelper INSTANCE = new InspectorNetworkHelper();
    private static OkHttpClient client;

    private InspectorNetworkHelper() {
    }

    public static final void loadNetworkResource(String url, final InspectorNetworkRequestListener listener) {
        h.g(url, "url");
        h.g(listener, "listener");
        if (client == null) {
            OkHttpClient.Builder builder = new OkHttpClient.Builder();
            TimeUnit timeUnit = TimeUnit.SECONDS;
            client = builder.connectTimeout(10L, timeUnit).writeTimeout(10L, timeUnit).readTimeout(0L, TimeUnit.MINUTES).build();
        }
        try {
            Request requestBuild = new Request.Builder().url(url).build();
            OkHttpClient okHttpClient = client;
            if (okHttpClient != null) {
                okHttpClient.newCall(requestBuild).enqueue(new Callback() { // from class: com.facebook.react.devsupport.inspector.InspectorNetworkHelper.loadNetworkResource.1
                    @Override // okhttp3.Callback
                    public void onFailure(Call call, IOException e10) {
                        h.g(call, "call");
                        h.g(e10, "e");
                        if (call.getCanceled()) {
                            return;
                        }
                        listener.onError(e10.getMessage());
                    }

                    @Override // okhttp3.Callback
                    public void onResponse(Call call, Response response) {
                        h.g(call, "call");
                        h.g(response, "response");
                        Headers headers = response.getHeaders();
                        HashMap map = new HashMap();
                        for (String str : headers.names()) {
                            map.put(str, headers.get(str));
                        }
                        listener.onHeaders(response.getCode(), map);
                        try {
                            ResponseBody body = response.getBody();
                            InspectorNetworkRequestListener inspectorNetworkRequestListener = listener;
                            if (body != null) {
                                try {
                                    InputStream inputStreamByteStream = body.byteStream();
                                    byte[] bArr = new byte[1024];
                                    while (true) {
                                        try {
                                            int i3 = inputStreamByteStream.read(bArr);
                                            if (i3 == -1) {
                                                break;
                                            } else {
                                                inspectorNetworkRequestListener.onData(new String(bArr, 0, i3, c.f35000a));
                                            }
                                        } catch (Throwable th) {
                                            try {
                                                throw th;
                                            } catch (Throwable th2) {
                                                a.k(inputStreamByteStream, th);
                                                throw th2;
                                            }
                                        }
                                        try {
                                            throw th;
                                        } catch (Throwable th3) {
                                            a.k(body, th);
                                            throw th3;
                                        }
                                    }
                                    a.k(inputStreamByteStream, null);
                                } catch (Throwable th4) {
                                    throw th4;
                                }
                            }
                            inspectorNetworkRequestListener.onCompletion();
                            a.k(body, null);
                        } catch (IOException e10) {
                            listener.onError(e10.getMessage());
                        }
                    }
                });
            } else {
                h.n("client");
                throw null;
            }
        } catch (IllegalArgumentException unused) {
            listener.onError("Not a valid URL: ".concat(url));
        }
    }
}
