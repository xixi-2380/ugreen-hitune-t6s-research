package com.aliyun.alink.linksdk.tmp.device.payload.discovery;

import com.aliyun.alink.linksdk.tmp.device.payload.CommonRequestPayload;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class DevNotifyRequestPayload extends CommonRequestPayload<DiscoveryResponsePayload.DiscoveryResponseData> {
    /* JADX WARN: Type inference failed for: r0v1, types: [T, com.aliyun.alink.linksdk.tmp.device.payload.discovery.DiscoveryResponsePayload$DiscoveryResponseData] */
    public DevNotifyRequestPayload() {
        super(null, null);
        this.params = new DiscoveryResponsePayload.DiscoveryResponseData();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setDeviceModel(String str) {
        ((DiscoveryResponsePayload.DiscoveryResponseData) this.params).setDeviceModel(str);
    }
}
