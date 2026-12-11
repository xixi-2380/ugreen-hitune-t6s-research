package com.aliyun.alink.linksdk.alcs.lpbs.a.d;

import com.aliyun.alink.linksdk.alcs.lpbs.a.e.g;
import com.aliyun.alink.linksdk.alcs.lpbs.api.PluginMgr;
import com.aliyun.alink.linksdk.alcs.lpbs.bridge.IPalConnect;
import com.aliyun.alink.linksdk.alcs.lpbs.data.PalDeviceInfo;
import com.aliyun.alink.linksdk.alcs.lpbs.listener.PalDeviceStateListener;
import com.aliyun.alink.linksdk.tools.ALog;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f15159a = "[AlcsLPBS]DeviceStateListenerMgr";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private com.aliyun.alink.linksdk.alcs.lpbs.a.b.a f15160b;
    private com.aliyun.alink.linksdk.alcs.lpbs.a.a.a c;

    public a(com.aliyun.alink.linksdk.alcs.lpbs.a.b.a aVar, com.aliyun.alink.linksdk.alcs.lpbs.a.a.a aVar2) {
        this.f15160b = aVar;
        this.c = aVar2;
    }

    public boolean a(PalDeviceInfo palDeviceInfo, PalDeviceStateListener palDeviceStateListener) {
        if (palDeviceStateListener == null || palDeviceInfo == null) {
            ALog.e(f15159a, "regDeviceStateListener listener deviceInfo null");
            return false;
        }
        g gVar = new g(palDeviceInfo, this.c, palDeviceStateListener);
        ALog.d(f15159a, "regDeviceStateListener " + palDeviceStateListener.hashCode() + " listenerProxy:" + gVar.hashCode());
        IPalConnect iPalConnectB = this.f15160b.b(palDeviceInfo.getDevId());
        if (iPalConnectB == null) {
            ALog.e(f15159a, "regDeviceStateListener connect null");
            return false;
        }
        iPalConnectB.regDeviceStateListener(PluginMgr.getInstance().toPrivatePkDn(palDeviceInfo, iPalConnectB.getPluginId()), gVar);
        return true;
    }

    public boolean b(PalDeviceInfo palDeviceInfo, PalDeviceStateListener palDeviceStateListener) {
        if (palDeviceStateListener == null || palDeviceInfo == null) {
            ALog.e(f15159a, "unregDeviceStateListener listener deviceInfo null");
            return false;
        }
        ALog.d(f15159a, "unregDeviceStateListener listener:" + palDeviceStateListener.hashCode());
        IPalConnect iPalConnectB = this.f15160b.b(palDeviceInfo.getDevId());
        if (iPalConnectB == null) {
            ALog.e(f15159a, "unregDeviceStateListener connect null");
            return false;
        }
        iPalConnectB.unregDeviceStateListener(PluginMgr.getInstance().toPrivatePkDn(palDeviceInfo, iPalConnectB.getPluginId()), palDeviceStateListener);
        return true;
    }
}
