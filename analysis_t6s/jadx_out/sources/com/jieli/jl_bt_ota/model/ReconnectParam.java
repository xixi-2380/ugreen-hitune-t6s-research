package com.jieli.jl_bt_ota.model;

import D0.c;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class ReconnectParam {
    private int flag;
    private final String originalAddress;
    private final String reconnectAddress;
    private int state;
    private final int way;

    public ReconnectParam(String str, int i3, String str2) {
        this.originalAddress = str;
        this.way = i3;
        this.reconnectAddress = str2;
    }

    public int getFlag() {
        return this.flag;
    }

    public String getOriginalAddress() {
        return this.originalAddress;
    }

    public String getReconnectAddress() {
        return this.reconnectAddress;
    }

    public int getWay() {
        return this.way;
    }

    public void setFlag(int i3) {
        this.flag = i3;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("ReconnectParam{originalAddress='");
        sb2.append(this.originalAddress);
        sb2.append("', way=");
        sb2.append(this.way);
        sb2.append(", reconnectAddress='");
        sb2.append(this.reconnectAddress);
        sb2.append("', flag=");
        return c.m(sb2, this.flag, '}');
    }
}
