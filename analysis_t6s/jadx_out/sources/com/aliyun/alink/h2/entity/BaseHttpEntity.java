package com.aliyun.alink.h2.entity;

import io.netty.handler.codec.http2.DefaultHttp2Headers;
import io.netty.handler.codec.http2.Http2Headers;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class BaseHttpEntity {
    public static final String REQUEST_ID = "x-request-id";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f15051a;
    protected byte[] content;
    protected Http2Headers headers;

    public BaseHttpEntity() {
        this.f15051a = 0;
        this.headers = new DefaultHttp2Headers();
    }

    public byte[] getContent() {
        return this.content;
    }

    public int getH2StreamId() {
        return this.f15051a;
    }

    public Http2Headers getHeaders() {
        return this.headers;
    }

    public String getRequestId() {
        return this.headers.get(REQUEST_ID).toString();
    }

    public void setContent(byte[] bArr) {
        this.content = bArr;
    }

    public void setH2StreamId(int i3) {
        this.f15051a = i3;
    }

    public void setHeaders(Http2Headers http2Headers) {
        this.headers = http2Headers;
    }

    public void setRequestId(String str) {
        this.headers.set(REQUEST_ID, str);
    }

    public BaseHttpEntity(Http2Headers http2Headers, byte[] bArr) {
        this.f15051a = 0;
        this.headers = http2Headers;
        this.content = bArr;
    }
}
