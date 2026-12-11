package com.aliyun.alink.linksdk.tmp.device.request.propertyalias;

import com.aliyun.alink.linksdk.tmp.device.request.GateWayRequest;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class UpdatePropertyAliasRequest extends GateWayRequest {
    public String aliasId;
    public String aliasValue;
    public String iotId;

    public UpdatePropertyAliasRequest(String str, String str2, String str3) {
        this.path = "/living/alias/update";
        this.iotId = str;
        this.aliasId = str2;
        this.aliasValue = str3;
    }
}
