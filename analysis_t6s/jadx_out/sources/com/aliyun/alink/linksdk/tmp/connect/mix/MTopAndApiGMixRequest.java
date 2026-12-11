package com.aliyun.alink.linksdk.tmp.connect.mix;

import com.aliyun.alink.linksdk.cmp.connect.apigw.ApiGatewayRequest;
import com.aliyun.alink.linksdk.cmp.core.base.ARequest;
import com.aliyun.alink.linksdk.connectsdk.BaseApiRequest;
import com.aliyun.iot.aep.sdk.apiclient.emuns.Scheme;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class MTopAndApiGMixRequest {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f15501a = "API_VERSION";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f15502b = "API_PATH";
    private static final String c = "API_SCHEME";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f15503d = "API_AUTH_TYPE";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f15504e = "API_HOST";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private ApiGatewayRequest f15505f;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class MixApiRequest extends BaseApiRequest {
        private ApiGatewayRequest mApiGatewayRequest;

        public MixApiRequest(ApiGatewayRequest apiGatewayRequest) {
            this.mApiGatewayRequest = apiGatewayRequest;
        }

        @Override // com.aliyun.alink.linksdk.connectsdk.BaseApiRequest
        public Map<String, Object> objectToMap() {
            if (this.mApiGatewayRequest == null) {
                return null;
            }
            HashMap map = new HashMap();
            map.put(MTopAndApiGMixRequest.f15501a, this.mApiGatewayRequest.apiVersion);
            map.put(MTopAndApiGMixRequest.f15502b, this.mApiGatewayRequest.path);
            map.put(MTopAndApiGMixRequest.c, Scheme.HTTP.equals(this.mApiGatewayRequest.scheme) ? "HTTP" : "HTTPS");
            map.put(MTopAndApiGMixRequest.f15503d, this.mApiGatewayRequest.authType);
            map.put(MTopAndApiGMixRequest.f15504e, this.mApiGatewayRequest.host);
            map.putAll(this.mApiGatewayRequest.params);
            return map;
        }
    }

    public MTopAndApiGMixRequest(ApiGatewayRequest apiGatewayRequest) {
        this.f15505f = apiGatewayRequest;
    }

    public BaseApiRequest a() {
        return new MixApiRequest(this.f15505f);
    }

    public ARequest b() {
        return this.f15505f;
    }
}
