package io.netty.handler.codec.http2;

import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public interface Http2FrameListener {
    int onDataRead(ChannelHandlerContext channelHandlerContext, int i3, ByteBuf byteBuf, int i10, boolean z10) throws Http2Exception;

    void onGoAwayRead(ChannelHandlerContext channelHandlerContext, int i3, long j, ByteBuf byteBuf) throws Http2Exception;

    void onHeadersRead(ChannelHandlerContext channelHandlerContext, int i3, Http2Headers http2Headers, int i10, short s10, boolean z10, int i11, boolean z11) throws Http2Exception;

    void onHeadersRead(ChannelHandlerContext channelHandlerContext, int i3, Http2Headers http2Headers, int i10, boolean z10) throws Http2Exception;

    void onPingAckRead(ChannelHandlerContext channelHandlerContext, long j) throws Http2Exception;

    void onPingRead(ChannelHandlerContext channelHandlerContext, long j) throws Http2Exception;

    void onPriorityRead(ChannelHandlerContext channelHandlerContext, int i3, int i10, short s10, boolean z10) throws Http2Exception;

    void onPushPromiseRead(ChannelHandlerContext channelHandlerContext, int i3, int i10, Http2Headers http2Headers, int i11) throws Http2Exception;

    void onRstStreamRead(ChannelHandlerContext channelHandlerContext, int i3, long j) throws Http2Exception;

    void onSettingsAckRead(ChannelHandlerContext channelHandlerContext) throws Http2Exception;

    void onSettingsRead(ChannelHandlerContext channelHandlerContext, Http2Settings http2Settings) throws Http2Exception;

    void onUnknownFrame(ChannelHandlerContext channelHandlerContext, byte b10, int i3, Http2Flags http2Flags, ByteBuf byteBuf) throws Http2Exception;

    void onWindowUpdateRead(ChannelHandlerContext channelHandlerContext, int i3, int i10) throws Http2Exception;
}
