package com.aliyun.alink.linksdk.connectsdk;

import java.io.Serializable;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class BaseApiRequest implements Serializable {
    public Map<String, Object> objectToMap() {
        return ApiHelper.objectToMap(this);
    }
}
