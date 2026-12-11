package com.aliyun.alink.h2.connection.a;

import D0.c;
import com.aliyun.alink.h2.api.CompletableListener;
import com.aliyun.alink.h2.api.Http2StreamListener;
import com.aliyun.alink.h2.api.StreamWriteContext;
import com.aliyun.alink.h2.connection.Connection;
import com.aliyun.alink.h2.connection.ConnectionStatus;
import com.aliyun.alink.h2.connection.d;
import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufUtil;
import io.netty.buffer.Unpooled;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelPromise;
import io.netty.handler.codec.http2.Http2Connection;
import io.netty.handler.codec.http2.Http2ConnectionDecoder;
import io.netty.handler.codec.http2.Http2ConnectionEncoder;
import io.netty.handler.codec.http2.Http2Exception;
import io.netty.handler.codec.http2.Http2Flags;
import io.netty.handler.codec.http2.Http2Headers;
import io.netty.handler.codec.http2.Http2Settings;
import io.netty.handler.codec.http2.Http2Stream;
import io.netty.handler.codec.http2.Http2StreamVisitor;
import io.netty.util.concurrent.Future;
import io.netty.util.concurrent.GenericFutureListener;
import java.io.IOException;
import java.util.Arrays;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class a implements Connection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Http2Connection.PropertyKey f14994a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Http2Connection f14995b;
    private ChannelHandlerContext c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Http2ConnectionDecoder f14996d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Http2ConnectionEncoder f14997e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private com.aliyun.alink.h2.connection.b f14998f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private ConnectionStatus f14999g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Map<String, Http2Connection.PropertyKey> f15000h = new ConcurrentHashMap();

    /* JADX INFO: renamed from: com.aliyun.alink.h2.connection.a.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public abstract class AbstractC0057a<T> implements CompletableListener<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private T f15040a;

        public AbstractC0057a() {
        }

        public void a(T t3) {
            this.f15040a = t3;
        }

        public void a() {
            complete(this.f15040a);
        }
    }

    public a(com.aliyun.alink.h2.netty.b bVar, ChannelHandlerContext channelHandlerContext) {
        this.f14995b = bVar.connection();
        this.f14996d = bVar.decoder();
        this.f14997e = bVar.encoder();
        this.c = channelHandlerContext;
        this.f14994a = this.f14995b.newKey();
    }

    @Override // com.aliyun.alink.h2.connection.Connection
    public void close() {
        this.c.close().syncUninterruptibly();
    }

    @Override // com.aliyun.alink.h2.connection.Connection
    public Object getProperty(Http2Connection.PropertyKey propertyKey) {
        return this.f14995b.connectionStream().getProperty(propertyKey);
    }

    @Override // com.aliyun.alink.h2.connection.Connection
    public Http2Connection.PropertyKey getPropertyKey(String str) {
        Map<String, Http2Connection.PropertyKey> map = this.f15000h;
        if (map != null && map.get(str) == null) {
            this.f15000h.put(str, this.f14995b.newKey());
        }
        return this.f15000h.get(str);
    }

    @Override // com.aliyun.alink.h2.connection.Connection
    public ConnectionStatus getStatus() {
        return this.f14999g;
    }

    @Override // com.aliyun.alink.h2.connection.Connection
    public boolean isAuthorized() {
        return this.f14999g.equals(ConnectionStatus.AUTHORIZED);
    }

    @Override // com.aliyun.alink.h2.connection.Connection
    public void onConnectionClosed() {
        setStatus(ConnectionStatus.CLOSED);
    }

    @Override // com.aliyun.alink.h2.connection.ConnectionReader
    public int onDataRead(ChannelHandlerContext channelHandlerContext, int i3, ByteBuf byteBuf, int i10, final boolean z10) {
        final byte[] bArrCopyOf;
        final Http2Stream http2StreamA = a(i3);
        int i11 = byteBuf.readableBytes();
        if (i10 == 0 && byteBuf.hasArray()) {
            bArrCopyOf = byteBuf.readBytes(i11).array();
        } else {
            int i12 = i11 - i10;
            byte[] bArr = new byte[i11];
            byteBuf.readBytes(bArr, 0, i11);
            bArrCopyOf = i10 == 0 ? bArr : Arrays.copyOf(bArr, i12);
        }
        a(http2StreamA, new d<Http2StreamListener>() { // from class: com.aliyun.alink.h2.connection.a.a.1
            @Override // com.aliyun.alink.h2.connection.d
            public void a(Http2StreamListener http2StreamListener) {
                http2StreamListener.onDataRead(a.this, http2StreamA, bArrCopyOf, z10);
            }
        });
        return i11;
    }

    @Override // com.aliyun.alink.h2.connection.Connection
    public void onError(ChannelHandlerContext channelHandlerContext, boolean z10, final Throwable th) {
        try {
            this.f14995b.forEachActiveStream(new Http2StreamVisitor() { // from class: com.aliyun.alink.h2.connection.a.a.11
                @Override // io.netty.handler.codec.http2.Http2StreamVisitor
                public boolean visit(final Http2Stream http2Stream) {
                    a.this.a(http2Stream, new d<Http2StreamListener>() { // from class: com.aliyun.alink.h2.connection.a.a.11.1
                        @Override // com.aliyun.alink.h2.connection.d
                        public void a(Http2StreamListener http2StreamListener) {
                            http2StreamListener.onStreamError(a.this, http2Stream, new IOException(th));
                        }
                    });
                    return true;
                }
            });
        } catch (Http2Exception e10) {
            com.aliyun.alink.h2.b.a.a("ConnectionImpl", "error occurs when notify listener. exception: ", e10);
        }
    }

    @Override // com.aliyun.alink.h2.connection.ConnectionReader
    public void onHeadersRead(ChannelHandlerContext channelHandlerContext, int i3, final Http2Headers http2Headers, int i10, short s10, boolean z10, int i11, final boolean z11) {
        final Http2Stream http2StreamA = a(i3);
        if (a(http2StreamA) == null && a() != null) {
            com.aliyun.alink.h2.b.a.a("ConnectionImpl", "set default stream listener for streamId:{}" + http2StreamA.id());
            a(http2StreamA, a());
        }
        a(http2StreamA, new d<Http2StreamListener>() { // from class: com.aliyun.alink.h2.connection.a.a.8
            @Override // com.aliyun.alink.h2.connection.d
            public void a(Http2StreamListener http2StreamListener) {
                http2StreamListener.onHeadersRead(a.this, http2StreamA, http2Headers, z11);
            }
        });
    }

    @Override // com.aliyun.alink.h2.connection.ConnectionReader
    public void onRstStreamRead(ChannelHandlerContext channelHandlerContext, final int i3, final long j) {
        a(a(i3), new d<Http2StreamListener>() { // from class: com.aliyun.alink.h2.connection.a.a.9
            @Override // com.aliyun.alink.h2.connection.d
            public void a(Http2StreamListener http2StreamListener) {
                a aVar = a.this;
                http2StreamListener.onStreamError(aVar, aVar.a(i3), new IOException("rst frame received, code : " + j));
            }
        });
    }

    @Override // com.aliyun.alink.h2.connection.ConnectionReader
    public void onSettingsRead(ChannelHandlerContext channelHandlerContext, Http2Settings http2Settings) {
        com.aliyun.alink.h2.connection.b bVar = this.f14998f;
        if (bVar != null) {
            bVar.onSettingReceive(this, http2Settings);
        }
    }

    @Override // com.aliyun.alink.h2.connection.ConnectionReader
    public void onUnknownFrame(ChannelHandlerContext channelHandlerContext, byte b10, final int i3, Http2Flags http2Flags, final ByteBuf byteBuf) {
        a(a(i3), new d<Http2StreamListener>() { // from class: com.aliyun.alink.h2.connection.a.a.10
            @Override // com.aliyun.alink.h2.connection.d
            public void a(Http2StreamListener http2StreamListener) {
                a aVar = a.this;
                http2StreamListener.onStreamError(aVar, aVar.a(i3), new IOException("unknown frame received, hex dump: " + ByteBufUtil.hexDump(byteBuf)));
            }
        });
    }

    @Override // com.aliyun.alink.h2.connection.Connection
    public void removeConnectListener() {
        setConnectionListener(null);
    }

    @Override // com.aliyun.alink.h2.connection.Connection
    public void setConnectionListener(com.aliyun.alink.h2.connection.b bVar) {
        this.f14998f = bVar;
        if (bVar != null) {
            bVar.onStatusChange(getStatus(), this);
        }
    }

    @Override // com.aliyun.alink.h2.connection.Connection
    public void setDefaultStreamListener(Http2StreamListener http2StreamListener) {
        a(this.f14995b.connectionStream(), http2StreamListener);
    }

    @Override // com.aliyun.alink.h2.connection.Connection
    public void setProperty(Http2Connection.PropertyKey propertyKey, Object obj) {
        this.f14995b.connectionStream().setProperty(propertyKey, obj);
    }

    @Override // com.aliyun.alink.h2.connection.Connection
    public void setStatus(ConnectionStatus connectionStatus) {
        com.aliyun.alink.h2.connection.b bVar = this.f14998f;
        if (bVar != null) {
            bVar.onStatusChange(connectionStatus, this);
        }
        this.f14999g = connectionStatus;
    }

    public String toString() {
        return this.c.channel().id().asShortText();
    }

    @Override // com.aliyun.alink.h2.connection.ConnectionWriter
    public void writeData(final int i3, final byte[] bArr, final boolean z10, final CompletableListener<StreamWriteContext> completableListener) {
        a(new com.aliyun.alink.h2.connection.a<AbstractC0057a<StreamWriteContext>, ChannelPromise>() { // from class: com.aliyun.alink.h2.connection.a.a.14
            @Override // com.aliyun.alink.h2.connection.a
            public void a(AbstractC0057a<StreamWriteContext> abstractC0057a, ChannelPromise channelPromise) {
                com.aliyun.alink.h2.b.a.b("ConnectionImpl", "write data on connection " + a.this.c.channel().id() + ", stream id: " + i3 + ", size : " + bArr.length);
                abstractC0057a.a(new StreamWriteContext(a.this.f14995b.stream(i3), a.this));
                a.this.f14997e.writeData(a.this.c, i3, Unpooled.wrappedBuffer(bArr), 0, z10, channelPromise);
                a.this.c.pipeline().flush();
            }
        }, new AbstractC0057a<StreamWriteContext>() { // from class: com.aliyun.alink.h2.connection.a.a.15
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super();
            }

            @Override // com.aliyun.alink.h2.api.CompletableListener
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public void complete(StreamWriteContext streamWriteContext) {
                StringBuilder sb2 = new StringBuilder("writeData complete() called with: streamId=");
                sb2.append(i3);
                sb2.append(",dataLen=");
                byte[] bArr2 = bArr;
                sb2.append(bArr2 == null ? 0 : bArr2.length);
                sb2.append(",result = [");
                sb2.append(streamWriteContext);
                sb2.append("]");
                com.aliyun.alink.h2.b.a.a("ConnectionImpl", sb2.toString());
                CompletableListener completableListener2 = completableListener;
                if (completableListener2 != null) {
                    completableListener2.complete(streamWriteContext);
                }
            }

            @Override // com.aliyun.alink.h2.api.CompletableListener
            public void completeExceptionally(Throwable th) {
                StringBuilder sb2 = new StringBuilder("writeData completeExceptionally() called with: streamId=");
                sb2.append(i3);
                sb2.append(",dataLen=");
                byte[] bArr2 = bArr;
                sb2.append(bArr2 == null ? 0 : bArr2.length);
                sb2.append(",throwable = [");
                sb2.append(th);
                sb2.append("]");
                com.aliyun.alink.h2.b.a.a("ConnectionImpl", sb2.toString());
                CompletableListener completableListener2 = completableListener;
                if (completableListener2 != null) {
                    completableListener2.completeExceptionally(th);
                }
            }
        });
    }

    @Override // com.aliyun.alink.h2.connection.ConnectionWriter
    public void writeGoAway(final int i3, final int i10, final byte[] bArr, final CompletableListener<Connection> completableListener) {
        StringBuilder sbL = androidx.media3.common.d.l(i3, i10, "writeGoAway() called with: lastStreamId = [", "], errorCode = [", "], debugData = [");
        sbL.append(bArr);
        sbL.append("], completableListener = [");
        sbL.append(completableListener);
        sbL.append("]");
        com.aliyun.alink.h2.b.a.a("ConnectionImpl", sbL.toString());
        com.aliyun.alink.h2.b.a.a("ConnectionImpl", "who called" + new Throwable().getStackTrace());
        a(new com.aliyun.alink.h2.connection.a<AbstractC0057a<Connection>, ChannelPromise>() { // from class: com.aliyun.alink.h2.connection.a.a.4
            @Override // com.aliyun.alink.h2.connection.a
            public void a(AbstractC0057a<Connection> abstractC0057a, ChannelPromise channelPromise) {
                com.aliyun.alink.h2.b.a.b("ConnectionImpl", "write goaway on connection " + a.this.c.channel().id() + ", stream id: " + i3 + ", size : " + bArr.length);
                abstractC0057a.a(a.this);
                a.this.f14997e.writeGoAway(a.this.c, i3, (long) i10, Unpooled.wrappedBuffer(bArr), channelPromise);
                a.this.c.pipeline().flush();
            }
        }, new AbstractC0057a<Connection>() { // from class: com.aliyun.alink.h2.connection.a.a.5
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super();
            }

            @Override // com.aliyun.alink.h2.api.CompletableListener
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public void complete(Connection connection) {
                com.aliyun.alink.h2.b.a.a("ConnectionImpl", "complete() called with: result = [" + connection + "]");
                CompletableListener completableListener2 = completableListener;
                if (completableListener2 != null) {
                    completableListener2.complete(connection);
                }
            }

            @Override // com.aliyun.alink.h2.api.CompletableListener
            public void completeExceptionally(Throwable th) {
                com.aliyun.alink.h2.b.a.a("ConnectionImpl", "completeExceptionally() called with: throwable = [" + th + "]");
                CompletableListener completableListener2 = completableListener;
                if (completableListener2 != null) {
                    completableListener2.completeExceptionally(th);
                }
            }
        });
    }

    @Override // com.aliyun.alink.h2.connection.ConnectionWriter
    public void writeHeaders(final Http2Headers http2Headers, final boolean z10, final Http2StreamListener http2StreamListener, final CompletableListener<StreamWriteContext> completableListener) {
        a(new com.aliyun.alink.h2.connection.a<AbstractC0057a<StreamWriteContext>, ChannelPromise>() { // from class: com.aliyun.alink.h2.connection.a.a.12
            @Override // com.aliyun.alink.h2.connection.a
            public void a(AbstractC0057a<StreamWriteContext> abstractC0057a, ChannelPromise channelPromise) {
                int iIncrementAndGetNextStreamId = a.this.f14995b.local().incrementAndGetNextStreamId();
                StringBuilder sbP = c.p(iIncrementAndGetNextStreamId, "write headers, streamId:", ", headers:");
                sbP.append(http2Headers);
                com.aliyun.alink.h2.b.a.a("ConnectionImpl", sbP.toString());
                Http2Stream http2StreamStream = a.this.f14995b.stream(iIncrementAndGetNextStreamId);
                if (http2StreamStream == null) {
                    try {
                        http2StreamStream = a.this.f14995b.local().createStream(iIncrementAndGetNextStreamId, false);
                    } catch (Http2Exception e10) {
                        channelPromise.tryFailure(e10);
                    }
                }
                Http2StreamListener http2StreamListener2 = http2StreamListener;
                if (http2StreamListener2 != null) {
                    a.this.a(http2StreamStream, http2StreamListener2);
                }
                abstractC0057a.a(new StreamWriteContext(http2StreamStream, a.this));
                a.this.f14997e.writeHeaders(a.this.c, iIncrementAndGetNextStreamId, http2Headers, 0, z10, channelPromise);
                a.this.c.pipeline().flush();
            }
        }, new AbstractC0057a<StreamWriteContext>() { // from class: com.aliyun.alink.h2.connection.a.a.13
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super();
            }

            @Override // com.aliyun.alink.h2.api.CompletableListener
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public void complete(StreamWriteContext streamWriteContext) {
                com.aliyun.alink.h2.b.a.a("ConnectionImpl", "writeHeaders complete() called with: result = [" + streamWriteContext + "]");
                CompletableListener completableListener2 = completableListener;
                if (completableListener2 != null) {
                    completableListener2.complete(streamWriteContext);
                }
            }

            @Override // com.aliyun.alink.h2.api.CompletableListener
            public void completeExceptionally(Throwable th) {
                com.aliyun.alink.h2.b.a.a("ConnectionImpl", "writeHeaders completeExceptionally() called with: throwable = [" + th + "]");
                CompletableListener completableListener2 = completableListener;
                if (completableListener2 != null) {
                    completableListener2.completeExceptionally(th);
                }
            }
        });
    }

    @Override // com.aliyun.alink.h2.connection.ConnectionWriter
    public void writeRst(final int i3, final int i10, final CompletableListener<Connection> completableListener) {
        a(new com.aliyun.alink.h2.connection.a<AbstractC0057a<Connection>, ChannelPromise>() { // from class: com.aliyun.alink.h2.connection.a.a.2
            @Override // com.aliyun.alink.h2.connection.a
            public void a(AbstractC0057a<Connection> abstractC0057a, ChannelPromise channelPromise) {
                com.aliyun.alink.h2.b.a.b("ConnectionImpl", "write data on connection " + a.this.c.channel().id() + ", stream id: " + i3 + ", error code: " + i10);
            }
        }, new AbstractC0057a<Connection>() { // from class: com.aliyun.alink.h2.connection.a.a.3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super();
            }

            @Override // com.aliyun.alink.h2.api.CompletableListener
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public void complete(Connection connection) {
                com.aliyun.alink.h2.b.a.a("ConnectionImpl", "complete() called with: result = [" + connection + "]");
                CompletableListener completableListener2 = completableListener;
                if (completableListener2 != null) {
                    completableListener2.complete(connection);
                }
            }

            @Override // com.aliyun.alink.h2.api.CompletableListener
            public void completeExceptionally(Throwable th) {
                com.aliyun.alink.h2.b.a.a("ConnectionImpl", "completeExceptionally() called with: throwable = [" + th + "]");
                CompletableListener completableListener2 = completableListener;
                if (completableListener2 != null) {
                    completableListener2.completeExceptionally(th);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Http2Stream http2Stream, Http2StreamListener http2StreamListener) {
        http2Stream.setProperty(this.f14994a, http2StreamListener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Http2Stream a(int i3) {
        return this.f14995b.stream(i3);
    }

    private Http2StreamListener a() {
        return a(this.f14995b.connectionStream());
    }

    private Http2StreamListener a(Http2Stream http2Stream) {
        return (Http2StreamListener) http2Stream.getProperty(this.f14994a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean a(Http2Stream http2Stream, d<Http2StreamListener> dVar) {
        Http2StreamListener http2StreamListenerA = a(http2Stream);
        if (http2StreamListenerA == null) {
            return false;
        }
        dVar.a(http2StreamListenerA);
        return true;
    }

    private <R> void a(final com.aliyun.alink.h2.connection.a<AbstractC0057a<R>, ChannelPromise> aVar, final AbstractC0057a<R> abstractC0057a) {
        final ChannelPromise channelPromiseNewPromise = this.c.newPromise();
        channelPromiseNewPromise.addListener((GenericFutureListener<? extends Future<? super Void>>) new GenericFutureListener<Future<? super Void>>() { // from class: com.aliyun.alink.h2.connection.a.a.6
            @Override // io.netty.util.concurrent.GenericFutureListener
            public void operationComplete(Future<? super Void> future) {
                com.aliyun.alink.h2.b.a.a("ConnectionImpl", "operationComplete() called with: future = [" + future + "]");
                if (future.isSuccess()) {
                    abstractC0057a.a();
                } else {
                    abstractC0057a.completeExceptionally(future.cause());
                }
            }
        });
        if (this.c.channel().eventLoop().inEventLoop()) {
            aVar.a(abstractC0057a, channelPromiseNewPromise);
        } else {
            this.c.channel().eventLoop().submit(new Runnable() { // from class: com.aliyun.alink.h2.connection.a.a.7
                @Override // java.lang.Runnable
                public void run() {
                    aVar.a(abstractC0057a, channelPromiseNewPromise);
                }
            });
        }
    }

    @Override // com.aliyun.alink.h2.connection.ConnectionReader
    public void onGoAwayRead(ChannelHandlerContext channelHandlerContext, int i3, long j, ByteBuf byteBuf) {
    }
}
