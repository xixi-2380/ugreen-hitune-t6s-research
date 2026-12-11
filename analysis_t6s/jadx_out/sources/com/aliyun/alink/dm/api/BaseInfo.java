package com.aliyun.alink.dm.api;

import com.aliyun.alink.dm.o.b;
import com.aliyun.alink.linksdk.channel.gateway.api.GatewayChannel;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class BaseInfo {
    public String productKey = null;
    public String deviceName = null;

    public String getDevId() {
        return this.productKey + GatewayChannel.DID_SEPARATOR + this.deviceName;
    }

    public String toString() {
        return b.a(this);
    }
}
