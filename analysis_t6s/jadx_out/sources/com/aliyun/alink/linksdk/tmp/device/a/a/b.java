package com.aliyun.alink.linksdk.tmp.device.a.a;

import com.aliyun.alink.linksdk.tmp.device.deviceshadow.DeviceShadowMgr;
import com.aliyun.alink.linksdk.tmp.listener.IDevListener;
import com.aliyun.alink.linksdk.tmp.listener.IProcessListener;
import com.aliyun.alink.linksdk.tmp.utils.ErrorInfo;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class b extends com.aliyun.alink.linksdk.tmp.device.a.d<b> {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    protected String f15556n;

    public b(String str, IDevListener iDevListener) {
        super(null, iDevListener);
    }

    @Override // com.aliyun.alink.linksdk.tmp.device.a.d, com.aliyun.alink.linksdk.tmp.device.a.a
    public boolean a() {
        super.a();
        DeviceShadowMgr.getInstance().updateDeviceNetTypesSupportedByPk(this.f15556n, true, new IProcessListener() { // from class: com.aliyun.alink.linksdk.tmp.device.a.a.b.1
            @Override // com.aliyun.alink.linksdk.tmp.listener.IProcessListener
            public void onFail(ErrorInfo errorInfo) {
                b.this.a((Object) null, (Object) null);
            }

            @Override // com.aliyun.alink.linksdk.tmp.listener.IProcessListener
            public void onSuccess(Object obj) {
                b.this.a((Object) null, (Object) null);
            }
        });
        return true;
    }
}
