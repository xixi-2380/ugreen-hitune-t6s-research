package io.netty.handler.codec.http2;

import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelPromise;
import io.netty.handler.codec.http.EmptyHttpHeaders;
import io.netty.handler.codec.http.FullHttpMessage;
import io.netty.handler.codec.http.HttpContent;
import io.netty.handler.codec.http.HttpHeaders;
import io.netty.handler.codec.http.HttpMessage;
import io.netty.handler.codec.http.LastHttpContent;
import io.netty.util.ReferenceCountUtil;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public class HttpToHttp2ConnectionHandler extends Http2ConnectionHandler {
    private int currentStreamId;
    private final boolean validateHeaders;

    public HttpToHttp2ConnectionHandler(Http2ConnectionDecoder http2ConnectionDecoder, Http2ConnectionEncoder http2ConnectionEncoder, Http2Settings http2Settings, boolean z10) {
        super(http2ConnectionDecoder, http2ConnectionEncoder, http2Settings);
        this.validateHeaders = z10;
    }

    private int getStreamId(HttpHeaders httpHeaders) throws Exception {
        return httpHeaders.getInt(HttpConversionUtil.ExtensionHeaderNames.STREAM_ID.text(), connection().local().incrementAndGetNextStreamId());
    }

    private static void writeHeaders(ChannelHandlerContext channelHandlerContext, Http2ConnectionEncoder http2ConnectionEncoder, int i3, HttpHeaders httpHeaders, Http2Headers http2Headers, boolean z10, Http2CodecUtil.SimpleChannelPromiseAggregator simpleChannelPromiseAggregator) {
        http2ConnectionEncoder.writeHeaders(channelHandlerContext, i3, http2Headers, httpHeaders.getInt(HttpConversionUtil.ExtensionHeaderNames.STREAM_DEPENDENCY_ID.text(), 0), httpHeaders.getShort(HttpConversionUtil.ExtensionHeaderNames.STREAM_WEIGHT.text(), (short) 16), false, 0, z10, simpleChannelPromiseAggregator.newPromise());
    }

    /* JADX WARN: Code duplicated, block: B:53:0x00c0 A[DONT_GENERATE] */
    @Override // io.netty.handler.codec.http2.Http2ConnectionHandler, io.netty.channel.ChannelOutboundHandler
    public void write(ChannelHandlerContext channelHandlerContext, Object obj, ChannelPromise channelPromise) {
        ChannelHandlerContext channelHandlerContext2;
        boolean z10;
        Http2Headers http2Headers;
        boolean z11;
        if (!(obj instanceof HttpMessage) && !(obj instanceof HttpContent)) {
            channelHandlerContext.write(obj, channelPromise);
            return;
        }
        Http2CodecUtil.SimpleChannelPromiseAggregator simpleChannelPromiseAggregator = new Http2CodecUtil.SimpleChannelPromiseAggregator(channelPromise, channelHandlerContext.channel(), channelHandlerContext.executor());
        boolean z12 = true;
        try {
            Http2ConnectionEncoder http2ConnectionEncoderEncoder = encoder();
            boolean z13 = false;
            if (obj instanceof HttpMessage) {
                HttpMessage httpMessage = (HttpMessage) obj;
                this.currentStreamId = getStreamId(httpMessage.headers());
                Http2Headers http2Headers2 = HttpConversionUtil.toHttp2Headers(httpMessage, this.validateHeaders);
                z10 = (obj instanceof FullHttpMessage) && !((FullHttpMessage) obj).content().isReadable();
                channelHandlerContext2 = channelHandlerContext;
                try {
                    writeHeaders(channelHandlerContext2, http2ConnectionEncoderEncoder, this.currentStreamId, httpMessage.headers(), http2Headers2, z10, simpleChannelPromiseAggregator);
                } catch (Throwable th) {
                    th = th;
                    z13 = true;
                    try {
                        onError(channelHandlerContext2, true, th);
                        simpleChannelPromiseAggregator.setFailure(th);
                        return;
                    } finally {
                        if (z13) {
                            ReferenceCountUtil.release(obj);
                        }
                        simpleChannelPromiseAggregator.doneAllocatingPromises();
                    }
                }
            } else {
                channelHandlerContext2 = channelHandlerContext;
                z10 = false;
            }
            if (!z10 && (obj instanceof HttpContent)) {
                HttpHeaders httpHeadersTrailingHeaders = EmptyHttpHeaders.INSTANCE;
                EmptyHttp2Headers emptyHttp2Headers = EmptyHttp2Headers.INSTANCE;
                if (obj instanceof LastHttpContent) {
                    httpHeadersTrailingHeaders = ((LastHttpContent) obj).trailingHeaders();
                    http2Headers = HttpConversionUtil.toHttp2Headers(httpHeadersTrailingHeaders, this.validateHeaders);
                    z11 = true;
                } else {
                    http2Headers = emptyHttp2Headers;
                    z11 = false;
                }
                try {
                    http2ConnectionEncoderEncoder.writeData(channelHandlerContext2, this.currentStreamId, ((HttpContent) obj).content(), 0, z11 && httpHeadersTrailingHeaders.isEmpty(), simpleChannelPromiseAggregator.newPromise());
                    if (!httpHeadersTrailingHeaders.isEmpty()) {
                        writeHeaders(channelHandlerContext2, http2ConnectionEncoderEncoder, this.currentStreamId, httpHeadersTrailingHeaders, http2Headers, true, simpleChannelPromiseAggregator);
                    }
                    z12 = false;
                } catch (Throwable th2) {
                    th = th2;
                    onError(channelHandlerContext2, true, th);
                    simpleChannelPromiseAggregator.setFailure(th);
                    return;
                }
            }
            if (z12) {
                ReferenceCountUtil.release(obj);
            }
            simpleChannelPromiseAggregator.doneAllocatingPromises();
        } catch (Throwable th3) {
            th = th3;
            channelHandlerContext2 = channelHandlerContext;
        }
    }
}
