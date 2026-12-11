package com.aliyun.alink.dm.model;

import com.alibaba.fastjson.JSON;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class RequestModel<T> {

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    public String f14889id = null;
    public String version = null;
    public String method = null;
    public T params = null;

    public String toString() {
        return JSON.toJSONString(this);
    }
}
