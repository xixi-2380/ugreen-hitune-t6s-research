package com.aliyun.alink.linksdk.tmp.device.request.other;

import com.aliyun.alink.linksdk.tmp.device.request.GateWayRequest;
import com.aliyun.alink.linksdk.tmp.device.request.GateWayResponse;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class GetDeviceNetTypesSupportedRequest extends GateWayRequest {
    public String iotId;
    public String productKey;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class GetDeviceNetTypesSupportedResponse extends GateWayResponse<List<String>> {
    }

    public GetDeviceNetTypesSupportedRequest(String str, String str2) {
        super(GetDeviceNetTypesSupportedResponse.class);
        this.path = "/living/device/net/type/get";
        this.productKey = str;
        this.iotId = str2;
    }
}
