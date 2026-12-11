package com.aliyun.alink.h2.connection;

import com.aliyun.alink.h2.api.CompletableListener;
import com.aliyun.alink.h2.api.Http2StreamListener;
import com.aliyun.alink.h2.api.StreamWriteContext;
import io.netty.handler.codec.http2.Http2Headers;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public interface ConnectionWriter {
    void writeData(int i3, byte[] bArr, boolean z10, CompletableListener<StreamWriteContext> completableListener);

    void writeGoAway(int i3, int i10, byte[] bArr, CompletableListener<Connection> completableListener);

    void writeHeaders(Http2Headers http2Headers, boolean z10, Http2StreamListener http2StreamListener, CompletableListener<StreamWriteContext> completableListener);

    void writeRst(int i3, int i10, CompletableListener<Connection> completableListener);
}
