package com.aliyun.alink.linksdk.tmp.connect.a;

import androidx.appcompat.widget.d1;
import com.aliyun.alink.linksdk.cmp.api.CommonRequest;
import com.aliyun.alink.linksdk.tmp.device.payload.rawdata.SendRawdataRequestPayload;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class k extends j<k, SendRawdataRequestPayload> {
    /* JADX WARN: Type inference failed for: r1v1, types: [Payload, com.aliyun.alink.linksdk.tmp.device.payload.rawdata.SendRawdataRequestPayload] */
    public k(String str, String str2) {
        k(str);
        l(str2);
        this.f15421l = new SendRawdataRequestPayload();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public k a(byte[] bArr) {
        ((SendRawdataRequestPayload) this.f15421l).setData(bArr);
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.aliyun.alink.linksdk.tmp.connect.a.j, com.aliyun.alink.linksdk.tmp.connect.CommonRequestBuilder
    public com.aliyun.alink.linksdk.tmp.connect.d c() {
        CommonRequest commonRequest = new CommonRequest();
        commonRequest.ip = this.f15416e;
        commonRequest.port = this.f15417f;
        StringBuilder sb2 = new StringBuilder("/");
        sb2.append(this.f15439s);
        sb2.append("/");
        sb2.append(this.f15436p);
        sb2.append("/");
        commonRequest.topic = d1.p(this.f15437q, "/thing/model/up_raw", sb2);
        commonRequest.mothod = b().toCRMethod();
        commonRequest.payload = ((SendRawdataRequestPayload) this.f15421l).getData();
        commonRequest.context = this.c;
        commonRequest.type = Integer.valueOf(this.f15441u);
        commonRequest.isSecurity = this.f15419h;
        com.aliyun.alink.linksdk.tmp.connect.b.a.i iVar = new com.aliyun.alink.linksdk.tmp.connect.b.a.i(commonRequest);
        iVar.a(f());
        iVar.b(g());
        iVar.a(this.c);
        iVar.a(this.f15419h);
        return iVar;
    }

    public static k a(String str, String str2) {
        return new k(str, str2);
    }
}
