package com.aliyun.alink.apiclient.model;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class DeviceResponse<T> implements Serializable {
    private String code = null;
    private String message = null;
    private T info = null;

    public String getCode() {
        return this.code;
    }

    public T getInfo() {
        return this.info;
    }

    public String getMessage() {
        return this.message;
    }

    public void setCode(String str) {
        this.code = str;
    }

    public void setInfo(T t3) {
        this.info = t3;
    }

    public void setMessage(String str) {
        this.message = str;
    }
}
