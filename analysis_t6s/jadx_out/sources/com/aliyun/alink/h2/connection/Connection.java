package com.aliyun.alink.h2.connection;

import com.aliyun.alink.h2.api.Http2StreamListener;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.http2.Http2Connection;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public interface Connection extends ConnectionReader, ConnectionWriter {
    void close();

    Object getProperty(Http2Connection.PropertyKey propertyKey);

    Http2Connection.PropertyKey getPropertyKey(String str);

    ConnectionStatus getStatus();

    boolean isAuthorized();

    void onConnectionClosed();

    void onError(ChannelHandlerContext channelHandlerContext, boolean z10, Throwable th);

    void removeConnectListener();

    void setConnectionListener(b bVar);

    void setDefaultStreamListener(Http2StreamListener http2StreamListener);

    void setProperty(Http2Connection.PropertyKey propertyKey, Object obj);

    void setStatus(ConnectionStatus connectionStatus);
}
