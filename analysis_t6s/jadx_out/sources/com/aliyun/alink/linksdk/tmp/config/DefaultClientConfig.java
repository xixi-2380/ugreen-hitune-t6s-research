package com.aliyun.alink.linksdk.tmp.config;

import com.aliyun.alink.linksdk.alcs.lpbs.api.AlcsPalConst;
import com.aliyun.alink.linksdk.tmp.api.DeviceBasicData;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class DefaultClientConfig extends DeviceConfig {
    public String mAccessKey;
    public String mAccessToken;
    public int mConnectKeepType;
    public String mDateFormat;

    public DefaultClientConfig(DeviceBasicData deviceBasicData) {
        setBasicData(deviceBasicData);
        this.mDeviceType = DeviceConfig.DeviceType.CLIENT;
        this.mConnectKeepType = AlcsPalConst.CONNECT_KEEP_TYPE_DYNAMIC;
    }

    public String getAccessKey() {
        return this.mAccessKey;
    }

    public String getAccessToken() {
        return this.mAccessToken;
    }

    public void setAccessKey(String str) {
        this.mAccessKey = str;
    }

    public void setAccessToken(String str) {
        this.mAccessToken = str;
    }
}
