package com.aliyun.alink.linksdk.tmp.device.a.d;

import com.aliyun.alink.linksdk.cmp.manager.connect.IRegisterConnectListener;
import com.aliyun.alink.linksdk.tmp.config.DefaultServerConfig;
import com.aliyun.alink.linksdk.tmp.config.DeviceConfig;
import com.aliyun.alink.linksdk.tmp.listener.IDevListener;
import com.aliyun.alink.linksdk.tmp.utils.CloudUtils;
import com.aliyun.alink.linksdk.tools.AError;
import com.aliyun.alink.linksdk.tools.ALog;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class c extends com.aliyun.alink.linksdk.tmp.device.a.d<c> {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    protected static final String f15604n = "[Tmp]CreateMqttConnectTask";

    public c(DeviceConfig deviceConfig, IDevListener iDevListener) {
        super(null, iDevListener);
        a(deviceConfig);
    }

    @Override // com.aliyun.alink.linksdk.tmp.device.a.d, com.aliyun.alink.linksdk.tmp.device.a.a
    public boolean a() {
        DeviceConfig deviceConfig = this.f15591m;
        if (deviceConfig == null || !(deviceConfig instanceof DefaultServerConfig)) {
            ALog.d(f15604n, "action mConfig null or not server return ");
            a((Object) null, (Object) null);
            return true;
        }
        ALog.d(f15604n, "action mConfig");
        DefaultServerConfig defaultServerConfig = (DefaultServerConfig) this.f15591m;
        CloudUtils.registerPersistentConnect(defaultServerConfig.mIotProductKey, defaultServerConfig.mIotDeviceName, defaultServerConfig.mIotSecret, new IRegisterConnectListener() { // from class: com.aliyun.alink.linksdk.tmp.device.a.d.c.1
            @Override // com.aliyun.alink.linksdk.cmp.core.listener.IBaseListener
            public void onFailure(AError aError) {
                if (514 != aError.getCode()) {
                    ALog.e(c.f15604n, "action onFailure aError:" + aError);
                }
                c.this.a((Object) null, (Object) null);
            }

            @Override // com.aliyun.alink.linksdk.cmp.core.listener.IBaseListener
            public void onSuccess() {
                ALog.d(c.f15604n, "action onSuccess");
                c.this.a((Object) null, (Object) null);
            }
        });
        return true;
    }
}
