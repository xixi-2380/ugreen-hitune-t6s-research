package com.aliyun.alink.linksdk.tmp.device.b;

import android.text.TextUtils;
import com.aliyun.alink.linksdk.tmp.api.DeviceBasicData;
import com.aliyun.alink.linksdk.tmp.api.DeviceManager;
import com.aliyun.alink.linksdk.tmp.api.OutputParams;
import com.aliyun.alink.linksdk.tmp.config.DefaultClientConfig;
import com.aliyun.alink.linksdk.tmp.data.auth.AccessInfo;
import com.aliyun.alink.linksdk.tmp.device.a.c;
import com.aliyun.alink.linksdk.tmp.device.a.d.g;
import com.aliyun.alink.linksdk.tmp.listener.IDevListener;
import com.aliyun.alink.linksdk.tmp.storage.TmpStorage;
import com.aliyun.alink.linksdk.tmp.utils.ErrorInfo;
import com.aliyun.alink.linksdk.tools.ALog;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f15665b = "[Tmp]ALCSAutoConnector";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected DeviceBasicData f15666a;

    public a(DeviceBasicData deviceBasicData) {
        this.f15666a = deviceBasicData;
    }

    public void a() {
        ALog.d(f15665b, "startConnect mBasicData:" + this.f15666a);
        if (!"1".equalsIgnoreCase(this.f15666a.getModelType())) {
            ALog.d(f15665b, "startConnect not MODEL_TYPE_ALI_WIFI  auto connect return");
            return;
        }
        this.f15666a.setLocal(true);
        DeviceBasicData deviceBasicData = DeviceManager.getInstance().getDeviceBasicData(this.f15666a.getDevId());
        if (deviceBasicData == null) {
            ALog.w(f15665b, "startConnect local not found");
            return;
        }
        this.f15666a.setPort(deviceBasicData.getPort());
        this.f15666a.setAddr(deviceBasicData.getAddr());
        if (TextUtils.isEmpty(this.f15666a.getIotId())) {
            this.f15666a.setIotId(TmpStorage.getInstance().getIotId(this.f15666a.getProductKey(), this.f15666a.getDeviceName()));
        }
        AccessInfo accessInfo = TmpStorage.getInstance().getAccessInfo(this.f15666a.getDevId());
        c cVar = new c();
        DefaultClientConfig defaultClientConfig = new DefaultClientConfig(this.f15666a);
        if (accessInfo != null) {
            defaultClientConfig.mAccessKey = accessInfo.mAccessKey;
            defaultClientConfig.mAccessToken = accessInfo.mAccessToken;
        }
        IDevListener iDevListener = new IDevListener() { // from class: com.aliyun.alink.linksdk.tmp.device.b.a.1
            @Override // com.aliyun.alink.linksdk.tmp.listener.IDevListener
            public void onFail(Object obj, ErrorInfo errorInfo) {
                ALog.e(a.f15665b, "onFail errorInfo:" + errorInfo + " mBasicData:" + a.this.f15666a + " errorInfo:" + errorInfo);
            }

            @Override // com.aliyun.alink.linksdk.tmp.listener.IDevListener
            public void onSuccess(Object obj, OutputParams outputParams) {
                ALog.d(a.f15665b, "onSuccess returnValue:" + outputParams);
            }
        };
        cVar.b(new g(null, this.f15666a, defaultClientConfig, iDevListener).a((Object) null)).b(new com.aliyun.alink.linksdk.tmp.device.a.d.a(null, this.f15666a, defaultClientConfig, iDevListener).a((Object) null)).a();
    }
}
