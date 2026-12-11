package com.aliyun.alink.linksdk.tmp.device.request.propertyalias;

import com.aliyun.alink.linksdk.tmp.device.request.GateWayRequest;
import com.aliyun.alink.linksdk.tmp.device.request.GateWayResponse;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class QueryPropertyAliasRequest extends GateWayRequest {
    public String iotId;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class QueryPropertyAliasData {
        public String aliasId;
        public String aliasValue;
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class QueryPropertyAliasResponse extends GateWayResponse<List<QueryPropertyAliasData>> {
    }

    public QueryPropertyAliasRequest(String str) {
        super(QueryPropertyAliasResponse.class);
        this.path = "/living/alias/batch/get";
        this.iotId = str;
    }
}
