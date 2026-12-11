package com.aliyun.alink.h2.api;

import com.aliyun.alink.h2.connection.Connection;
import io.netty.handler.codec.http2.Http2Headers;
import io.netty.handler.codec.http2.Http2Stream;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public interface Http2StreamListener {
    void onDataRead(Connection connection, Http2Stream http2Stream, byte[] bArr, boolean z10);

    void onHeadersRead(Connection connection, Http2Stream http2Stream, Http2Headers http2Headers, boolean z10);

    void onStreamError(Connection connection, Http2Stream http2Stream, IOException iOException);
}
