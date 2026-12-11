package com.aliyun.alink.linksdk.tmp.device.payload.service;

import com.aliyun.alink.linksdk.tmp.device.request.GateWayRequest;
import com.aliyun.alink.linksdk.tmp.device.request.GateWayResponse;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class BatchInvokeServiceRequest extends GateWayRequest {
    public Map<String, Object> args;
    public List<DeviceItem> deviceList;
    public String identifier;

    public BatchInvokeServiceRequest() {
        super(GateWayResponse.class);
        this.path = "/living/device/service/batch/invoke";
        this.deviceList = new ArrayList();
    }
}
