package com.aliyun.alink.linksdk.tmp.connect.a;

import com.aliyun.alink.linksdk.tmp.data.device.Option;
import com.aliyun.alink.linksdk.tmp.device.payload.service.ServiceRequestPayload;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class l extends j<l, ServiceRequestPayload> {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    protected Option f15443m;

    public static l d() {
        return new l();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public l a(Option option) {
        this.f15443m = option;
        return (l) this.k;
    }

    @Override // com.aliyun.alink.linksdk.tmp.connect.a.j, com.aliyun.alink.linksdk.tmp.connect.CommonRequestBuilder
    public com.aliyun.alink.linksdk.tmp.connect.d c() {
        com.aliyun.alink.linksdk.tmp.connect.b.a.i iVar = (com.aliyun.alink.linksdk.tmp.connect.b.a.i) super.c();
        iVar.a(this.f15443m);
        return iVar;
    }
}
