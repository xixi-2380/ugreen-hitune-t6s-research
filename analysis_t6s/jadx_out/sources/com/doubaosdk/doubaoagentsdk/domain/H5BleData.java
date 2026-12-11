package com.doubaosdk.doubaoagentsdk.domain;

import androidx.appcompat.widget.d1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class H5BleData {
    private String cmdType;
    private String content;
    private String dataType;

    public String getCmdType() {
        return this.cmdType;
    }

    public String getContent() {
        return this.content;
    }

    public String getDataType() {
        return this.dataType;
    }

    public void setCmdType(String str) {
        this.cmdType = str;
    }

    public void setContent(String str) {
        this.content = str;
    }

    public void setDataType(String str) {
        this.dataType = str;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("H5BleData{cmdType='");
        sb2.append(this.cmdType);
        sb2.append("', dataType='");
        sb2.append(this.dataType);
        sb2.append("', content='");
        return d1.p(this.content, "'}", sb2);
    }
}
