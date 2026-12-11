package com.aliyun.alink.h2.connection;

import io.netty.handler.codec.http2.Http2Settings;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public interface b {
    void onSettingReceive(Connection connection, Http2Settings http2Settings);

    void onStatusChange(ConnectionStatus connectionStatus, Connection connection);
}
