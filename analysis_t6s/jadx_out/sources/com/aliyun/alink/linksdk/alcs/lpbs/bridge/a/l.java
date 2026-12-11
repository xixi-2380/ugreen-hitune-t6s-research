package com.aliyun.alink.linksdk.alcs.lpbs.bridge.a;

import com.aliyun.alink.linksdk.alcs.api.ICAProbeListener;
import com.aliyun.alink.linksdk.alcs.data.ica.ICADeviceInfo;
import com.aliyun.alink.linksdk.alcs.lpbs.data.PalDeviceInfo;
import com.aliyun.alink.linksdk.alcs.lpbs.data.PalProbeResult;
import com.aliyun.alink.linksdk.alcs.lpbs.listener.PalProbeListener;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class l implements ICAProbeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private PalProbeListener f15268a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private PalDeviceInfo f15269b;

    public l(PalDeviceInfo palDeviceInfo, PalProbeListener palProbeListener) {
        this.f15268a = palProbeListener;
        this.f15269b = palDeviceInfo;
    }

    @Override // com.aliyun.alink.linksdk.alcs.api.ICAProbeListener
    public void onComplete(ICADeviceInfo iCADeviceInfo, int i3) {
        PalProbeListener palProbeListener = this.f15268a;
        if (palProbeListener != null) {
            palProbeListener.onComplete(this.f15269b, new PalProbeResult(i3, "iot_ica"));
        }
    }
}
