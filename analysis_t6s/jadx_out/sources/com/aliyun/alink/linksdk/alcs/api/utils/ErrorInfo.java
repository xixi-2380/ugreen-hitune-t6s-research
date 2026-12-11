package com.aliyun.alink.linksdk.alcs.api.utils;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class ErrorInfo {
    protected int mErrorCode;
    protected String mErrorMsg;

    public ErrorInfo(int i3, String str) {
        this.mErrorCode = i3;
        this.mErrorMsg = str;
    }

    public int getErrorCode() {
        return this.mErrorCode;
    }

    public String getErrorMsg() {
        return this.mErrorMsg;
    }

    public void setErrorCode(int i3) {
        this.mErrorCode = i3;
    }

    public void setErrorMsg(String str) {
        this.mErrorMsg = str;
    }
}
