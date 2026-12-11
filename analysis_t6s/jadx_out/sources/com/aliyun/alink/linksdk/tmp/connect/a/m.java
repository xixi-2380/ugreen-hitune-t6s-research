package com.aliyun.alink.linksdk.tmp.connect.a;

import android.text.TextUtils;
import com.aliyun.alink.linksdk.cmp.api.CommonRequest;
import com.aliyun.alink.linksdk.tmp.connect.CommonRequestBuilder;
import com.aliyun.alink.linksdk.tmp.data.device.Option;
import com.aliyun.alink.linksdk.tmp.device.payload.property.SetPropertyRequestPayload;
import com.aliyun.alink.linksdk.tmp.utils.GsonUtils;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class m extends j<m, SetPropertyRequestPayload> {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    protected String f15444m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    protected Option f15445n;

    public static m d() {
        return new m();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public m a(Option option) {
        this.f15445n = option;
        return (m) this.k;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.aliyun.alink.linksdk.tmp.connect.a.j, com.aliyun.alink.linksdk.tmp.connect.CommonRequestBuilder
    public com.aliyun.alink.linksdk.tmp.connect.d c() {
        CommonRequest commonRequest = new CommonRequest();
        commonRequest.ip = this.f15416e;
        commonRequest.port = this.f15417f;
        commonRequest.topic = CommonRequestBuilder.a(f(), g(), h(), this.f15439s);
        commonRequest.mothod = b().toCRMethod();
        commonRequest.payload = TextUtils.isEmpty(this.f15418g) ? GsonUtils.toJson(this.f15421l) : this.f15418g;
        commonRequest.context = this.c;
        commonRequest.type = Integer.valueOf(this.f15441u);
        commonRequest.isSecurity = this.f15419h;
        commonRequest.traceId = String.valueOf(this.f15444m);
        Payload payload = this.f15421l;
        commonRequest.alinkIdForTracker = String.valueOf(payload == 0 ? "" : ((SetPropertyRequestPayload) payload).getId());
        commonRequest.iotId = this.f15442v;
        commonRequest.tgMeshType = this.w;
        com.aliyun.alink.linksdk.tmp.connect.b.a.i iVar = new com.aliyun.alink.linksdk.tmp.connect.b.a.i(commonRequest);
        iVar.a(f());
        iVar.b(g());
        iVar.a(this.c);
        iVar.a(this.f15419h);
        iVar.a(this.f15445n);
        return iVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public m e(String str) {
        this.f15444m = str;
        return (m) this.k;
    }
}
