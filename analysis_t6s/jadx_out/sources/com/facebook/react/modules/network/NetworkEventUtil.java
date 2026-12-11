package com.facebook.react.modules.network;

import android.os.Bundle;
import android.util.Base64;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReadableArrayBuilder;
import com.facebook.react.bridge.ReadableMapKeySetIterator;
import com.facebook.react.bridge.WritableArray;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.internal.featureflags.ReactNativeFeatureFlags;
import com.facebook.react.views.progressbar.ReactProgressBarViewManager;
import com.quick.qt.analytics.pro.j;
import io.netty.handler.codec.http.HttpHeaders;
import java.net.SocketTimeoutException;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.h;
import okhttp3.Headers;
import okhttp3.Protocol;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\nJ1\u0010\u0010\u001a\u00020\b2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\rH\u0007¢\u0006\u0004\b\u0010\u0010\u0011J;\u0010\u0014\u001a\u00020\b2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\rH\u0007¢\u0006\u0004\b\u0014\u0010\u0015J1\u0010\u0016\u001a\u00020\b2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\rH\u0007¢\u0006\u0004\b\u0016\u0010\u0011J3\u0010\u0018\u001a\u00020\b2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0017\u001a\u00020\u0012H\u0007¢\u0006\u0004\b\u0018\u0010\u0019J1\u0010\u0018\u001a\u00020\b2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u001bH\u0007¢\u0006\u0004\b\u0018\u0010\u001dJ5\u0010!\u001a\u00020\b2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u001e\u001a\u0004\u0018\u00010\u00122\b\u0010 \u001a\u0004\u0018\u00010\u001fH\u0007¢\u0006\u0004\b!\u0010\"J)\u0010$\u001a\u00020\b2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010#\u001a\u00020\rH\u0007¢\u0006\u0004\b$\u0010%J3\u0010)\u001a\u00020\b2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010&\u001a\u0004\u0018\u00010\u00122\u0006\u0010(\u001a\u00020'H\u0007¢\u0006\u0004\b)\u0010*J=\u0010)\u001a\u00020\b2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010+\u001a\u00020\u00042\b\u0010,\u001a\u0004\u0018\u00010\u001a2\b\u0010-\u001a\u0004\u0018\u00010\u0012H\u0007¢\u0006\u0004\b)\u0010.J#\u00101\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u0012002\u0006\u0010,\u001a\u00020/H\u0002¢\u0006\u0004\b1\u00102¨\u00063"}, d2 = {"Lcom/facebook/react/modules/network/NetworkEventUtil;", "", "<init>", "()V", "", "requestId", "Lokhttp3/Request;", "request", "Lkotlin/m;", "onCreateRequest", "(ILokhttp3/Request;)V", "Lcom/facebook/react/bridge/ReactApplicationContext;", "reactContext", "", ReactProgressBarViewManager.PROP_PROGRESS, "total", "onDataSend", "(Lcom/facebook/react/bridge/ReactApplicationContext;IJJ)V", "", "data", "onIncrementalDataReceived", "(Lcom/facebook/react/bridge/ReactApplicationContext;ILjava/lang/String;JJ)V", "onDataReceivedProgress", "responseType", "onDataReceived", "(Lcom/facebook/react/bridge/ReactApplicationContext;ILjava/lang/String;Ljava/lang/String;)V", "Lcom/facebook/react/bridge/WritableMap;", "", "rawData", "(Lcom/facebook/react/bridge/ReactApplicationContext;ILcom/facebook/react/bridge/WritableMap;[B)V", j.ai, "", "e", "onRequestError", "(Lcom/facebook/react/bridge/ReactApplicationContext;ILjava/lang/String;Ljava/lang/Throwable;)V", "encodedDataLength", "onRequestSuccess", "(Lcom/facebook/react/bridge/ReactApplicationContext;IJ)V", "requestUrl", "Lokhttp3/Response;", "response", "onResponseReceived", "(Lcom/facebook/react/bridge/ReactApplicationContext;ILjava/lang/String;Lokhttp3/Response;)V", "statusCode", "headers", "url", "(Lcom/facebook/react/bridge/ReactApplicationContext;IILcom/facebook/react/bridge/WritableMap;Ljava/lang/String;)V", "Lokhttp3/Headers;", "", "okHttpHeadersToMap", "(Lokhttp3/Headers;)Ljava/util/Map;", "ReactAndroid_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class NetworkEventUtil {
    public static final NetworkEventUtil INSTANCE = new NetworkEventUtil();

    private NetworkEventUtil() {
    }

    private final Map<String, String> okHttpHeadersToMap(Headers headers) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int iM785deprecated_size = headers.m785deprecated_size();
        for (int i3 = 0; i3 < iM785deprecated_size; i3++) {
            String strName = headers.name(i3);
            if (linkedHashMap.containsKey(strName)) {
                linkedHashMap.put(strName, linkedHashMap.get(strName) + ", " + headers.value(i3));
            } else {
                linkedHashMap.put(strName, headers.value(i3));
            }
        }
        return linkedHashMap;
    }

    public static final void onCreateRequest(int requestId, Request request) {
        h.g(request, "request");
        if (ReactNativeFeatureFlags.enableNetworkEventReporting()) {
            Map<String, String> mapOkHttpHeadersToMap = INSTANCE.okHttpHeadersToMap(request.getHeaders());
            String string = request.getUrl().toString();
            String method = request.getMethod();
            RequestBody body = request.getBody();
            String string2 = body != null ? body.toString() : null;
            if (string2 == null) {
                string2 = "";
            }
            String str = string2;
            RequestBody body2 = request.getBody();
            InspectorNetworkReporter.reportRequestStart(requestId, string, method, mapOkHttpHeadersToMap, str, body2 != null ? body2.contentLength() : 0L);
            InspectorNetworkReporter.reportConnectionTiming(requestId, mapOkHttpHeadersToMap);
        }
    }

    public static final void onDataReceived(ReactApplicationContext reactContext, int requestId, String data, String responseType) {
        h.g(responseType, "responseType");
        if (ReactNativeFeatureFlags.enableNetworkEventReporting()) {
            InspectorNetworkReporter.maybeStoreResponseBody(requestId, data == null ? "" : data, responseType.equals(HttpHeaders.Values.BASE64));
        }
        if (reactContext != null) {
            WritableArray writableArrayCreateArray = Arguments.createArray();
            ReadableArrayBuilder readableArrayBuilder = new ReadableArrayBuilder(writableArrayCreateArray);
            readableArrayBuilder.add(requestId);
            readableArrayBuilder.add(data);
            reactContext.emitDeviceEvent("didReceiveNetworkData", writableArrayCreateArray);
        }
    }

    public static final void onDataReceivedProgress(ReactApplicationContext reactContext, int requestId, long progress, long total) {
        if (reactContext != null) {
            WritableArray writableArrayCreateArray = Arguments.createArray();
            ReadableArrayBuilder readableArrayBuilder = new ReadableArrayBuilder(writableArrayCreateArray);
            readableArrayBuilder.add(requestId);
            readableArrayBuilder.add((int) progress);
            readableArrayBuilder.add((int) total);
            reactContext.emitDeviceEvent("didReceiveNetworkDataProgress", writableArrayCreateArray);
        }
    }

    public static final void onDataSend(ReactApplicationContext reactContext, int requestId, long progress, long total) {
        if (reactContext != null) {
            WritableArray writableArrayCreateArray = Arguments.createArray();
            ReadableArrayBuilder readableArrayBuilder = new ReadableArrayBuilder(writableArrayCreateArray);
            readableArrayBuilder.add(requestId);
            readableArrayBuilder.add((int) progress);
            readableArrayBuilder.add((int) total);
            reactContext.emitDeviceEvent("didSendNetworkData", writableArrayCreateArray);
        }
    }

    public static final void onIncrementalDataReceived(ReactApplicationContext reactContext, int requestId, String data, long progress, long total) {
        if (ReactNativeFeatureFlags.enableNetworkEventReporting() && data != null) {
            InspectorNetworkReporter.reportDataReceived(requestId, data);
            InspectorNetworkReporter.maybeStoreResponseBodyIncremental(requestId, data);
        }
        if (reactContext != null) {
            WritableArray writableArrayCreateArray = Arguments.createArray();
            ReadableArrayBuilder readableArrayBuilder = new ReadableArrayBuilder(writableArrayCreateArray);
            readableArrayBuilder.add(requestId);
            readableArrayBuilder.add(data);
            readableArrayBuilder.add((int) progress);
            readableArrayBuilder.add((int) total);
            reactContext.emitDeviceEvent("didReceiveNetworkIncrementalData", writableArrayCreateArray);
        }
    }

    public static final void onRequestError(ReactApplicationContext reactContext, int requestId, String error, Throwable e10) {
        if (ReactNativeFeatureFlags.enableNetworkEventReporting()) {
            InspectorNetworkReporter.reportRequestFailed(requestId, false);
        }
        if (reactContext != null) {
            WritableArray writableArrayCreateArray = Arguments.createArray();
            ReadableArrayBuilder readableArrayBuilder = new ReadableArrayBuilder(writableArrayCreateArray);
            readableArrayBuilder.add(requestId);
            readableArrayBuilder.add(error);
            if (h.b(e10 != null ? e10.getClass() : null, SocketTimeoutException.class)) {
                readableArrayBuilder.add(true);
            }
            reactContext.emitDeviceEvent("didCompleteNetworkResponse", writableArrayCreateArray);
        }
    }

    public static final void onRequestSuccess(ReactApplicationContext reactContext, int requestId, long encodedDataLength) {
        if (ReactNativeFeatureFlags.enableNetworkEventReporting()) {
            InspectorNetworkReporter.reportResponseEnd(requestId, encodedDataLength);
        }
        if (reactContext != null) {
            WritableArray writableArrayCreateArray = Arguments.createArray();
            ReadableArrayBuilder readableArrayBuilder = new ReadableArrayBuilder(writableArrayCreateArray);
            readableArrayBuilder.add(requestId);
            readableArrayBuilder.addNull();
            reactContext.emitDeviceEvent("didCompleteNetworkResponse", writableArrayCreateArray);
        }
    }

    public static final void onResponseReceived(ReactApplicationContext reactContext, int requestId, String requestUrl, Response response) {
        int i3;
        h.g(response, "response");
        Map<String, String> mapOkHttpHeadersToMap = INSTANCE.okHttpHeadersToMap(response.getHeaders());
        Bundle bundle = new Bundle();
        for (Map.Entry<String, String> entry : mapOkHttpHeadersToMap.entrySet()) {
            bundle.putString(entry.getKey(), entry.getValue());
        }
        if (ReactNativeFeatureFlags.enableNetworkEventReporting()) {
            String str = requestUrl == null ? "" : requestUrl;
            int code = response.getCode();
            ResponseBody body = response.getBody();
            i3 = requestId;
            InspectorNetworkReporter.reportResponseStart(i3, str, code, mapOkHttpHeadersToMap, body != null ? body.getContentLength() : 0L);
        } else {
            i3 = requestId;
        }
        if (reactContext != null) {
            WritableArray writableArrayCreateArray = Arguments.createArray();
            writableArrayCreateArray.pushInt(i3);
            writableArrayCreateArray.pushInt(response.getCode());
            writableArrayCreateArray.pushMap(Arguments.fromBundle(bundle));
            writableArrayCreateArray.pushString(requestUrl);
            reactContext.emitDeviceEvent("didReceiveNetworkResponse", writableArrayCreateArray);
        }
    }

    public static final void onDataReceived(ReactApplicationContext reactContext, int requestId, WritableMap data, byte[] rawData) {
        h.g(data, "data");
        h.g(rawData, "rawData");
        if (ReactNativeFeatureFlags.enableNetworkEventReporting()) {
            String strEncodeToString = Base64.encodeToString(rawData, 2);
            h.f(strEncodeToString, "encodeToString(...)");
            InspectorNetworkReporter.maybeStoreResponseBody(requestId, strEncodeToString, true);
        }
        if (reactContext != null) {
            WritableArray writableArrayCreateArray = Arguments.createArray();
            writableArrayCreateArray.pushInt(requestId);
            writableArrayCreateArray.pushMap(data);
            reactContext.emitDeviceEvent("didReceiveNetworkData", writableArrayCreateArray);
        }
    }

    public static final void onResponseReceived(ReactApplicationContext reactContext, int requestId, int statusCode, WritableMap headers, String url) {
        Headers.Builder builder = new Headers.Builder();
        if (headers != null) {
            ReadableMapKeySetIterator readableMapKeySetIteratorKeySetIterator = headers.keySetIterator();
            while (readableMapKeySetIteratorKeySetIterator.hasNextKey()) {
                String strNextKey = readableMapKeySetIteratorKeySetIterator.nextKey();
                String string = headers.getString(strNextKey);
                if (string != null) {
                    builder.add(strNextKey, string);
                }
            }
        }
        onResponseReceived(reactContext, requestId, url, new Response.Builder().protocol(Protocol.HTTP_1_1).request(new Request.Builder().url(url == null ? "" : url).build()).headers(builder.build()).code(statusCode).message("").build());
    }
}
