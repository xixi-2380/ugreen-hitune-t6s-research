package com.aliyun.alink.linksdk.tmp.connect.a;

import android.text.TextUtils;
import com.aliyun.alink.linksdk.cmp.api.CommonRequest;
import com.aliyun.alink.linksdk.tmp.connect.CommonRequestBuilder;
import com.aliyun.alink.linksdk.tmp.device.payload.discovery.DiscoveryRequestPayload;
import com.aliyun.alink.linksdk.tmp.utils.GsonUtils;
import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class c extends j<c, DiscoveryRequestPayload> {
    public c() {
        this.f15419h = false;
        this.f15416e = "224.0.1.187";
        this.f15415d = TmpConstant.PATH_DISCOVERY;
        this.j = CommonRequestBuilder.RequestType.MULTIPLE_RESPONSE;
        c(true);
    }

    public static c d() {
        return new c();
    }

    @Override // com.aliyun.alink.linksdk.tmp.connect.a.j, com.aliyun.alink.linksdk.tmp.connect.CommonRequestBuilder
    public com.aliyun.alink.linksdk.tmp.connect.d c() {
        CommonRequest commonRequest = new CommonRequest();
        commonRequest.ip = this.f15416e;
        commonRequest.port = this.f15417f;
        commonRequest.topic = this.f15415d;
        commonRequest.mothod = b().toCRMethod();
        commonRequest.payload = TextUtils.isEmpty(this.f15418g) ? GsonUtils.toJson(this.f15421l) : this.f15418g;
        commonRequest.context = this.c;
        commonRequest.type = Integer.valueOf(this.f15441u);
        commonRequest.isSecurity = false;
        return new com.aliyun.alink.linksdk.tmp.connect.b.a.i(commonRequest);
    }
}
