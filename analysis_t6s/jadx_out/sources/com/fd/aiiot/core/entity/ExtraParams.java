package com.fd.aiiot.core.entity;

import androidx.appcompat.widget.d1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class ExtraParams {
    private String ossOwnerType;
    private String serviceId;

    public String getOssOwnerType() {
        return this.ossOwnerType;
    }

    public String getServiceId() {
        return this.serviceId;
    }

    public void setOssOwnerType(String str) {
        this.ossOwnerType = str;
    }

    public void setServiceId(String str) {
        this.serviceId = str;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("ExtraParams{ossOwnerType='");
        sb2.append(this.ossOwnerType);
        sb2.append("', serviceId='");
        return d1.p(this.serviceId, "'}", sb2);
    }
}
