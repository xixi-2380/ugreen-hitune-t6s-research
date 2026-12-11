package com.aliyun.alink.linksdk.alcs.data.ica;

import com.aliyun.alink.linksdk.alcs.pal.ica.ICADiscoveryListener;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class ICADiscoveryDeviceInfo {
    public String addr;
    public ICADeviceInfo deviceInfo;
    public String pal;
    public int port;
    public String tslData;

    public ICADiscoveryDeviceInfo(ICADeviceInfo iCADeviceInfo, String str, int i3, String str2) {
        this.deviceInfo = iCADeviceInfo;
        this.addr = str;
        this.port = i3;
        this.pal = str2;
    }

    public boolean isDataNeedConvert() {
        return ICADiscoveryListener.PAL_DLCP_RAW.equalsIgnoreCase(this.pal) || ICADiscoveryListener.PAL_LINKKIT_RAW.equalsIgnoreCase(this.pal);
    }

    public boolean isDataToCloud() {
        return ICADiscoveryListener.PAL_DLCP_RAW.equalsIgnoreCase(this.pal);
    }

    public boolean isPkDnNeedConvert() {
        return ICADiscoveryListener.PAL_DLCP_RAW.equalsIgnoreCase(this.pal);
    }
}
