package com.aliyun.alink.linksdk.channel.core.persistent;

import com.aliyun.alink.linksdk.channel.core.base.AError;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public interface IOnSubscribeRrpcListener {
    boolean needUISafety();

    void onReceived(String str, PersistentRequest persistentRequest, IOnRrpcResponseHandle iOnRrpcResponseHandle);

    void onResponseFailed(String str, AError aError);

    void onResponseSuccess(String str);

    void onSubscribeFailed(String str, AError aError);

    void onSubscribeSuccess(String str);
}
