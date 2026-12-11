package com.aliyun.alink.linksdk.tmp.connect.mix;

import com.alibaba.fastjson.JSON;
import com.aliyun.alink.linksdk.cmp.core.base.AResponse;
import com.aliyun.alink.linksdk.tmp.device.request.GateWayResponse;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class MTopAndApiGMixResponse extends GateWayResponse {
    public Object data;

    public MTopAndApiGMixResponse() {
        this(null);
    }

    public AResponse buildAResponse() {
        AResponse aResponse = new AResponse();
        aResponse.data = JSON.toJSONString(this);
        return aResponse;
    }

    public MTopAndApiGMixResponse(Object obj) {
        this.data = obj;
        this.code = 200;
    }
}
