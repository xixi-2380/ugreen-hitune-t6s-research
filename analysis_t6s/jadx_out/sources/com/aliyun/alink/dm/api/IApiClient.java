package com.aliyun.alink.dm.api;

import android.content.Context;
import com.aliyun.alink.apiclient.CommonRequest;
import com.aliyun.alink.apiclient.IoTCallback;
import com.aliyun.alink.linksdk.cmp.core.base.ARequest;
import com.aliyun.alink.linksdk.cmp.core.listener.IConnectSendListener;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public interface IApiClient {
    void init(Context context, IoTApiClientConfig ioTApiClientConfig, DeviceInfo deviceInfo);

    void sendIoTHTTPRequest(CommonRequest commonRequest, IoTCallback ioTCallback);

    @Deprecated
    void sendIoTHTTPRequest(ARequest aRequest, IConnectSendListener iConnectSendListener);
}
