package com.aliyun.alink.linksdk.alcs.data.ica;

import android.text.TextUtils;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class ICADeviceInfo {
    public String deviceName;
    public String ip;
    public String productKey;

    public ICADeviceInfo(String str, String str2) {
        this(str, str2, null);
    }

    public String getDevId() {
        if (TextUtils.isEmpty(this.productKey)) {
            return this.deviceName;
        }
        return this.productKey + this.deviceName;
    }

    public String toString() {
        return this.productKey + this.deviceName;
    }

    public ICADeviceInfo(String str, String str2, String str3) {
        this.productKey = str;
        this.deviceName = str2;
        this.ip = str3;
    }
}
