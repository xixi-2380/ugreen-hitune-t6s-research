package com.startburst.sdk.core.auth.model;

import androidx.appcompat.widget.d1;
import com.google.gson.annotations.SerializedName;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public class GetTokenResponseBean {
    private String appId;
    private int code;
    private long expireTime;
    private String failReason;
    private String msg;
    private String requestId;

    @SerializedName("Token")
    private String token;

    public String getAppId() {
        return this.appId;
    }

    public int getCode() {
        return this.code;
    }

    public long getExpireTime() {
        return this.expireTime;
    }

    public String getFailReason() {
        return this.failReason;
    }

    public String getMsg() {
        return this.msg;
    }

    public String getRequestId() {
        return this.requestId;
    }

    public String getToken() {
        return this.token;
    }

    public void setAppId(String str) {
        this.appId = str;
    }

    public void setCode(int i3) {
        this.code = i3;
    }

    public void setExpireTime(long j) {
        this.expireTime = j;
    }

    public void setFailReason(String str) {
        this.failReason = str;
    }

    public void setMsg(String str) {
        this.msg = str;
    }

    public void setRequestId(String str) {
        this.requestId = str;
    }

    public void setToken(String str) {
        this.token = str;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("AuthResponse{code=");
        sb2.append(this.code);
        sb2.append(", msg='");
        sb2.append(this.msg);
        sb2.append("', failReason='");
        sb2.append(this.failReason);
        sb2.append("', requestId='");
        sb2.append(this.requestId);
        sb2.append("', appId='");
        sb2.append(this.appId);
        sb2.append("', token='");
        sb2.append(this.token);
        sb2.append("', expireTime=");
        return d1.s(sb2, this.expireTime, '}');
    }
}
