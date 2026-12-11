package com.aliyun.alink.linksdk.cmp.connect.alcs;

import com.aliyun.alink.linksdk.alcs.coap.AlcsCoAPConstant;
import com.aliyun.alink.linksdk.cmp.core.base.ARequest;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class CoAPRequest<ExtraReqData> extends ARequest {
    public AlcsCoAPConstant.Code code;
    public ExtraReqData extraReqData;
    public String ip;
    public boolean isSecurity;
    public Object payload;
    public int port;
    public int rspType;
    public String topic;
    public AlcsCoAPConstant.Type type;
    public String traceId = "";
    public String alinkIdForTracker = "";
}
