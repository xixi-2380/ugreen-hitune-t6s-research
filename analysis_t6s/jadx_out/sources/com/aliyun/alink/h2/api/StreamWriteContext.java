package com.aliyun.alink.h2.api;

import com.aliyun.alink.h2.connection.Connection;
import io.netty.handler.codec.http2.Http2Stream;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class StreamWriteContext {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Http2Stream f14988a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Connection f14989b;

    public StreamWriteContext(Http2Stream http2Stream, Connection connection) {
        this.f14988a = http2Stream;
        this.f14989b = connection;
    }

    public void closeStream() {
        this.f14988a.close();
    }

    public Http2Stream getStream() {
        return this.f14988a;
    }

    public void writeData(byte[] bArr, boolean z10, CompletableListener<StreamWriteContext> completableListener) {
        this.f14989b.writeData(this.f14988a.id(), bArr, z10, completableListener);
    }
}
