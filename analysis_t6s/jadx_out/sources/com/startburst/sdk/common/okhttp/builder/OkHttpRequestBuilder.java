package com.startburst.sdk.common.okhttp.builder;

import Oe.a;
import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import com.startburst.sdk.common.okhttp.builder.OkHttpRequestBuilder;
import com.startburst.sdk.common.okhttp.request.RequestCall;
import com.startburst.sdk.req.StartBurstConfig;
import com.startburst.sdk.resp.AuthInfoRes;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class OkHttpRequestBuilder<T extends OkHttpRequestBuilder> {
    protected Map<String, String> headers;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    protected int f26039id;
    protected Map<String, String> params;
    protected Object tag;
    protected String url;

    public T addCommonHeaders(AuthInfoRes authInfoRes) {
        addHeader("appId", authInfoRes.getAppId());
        addHeader("token", authInfoRes.getToken());
        addHeader("productKey", authInfoRes.getProductKey());
        addHeader("deviceName", authInfoRes.getDeviceName());
        addHeader("timestamp", a.f3941h);
        addHeader(TmpConstant.KEY_SIGN_VALUE, authInfoRes.getBusinessSign());
        addHeader(TmpConstant.KEY_SIGN_METHOD, "hmacsha256");
        return this;
    }

    public T addHeader(String str, String str2) {
        if (this.headers == null) {
            this.headers = new LinkedHashMap();
        }
        this.headers.put(str, str2);
        return this;
    }

    public T addPpeHeadersIfNeeded() {
        HashMap<String, String> map = StartBurstConfig.debugConfig;
        if (map != null && !map.isEmpty()) {
            for (Map.Entry<String, String> entry : StartBurstConfig.debugConfig.entrySet()) {
                String key = entry.getKey();
                String value = entry.getValue();
                addHeader(key, value);
                p169n2.a.b("OkHttpRequestBuilder", "addHeader ==> " + key + "==>" + value);
            }
        }
        return this;
    }

    public abstract RequestCall build();

    public T headers(Map<String, String> map) {
        this.headers = map;
        return this;
    }

    public T id(int i3) {
        this.f26039id = i3;
        return this;
    }

    public T tag(Object obj) {
        this.tag = obj;
        return this;
    }

    public T url(String str) {
        this.url = str;
        return this;
    }
}
