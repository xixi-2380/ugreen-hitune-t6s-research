package com.aliyun.alink.linksdk.tmp.device.a.d;

import com.aliyun.alink.linksdk.tmp.api.DeviceBasicData;
import com.aliyun.alink.linksdk.tmp.config.DefaultServerConfig;
import com.aliyun.alink.linksdk.tmp.config.DeviceConfig;
import com.aliyun.alink.linksdk.tmp.listener.IDevListener;
import com.aliyun.alink.linksdk.tmp.listener.ITResRequestHandler;
import com.aliyun.alink.linksdk.tmp.utils.TmpEnum;
import com.aliyun.alink.linksdk.tools.ALog;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class h extends com.aliyun.alink.linksdk.tmp.device.a.d<h> {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    protected static com.aliyun.alink.linksdk.tmp.resource.a f15613n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    protected static Object f15614o = new Object();

    public h(com.aliyun.alink.linksdk.tmp.device.a aVar, DeviceBasicData deviceBasicData, DeviceConfig deviceConfig, IDevListener iDevListener) {
        super(aVar, iDevListener);
        a(aVar);
        a(deviceBasicData);
        a(deviceConfig);
    }

    @Override // com.aliyun.alink.linksdk.tmp.device.a.d, com.aliyun.alink.linksdk.tmp.device.a.a
    public synchronized boolean a() {
        com.aliyun.alink.linksdk.tmp.device.a aVar = this.f15588h;
        try {
            synchronized (f15614o) {
                try {
                    com.aliyun.alink.linksdk.tmp.resource.a aVar2 = f15613n;
                    if (aVar2 == null) {
                        f15613n = new com.aliyun.alink.linksdk.tmp.resource.a(this.f15591m.getBasicData().getProductKey(), this.f15591m.getBasicData().getDeviceName(), aVar == null ? null : aVar.d());
                    } else {
                        aVar2.a(this.f15591m.getBasicData().getProductKey(), this.f15591m.getBasicData().getDeviceName(), aVar == null ? null : aVar.d());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (Exception e10) {
            e10.printStackTrace();
        }
        if ((DeviceConfig.DeviceType.SERVER == this.f15591m.getDeviceType() || DeviceConfig.DeviceType.PROVISION_RECEIVER == this.f15591m.getDeviceType()) && DefaultServerConfig.ConnectType.isConnectContainCoap(((DefaultServerConfig) this.f15591m).getConnectType())) {
            com.aliyun.alink.linksdk.tmp.connect.b bVarA = aVar.a();
            ALog.d("[Tmp]DeviceAsyncTask", "regRes METHOD_IDENTIFIER_DEV connect+:" + bVarA);
            if (bVarA != null) {
                aVar.a(bVarA.a(TmpEnum.ConnectType.CONNECT_TYPE_COAP), "dev", false, (ITResRequestHandler) f15613n);
            }
        }
        a((Object) null, (Object) null);
        return false;
    }
}
