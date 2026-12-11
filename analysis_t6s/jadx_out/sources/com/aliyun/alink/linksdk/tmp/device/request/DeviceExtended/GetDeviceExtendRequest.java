package com.aliyun.alink.linksdk.tmp.device.request.DeviceExtended;

import com.aliyun.alink.linksdk.tmp.device.request.GateWayRequest;
import com.aliyun.alink.linksdk.tmp.device.request.GateWayResponse;
import com.quick.qt.commonsdk.BuildConfig;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class GetDeviceExtendRequest extends GateWayRequest {
    public String dataKey;
    public String iotId;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class DeviceExtendGetResponse extends GateWayResponse<String> {
    }

    public GetDeviceExtendRequest(String str, String str2) {
        super(DeviceExtendGetResponse.class);
        this.path = "/thing/extended/property/get";
        this.version = BuildConfig.VERSION_NAME;
        this.iotId = str;
        this.dataKey = str2;
    }
}
