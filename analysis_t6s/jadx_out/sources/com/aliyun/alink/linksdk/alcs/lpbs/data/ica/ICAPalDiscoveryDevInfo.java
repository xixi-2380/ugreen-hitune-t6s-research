package com.aliyun.alink.linksdk.alcs.lpbs.data.ica;

import com.aliyun.alink.linksdk.alcs.lpbs.data.PalDeviceInfo;
import com.aliyun.alink.linksdk.alcs.lpbs.data.PalDiscoveryDeviceInfo;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class ICAPalDiscoveryDevInfo extends PalDiscoveryDeviceInfo {
    private boolean isPkDnNeedConvert;

    public ICAPalDiscoveryDevInfo(PalDeviceInfo palDeviceInfo, boolean z10) {
        super(palDeviceInfo);
        this.isPkDnNeedConvert = z10;
    }

    @Override // com.aliyun.alink.linksdk.alcs.lpbs.data.PalDiscoveryDeviceInfo
    public boolean isPkDnNeedConvert() {
        return this.isPkDnNeedConvert;
    }
}
