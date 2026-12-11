package com.aliyun.linksdk.alcs;

import com.aliyun.alink.linksdk.alcs.api.client.AlcsClientConfig;
import com.aliyun.alink.linksdk.alcs.api.client.IDeviceHandler;
import com.aliyun.alink.linksdk.alcs.coap.AlcsCoAPResponse;
import com.aliyun.alink.linksdk.alcs.lpbs.data.PalReqMessage;
import com.aliyun.alink.linksdk.alcs.lpbs.data.PalSubMessage;
import com.aliyun.alink.linksdk.alcs.lpbs.listener.PalMsgListener;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public interface IAlcsClient {
    void destroy();

    String getDstAddr();

    void init(AlcsClientConfig alcsClientConfig, IDeviceHandler iDeviceHandler);

    boolean isServerOnline();

    boolean sendRequest(boolean z10, PalReqMessage palReqMessage, PalMsgListener palMsgListener);

    boolean sendResponse(boolean z10, AlcsCoAPResponse alcsCoAPResponse);

    void setNotifyListener(IClientNotify iClientNotify);

    void subscribe(boolean z10, PalSubMessage palSubMessage, PalMsgListener palMsgListener);

    void unsubscribe(boolean z10, PalSubMessage palSubMessage, PalMsgListener palMsgListener);
}
