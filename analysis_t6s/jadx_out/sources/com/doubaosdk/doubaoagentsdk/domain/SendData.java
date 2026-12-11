package com.doubaosdk.doubaoagentsdk.domain;

import androidx.appcompat.widget.d1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class SendData {
    private String data;
    private String sid;
    private long ver;

    public SendData(String str, String str2) {
        this.sid = str;
        this.data = str2;
    }

    public String getData() {
        return this.data;
    }

    public String getSid() {
        return this.sid;
    }

    public long getVer() {
        return this.ver;
    }

    public void setData(String str) {
        this.data = str;
    }

    public void setSid(String str) {
        this.sid = str;
    }

    public void setVer(long j) {
        this.ver = j;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("SendData{sid='");
        sb2.append(this.sid);
        sb2.append("', data='");
        sb2.append(this.data);
        sb2.append("', ver=");
        return d1.s(sb2, this.ver, '}');
    }
}
