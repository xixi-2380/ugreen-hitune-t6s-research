package com.aliyun.alink.linksdk.tmp.device.request.localgroup;

import com.aliyun.alink.linksdk.tmp.device.request.GateWayRequest;
import com.aliyun.alink.linksdk.tmp.device.request.GateWayResponse;
import com.aliyun.alink.linksdk.tmp.utils.TextHelper;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class QueryLocalGroupDeviceRequest extends GateWayRequest {
    public String localGroupId;
    public int pageNo;
    public int pageSize;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class QueryLocalGroupDeviceResData {
        public List<QueryLocalGroupDeviceResDataInner> items;
        public int totalNum;
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class QueryLocalGroupDeviceResDataInner {
        public String deviceName;
        public String iotId;
        public String productKey;
        public String syncStatus;

        public String getDeviceId() {
            return TextHelper.combineStr(this.productKey, this.deviceName);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class QueryLocalGroupDeviceResponse extends GateWayResponse<QueryLocalGroupDeviceResData> {
    }

    public QueryLocalGroupDeviceRequest() {
        super(QueryLocalGroupDeviceResponse.class);
        this.path = "/living/alcs/localgroup/device/query";
        this.pageNo = 1;
        this.pageSize = 100;
    }
}
