package com.ugreen.net;

import B4.C0165e;
import android.util.Log;
import com.startburst.sdk.common.okhttp.OkHttpUtils;
import com.ugreen.iot.ui.fragment.datamanager.j;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Lazy;
import kotlin.collections.t;
import kotlin.jvm.internal.h;
import okhttp3.HttpUrl;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Lazy f29386a = kotlin.d.b(new j(18));

    public static JSONObject a(Map map) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        for (Map.Entry entry : map.entrySet()) {
            jSONObject.put((String) entry.getKey(), b(entry.getValue()));
        }
        return jSONObject;
    }

    public static Object b(Object obj) throws JSONException {
        JSONArray jSONArray;
        if (obj == null) {
            obj = JSONObject.NULL;
        } else if (!(obj instanceof Boolean) && !(obj instanceof Integer) && !(obj instanceof Long) && !(obj instanceof Double) && !(obj instanceof String)) {
            if (obj instanceof Float) {
                obj = Double.valueOf(((Number) obj).floatValue());
            } else if (obj instanceof Map) {
                obj = a((Map) obj);
            } else {
                if (obj instanceof List) {
                    jSONArray = new JSONArray();
                    Iterator it = ((Iterable) obj).iterator();
                    while (it.hasNext()) {
                        jSONArray.put(b(it.next()));
                    }
                } else if (obj instanceof Object[]) {
                    jSONArray = new JSONArray();
                    for (Object obj2 : (Object[]) obj) {
                        jSONArray.put(b(obj2));
                    }
                } else if (!(obj instanceof Number)) {
                    obj = obj.toString();
                } else if (obj instanceof Byte) {
                    obj = Integer.valueOf(((Number) obj).byteValue());
                } else {
                    obj = obj instanceof Short ? Integer.valueOf(((Number) obj).shortValue()) : (Number) obj;
                }
                obj = jSONArray;
            }
        }
        h.d(obj);
        return obj;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static void c(String str, String method, LinkedHashMap linkedHashMap, Map map, G1.b bVar) {
        String string;
        RequestBody requestBodyCreate;
        Request requestBuild;
        h.g(method, "method");
        try {
            HttpUrl httpUrl = HttpUrl.INSTANCE.parse(str);
            if (httpUrl == null) {
                bVar.onError("Invalid URL");
            }
            Request.Builder builderUrl = new Request.Builder().url(httpUrl);
            for (Map.Entry entry : map.entrySet()) {
                builderUrl.addHeader((String) entry.getKey(), (String) entry.getValue());
            }
            String upperCase = method.toUpperCase(Locale.ROOT);
            h.f(upperCase, "toUpperCase(...)");
            if (upperCase.equals("POST") || upperCase.equals(OkHttpUtils.METHOD.PUT)) {
                String str2 = "{}";
                if (linkedHashMap != null) {
                    try {
                        string = a(linkedHashMap).toString();
                    } catch (Exception e10) {
                        Log.e("PlainHttpClient", "Failed to convert params to JSON: " + e10.getClass().getSimpleName());
                        string = "{}";
                    }
                    if (string != null) {
                        str2 = string;
                    }
                }
                requestBodyCreate = RequestBody.INSTANCE.create(str2, MediaType.INSTANCE.get("application/json; charset=utf-8"));
            } else {
                requestBodyCreate = null;
            }
            List listB0 = t.b0("GET", OkHttpUtils.METHOD.DELETE);
            String upperCase2 = method.toUpperCase(Locale.ROOT);
            h.f(upperCase2, "toUpperCase(...)");
            if (listB0.contains(upperCase2) && linkedHashMap != null) {
                HttpUrl.Builder builderNewBuilder = httpUrl.newBuilder();
                for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                    String str3 = (String) entry2.getKey();
                    Object value = entry2.getValue();
                    if (value != null) {
                        builderNewBuilder.addQueryParameter(str3, value.toString());
                    }
                }
                builderUrl.url(builderNewBuilder.build());
            }
            String upperCase3 = method.toUpperCase(Locale.ROOT);
            h.f(upperCase3, "toUpperCase(...)");
            switch (upperCase3) {
                case "GET":
                    requestBuild = builderUrl.get().build();
                    ((OkHttpClient) f29386a.getValue()).newCall(requestBuild).enqueue(new C0165e(bVar, 28));
                    break;
                case "PUT":
                    if (requestBodyCreate == null) {
                        requestBodyCreate = RequestBody.INSTANCE.create("", MediaType.INSTANCE.get("application/json; charset=utf-8"));
                    }
                case "POST":
                    if (requestBodyCreate == null) {
                        requestBodyCreate = RequestBody.INSTANCE.create("", MediaType.INSTANCE.get("application/json; charset=utf-8"));
                    }
                case "DELETE":
                    requestBuild = Request.Builder.delete$default(builderUrl, null, 1, null).build();
                    ((OkHttpClient) f29386a.getValue()).newCall(requestBuild).enqueue(new C0165e(bVar, 28));
                    break;
                default:
                    if (upperCase3.equals("GET")) {
                        requestBuild = builderUrl.get().build();
                        ((OkHttpClient) f29386a.getValue()).newCall(requestBuild).enqueue(new C0165e(bVar, 28));
                        break;
                    }
                    bVar.onError("Unsupported HTTP method: " + method);
                    break;
            }
        } catch (Exception e11) {
            Log.e("PlainHttpClient", "Plain HTTP request error: " + e11.getMessage());
            String message = e11.getMessage();
            if (message == null) {
                message = "HTTP request failed";
            }
            bVar.onError(message);
        }
    }
}
