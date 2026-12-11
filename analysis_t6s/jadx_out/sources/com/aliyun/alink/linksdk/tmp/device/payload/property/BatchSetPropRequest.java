package com.aliyun.alink.linksdk.tmp.device.payload.property;

import com.aliyun.alink.linksdk.tmp.device.payload.service.DeviceItem;
import com.aliyun.alink.linksdk.tmp.device.request.GateWayRequest;
import com.aliyun.alink.linksdk.tmp.device.request.GateWayResponse;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class BatchSetPropRequest extends GateWayRequest {
    public List<DeviceItem> deviceList;
    public Object items;

    public BatchSetPropRequest() {
        super(GateWayResponse.class);
        this.path = "/living/device/properties/batch/set";
        this.deviceList = new ArrayList();
    }
}
