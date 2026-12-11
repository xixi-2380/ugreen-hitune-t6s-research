package com.aliyun.alink.linksdk.channel.core.base;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public interface IOnCallListener {
    boolean needUISafety();

    void onFailed(ARequest aRequest, AError aError);

    void onSuccess(ARequest aRequest, AResponse aResponse);
}
