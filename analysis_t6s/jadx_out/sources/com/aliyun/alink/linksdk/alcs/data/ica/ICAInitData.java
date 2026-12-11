package com.aliyun.alink.linksdk.alcs.data.ica;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class ICAInitData {
    public ICADeviceInfo deviceInfo;
    public int role;

    public ICAInitData(String str, String str2, int i3) {
        this.deviceInfo = new ICADeviceInfo(str, str2);
        this.role = i3;
    }
}
