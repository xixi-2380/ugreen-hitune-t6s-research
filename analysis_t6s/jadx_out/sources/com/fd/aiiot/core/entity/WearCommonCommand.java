package com.fd.aiiot.core.entity;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class WearCommonCommand implements Serializable {
    private String cmdIdentifier;
    private int code;
    private String data;
    private String message;
    private String trackId;

    public String getCmdIdentifier() {
        return this.cmdIdentifier;
    }

    public int getCode() {
        return this.code;
    }

    public String getData() {
        return this.data;
    }

    public String getMessage() {
        return this.message;
    }

    public String getTrackId() {
        return this.trackId;
    }

    public void setCmdIdentifier(String str) {
        this.cmdIdentifier = str;
    }

    public void setCode(int i3) {
        this.code = i3;
    }

    public void setData(String str) {
        this.data = str;
    }

    public void setMessage(String str) {
        this.message = str;
    }

    public void setTrackId(String str) {
        this.trackId = str;
    }
}
