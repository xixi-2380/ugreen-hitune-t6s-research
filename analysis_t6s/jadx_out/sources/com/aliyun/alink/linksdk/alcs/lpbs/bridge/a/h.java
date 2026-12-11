package com.aliyun.alink.linksdk.alcs.lpbs.bridge.a;

import com.aliyun.alink.linksdk.alcs.api.ICAConnectListener;
import com.aliyun.alink.linksdk.alcs.data.ica.ICADeviceInfo;
import com.aliyun.alink.linksdk.alcs.lpbs.data.PalDeviceInfo;
import com.aliyun.alink.linksdk.alcs.lpbs.listener.PalConnectListener;
import com.aliyun.alink.linksdk.tools.ALog;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class h implements ICAConnectListener {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f15256b = "[AlcsLPBS]ICAConnectListenerWrapper";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected PalConnectListener f15257a;

    public h(PalConnectListener palConnectListener) {
        this.f15257a = palConnectListener;
    }

    @Override // com.aliyun.alink.linksdk.alcs.api.ICAConnectListener
    public void onLoad(int i3, String str, ICADeviceInfo iCADeviceInfo) {
        ALog.d(f15256b, "onLoad errorCode:" + i3 + " deviceInfo:" + iCADeviceInfo);
        if (i3 == 200) {
            i3 = 0;
        }
        PalConnectListener palConnectListener = this.f15257a;
        if (palConnectListener != null) {
            palConnectListener.onLoad(i3, null, new PalDeviceInfo(iCADeviceInfo.productKey, iCADeviceInfo.deviceName));
        }
    }
}
