package com.aliyun.alink.linksdk.tmp.device.request;

import com.aliyun.alink.linksdk.tools.AError;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public interface IGateWayRequestListener<Request, Response> {
    void onFail(Request request, AError aError);

    void onSuccess(Request request, Response response);
}
