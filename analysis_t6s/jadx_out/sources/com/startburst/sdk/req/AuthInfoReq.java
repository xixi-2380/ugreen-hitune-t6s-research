package com.startburst.sdk.req;

import com.google.gson.Gson;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public class AuthInfoReq {
    private String appId;

    public AuthInfoReq(String str) {
        this.appId = str;
    }

    public String getAppId() {
        return this.appId;
    }

    public void setAppId(String str) {
        this.appId = str;
    }

    public String toJson() {
        return new Gson().toJson(this);
    }
}
