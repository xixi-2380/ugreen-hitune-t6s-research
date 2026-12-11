package com.aliyun.linksdk.alcs;

import java.net.InetAddress;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class DiscoveryDeviceInfo {
    private InetAddress address;
    private String payload;
    private int port;

    public InetAddress getAddress() {
        return this.address;
    }

    public String getPayload() {
        return this.payload;
    }

    public int getPort() {
        return this.port;
    }

    public void setAddress(InetAddress inetAddress) {
        this.address = inetAddress;
    }

    public void setPayload(String str) {
        this.payload = str;
    }

    public void setPort(int i3) {
        this.port = i3;
    }
}
