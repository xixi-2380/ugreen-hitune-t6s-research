package com.aliyun.alink.linksdk.channel.gateway.api.subdevice;

import android.text.TextUtils;
import com.aliyun.alink.linksdk.channel.gateway.api.GatewayChannel;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class SubDeviceInfo {
    public String deviceName;
    public SubDeviceLoginState loginState = SubDeviceLoginState.OFFLINE;
    public String productKey;

    public SubDeviceInfo() {
    }

    public boolean checkValid() {
        return (TextUtils.isEmpty(this.productKey) || TextUtils.isEmpty(this.deviceName)) ? false : true;
    }

    public String getDeviceId() {
        return this.productKey + GatewayChannel.DID_SEPARATOR + this.deviceName;
    }

    public SubDeviceInfo(String str, String str2) {
        this.productKey = str;
        this.deviceName = str2;
    }
}
