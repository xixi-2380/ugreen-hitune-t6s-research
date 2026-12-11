package com.aliyun.alink.h2.entity;

import io.netty.handler.codec.http.HttpResponseStatus;
import io.netty.handler.codec.http2.Http2Headers;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class Http2Response extends BaseHttpEntity {
    public Http2Response(Http2Headers http2Headers, byte[] bArr) {
        super(http2Headers, bArr);
    }

    public HttpResponseStatus getStatus() {
        return HttpResponseStatus.parseLine(this.headers.status());
    }

    public Http2Response() {
    }
}
