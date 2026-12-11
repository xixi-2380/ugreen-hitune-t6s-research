package com.aliyun.alink.linksdk.tmp.devicemodel;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class Profile {
    public String addr;
    private String deviceName;
    public int port;
    private String productKey;

    public String getName() {
        return this.deviceName;
    }

    public String getProdKey() {
        return this.productKey;
    }

    public void setName(String str) {
        this.deviceName = str;
    }

    public void setProdKey(String str) {
        this.productKey = str;
    }
}
