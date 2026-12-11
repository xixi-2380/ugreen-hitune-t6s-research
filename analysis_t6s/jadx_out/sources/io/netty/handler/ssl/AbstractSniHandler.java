package io.netty.handler.ssl;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufUtil;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelOutboundHandler;
import io.netty.channel.ChannelPromise;
import io.netty.handler.codec.ByteToMessageDecoder;
import io.netty.handler.codec.DecoderException;
import io.netty.util.CharsetUtil;
import io.netty.util.concurrent.Future;
import io.netty.util.concurrent.FutureListener;
import io.netty.util.internal.PlatformDependent;
import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;
import java.net.SocketAddress;
import java.util.List;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractSniHandler<T> extends ByteToMessageDecoder implements ChannelOutboundHandler {
    private static final int MAX_SSL_RECORDS = 4;
    private static final InternalLogger logger = InternalLoggerFactory.getInstance((Class<?>) AbstractSniHandler.class);
    private boolean handshakeFailed;
    private boolean readPending;
    private boolean suppressRead;

    /* JADX INFO: Access modifiers changed from: private */
    public void fireSniCompletionEvent(ChannelHandlerContext channelHandlerContext, String str, Future<T> future) {
        Throwable thCause = future.cause();
        if (thCause == null) {
            channelHandlerContext.fireUserEventTriggered((Object) new SniCompletionEvent(str));
        } else {
            channelHandlerContext.fireUserEventTriggered((Object) new SniCompletionEvent(str, thCause));
        }
    }

    private void select(final ChannelHandlerContext channelHandlerContext, final String str) throws Exception {
        Future<T> futureLookup = lookup(channelHandlerContext, str);
        if (futureLookup.isDone()) {
            fireSniCompletionEvent(channelHandlerContext, str, futureLookup);
            onLookupComplete(channelHandlerContext, str, futureLookup);
        } else {
            this.suppressRead = true;
            futureLookup.addListener(new FutureListener<T>() { // from class: io.netty.handler.ssl.AbstractSniHandler.1
                @Override // io.netty.util.concurrent.GenericFutureListener
                public void operationComplete(Future<T> future) throws Exception {
                    try {
                        AbstractSniHandler.this.suppressRead = false;
                        try {
                            try {
                                AbstractSniHandler.this.fireSniCompletionEvent(channelHandlerContext, str, future);
                                AbstractSniHandler.this.onLookupComplete(channelHandlerContext, str, future);
                            } catch (Throwable th) {
                                channelHandlerContext.fireExceptionCaught(th);
                            }
                        } catch (DecoderException e10) {
                            channelHandlerContext.fireExceptionCaught((Throwable) e10);
                        } catch (Exception e11) {
                            channelHandlerContext.fireExceptionCaught((Throwable) new DecoderException(e11));
                        }
                        if (AbstractSniHandler.this.readPending) {
                            AbstractSniHandler.this.readPending = false;
                            channelHandlerContext.read();
                        }
                    } catch (Throwable th2) {
                        if (AbstractSniHandler.this.readPending) {
                            AbstractSniHandler.this.readPending = false;
                            channelHandlerContext.read();
                        }
                        throw th2;
                    }
                }
            });
        }
    }

    @Override // io.netty.channel.ChannelOutboundHandler
    public void bind(ChannelHandlerContext channelHandlerContext, SocketAddress socketAddress, ChannelPromise channelPromise) throws Exception {
        channelHandlerContext.bind(socketAddress, channelPromise);
    }

    @Override // io.netty.channel.ChannelOutboundHandler
    public void close(ChannelHandlerContext channelHandlerContext, ChannelPromise channelPromise) throws Exception {
        channelHandlerContext.close(channelPromise);
    }

    @Override // io.netty.channel.ChannelOutboundHandler
    public void connect(ChannelHandlerContext channelHandlerContext, SocketAddress socketAddress, SocketAddress socketAddress2, ChannelPromise channelPromise) throws Exception {
        channelHandlerContext.connect(socketAddress, socketAddress2, channelPromise);
    }

    @Override // io.netty.handler.codec.ByteToMessageDecoder
    public void decode(ChannelHandlerContext channelHandlerContext, ByteBuf byteBuf, List<Object> list) throws Exception {
        if (this.suppressRead || this.handshakeFailed) {
            return;
        }
        int iWriterIndex = byteBuf.writerIndex();
        for (int i3 = 0; i3 < 4; i3++) {
            try {
                int i10 = byteBuf.readerIndex();
                int i11 = iWriterIndex - i10;
                if (i11 < 5) {
                    return;
                }
                switch (byteBuf.getUnsignedByte(i10)) {
                    case 20:
                    case 21:
                        int encryptedPacketLength = SslUtils.getEncryptedPacketLength(byteBuf, i10);
                        if (encryptedPacketLength != -2) {
                            if (encryptedPacketLength != -1 && i11 - 5 >= encryptedPacketLength) {
                                byteBuf.skipBytes(encryptedPacketLength);
                                break;
                            }
                            return;
                        }
                        this.handshakeFailed = true;
                        NotSslRecordException notSslRecordException = new NotSslRecordException("not an SSL/TLS record: " + ByteBufUtil.hexDump(byteBuf));
                        byteBuf.skipBytes(byteBuf.readableBytes());
                        channelHandlerContext.fireUserEventTriggered((Object) new SniCompletionEvent(notSslRecordException));
                        SslUtils.handleHandshakeFailure(channelHandlerContext, notSslRecordException, true);
                        throw notSslRecordException;
                    case 22:
                        if (byteBuf.getUnsignedByte(i10 + 1) == 3) {
                            int unsignedShort = byteBuf.getUnsignedShort(i10 + 3) + 5;
                            if (i11 < unsignedShort) {
                                return;
                            }
                            int i12 = unsignedShort + i10;
                            int i13 = i10 + 43;
                            if (i12 - i13 >= 6) {
                                int unsignedByte = byteBuf.getUnsignedByte(i13) + 1 + i13;
                                int unsignedShort2 = byteBuf.getUnsignedShort(unsignedByte) + 2 + unsignedByte;
                                int unsignedByte2 = byteBuf.getUnsignedByte(unsignedShort2) + 1 + unsignedShort2;
                                int unsignedShort3 = byteBuf.getUnsignedShort(unsignedByte2);
                                int i14 = unsignedByte2 + 2;
                                int i15 = unsignedShort3 + i14;
                                if (i15 <= i12) {
                                    while (i15 - i14 >= 4) {
                                        int unsignedShort4 = byteBuf.getUnsignedShort(i14);
                                        int unsignedShort5 = byteBuf.getUnsignedShort(i14 + 2);
                                        int i16 = i14 + 4;
                                        if (i15 - i16 >= unsignedShort5) {
                                            if (unsignedShort4 == 0) {
                                                int i17 = i14 + 6;
                                                if (i15 - i17 >= 3) {
                                                    int i18 = i14 + 7;
                                                    if (byteBuf.getUnsignedByte(i17) == 0) {
                                                        int unsignedShort6 = byteBuf.getUnsignedShort(i18);
                                                        int i19 = i14 + 9;
                                                        if (i15 - i19 >= unsignedShort6) {
                                                            try {
                                                                select(channelHandlerContext, byteBuf.toString(i19, unsignedShort6, CharsetUtil.US_ASCII).toLowerCase(Locale.US));
                                                                return;
                                                            } catch (Throwable th) {
                                                                PlatformDependent.throwException(th);
                                                                return;
                                                            }
                                                        }
                                                    }
                                                }
                                            } else {
                                                i14 = i16 + unsignedShort5;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        select(channelHandlerContext, null);
                    default:
                        select(channelHandlerContext, null);
                }
            } catch (NotSslRecordException e10) {
                throw e10;
            } catch (Exception e11) {
                InternalLogger internalLogger = logger;
                if (internalLogger.isDebugEnabled()) {
                    internalLogger.debug("Unexpected client hello packet: " + ByteBufUtil.hexDump(byteBuf), (Throwable) e11);
                }
            }
        }
        select(channelHandlerContext, null);
    }

    @Override // io.netty.channel.ChannelOutboundHandler
    public void deregister(ChannelHandlerContext channelHandlerContext, ChannelPromise channelPromise) throws Exception {
        channelHandlerContext.deregister(channelPromise);
    }

    @Override // io.netty.channel.ChannelOutboundHandler
    public void disconnect(ChannelHandlerContext channelHandlerContext, ChannelPromise channelPromise) throws Exception {
        channelHandlerContext.disconnect(channelPromise);
    }

    @Override // io.netty.channel.ChannelOutboundHandler
    public void flush(ChannelHandlerContext channelHandlerContext) throws Exception {
        channelHandlerContext.flush();
    }

    public abstract Future<T> lookup(ChannelHandlerContext channelHandlerContext, String str) throws Exception;

    public abstract void onLookupComplete(ChannelHandlerContext channelHandlerContext, String str, Future<T> future) throws Exception;

    @Override // io.netty.channel.ChannelOutboundHandler
    public void read(ChannelHandlerContext channelHandlerContext) throws Exception {
        if (this.suppressRead) {
            this.readPending = true;
        } else {
            channelHandlerContext.read();
        }
    }

    @Override // io.netty.channel.ChannelOutboundHandler
    public void write(ChannelHandlerContext channelHandlerContext, Object obj, ChannelPromise channelPromise) throws Exception {
        channelHandlerContext.write(obj, channelPromise);
    }
}
