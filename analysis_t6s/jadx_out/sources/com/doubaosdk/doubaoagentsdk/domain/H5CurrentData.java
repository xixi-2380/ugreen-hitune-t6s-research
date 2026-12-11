package com.doubaosdk.doubaoagentsdk.domain;

import androidx.appcompat.widget.d1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class H5CurrentData {
    private String action;
    private String channel;
    private String params;

    public String getAction() {
        return this.action;
    }

    public String getChannel() {
        return this.channel;
    }

    public String getParams() {
        return this.params;
    }

    public void setAction(String str) {
        this.action = str;
    }

    public void setChannel(String str) {
        this.channel = str;
    }

    public void setParams(String str) {
        this.params = str;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("H5CurrentData{channel='");
        sb2.append(this.channel);
        sb2.append("', action='");
        sb2.append(this.action);
        sb2.append("', params='");
        return d1.p(this.params, "'}", sb2);
    }
}
