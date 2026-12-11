package io.netty.handler.codec.http2;

import androidx.appcompat.widget.d1;
import io.netty.buffer.ByteBuf;
import io.netty.buffer.Unpooled;
import io.netty.channel.ChannelFuture;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelPromise;
import io.netty.channel.embedded.EmbeddedChannel;
import io.netty.handler.codec.compression.ZlibCodecFactory;
import io.netty.handler.codec.compression.ZlibWrapper;
import io.netty.handler.codec.http.HttpHeaderNames;
import io.netty.handler.codec.http.HttpHeaderValues;
import io.netty.util.AsciiString;
import io.netty.util.concurrent.Promise;
import io.netty.util.concurrent.PromiseCombiner;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public class CompressorHttp2ConnectionEncoder extends DecoratingHttp2ConnectionEncoder {
    public static final int DEFAULT_COMPRESSION_LEVEL = 6;
    public static final int DEFAULT_MEM_LEVEL = 8;
    public static final int DEFAULT_WINDOW_BITS = 15;
    private final int compressionLevel;
    private final int memLevel;
    private final Http2Connection.PropertyKey propertyKey;
    private final int windowBits;

    public CompressorHttp2ConnectionEncoder(Http2ConnectionEncoder http2ConnectionEncoder) {
        this(http2ConnectionEncoder, 6, 15, 8);
    }

    private void bindCompressorToStream(EmbeddedChannel embeddedChannel, int i3) {
        Http2Stream http2StreamStream;
        if (embeddedChannel == null || (http2StreamStream = connection().stream(i3)) == null) {
            return;
        }
        http2StreamStream.setProperty(this.propertyKey, embeddedChannel);
    }

    private EmbeddedChannel newCompressionChannel(ChannelHandlerContext channelHandlerContext, ZlibWrapper zlibWrapper) {
        return new EmbeddedChannel(channelHandlerContext.channel().id(), channelHandlerContext.channel().metadata().hasDisconnect(), channelHandlerContext.channel().config(), ZlibCodecFactory.newZlibEncoder(zlibWrapper, this.compressionLevel, this.windowBits, this.memLevel));
    }

    private EmbeddedChannel newCompressor(ChannelHandlerContext channelHandlerContext, Http2Headers http2Headers, boolean z10) throws Http2Exception {
        if (z10) {
            return null;
        }
        AsciiString asciiString = HttpHeaderNames.CONTENT_ENCODING;
        CharSequence charSequence = http2Headers.get(asciiString);
        if (charSequence == null) {
            charSequence = HttpHeaderValues.IDENTITY;
        }
        EmbeddedChannel embeddedChannelNewContentCompressor = newContentCompressor(channelHandlerContext, charSequence);
        if (embeddedChannelNewContentCompressor != null) {
            CharSequence targetContentEncoding = getTargetContentEncoding(charSequence);
            if (HttpHeaderValues.IDENTITY.contentEqualsIgnoreCase(targetContentEncoding)) {
                http2Headers.remove(asciiString);
            } else {
                http2Headers.set(asciiString, targetContentEncoding);
            }
            http2Headers.remove(HttpHeaderNames.CONTENT_LENGTH);
        }
        return embeddedChannelNewContentCompressor;
    }

    private static ByteBuf nextReadableBuf(EmbeddedChannel embeddedChannel) {
        while (true) {
            ByteBuf byteBuf = (ByteBuf) embeddedChannel.readOutbound();
            if (byteBuf == null) {
                return null;
            }
            if (byteBuf.isReadable()) {
                return byteBuf;
            }
            byteBuf.release();
        }
    }

    public void cleanup(Http2Stream http2Stream, EmbeddedChannel embeddedChannel) {
        if (embeddedChannel.finish()) {
            while (true) {
                ByteBuf byteBuf = (ByteBuf) embeddedChannel.readOutbound();
                if (byteBuf == null) {
                    break;
                } else {
                    byteBuf.release();
                }
            }
        }
        http2Stream.removeProperty(this.propertyKey);
    }

    public EmbeddedChannel newContentCompressor(ChannelHandlerContext channelHandlerContext, CharSequence charSequence) throws Http2Exception {
        if (HttpHeaderValues.GZIP.contentEqualsIgnoreCase(charSequence) || HttpHeaderValues.X_GZIP.contentEqualsIgnoreCase(charSequence)) {
            return newCompressionChannel(channelHandlerContext, ZlibWrapper.GZIP);
        }
        if (HttpHeaderValues.DEFLATE.contentEqualsIgnoreCase(charSequence) || HttpHeaderValues.X_DEFLATE.contentEqualsIgnoreCase(charSequence)) {
            return newCompressionChannel(channelHandlerContext, ZlibWrapper.ZLIB);
        }
        return null;
    }

    @Override // io.netty.handler.codec.http2.DecoratingHttp2FrameWriter, io.netty.handler.codec.http2.Http2DataWriter
    public ChannelFuture writeData(ChannelHandlerContext channelHandlerContext, int i3, ByteBuf byteBuf, int i10, boolean z10, ChannelPromise channelPromise) {
        ChannelPromise channelPromise2;
        Throwable th;
        boolean z11;
        Http2Stream http2StreamStream = connection().stream(i3);
        EmbeddedChannel embeddedChannel = http2StreamStream == null ? null : (EmbeddedChannel) http2StreamStream.getProperty(this.propertyKey);
        if (embeddedChannel == null) {
            return super.writeData(channelHandlerContext, i3, byteBuf, i10, z10, channelPromise);
        }
        try {
            try {
                embeddedChannel.writeOutbound(byteBuf);
                ByteBuf byteBufNextReadableBuf = nextReadableBuf(embeddedChannel);
                try {
                    if (byteBufNextReadableBuf != null) {
                        channelPromise2 = channelPromise;
                        PromiseCombiner promiseCombiner = new PromiseCombiner();
                        int i11 = i10;
                        while (true) {
                            ByteBuf byteBuf2 = byteBufNextReadableBuf;
                            byteBufNextReadableBuf = nextReadableBuf(embeddedChannel);
                            boolean z12 = true;
                            boolean z13 = byteBufNextReadableBuf == null && z10;
                            if (z13 && embeddedChannel.finish()) {
                                byteBufNextReadableBuf = nextReadableBuf(embeddedChannel);
                                if (byteBufNextReadableBuf != null) {
                                    z12 = false;
                                }
                                z11 = z12;
                            } else {
                                z11 = z13;
                            }
                            ChannelPromise channelPromiseNewPromise = channelHandlerContext.newPromise();
                            promiseCombiner.add((Promise) channelPromiseNewPromise);
                            super.writeData(channelHandlerContext, i3, byteBuf2, i11, z11, channelPromiseNewPromise);
                            if (byteBufNextReadableBuf == null) {
                                break;
                            }
                            i11 = 0;
                        }
                        promiseCombiner.finish(channelPromise2);
                        if (z10) {
                            cleanup(http2StreamStream, embeddedChannel);
                            return channelPromise2;
                        }
                        return channelPromise2;
                    }
                    if (!z10) {
                        channelPromise.setSuccess();
                        if (z10) {
                            cleanup(http2StreamStream, embeddedChannel);
                        }
                        return channelPromise;
                    }
                    if (embeddedChannel.finish()) {
                        try {
                            byteBufNextReadableBuf = nextReadableBuf(embeddedChannel);
                        } catch (Throwable th2) {
                            th = th2;
                            channelPromise2 = channelPromise;
                        }
                    }
                    if (byteBufNextReadableBuf == null) {
                        byteBufNextReadableBuf = Unpooled.EMPTY_BUFFER;
                    }
                    try {
                        ChannelFuture channelFutureWriteData = super.writeData(channelHandlerContext, i3, byteBufNextReadableBuf, i10, true, channelPromise);
                        if (z10) {
                            cleanup(http2StreamStream, embeddedChannel);
                        }
                        return channelFutureWriteData;
                    } catch (Throwable th3) {
                        th = th3;
                        channelPromise2 = channelPromise;
                    }
                } catch (Throwable th4) {
                    th = th4;
                }
            } catch (Throwable th5) {
                th = th5;
                channelPromise2 = channelPromise;
            }
            channelPromise2.tryFailure(th);
            return channelPromise2;
        } finally {
            if (z10) {
                cleanup(http2StreamStream, embeddedChannel);
            }
        }
        th = th;
    }

    @Override // io.netty.handler.codec.http2.DecoratingHttp2FrameWriter, io.netty.handler.codec.http2.Http2FrameWriter
    public ChannelFuture writeHeaders(ChannelHandlerContext channelHandlerContext, int i3, Http2Headers http2Headers, int i10, boolean z10, ChannelPromise channelPromise) {
        try {
            EmbeddedChannel embeddedChannelNewCompressor = newCompressor(channelHandlerContext, http2Headers, z10);
            ChannelFuture channelFutureWriteHeaders = super.writeHeaders(channelHandlerContext, i3, http2Headers, i10, z10, channelPromise);
            try {
                bindCompressorToStream(embeddedChannelNewCompressor, i3);
                return channelFutureWriteHeaders;
            } catch (Throwable th) {
                th = th;
                channelPromise.tryFailure(th);
                return channelPromise;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public CompressorHttp2ConnectionEncoder(Http2ConnectionEncoder http2ConnectionEncoder, int i3, int i10, int i11) {
        super(http2ConnectionEncoder);
        if (i3 < 0 || i3 > 9) {
            throw new IllegalArgumentException(d1.m(i3, "compressionLevel: ", " (expected: 0-9)"));
        }
        if (i10 < 9 || i10 > 15) {
            throw new IllegalArgumentException(d1.m(i10, "windowBits: ", " (expected: 9-15)"));
        }
        if (i11 < 1 || i11 > 9) {
            throw new IllegalArgumentException(d1.m(i11, "memLevel: ", " (expected: 1-9)"));
        }
        this.compressionLevel = i3;
        this.windowBits = i10;
        this.memLevel = i11;
        this.propertyKey = connection().newKey();
        connection().addListener(new Http2ConnectionAdapter() { // from class: io.netty.handler.codec.http2.CompressorHttp2ConnectionEncoder.1
            @Override // io.netty.handler.codec.http2.Http2ConnectionAdapter, io.netty.handler.codec.http2.Http2Connection.Listener
            public void onStreamRemoved(Http2Stream http2Stream) {
                EmbeddedChannel embeddedChannel = (EmbeddedChannel) http2Stream.getProperty(CompressorHttp2ConnectionEncoder.this.propertyKey);
                if (embeddedChannel != null) {
                    CompressorHttp2ConnectionEncoder.this.cleanup(http2Stream, embeddedChannel);
                }
            }
        });
    }

    @Override // io.netty.handler.codec.http2.DecoratingHttp2FrameWriter, io.netty.handler.codec.http2.Http2FrameWriter
    public ChannelFuture writeHeaders(ChannelHandlerContext channelHandlerContext, int i3, Http2Headers http2Headers, int i10, short s10, boolean z10, int i11, boolean z11, ChannelPromise channelPromise) {
        try {
            EmbeddedChannel embeddedChannelNewCompressor = newCompressor(channelHandlerContext, http2Headers, z11);
            ChannelFuture channelFutureWriteHeaders = super.writeHeaders(channelHandlerContext, i3, http2Headers, i10, s10, z10, i11, z11, channelPromise);
            try {
                bindCompressorToStream(embeddedChannelNewCompressor, i3);
                return channelFutureWriteHeaders;
            } catch (Throwable th) {
                th = th;
                channelPromise.tryFailure(th);
                return channelPromise;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public CharSequence getTargetContentEncoding(CharSequence charSequence) throws Http2Exception {
        return charSequence;
    }
}
