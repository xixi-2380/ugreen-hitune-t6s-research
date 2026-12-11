package com.aliyun.alink.linksdk.alcs.api.client;

import com.aliyun.alink.linksdk.alcs.api.utils.AlcsConstUtils;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class AlcsClientConfig<ExtraParams> {
    protected String mAccessKey;
    protected String mAccessToken;
    public int mConnectKeepType;
    public String mDataFormat;
    protected String mDeviceName;
    protected String mDstAddr;
    protected int mDstPort;
    public ExtraParams mExtraParams;
    protected int mHeartBeatTimeout = AlcsConstUtils.HEARTBEAT_DEFAULT_TIME;
    protected boolean mIsNeddAuth;
    public String mPluginId;
    protected String mProductKey;

    public String getAccessKey() {
        return this.mAccessKey;
    }

    public String getAccessToken() {
        return this.mAccessToken;
    }

    public String getDeviceName() {
        return this.mDeviceName;
    }

    public String getDstAddr() {
        return this.mDstAddr;
    }

    public int getDstPort() {
        return this.mDstPort;
    }

    public String getProductKey() {
        return this.mProductKey;
    }

    public boolean isNeddAuth() {
        return this.mIsNeddAuth;
    }

    public void setAccessKey(String str) {
        this.mAccessKey = str;
    }

    public void setAccessToken(String str) {
        this.mAccessToken = str;
    }

    public void setDeviceName(String str) {
        this.mDeviceName = str;
    }

    public void setDstAddr(String str) {
        this.mDstAddr = str;
    }

    public void setDstPort(int i3) {
        this.mDstPort = i3;
    }

    public void setIsNeddAuth(boolean z10) {
        this.mIsNeddAuth = z10;
    }

    public void setProductKey(String str) {
        this.mProductKey = str;
    }
}
