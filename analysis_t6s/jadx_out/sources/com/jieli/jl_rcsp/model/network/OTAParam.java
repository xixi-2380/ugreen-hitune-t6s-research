package com.jieli.jl_rcsp.model.network;

import D0.c;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class OTAParam {
    private byte[] otaData;
    private String otaFilePath;

    public OTAParam(byte[] bArr) {
        this(null, bArr);
    }

    public byte[] getOtaData() {
        return this.otaData;
    }

    public String getOtaFilePath() {
        return this.otaFilePath;
    }

    public OTAParam setOtaData(byte[] bArr) {
        this.otaData = bArr;
        return this;
    }

    public OTAParam setOtaFilePath(String str) {
        this.otaFilePath = str;
        return this;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("OTAParam{otaFilePath='");
        sb2.append(this.otaFilePath);
        sb2.append("', otaData=");
        byte[] bArr = this.otaData;
        return c.m(sb2, bArr == null ? 0 : bArr.length, '}');
    }

    public OTAParam(String str) {
        this(str, null);
    }

    public OTAParam(String str, byte[] bArr) {
        this.otaFilePath = str;
        this.otaData = bArr;
    }
}
