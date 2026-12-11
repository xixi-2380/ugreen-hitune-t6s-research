package com.aliyun.alink.linksdk.tmp.device.payload.discovery;

import com.aliyun.alink.linksdk.tmp.device.payload.CommonRequestPayload;
import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class GetTslRequestPayload extends CommonRequestPayload<Map<String, Object>> {
    /* JADX WARN: Type inference failed for: r1v1, types: [T, java.util.HashMap] */
    public GetTslRequestPayload(String str, String str2) {
        super(str, str2);
        this.params = new HashMap();
    }

    public void putIotId(String str) {
        ((Map) this.params).put(TmpConstant.DEVICE_IOTID, str);
    }
}
