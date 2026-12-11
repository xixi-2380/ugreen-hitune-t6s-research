package com.aliyun.alink.linksdk.tmp.connect.a;

import com.aliyun.alink.linksdk.tmp.connect.CommonRequestBuilder;
import com.aliyun.alink.linksdk.tmp.device.payload.setup.SetupRequestPayload;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class n extends j<n, SetupRequestPayload> {
    /* JADX WARN: Type inference failed for: r0v3, types: [Payload, com.aliyun.alink.linksdk.tmp.device.payload.setup.SetupRequestPayload] */
    public n(String str, String str2) {
        k(str);
        l(str2);
        a(CommonRequestBuilder.Method.PUT);
        m("core.service.setup");
        j("dev");
        this.f15421l = new SetupRequestPayload(str, str2);
    }

    public static n a(String str, String str2) {
        return new n(str, str2);
    }
}
