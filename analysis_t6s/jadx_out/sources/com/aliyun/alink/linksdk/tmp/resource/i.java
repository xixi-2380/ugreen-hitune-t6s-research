package com.aliyun.alink.linksdk.tmp.resource;

import com.aliyun.alink.linksdk.cmp.api.ResourceRequest;
import com.aliyun.alink.linksdk.cmp.core.base.AResource;
import com.aliyun.alink.linksdk.cmp.core.base.AResponse;
import com.aliyun.alink.linksdk.cmp.core.listener.IResourceResponseListener;
import com.aliyun.alink.linksdk.tmp.device.payload.CommonResponsePayload;
import com.aliyun.alink.linksdk.tmp.listener.ITResResponseCallback;
import com.aliyun.alink.linksdk.tmp.utils.ErrorInfo;
import com.aliyun.alink.linksdk.tmp.utils.GsonUtils;
import com.aliyun.alink.linksdk.tools.ALog;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class i implements ITResResponseCallback {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f15726d = "[Tmp]TResResponseCallback";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected IResourceResponseListener f15727a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected ResourceRequest f15728b;
    protected AResource c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f15729e;

    public i(ResourceRequest resourceRequest, AResource aResource, String str, IResourceResponseListener iResourceResponseListener) {
        this.f15728b = resourceRequest;
        this.f15727a = iResourceResponseListener;
        this.c = aResource;
        this.f15729e = str;
    }

    @Override // com.aliyun.alink.linksdk.tmp.listener.ITResResponseCallback
    public void onComplete(String str, ErrorInfo errorInfo, Object obj) {
        boolean z10 = errorInfo == null || errorInfo.isSuccess();
        StringBuilder sbS = D0.c.s("onComplete identifer:", str, " mRequestId:");
        sbS.append(this.f15729e);
        sbS.append(" errorInfo:");
        sbS.append(errorInfo);
        sbS.append(" result:");
        sbS.append(obj);
        ALog.d(f15726d, sbS.toString());
        CommonResponsePayload commonResponsePayload = new CommonResponsePayload();
        commonResponsePayload.setId(this.f15729e);
        if (z10) {
            commonResponsePayload.setCode(200);
            commonResponsePayload.setData(obj);
        } else {
            commonResponsePayload.setCode(300);
            commonResponsePayload.setData(errorInfo.getErrorMsg());
        }
        AResponse aResponse = new AResponse();
        aResponse.data = GsonUtils.toJson(commonResponsePayload);
        this.f15727a.onResponse(this.c, this.f15728b, aResponse);
    }
}
