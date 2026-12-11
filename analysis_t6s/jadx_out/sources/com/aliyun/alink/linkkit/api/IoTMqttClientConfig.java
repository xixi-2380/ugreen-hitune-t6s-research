package com.aliyun.alink.linkkit.api;

import com.aliyun.alink.linksdk.cmp.connect.channel.PersistentConnectConfig;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class IoTMqttClientConfig extends PersistentConnectConfig {
    public IoTMqttClientConfig() {
    }

    public IoTMqttClientConfig(String str, String str2, String str3) {
        this.productKey = str;
        this.deviceName = str2;
        this.deviceSecret = str3;
    }
}
