package com.aliyun.alink.h2.stream.biz;

import com.aliyun.alink.h2.api.Http2StreamListener;
import com.aliyun.alink.h2.connection.Connection;
import com.aliyun.alink.h2.stream.api.IDownStreamListener;
import com.aliyun.alink.h2.stream.utils.StreamUtil;
import io.netty.handler.codec.http2.Http2Headers;
import io.netty.handler.codec.http2.Http2Stream;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class a implements Http2StreamListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    IDownStreamListener f15082a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    String f15083b;

    public a(IDownStreamListener iDownStreamListener) {
        this.f15082a = iDownStreamListener;
    }

    @Override // com.aliyun.alink.h2.api.Http2StreamListener
    public void onDataRead(Connection connection, Http2Stream http2Stream, byte[] bArr, boolean z10) {
        IDownStreamListener iDownStreamListener = this.f15082a;
        if (iDownStreamListener != null) {
            iDownStreamListener.onDataRead(this.f15083b, bArr, z10);
        }
    }

    @Override // com.aliyun.alink.h2.api.Http2StreamListener
    public void onHeadersRead(Connection connection, Http2Stream http2Stream, Http2Headers http2Headers, boolean z10) {
        String dataStreamId = StreamUtil.getDataStreamId(http2Headers);
        this.f15083b = dataStreamId;
        IDownStreamListener iDownStreamListener = this.f15082a;
        if (iDownStreamListener != null) {
            iDownStreamListener.onHeadersRead(dataStreamId, http2Headers, z10);
        }
    }

    @Override // com.aliyun.alink.h2.api.Http2StreamListener
    public void onStreamError(Connection connection, Http2Stream http2Stream, IOException iOException) {
        IDownStreamListener iDownStreamListener = this.f15082a;
        if (iDownStreamListener != null) {
            iDownStreamListener.onStreamError(this.f15083b, iOException);
        }
    }
}
