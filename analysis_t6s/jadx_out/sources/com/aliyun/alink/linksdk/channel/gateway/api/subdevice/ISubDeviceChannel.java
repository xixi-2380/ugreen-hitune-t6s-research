package com.aliyun.alink.linksdk.channel.gateway.api.subdevice;

import com.aliyun.alink.linksdk.cmp.core.listener.IConnectRrpcListener;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public interface ISubDeviceChannel {
    SubDeviceInfo getSubDeviceInfo();

    void offline(ISubDeviceActionListener iSubDeviceActionListener);

    void online(ISubDeviceActionListener iSubDeviceActionListener);

    void setDeleteListener(IConnectRrpcListener iConnectRrpcListener);

    void setDisableListener(IConnectRrpcListener iConnectRrpcListener);

    void subscribe(String str, ISubDeviceActionListener iSubDeviceActionListener);

    void unSubscribe(String str, ISubDeviceActionListener iSubDeviceActionListener);

    void uploadData(String str, String str2, ISubDeviceActionListener iSubDeviceActionListener);
}
