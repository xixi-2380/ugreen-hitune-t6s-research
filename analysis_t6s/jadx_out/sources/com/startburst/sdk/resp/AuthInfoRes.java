package com.startburst.sdk.resp;

import com.google.gson.annotations.SerializedName;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public class AuthInfoRes {

    @SerializedName("appId")
    private String appId;
    private String businessSign;
    private String deviceName;

    @SerializedName("expireTime")
    private Long expireTime;

    @SerializedName("host")
    private String host;
    private String productKey;

    @SerializedName("token")
    private String token;

    @SerializedName("urlParams")
    private String urlParams;

    public String getAppId() {
        return this.appId;
    }

    public String getBusinessSign() {
        return this.businessSign;
    }

    public String getDeviceName() {
        return this.deviceName;
    }

    public Long getExpireTime() {
        return this.expireTime;
    }

    public String getHost() {
        return this.host;
    }

    public String getProductKey() {
        return this.productKey;
    }

    public String getToken() {
        return this.token;
    }

    public String getUrlParams() {
        return this.urlParams;
    }

    public void setAppId(String str) {
        this.appId = str;
    }

    public void setBusinessSign(String str) {
        this.businessSign = str;
    }

    public void setDeviceName(String str) {
        this.deviceName = str;
    }

    public void setExpireTime(Long l3) {
        this.expireTime = l3;
    }

    public void setHost(String str) {
        this.host = str;
    }

    public void setProductKey(String str) {
        this.productKey = str;
    }

    public void setToken(String str) {
        this.token = str;
    }

    public void setUrlParams(String str) {
        this.urlParams = str;
    }
}
