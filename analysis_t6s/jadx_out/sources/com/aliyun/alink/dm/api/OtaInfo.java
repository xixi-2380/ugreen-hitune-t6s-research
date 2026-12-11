package com.aliyun.alink.dm.api;

import com.alibaba.fastjson.JSON;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class OtaInfo {
    public Map extData;
    public int isDiff;
    public String md5;
    public String module;
    public String sign;
    public String signMethod;
    public int size;
    public String url;
    public String version;

    public String toString() {
        return JSON.toJSONString(this);
    }
}
