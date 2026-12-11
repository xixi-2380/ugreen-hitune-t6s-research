package com.aliyun.alink.h2.netty;

import com.aliyun.alink.h2.connection.Connection;
import com.aliyun.alink.h2.connection.ConnectionStatus;
import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufUtil;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.http2.Http2ConnectionDecoder;
import io.netty.handler.codec.http2.Http2ConnectionEncoder;
import io.netty.handler.codec.http2.Http2ConnectionHandler;
import io.netty.handler.codec.http2.Http2Flags;
import io.netty.handler.codec.http2.Http2FrameListener;
import io.netty.handler.codec.http2.Http2Headers;
import io.netty.handler.codec.http2.Http2Settings;
import io.netty.handler.timeout.IdleState;
import io.netty.handler.timeout.IdleStateEvent;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class b extends Http2ConnectionHandler implements Http2FrameListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f15055a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f15056b;
    private Connection c;

    public b(Http2ConnectionDecoder http2ConnectionDecoder, Http2ConnectionEncoder http2ConnectionEncoder, Http2Settings http2Settings, long j) {
        super(http2ConnectionDecoder, http2ConnectionEncoder, http2Settings);
        this.f15055a = j;
    }

    private boolean b() {
        return System.currentTimeMillis() - this.f15056b > this.f15055a;
    }

    private void c() {
        this.f15056b = System.currentTimeMillis();
    }

    public Connection a() {
        if (this.c == null) {
            com.aliyun.alink.h2.b.a.d("NettyHttp2Handler", "failed to get connection, netty handler not initialized correctly");
        }
        return this.c;
    }

    @Override // io.netty.handler.codec.ByteToMessageDecoder, io.netty.channel.ChannelInboundHandlerAdapter, io.netty.channel.ChannelInboundHandler
    public void channelRead(ChannelHandlerContext channelHandlerContext, Object obj) throws Exception {
        super.channelRead(channelHandlerContext, obj);
        c();
    }

    @Override // io.netty.handler.codec.http2.Http2ConnectionHandler, io.netty.channel.ChannelInboundHandlerAdapter, io.netty.channel.ChannelHandlerAdapter, io.netty.channel.ChannelHandler, io.netty.channel.ChannelInboundHandler
    public void exceptionCaught(ChannelHandlerContext channelHandlerContext, Throwable th) throws Exception {
        super.exceptionCaught(channelHandlerContext, th);
        com.aliyun.alink.h2.b.a.a("NettyHttp2Handler", "exceptionCaught: ", new Exception(th));
        this.c.onError(channelHandlerContext, false, th);
        this.c.close();
    }

    @Override // io.netty.handler.codec.http2.Http2ConnectionHandler, io.netty.channel.ChannelHandlerAdapter, io.netty.channel.ChannelHandler
    public void handlerAdded(ChannelHandlerContext channelHandlerContext) throws Exception {
        super.handlerAdded(channelHandlerContext);
        com.aliyun.alink.h2.connection.a.a aVar = new com.aliyun.alink.h2.connection.a.a(this, channelHandlerContext);
        this.c = aVar;
        aVar.setStatus(ConnectionStatus.CREATING);
    }

    @Override // io.netty.handler.codec.http2.Http2FrameListener
    public int onDataRead(ChannelHandlerContext channelHandlerContext, int i3, ByteBuf byteBuf, int i10, boolean z10) {
        StringBuilder sbP = D0.c.p(i3, "onDataRead, streamId: ", ", size: ");
        sbP.append(byteBuf.readableBytes());
        sbP.append(", ES: ");
        sbP.append(z10);
        com.aliyun.alink.h2.b.a.a("NettyHttp2Handler", sbP.toString());
        return this.c.onDataRead(channelHandlerContext, i3, byteBuf, i10, z10);
    }

    @Override // io.netty.handler.codec.http2.Http2ConnectionHandler, io.netty.handler.codec.http2.Http2LifecycleManager
    public void onError(ChannelHandlerContext channelHandlerContext, boolean z10, Throwable th) {
        super.onError(channelHandlerContext, z10, th);
        com.aliyun.alink.h2.b.a.d("NettyHttp2Handler", "error occurs, close channel. channel id: " + channelHandlerContext.channel() + ", outbound: " + z10 + ", error:" + th);
        this.c.onError(channelHandlerContext, z10, th);
    }

    @Override // io.netty.handler.codec.http2.Http2FrameListener
    public void onGoAwayRead(ChannelHandlerContext channelHandlerContext, int i3, long j, ByteBuf byteBuf) {
        com.aliyun.alink.h2.b.a.a("NettyHttp2Handler", "onGoAwayRead, lastStreamId: " + i3 + ", errorCode: " + j + ", " + new String(ByteBufUtil.getBytes(byteBuf)));
        this.c.onGoAwayRead(channelHandlerContext, i3, j, byteBuf);
    }

    @Override // io.netty.handler.codec.http2.Http2FrameListener
    public void onHeadersRead(ChannelHandlerContext channelHandlerContext, int i3, Http2Headers http2Headers, int i10, boolean z10) {
        onHeadersRead(channelHandlerContext, i3, http2Headers, connection().connectionStream().id(), (short) 16, false, i10, z10);
    }

    @Override // io.netty.handler.codec.http2.Http2FrameListener
    public void onPingAckRead(ChannelHandlerContext channelHandlerContext, long j) {
        com.aliyun.alink.h2.b.a.a("NettyHttp2Handler", "onPingAckRead, data: " + j);
    }

    @Override // io.netty.handler.codec.http2.Http2FrameListener
    public void onPingRead(ChannelHandlerContext channelHandlerContext, long j) {
        com.aliyun.alink.h2.b.a.a("NettyHttp2Handler", "onPingRead, data: " + j);
        encoder().frameWriter().writePing(channelHandlerContext, true, j, channelHandlerContext.voidPromise());
    }

    @Override // io.netty.handler.codec.http2.Http2FrameListener
    public void onPriorityRead(ChannelHandlerContext channelHandlerContext, int i3, int i10, short s10, boolean z10) {
        StringBuilder sbL = androidx.media3.common.d.l(i3, i10, "onPriorityRead, streamId: ", ", streamDependency: ", ", weight: ");
        sbL.append((int) s10);
        sbL.append(", exclusive: ");
        sbL.append(z10);
        com.aliyun.alink.h2.b.a.a("NettyHttp2Handler", sbL.toString());
    }

    @Override // io.netty.handler.codec.http2.Http2FrameListener
    public void onPushPromiseRead(ChannelHandlerContext channelHandlerContext, int i3, int i10, Http2Headers http2Headers, int i11) {
        StringBuilder sbL = androidx.media3.common.d.l(i3, i10, "onPushPromiseRead, streamId: ", ", promisedStreamId: ", ", headers size: ");
        sbL.append(http2Headers.size());
        com.aliyun.alink.h2.b.a.a("NettyHttp2Handler", sbL.toString());
    }

    @Override // io.netty.handler.codec.http2.Http2FrameListener
    public void onRstStreamRead(ChannelHandlerContext channelHandlerContext, int i3, long j) {
        com.aliyun.alink.h2.b.a.a("NettyHttp2Handler", "onRstStreamRead, streamId: " + i3 + ", errorCode: " + j);
        this.c.onRstStreamRead(channelHandlerContext, i3, j);
    }

    @Override // io.netty.handler.codec.http2.Http2FrameListener
    public void onSettingsAckRead(ChannelHandlerContext channelHandlerContext) {
        com.aliyun.alink.h2.b.a.a("NettyHttp2Handler", "onSettingsAckRead");
        this.c.setStatus(ConnectionStatus.CREATED);
    }

    @Override // io.netty.handler.codec.http2.Http2FrameListener
    public void onSettingsRead(ChannelHandlerContext channelHandlerContext, Http2Settings http2Settings) {
        com.aliyun.alink.h2.b.a.a("onSettingsRead, settings: {}", http2Settings.toString());
        this.c.onSettingsRead(channelHandlerContext, http2Settings);
    }

    @Override // io.netty.handler.codec.http2.Http2FrameListener
    public void onUnknownFrame(ChannelHandlerContext channelHandlerContext, byte b10, int i3, Http2Flags http2Flags, ByteBuf byteBuf) {
        StringBuilder sbL = androidx.media3.common.d.l(b10, i3, "onUnknownFrame, frameType: ", ", streamId: ", ", size: ");
        sbL.append(byteBuf.readableBytes());
        sbL.append(", flags: ");
        sbL.append(http2Flags.toString());
        com.aliyun.alink.h2.b.a.a("NettyHttp2Handler", sbL.toString());
        this.c.onUnknownFrame(channelHandlerContext, b10, i3, http2Flags, byteBuf);
    }

    @Override // io.netty.handler.codec.http2.Http2FrameListener
    public void onWindowUpdateRead(ChannelHandlerContext channelHandlerContext, int i3, int i10) {
        com.aliyun.alink.h2.b.a.a("NettyHttp2Handler", "onWindowUpdateRead, streamId: " + i3 + ", increment size: " + i10);
    }

    @Override // io.netty.handler.codec.ByteToMessageDecoder, io.netty.channel.ChannelInboundHandlerAdapter, io.netty.channel.ChannelInboundHandler
    public void userEventTriggered(ChannelHandlerContext channelHandlerContext, Object obj) throws IOException {
        if (obj instanceof IdleStateEvent) {
            IdleStateEvent idleStateEvent = (IdleStateEvent) obj;
            IdleState idleStateState = idleStateEvent.state();
            IdleState idleState = IdleState.READER_IDLE;
            if (idleStateState == idleState || idleStateEvent.state() == IdleState.WRITER_IDLE) {
                if (idleStateEvent.state() == idleState && b()) {
                    com.aliyun.alink.h2.b.a.d("NettyHttp2Handler", "connection heartbeat timeout, channel:[" + channelHandlerContext.channel().id() + "], remote address:[" + channelHandlerContext.channel().remoteAddress() + "] ");
                    throw new IOException("connection heartbeat timeout");
                }
                com.aliyun.alink.h2.b.a.a("NettyHttp2Handler", "send heartbeat, channel:[" + channelHandlerContext.channel().id() + "], remote address:[" + channelHandlerContext.channel().remoteAddress() + "] ");
                encoder().frameWriter().writePing(channelHandlerContext, false, System.currentTimeMillis(), channelHandlerContext.voidPromise());
                channelHandlerContext.pipeline().flush();
            }
        }
    }

    @Override // io.netty.handler.codec.http2.Http2FrameListener
    public void onHeadersRead(ChannelHandlerContext channelHandlerContext, int i3, Http2Headers http2Headers, int i10, short s10, boolean z10, int i11, boolean z11) {
        StringBuilder sb2 = new StringBuilder("onHeadersRead, streamId: ");
        sb2.append(i3);
        sb2.append(", header: ");
        sb2.append(http2Headers);
        sb2.append(", weight: ");
        androidx.media3.common.d.B(sb2, s10, ", dependency: ", i10, ", exclusive: ");
        sb2.append(z10);
        sb2.append(", isEnd: ");
        sb2.append(z11);
        com.aliyun.alink.h2.b.a.a("NettyHttp2Handler", sb2.toString());
        this.c.onHeadersRead(channelHandlerContext, i3, http2Headers, i10, s10, z10, i11, z11);
    }
}
