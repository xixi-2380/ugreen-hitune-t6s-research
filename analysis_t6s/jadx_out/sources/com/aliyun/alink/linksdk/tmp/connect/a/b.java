package com.aliyun.alink.linksdk.tmp.connect.a;

import com.aliyun.alink.linksdk.tmp.device.payload.permission.DeleteAuthUserRequestPayload;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class b extends j<b, DeleteAuthUserRequestPayload> {
    /* JADX WARN: Type inference failed for: r0v1, types: [Payload, com.aliyun.alink.linksdk.tmp.device.payload.permission.DeleteAuthUserRequestPayload] */
    public b(String str, String str2) {
        k(str);
        l(str2);
        m("core.service.user");
        this.f15421l = new DeleteAuthUserRequestPayload(str, str2);
    }

    public static b a(String str, String str2) {
        return new b(str, str2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public b a(List<String> list) {
        ((DeleteAuthUserRequestPayload) this.f15421l).setIds(list);
        return this;
    }
}
