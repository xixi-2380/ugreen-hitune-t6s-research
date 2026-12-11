package com.aliyun.alink.linksdk.tmp.device.request.localgroup;

import com.aliyun.alink.linksdk.tmp.device.request.GateWayRequest;
import com.aliyun.alink.linksdk.tmp.device.request.GateWayResponse;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class GetLocalGroupRequest extends GateWayRequest {
    public String localGroupId;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class GetLocalGroupResponse extends GateWayResponse<GetLocalGroupResData> {

        /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
        public static class GetLocalGroupResData {
            public String accessKey;
            public String accessToken;
            public String localGroupId;
        }
    }

    public GetLocalGroupRequest() {
        super(GetLocalGroupResponse.class);
        this.path = "/living/alcs/localgroup/get";
    }
}
