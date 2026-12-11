package com.aliyun.alink.linksdk.alcs.data.ica;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class ICAConnectParams {
    public ICAAuthParams authInfo;
    public ICADeviceInfo deviceInfo;
    public String pal;

    public ICAConnectParams(ICADeviceInfo iCADeviceInfo, String str, ICAAuthParams iCAAuthParams) {
        this.deviceInfo = iCADeviceInfo;
        this.pal = str;
        this.authInfo = iCAAuthParams;
    }
}
