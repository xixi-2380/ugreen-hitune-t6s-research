package com.aliyun.alink.linksdk.alcs.lpbs.bridge.a;

import com.aliyun.alink.linksdk.alcs.data.ica.ICADiscoveryDeviceInfo;
import com.aliyun.alink.linksdk.alcs.lpbs.api.PluginMgrConfig;
import com.aliyun.alink.linksdk.alcs.lpbs.bridge.IPalAuthRegister;
import com.aliyun.alink.linksdk.alcs.lpbs.bridge.IPalBridge;
import com.aliyun.alink.linksdk.alcs.lpbs.bridge.IPalConnect;
import com.aliyun.alink.linksdk.alcs.lpbs.bridge.IPalDiscovery;
import com.aliyun.alink.linksdk.alcs.lpbs.bridge.IPalGroupConnect;
import com.aliyun.alink.linksdk.alcs.lpbs.bridge.IPalProbe;
import com.aliyun.alink.linksdk.alcs.lpbs.data.PalDeviceInfo;
import com.aliyun.alink.linksdk.alcs.lpbs.data.PalInitData;
import com.aliyun.alink.linksdk.alcs.lpbs.data.group.PalGroupInfo;
import com.aliyun.alink.linksdk.alcs.pal.ica.ICAAlcsNative;
import com.aliyun.alink.linksdk.tools.ALog;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class c implements IPalBridge {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f15237a = "[AlcsLPBS]ICAAlcsBridge";
    private PalInitData c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Map<String, ICADiscoveryDeviceInfo> f15238b = new HashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private e f15239d = new e(this);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private g f15240e = new g();

    public c(PluginMgrConfig pluginMgrConfig) {
    }

    public void a(String str, ICADiscoveryDeviceInfo iCADiscoveryDeviceInfo) {
        this.f15238b.put(str, iCADiscoveryDeviceInfo);
    }

    @Override // com.aliyun.alink.linksdk.alcs.lpbs.bridge.IPalBridge
    public void deInitBridge() {
        ALog.d(f15237a, " deInitBridge");
        ICAAlcsNative.deInitPal();
    }

    @Override // com.aliyun.alink.linksdk.alcs.lpbs.bridge.IPalBridge
    public IPalGroupConnect getGroupConnect(PalGroupInfo palGroupInfo) {
        return new com.aliyun.alink.linksdk.alcs.lpbs.bridge.a.a.a(this, palGroupInfo);
    }

    @Override // com.aliyun.alink.linksdk.alcs.lpbs.bridge.IPalBridge
    public IPalAuthRegister getPalAuthRegister() {
        return this.f15240e;
    }

    @Override // com.aliyun.alink.linksdk.alcs.lpbs.bridge.IPalBridge
    public IPalConnect getPalConnect(PalDeviceInfo palDeviceInfo) {
        return new d(this, palDeviceInfo);
    }

    @Override // com.aliyun.alink.linksdk.alcs.lpbs.bridge.IPalBridge
    public IPalDiscovery getPalDiscovery() {
        return this.f15239d;
    }

    @Override // com.aliyun.alink.linksdk.alcs.lpbs.bridge.IPalBridge
    public IPalProbe getPalProbe() {
        return new f(this);
    }

    @Override // com.aliyun.alink.linksdk.alcs.lpbs.bridge.IPalBridge
    public void initBridge(PalInitData palInitData) {
        this.c = palInitData;
        ALog.d(f15237a, " initBridge initData:" + palInitData);
        ICAAlcsNative.initPal(m.a(palInitData));
    }

    public ICADiscoveryDeviceInfo a(String str) {
        return this.f15238b.get(str);
    }
}
