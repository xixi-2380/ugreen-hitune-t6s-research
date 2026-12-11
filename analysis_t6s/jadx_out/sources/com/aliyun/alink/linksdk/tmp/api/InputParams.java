package com.aliyun.alink.linksdk.tmp.api;

import com.aliyun.alink.linksdk.tmp.utils.GsonUtils;
import com.google.gson.reflect.TypeToken;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class InputParams<T> {
    protected T mData;

    public InputParams() {
    }

    public void fromJson(String str) {
        this.mData = (T) GsonUtils.fromJson(str, new TypeToken<T>() { // from class: com.aliyun.alink.linksdk.tmp.api.InputParams.1
        }.getType());
    }

    public T getData() {
        return this.mData;
    }

    public InputParams(T t3) {
        this.mData = t3;
    }
}
