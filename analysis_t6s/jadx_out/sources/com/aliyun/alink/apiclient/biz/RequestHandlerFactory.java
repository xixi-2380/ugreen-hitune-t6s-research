package com.aliyun.alink.apiclient.biz;

import com.aliyun.alink.apiclient.CommonPoPRequest;
import com.aliyun.alink.apiclient.CommonRequest;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class RequestHandlerFactory {
    public IHandler createHandler(CommonRequest commonRequest) {
        if (commonRequest == null) {
            return null;
        }
        if ("/auth/register/device".equals(commonRequest.getPath())) {
            return new GetDeviceTriadRequestHAndler();
        }
        return commonRequest instanceof CommonPoPRequest ? new PoPRequestHandler() : new IoTRequestHandler();
    }
}
