package com.aliyun.alink.linksdk.tmp.device.request.localgroup;

import com.aliyun.alink.linksdk.tmp.device.request.GateWayRequest;
import com.aliyun.alink.linksdk.tmp.device.request.GateWayResponse;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class QueryLocalGroupRequest extends GateWayRequest {
    public int pageNo;
    public int pageSize;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class QueryLocalGroupData {
        public QueryLocalGroupDataList[] list;
        public int total;
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class QueryLocalGroupDataList {
        public String accessKey;
        public String accessToken;
        public String localGroupId;
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class QueryLocalGroupResponse extends GateWayResponse<QueryLocalGroupData> {
    }

    public QueryLocalGroupRequest() {
        super(QueryLocalGroupResponse.class);
        this.path = "/living/alcs/localgroup/query";
        this.pageNo = 1;
        this.pageSize = 100;
    }
}
