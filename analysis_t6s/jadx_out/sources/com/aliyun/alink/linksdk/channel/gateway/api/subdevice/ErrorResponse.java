package com.aliyun.alink.linksdk.channel.gateway.api.subdevice;

import com.alibaba.fastjson.JSON;
import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class ErrorResponse<T> implements Serializable {
    public String code = null;
    public T data = null;
    public String message = null;

    public String toString() {
        return JSON.toJSONString(this);
    }
}
