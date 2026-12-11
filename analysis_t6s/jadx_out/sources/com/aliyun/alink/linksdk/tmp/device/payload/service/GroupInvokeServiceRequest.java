package com.aliyun.alink.linksdk.tmp.device.payload.service;

import com.aliyun.alink.linksdk.tmp.device.request.GateWayRequest;
import com.aliyun.alink.linksdk.tmp.device.request.GateWayResponse;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class GroupInvokeServiceRequest extends GateWayRequest {
    public Map<String, Object> args;
    public String controlGroupId;
    public String identifier;

    public GroupInvokeServiceRequest() {
        super(GateWayResponse.class);
        this.path = "/living/controlgroup/service/invoke";
    }
}
