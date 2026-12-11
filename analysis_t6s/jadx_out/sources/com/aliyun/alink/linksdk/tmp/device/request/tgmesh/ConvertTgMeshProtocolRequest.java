package com.aliyun.alink.linksdk.tmp.device.request.tgmesh;

import com.aliyun.alink.linksdk.alcs.lpbs.component.cloud.ILpbsCloudProxy;
import com.aliyun.alink.linksdk.alcs.lpbs.data.cloud.TgMeshConvertResult;
import com.aliyun.alink.linksdk.tmp.device.request.GateWayRequest;
import com.aliyun.alink.linksdk.tmp.device.request.GateWayResponse;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class ConvertTgMeshProtocolRequest extends GateWayRequest {
    public String deviceId;
    public String params;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class ConvertTgMeshProtocolResponse extends GateWayResponse<TgMeshConvertResult> {
    }

    public ConvertTgMeshProtocolRequest() {
        this.path = ILpbsCloudProxy.TOPIC_CONVERT_TGMESH_PARAMS;
        this.version = "1.0.0";
        this.responseClass = ConvertTgMeshProtocolResponse.class;
    }
}
