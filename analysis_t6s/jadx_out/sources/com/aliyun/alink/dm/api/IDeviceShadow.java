package com.aliyun.alink.dm.api;

import com.aliyun.alink.linksdk.cmp.core.listener.IConnectSendListener;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public interface IDeviceShadow {
    void setShadowChangeListener(IShadowRRPC iShadowRRPC);

    void shadowUpload(String str, IConnectSendListener iConnectSendListener);
}
