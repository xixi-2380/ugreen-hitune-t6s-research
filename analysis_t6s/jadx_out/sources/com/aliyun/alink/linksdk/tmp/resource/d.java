package com.aliyun.alink.linksdk.tmp.resource;

import com.aliyun.alink.linksdk.cmp.api.ResourceRequest;
import com.aliyun.alink.linksdk.cmp.core.base.AResource;
import com.aliyun.alink.linksdk.cmp.core.base.AResponse;
import com.aliyun.alink.linksdk.cmp.core.listener.IResourceResponseListener;
import com.aliyun.alink.linksdk.tmp.listener.ITResResponseCallback;
import com.aliyun.alink.linksdk.tmp.utils.ErrorInfo;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class d implements ITResResponseCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected IResourceResponseListener f15714a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected ResourceRequest f15715b;
    protected AResource c;

    public d(ResourceRequest resourceRequest, AResource aResource, IResourceResponseListener iResourceResponseListener) {
        this.f15715b = resourceRequest;
        this.f15714a = iResourceResponseListener;
        this.c = aResource;
    }

    @Override // com.aliyun.alink.linksdk.tmp.listener.ITResResponseCallback
    public void onComplete(String str, ErrorInfo errorInfo, Object obj) {
        if (errorInfo != null) {
            errorInfo.isSuccess();
        }
        new AResponse().data = obj;
        this.f15714a.onResponse(this.c, this.f15715b, null);
    }
}
