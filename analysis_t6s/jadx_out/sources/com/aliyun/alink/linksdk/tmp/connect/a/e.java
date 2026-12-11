package com.aliyun.alink.linksdk.tmp.connect.a;

import com.aliyun.alink.linksdk.cmp.connect.apigw.ApiGatewayRequest;
import com.aliyun.alink.linksdk.tmp.device.payload.discovery.GetTslRequestPayload;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class e extends j<e, GetTslRequestPayload> {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    protected String f15432m = "/thing/tsl/get";

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    protected String f15433n = "1.0.0";

    /* JADX WARN: Type inference failed for: r0v2, types: [Payload, com.aliyun.alink.linksdk.tmp.device.payload.discovery.GetTslRequestPayload] */
    public e() {
        this.f15421l = new GetTslRequestPayload(null, null);
    }

    public static e d() {
        return new e();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.aliyun.alink.linksdk.tmp.connect.a.j, com.aliyun.alink.linksdk.tmp.connect.CommonRequestBuilder
    public com.aliyun.alink.linksdk.tmp.connect.d c() {
        return new com.aliyun.alink.linksdk.tmp.connect.d(ApiGatewayRequest.build(this.f15432m, this.f15433n, ((GetTslRequestPayload) this.f15421l).getParams()));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public e e(String str) {
        ((GetTslRequestPayload) this.f15421l).putIotId(str);
        return this;
    }
}
