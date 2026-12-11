package com.aliyun.alink.linksdk.alcs.lpbs.a.e;

import com.aliyun.alink.linksdk.alcs.lpbs.api.PluginMgr;
import com.aliyun.alink.linksdk.alcs.lpbs.component.auth.IAuthProvider;
import com.aliyun.alink.linksdk.alcs.lpbs.component.cloud.ICloudChannelFactory;
import com.aliyun.alink.linksdk.alcs.lpbs.data.PalDeviceInfo;
import com.aliyun.alink.linksdk.alcs.lpbs.listener.PalDeviceStateListener;
import com.aliyun.alink.linksdk.alcs.lpbs.plugin.IPlugin;
import com.aliyun.alink.linksdk.tools.ALog;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class l extends e {
    private static final String c = "[AlcsLPBS]RegisterLayer";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private com.aliyun.alink.linksdk.alcs.lpbs.a.a.a f15207a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private com.aliyun.alink.linksdk.alcs.lpbs.a.d.a f15208b;

    public l(com.aliyun.alink.linksdk.alcs.lpbs.a.d.a aVar, com.aliyun.alink.linksdk.alcs.lpbs.a.a.a aVar2, e eVar) {
        super(eVar);
        this.f15207a = aVar2;
        this.f15208b = aVar;
    }

    @Override // com.aliyun.alink.linksdk.alcs.lpbs.a.e.e, com.aliyun.alink.linksdk.alcs.lpbs.api.IAlcsPal
    public boolean regAuthProvider(String str, IAuthProvider iAuthProvider) {
        IPlugin pluginByPluginId = PluginMgr.getInstance().getPluginByPluginId(str);
        ALog.d(c, "regAuthProvider pluginId:" + str + " provider:" + iAuthProvider + " plugin:" + pluginByPluginId);
        if (pluginByPluginId == null || pluginByPluginId.getPalBridge().getPalAuthRegister() == null) {
            return true;
        }
        pluginByPluginId.getPalBridge().getPalAuthRegister().setAuthProvider(iAuthProvider);
        return true;
    }

    @Override // com.aliyun.alink.linksdk.alcs.lpbs.a.e.e, com.aliyun.alink.linksdk.alcs.lpbs.api.IAlcsPal
    public void regCloudChannelFactory(ICloudChannelFactory iCloudChannelFactory) {
        ALog.d(c, "regCloudChannelFactory mChannelMgr:" + this.f15207a + " factory:" + iCloudChannelFactory);
        this.f15207a.a(iCloudChannelFactory);
    }

    @Override // com.aliyun.alink.linksdk.alcs.lpbs.a.e.e, com.aliyun.alink.linksdk.alcs.lpbs.bridge.IPalConnect
    public boolean regDeviceStateListener(PalDeviceInfo palDeviceInfo, PalDeviceStateListener palDeviceStateListener) {
        ALog.d(c, "regDeviceStateListener mDevStateListenerMgr:" + this.f15208b + " listener:" + palDeviceStateListener);
        return this.f15208b.a(palDeviceInfo, palDeviceStateListener);
    }

    @Override // com.aliyun.alink.linksdk.alcs.lpbs.a.e.e, com.aliyun.alink.linksdk.alcs.lpbs.bridge.IPalConnect
    public boolean unregDeviceStateListener(PalDeviceInfo palDeviceInfo, PalDeviceStateListener palDeviceStateListener) {
        ALog.d(c, "unregDeviceStateListener mDevStateListenerMgr:" + this.f15208b + " listener:" + palDeviceStateListener);
        return this.f15208b.b(palDeviceInfo, palDeviceStateListener);
    }
}
