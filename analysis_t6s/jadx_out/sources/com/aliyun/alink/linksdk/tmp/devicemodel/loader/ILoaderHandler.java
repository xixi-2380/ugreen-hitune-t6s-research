package com.aliyun.alink.linksdk.tmp.devicemodel.loader;

import com.aliyun.alink.linksdk.tmp.devicemodel.DeviceModel;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public interface ILoaderHandler {
    void onDeserialize(DeviceModel deviceModel);

    void onDeserializeError(String str);

    void onSerialize(String str);

    void onSerializeError(String str);
}
