package com.aliyun.alink.linksdk.tmp.device.request.auth;

import com.aliyun.alink.linksdk.tmp.device.request.GateWayRequest;
import com.aliyun.alink.linksdk.tmp.device.request.GateWayResponse;
import com.quick.qt.commonsdk.BuildConfig;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class GetByAccountAndDevRequest extends GateWayRequest {
    public String iotId;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class GetByAccountAndDevData {
        public String deviceName;
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class GetByAccountAndDevResponse extends GateWayResponse<GetByAccountAndDevData> {
    }

    public GetByAccountAndDevRequest(String str) {
        super(GetByAccountAndDevResponse.class);
        this.path = "/uc/getByAccountAndDev";
        this.version = BuildConfig.VERSION_NAME;
        this.iotId = str;
    }
}
