package com.aliyun.alink.linksdk.tmp.device.request.auth;

import com.aliyun.alink.linksdk.tmp.device.request.GateWayRequest;
import com.aliyun.alink.linksdk.tmp.device.request.GateWayResponse;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class NotifyAccessInfoRequest extends GateWayRequest {
    public String deviceName;
    public String iotId;
    public String productKey;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class NotifyAccessInfoResponse extends GateWayResponse<Boolean> {
    }

    public NotifyAccessInfoRequest(String str, String str2, String str3) {
        super(NotifyAccessInfoResponse.class);
        this.path = "/living/device/localcontrol/accessinfo/sync/notify";
        this.productKey = str;
        this.deviceName = str2;
        this.iotId = str3;
    }
}
