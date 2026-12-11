package com.aliyun.alink.h2.stream.entity;

import io.netty.handler.codec.http2.DefaultHttp2Headers;
import io.netty.handler.codec.http2.Http2Headers;
import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class StreamData {
    int dataSize;
    int streamId;
    List<byte[]> data = new ArrayList();
    Http2Headers headers = new DefaultHttp2Headers();

    public StreamData(int i3) {
        this.streamId = i3;
    }

    public void addData(byte[] bArr) {
        this.data.add(bArr);
        this.dataSize += bArr.length;
    }

    public void addHeaders(Http2Headers http2Headers) {
        this.headers.add(http2Headers);
    }

    public void clearData() {
        this.data.clear();
    }

    public Http2Headers getHeaders() {
        return this.headers;
    }

    public byte[] readAllData() {
        if (this.dataSize == 0) {
            return new byte[0];
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(this.dataSize);
        for (byte[] bArr : this.data) {
            byteArrayOutputStream.write(bArr, 0, bArr.length);
        }
        return byteArrayOutputStream.toByteArray();
    }

    public String toString() {
        return "headers: " + this.headers + ", content: " + new String(readAllData());
    }
}
