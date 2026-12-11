package com.aliyun.alink.linksdk.tmp.device.a.d;

import com.aliyun.alink.linksdk.tmp.api.OutputParams;
import com.aliyun.alink.linksdk.tmp.device.deviceshadow.TDeviceShadow;
import com.aliyun.alink.linksdk.tmp.listener.IDevListener;
import com.aliyun.alink.linksdk.tmp.utils.ErrorInfo;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class i extends com.aliyun.alink.linksdk.tmp.device.a.d<g> implements IDevListener {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    protected WeakReference<TDeviceShadow> f15615n;

    public i(TDeviceShadow tDeviceShadow, IDevListener iDevListener) {
        super(null, iDevListener);
        this.f15615n = new WeakReference<>(tDeviceShadow);
    }

    @Override // com.aliyun.alink.linksdk.tmp.device.a.d, com.aliyun.alink.linksdk.tmp.device.a.a
    public boolean a() {
        TDeviceShadow tDeviceShadow = this.f15615n.get();
        if (tDeviceShadow != null) {
            tDeviceShadow.init(this);
            return true;
        }
        onFail(null, new ErrorInfo(300, "param is invalid"));
        return true;
    }

    @Override // com.aliyun.alink.linksdk.tmp.listener.IDevListener
    public void onFail(Object obj, ErrorInfo errorInfo) {
        b((Object) null, errorInfo);
    }

    @Override // com.aliyun.alink.linksdk.tmp.listener.IDevListener
    public void onSuccess(Object obj, OutputParams outputParams) {
        a((Object) null, (Object) null);
    }
}
