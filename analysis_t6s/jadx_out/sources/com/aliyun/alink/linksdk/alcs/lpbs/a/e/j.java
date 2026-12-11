package com.aliyun.alink.linksdk.alcs.lpbs.a.e;

import com.aliyun.alink.linksdk.alcs.lpbs.api.PluginMgr;
import com.aliyun.alink.linksdk.alcs.lpbs.data.PalDeviceInfo;
import com.aliyun.alink.linksdk.alcs.lpbs.data.PalProbeResult;
import com.aliyun.alink.linksdk.alcs.lpbs.listener.PalProbeListener;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class j implements PalProbeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private PalProbeListener f15203a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f15204b;

    public j(PalProbeListener palProbeListener, String str) {
        this.f15203a = palProbeListener;
        this.f15204b = str;
    }

    @Override // com.aliyun.alink.linksdk.alcs.lpbs.listener.PalProbeListener
    public void onComplete(PalDeviceInfo palDeviceInfo, PalProbeResult palProbeResult) {
        PalDeviceInfo aliIoTPkDn = PluginMgr.getInstance().toAliIoTPkDn(palDeviceInfo, this.f15204b);
        PalProbeListener palProbeListener = this.f15203a;
        if (palProbeListener != null) {
            palProbeListener.onComplete(aliIoTPkDn, palProbeResult);
        }
    }
}
