package com.aliyun.alink.linksdk.alcs.lpbs.a.e;

import com.aliyun.alink.linksdk.alcs.lpbs.api.PluginMgr;
import com.aliyun.alink.linksdk.alcs.lpbs.data.PalDeviceInfo;
import com.aliyun.alink.linksdk.alcs.lpbs.listener.PalDeviceStateListener;
import com.aliyun.alink.linksdk.tools.ALog;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class g implements PalDeviceStateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f15196a = "[AlcsLPBS]PalDevStateListenerProxy";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private PalDeviceStateListener f15197b;
    private PalDeviceInfo c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.aliyun.alink.linksdk.alcs.lpbs.a.a.a f15198d;

    public g(PalDeviceInfo palDeviceInfo, com.aliyun.alink.linksdk.alcs.lpbs.a.a.a aVar, PalDeviceStateListener palDeviceStateListener) {
        this.f15197b = palDeviceStateListener;
        this.c = palDeviceInfo;
        this.f15198d = aVar;
    }

    @Override // com.aliyun.alink.linksdk.alcs.lpbs.listener.PalDeviceStateListener
    public void onDeviceStateChange(PalDeviceInfo palDeviceInfo, int i3) {
        if (palDeviceInfo == null) {
            ALog.e(f15196a, "deviceInfo null state:" + i3);
            return;
        }
        ALog.d(f15196a, "onDeviceStateChange deviceInfo:" + palDeviceInfo.toString() + " state:" + i3 + " mDeviceInfo:" + this.c.toString());
        PalDeviceStateListener palDeviceStateListener = this.f15197b;
        if (palDeviceStateListener != null) {
            palDeviceStateListener.onDeviceStateChange(this.c, i3);
        }
        if (i3 == 0 && PluginMgr.getInstance().isDataToCloud(this.c)) {
            this.f15198d.a(this.c);
        }
    }
}
