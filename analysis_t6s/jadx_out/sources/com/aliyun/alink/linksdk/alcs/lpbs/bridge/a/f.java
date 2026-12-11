package com.aliyun.alink.linksdk.alcs.lpbs.bridge.a;

import com.aliyun.alink.linksdk.alcs.data.ica.ICADiscoveryDeviceInfo;
import com.aliyun.alink.linksdk.alcs.lpbs.bridge.IPalProbe;
import com.aliyun.alink.linksdk.alcs.lpbs.data.PalDeviceInfo;
import com.aliyun.alink.linksdk.alcs.lpbs.data.PalProbeResult;
import com.aliyun.alink.linksdk.alcs.lpbs.listener.PalProbeListener;
import com.aliyun.alink.linksdk.alcs.pal.ica.ICAAlcsNative;
import com.aliyun.alink.linksdk.tools.ALog;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class f implements IPalProbe {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f15253a = "[AlcsLPBS]ICAAlcsProbe";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private c f15254b;

    public f(c cVar) {
        this.f15254b = cVar;
    }

    @Override // com.aliyun.alink.linksdk.alcs.lpbs.bridge.IPalProbe
    public void probeDevice(PalDeviceInfo palDeviceInfo, PalProbeListener palProbeListener) {
        ALog.d(f15253a, "probeDevice deviceInfo:" + palDeviceInfo + " listener:" + palProbeListener);
        if (palProbeListener == null) {
            ALog.d(f15253a, "probeDevice listener null");
            return;
        }
        ICADiscoveryDeviceInfo iCADiscoveryDeviceInfoA = this.f15254b.a(palDeviceInfo.getDevId());
        if (iCADiscoveryDeviceInfoA != null) {
            ICAAlcsNative.probeDevice(iCADiscoveryDeviceInfoA.addr, iCADiscoveryDeviceInfoA.port, iCADiscoveryDeviceInfoA.deviceInfo, new l(palDeviceInfo, palProbeListener));
        } else {
            ALog.e(f15253a, "probeDevice icaDiscoveryDeviceInfo null");
            palProbeListener.onComplete(palDeviceInfo, new PalProbeResult(2));
        }
    }
}
