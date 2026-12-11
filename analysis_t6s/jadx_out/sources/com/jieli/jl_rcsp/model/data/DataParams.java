package com.jieli.jl_rcsp.model.data;

import D0.c;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class DataParams {
    private final int dataType;
    private int receiveLimit;
    private int sendLimit;
    private final int version;
    private final int way;

    public DataParams(int i3, int i10, int i11, int i12, int i13) {
        this.way = i3;
        this.dataType = i10;
        this.version = i11;
        setSendLimit(i12).setReceiveLimit(i13);
    }

    public int getDataType() {
        return this.dataType;
    }

    public int getReceiveLimit() {
        return this.receiveLimit;
    }

    public int getSendLimit() {
        return this.sendLimit;
    }

    public int getVersion() {
        return this.version;
    }

    public int getWay() {
        return this.way;
    }

    public DataParams setReceiveLimit(int i3) {
        this.receiveLimit = i3;
        return this;
    }

    public DataParams setSendLimit(int i3) {
        this.sendLimit = i3;
        return this;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("DataParams{dataType=");
        sb2.append(this.dataType);
        sb2.append(", version=");
        sb2.append(this.version);
        sb2.append(", sendLimit=");
        sb2.append(this.sendLimit);
        sb2.append(", receiveLimit=");
        return c.m(sb2, this.receiveLimit, '}');
    }
}
