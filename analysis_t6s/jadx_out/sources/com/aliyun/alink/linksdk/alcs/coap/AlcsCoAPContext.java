package com.aliyun.alink.linksdk.alcs.coap;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class AlcsCoAPContext {
    protected String mAddress;
    protected long mContextId;
    protected int mPort;
    protected int mWaitTime;

    public String getAddress() {
        return this.mAddress;
    }

    public long getContextId() {
        return this.mContextId;
    }

    public int getPort() {
        return this.mPort;
    }

    public int getWaitTime() {
        return this.mWaitTime;
    }

    public void setAddress(String str) {
        this.mAddress = str;
    }

    public void setContextId(long j) {
        this.mContextId = j;
    }

    public void setPort(int i3) {
        this.mPort = i3;
    }

    public void setWaitTime(int i3) {
        this.mWaitTime = i3;
    }
}
