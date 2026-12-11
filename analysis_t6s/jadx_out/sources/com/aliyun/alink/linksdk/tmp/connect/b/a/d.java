package com.aliyun.alink.linksdk.tmp.connect.b.a;

import com.aliyun.alink.linksdk.cmp.manager.connect.IRegisterConnectListener;
import com.aliyun.alink.linksdk.tmp.api.OutputParams;
import com.aliyun.alink.linksdk.tmp.device.payload.ValueWrapper;
import com.aliyun.alink.linksdk.tmp.listener.IDevListener;
import com.aliyun.alink.linksdk.tmp.utils.ErrorInfo;
import com.aliyun.alink.linksdk.tools.AError;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class d implements IRegisterConnectListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected IDevListener f15456a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected String f15457b;

    public d(String str, IDevListener iDevListener) {
        this.f15456a = iDevListener;
        this.f15457b = str;
    }

    @Override // com.aliyun.alink.linksdk.cmp.core.listener.IBaseListener
    public void onFailure(AError aError) {
        final ErrorInfo errorInfo = aError == null ? new ErrorInfo(300, "param is invalid") : new ErrorInfo(aError.getSubCode(), aError.getMsg());
        if (this.f15456a != null) {
            com.aliyun.alink.linksdk.tmp.connect.f.f15488e.post(new Runnable() { // from class: com.aliyun.alink.linksdk.tmp.connect.b.a.d.2
                @Override // java.lang.Runnable
                public void run() {
                    d.this.f15456a.onFail(null, errorInfo);
                }
            });
        }
    }

    @Override // com.aliyun.alink.linksdk.cmp.core.listener.IBaseListener
    public void onSuccess() {
        final OutputParams outputParams = new OutputParams(com.aliyun.alink.linksdk.tmp.connect.a.f15424b, new ValueWrapper.StringValueWrapper(this.f15457b));
        if (this.f15456a != null) {
            com.aliyun.alink.linksdk.tmp.connect.f.f15488e.post(new Runnable() { // from class: com.aliyun.alink.linksdk.tmp.connect.b.a.d.1
                @Override // java.lang.Runnable
                public void run() {
                    d.this.f15456a.onSuccess(null, outputParams);
                }
            });
        }
    }
}
