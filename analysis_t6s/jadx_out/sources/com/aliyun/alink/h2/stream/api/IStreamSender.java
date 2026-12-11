package com.aliyun.alink.h2.stream.api;

import com.aliyun.alink.h2.api.CompletableListener;
import com.aliyun.alink.h2.api.StreamWriteContext;
import com.aliyun.alink.h2.connection.ConnectionStatus;
import com.aliyun.alink.h2.entity.Http2Request;
import com.aliyun.alink.h2.entity.Http2Response;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public interface IStreamSender extends IH2FileManager {
    void closeStream(String str, Http2Request http2Request, CompletableListener<Http2Response> completableListener);

    void connect(CompletableListener completableListener);

    void disconnect(CompletableListener completableListener);

    ConnectionStatus getState();

    boolean isConnected();

    void openStream(String str, Http2Request http2Request, CompletableListener<Http2Response> completableListener);

    void sendStream(String str, Http2Request http2Request, IDownStreamListener iDownStreamListener, CompletableListener<StreamWriteContext> completableListener);
}
