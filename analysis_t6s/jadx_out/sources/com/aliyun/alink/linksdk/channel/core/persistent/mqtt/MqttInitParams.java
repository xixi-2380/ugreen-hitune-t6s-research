package com.aliyun.alink.linksdk.channel.core.persistent.mqtt;

import android.text.TextUtils;
import com.aliyun.alink.linksdk.channel.core.persistent.PersistentInitParams;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class MqttInitParams extends PersistentInitParams {
    public String deviceName;
    public String deviceSecret;
    public String productKey;
    public String productSecret;
    public boolean receiveOfflineMsg;
    public String registerType;
    public int secureMode;

    public MqttInitParams(String str, String str2, String str3) {
        this.secureMode = 2;
        this.receiveOfflineMsg = false;
        this.productKey = str;
        this.deviceName = str2;
        this.deviceSecret = str3;
    }

    public boolean checkValid() {
        return (TextUtils.isEmpty(this.productKey) || TextUtils.isEmpty(this.deviceName)) ? false : true;
    }

    public MqttInitParams(String str, String str2, String str3, String str4, int i3) {
        this.receiveOfflineMsg = false;
        this.productKey = str;
        this.productSecret = str2;
        this.deviceName = str3;
        this.deviceSecret = str4;
        this.secureMode = i3;
    }
}
