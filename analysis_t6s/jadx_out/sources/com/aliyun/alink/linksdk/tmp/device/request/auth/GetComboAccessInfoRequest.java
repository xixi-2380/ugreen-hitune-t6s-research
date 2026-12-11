package com.aliyun.alink.linksdk.tmp.device.request.auth;

import com.aliyun.alink.linksdk.tmp.device.request.GateWayRequest;
import com.aliyun.alink.linksdk.tmp.device.request.GateWayResponse;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class GetComboAccessInfoRequest extends GateWayRequest {
    public String deviceName;
    public String iotId;
    public String productKey;
    public boolean reissue;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class AccessInfo {
        public String accessKey;
        public String accessToken;
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class GetComboAccessInfoData {
        public AccessInfo accessInfo;
        public syncAccessInfo syncAccessInfo;
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class GetComboAccessInfoResponse extends GateWayResponse<GetComboAccessInfoData> {
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class syncAccessInfo extends AccessInfo {
        public String authCode;
    }

    public GetComboAccessInfoRequest(String str, String str2, String str3) {
        super(GetComboAccessInfoResponse.class);
        this.path = "/living/device/localcontrol/accessinfo/get";
        this.productKey = str;
        this.deviceName = str2;
        this.iotId = str3;
        this.reissue = false;
    }
}
