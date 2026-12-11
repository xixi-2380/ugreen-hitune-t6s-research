package com.aliyun.alink.linksdk.alcs.data.ica;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class ICARspMessage {
    public static final int IS_NOTIFY = 1;
    public static final int NOT_NOTIFY = 0;
    public int cbContext;
    public int code;
    public ICADeviceInfo deviceInfo;
    public byte[] payload;

    public ICARspMessage(int i3) {
        this.code = i3;
    }

    public ICARspMessage() {
    }
}
