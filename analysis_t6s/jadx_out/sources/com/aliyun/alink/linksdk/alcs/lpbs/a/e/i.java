package com.aliyun.alink.linksdk.alcs.lpbs.a.e;

import com.aliyun.alink.linksdk.alcs.lpbs.api.PluginMgr;
import com.aliyun.alink.linksdk.alcs.lpbs.data.PalDeviceInfo;
import com.aliyun.alink.linksdk.alcs.lpbs.listener.PalConnectListener;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class i implements PalConnectListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private PalConnectListener f15201a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f15202b;

    public i(PalConnectListener palConnectListener, String str) {
        this.f15201a = palConnectListener;
        this.f15202b = str;
    }

    @Override // com.aliyun.alink.linksdk.alcs.lpbs.listener.PalConnectListener
    public void onLoad(int i3, Map<String, Object> map, PalDeviceInfo palDeviceInfo) {
        PalDeviceInfo aliIoTPkDn = PluginMgr.getInstance().toAliIoTPkDn(palDeviceInfo, this.f15202b);
        PalConnectListener palConnectListener = this.f15201a;
        if (palConnectListener != null) {
            palConnectListener.onLoad(i3, map, aliIoTPkDn);
        }
    }
}
