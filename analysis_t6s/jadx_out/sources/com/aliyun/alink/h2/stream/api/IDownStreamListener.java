package com.aliyun.alink.h2.stream.api;

import io.netty.handler.codec.http2.Http2Headers;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public interface IDownStreamListener {
    void onDataRead(String str, byte[] bArr, boolean z10);

    void onHeadersRead(String str, Http2Headers http2Headers, boolean z10);

    void onStreamError(String str, IOException iOException);
}
