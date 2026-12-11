package com.facebook.react.modules.network;

import com.facebook.soloader.SoLoader;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.h;
import kotlin.text.c;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001d\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004H\u0087 ¢\u0006\u0004\b\u0005\u0010\u0006JL\u0010\u0012\u001a\u00020\u00112\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\f2\u0006\u0010\u000e\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u000fH\u0087 ¢\u0006\u0004\b\u0012\u0010\u0013J,\u0010\u0015\u001a\u00020\u00112\u0006\u0010\b\u001a\u00020\u00072\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\fH\u0087 ¢\u0006\u0004\b\u0015\u0010\u0016JD\u0010\u001a\u001a\u00020\u00112\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\u00072\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\f2\u0006\u0010\u0019\u001a\u00020\u000fH\u0087 ¢\u0006\u0004\b\u001a\u0010\u001bJ\u001f\u0010\u001d\u001a\u00020\u00112\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u001c\u001a\u00020\tH\u0007¢\u0006\u0004\b\u001d\u0010\u001eJ \u0010 \u001a\u00020\u00112\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u001f\u001a\u00020\u0007H\u0087 ¢\u0006\u0004\b \u0010!J \u0010\"\u001a\u00020\u00112\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u000fH\u0087 ¢\u0006\u0004\b\"\u0010#J \u0010%\u001a\u00020\u00112\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010$\u001a\u00020\u0004H\u0087 ¢\u0006\u0004\b%\u0010&J'\u0010)\u001a\u00020\u00112\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010'\u001a\u00020\t2\u0006\u0010(\u001a\u00020\u0004H\u0007¢\u0006\u0004\b)\u0010*J(\u0010+\u001a\u00020\u00112\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010'\u001a\u00020\t2\u0006\u0010(\u001a\u00020\u0004H\u0087 ¢\u0006\u0004\b+\u0010*J\u001f\u0010,\u001a\u00020\u00112\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u001c\u001a\u00020\tH\u0007¢\u0006\u0004\b,\u0010\u001eJ \u0010-\u001a\u00020\u00112\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u001c\u001a\u00020\tH\u0087 ¢\u0006\u0004\b-\u0010\u001e¨\u0006."}, d2 = {"Lcom/facebook/react/modules/network/InspectorNetworkReporter;", "", "<init>", "()V", "", "isDebuggingEnabled", "()Z", "", "requestId", "", "requestUrl", "requestMethod", "", "requestHeaders", "requestBody", "", "encodedDataLength", "Lkotlin/m;", "reportRequestStart", "(ILjava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;J)V", "headers", "reportConnectionTiming", "(ILjava/util/Map;)V", "responseStatus", "responseHeaders", "expectedDataLength", "reportResponseStart", "(ILjava/lang/String;ILjava/util/Map;J)V", "data", "reportDataReceived", "(ILjava/lang/String;)V", "dataLength", "reportDataReceivedImpl", "(II)V", "reportResponseEnd", "(IJ)V", "cancelled", "reportRequestFailed", "(IZ)V", "body", "base64Encoded", "maybeStoreResponseBody", "(ILjava/lang/String;Z)V", "maybeStoreResponseBodyImpl", "maybeStoreResponseBodyIncremental", "maybeStoreResponseBodyIncrementalImpl", "ReactAndroid_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class InspectorNetworkReporter {
    public static final InspectorNetworkReporter INSTANCE = new InspectorNetworkReporter();

    static {
        SoLoader.m("react_devsupportjni");
    }

    private InspectorNetworkReporter() {
    }

    public static final native boolean isDebuggingEnabled();

    public static final void maybeStoreResponseBody(int requestId, String body, boolean base64Encoded) {
        h.g(body, "body");
        if (isDebuggingEnabled()) {
            maybeStoreResponseBodyImpl(requestId, body, base64Encoded);
        }
    }

    public static final native void maybeStoreResponseBodyImpl(int requestId, String body, boolean base64Encoded);

    public static final void maybeStoreResponseBodyIncremental(int requestId, String data) {
        h.g(data, "data");
        if (isDebuggingEnabled()) {
            maybeStoreResponseBodyIncrementalImpl(requestId, data);
        }
    }

    public static final native void maybeStoreResponseBodyIncrementalImpl(int requestId, String data);

    public static final native void reportConnectionTiming(int requestId, Map<String, String> headers);

    public static final void reportDataReceived(int requestId, String data) {
        h.g(data, "data");
        if (isDebuggingEnabled()) {
            byte[] bytes = data.getBytes(c.f35000a);
            h.f(bytes, "getBytes(...)");
            reportDataReceivedImpl(requestId, bytes.length);
        }
    }

    public static final native void reportDataReceivedImpl(int requestId, int dataLength);

    public static final native void reportRequestFailed(int requestId, boolean cancelled);

    public static final native void reportRequestStart(int requestId, String requestUrl, String requestMethod, Map<String, String> requestHeaders, String requestBody, long encodedDataLength);

    public static final native void reportResponseEnd(int requestId, long encodedDataLength);

    public static final native void reportResponseStart(int requestId, String requestUrl, int responseStatus, Map<String, String> responseHeaders, long expectedDataLength);
}
