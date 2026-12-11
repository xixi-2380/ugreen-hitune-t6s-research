package com.startburst.sdk.core.auth.model;

import androidx.appcompat.widget.d1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public class DeviceRegisterRespBean {
    private int code;
    private String deviceName;
    private String deviceSecret;
    private String failReason;
    private String msg;
    private String productKey;
    private String requestId;

    public int getCode() {
        return this.code;
    }

    public String getDeviceName() {
        return this.deviceName;
    }

    public String getDeviceSecret() {
        return this.deviceSecret;
    }

    public String getFailReason() {
        return this.failReason;
    }

    public String getMsg() {
        return this.msg;
    }

    public String getProductKey() {
        return this.productKey;
    }

    public String getRequestId() {
        return this.requestId;
    }

    public void setCode(int i3) {
        this.code = i3;
    }

    public void setDeviceName(String str) {
        this.deviceName = str;
    }

    public void setDeviceSecret(String str) {
        this.deviceSecret = str;
    }

    public void setFailReason(String str) {
        this.failReason = str;
    }

    public void setMsg(String str) {
        this.msg = str;
    }

    public void setProductKey(String str) {
        this.productKey = str;
    }

    public void setRequestId(String str) {
        this.requestId = str;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("DeviceResponse{code=");
        sb2.append(this.code);
        sb2.append(", msg='");
        sb2.append(this.msg);
        sb2.append("', failReason='");
        sb2.append(this.failReason);
        sb2.append("', requestId='");
        sb2.append(this.requestId);
        sb2.append("', productKey='");
        sb2.append(this.productKey);
        sb2.append("', deviceName='");
        sb2.append(this.deviceName);
        sb2.append("', deviceSecret='");
        return d1.p(this.deviceSecret, "'}", sb2);
    }
}
