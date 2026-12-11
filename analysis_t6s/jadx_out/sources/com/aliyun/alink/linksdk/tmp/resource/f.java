package com.aliyun.alink.linksdk.tmp.resource;

import com.aliyun.alink.linksdk.cmp.core.base.AResource;
import com.aliyun.alink.linksdk.cmp.core.listener.IConnectPublishResourceListener;
import com.aliyun.alink.linksdk.tmp.listener.IPublishResourceListener;
import com.aliyun.alink.linksdk.tools.AError;
import com.aliyun.alink.linksdk.tools.ALog;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class f implements IConnectPublishResourceListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f15719a = "[Tmp]TResPublicWrapper";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private IPublishResourceListener f15720b;
    private String c;

    public f(String str, IPublishResourceListener iPublishResourceListener) {
        this.f15720b = iPublishResourceListener;
        this.c = str;
    }

    @Override // com.aliyun.alink.linksdk.cmp.core.listener.IConnectPublishResourceListener
    public void onFailure(AResource aResource, AError aError) {
        ALog.d(f15719a, "onSuccess mResId:" + this.c + " mListener:" + this.f15720b + " aResource:" + aResource);
        if (this.f15720b == null || aError == null || aError.getCode() == 517) {
            return;
        }
        this.f15720b.onError(this.c, aError);
    }

    @Override // com.aliyun.alink.linksdk.cmp.core.listener.IConnectPublishResourceListener
    public void onSuccess(AResource aResource) {
        ALog.d(f15719a, "onSuccess mResId:" + this.c + " mListener:" + this.f15720b + " aResource:" + aResource);
        IPublishResourceListener iPublishResourceListener = this.f15720b;
        if (iPublishResourceListener != null) {
            iPublishResourceListener.onSuccess(this.c, null);
        }
    }
}
