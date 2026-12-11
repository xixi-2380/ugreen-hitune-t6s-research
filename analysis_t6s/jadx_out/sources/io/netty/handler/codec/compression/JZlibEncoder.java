package io.netty.handler.codec.compression;

import androidx.appcompat.widget.d1;
import com.jcraft.jzlib.Deflater;
import com.jcraft.jzlib.JZlib;
import io.netty.buffer.ByteBuf;
import io.netty.buffer.Unpooled;
import io.netty.channel.ChannelFuture;
import io.netty.channel.ChannelFutureListener;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelPromise;
import io.netty.channel.ChannelPromiseNotifier;
import io.netty.util.concurrent.EventExecutor;
import io.netty.util.concurrent.Future;
import io.netty.util.concurrent.GenericFutureListener;
import io.netty.util.internal.EmptyArrays;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public class JZlibEncoder extends ZlibEncoder {
    private volatile ChannelHandlerContext ctx;
    private volatile boolean finished;
    private final int wrapperOverhead;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final Deflater f32649z;

    public JZlibEncoder() {
        this(6);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public ChannelHandlerContext ctx() {
        ChannelHandlerContext channelHandlerContext = this.ctx;
        if (channelHandlerContext != null) {
            return channelHandlerContext;
        }
        throw new IllegalStateException("not added to a pipeline");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public ChannelFuture finishEncode(ChannelHandlerContext channelHandlerContext, ChannelPromise channelPromise) {
        if (this.finished) {
            channelPromise.setSuccess();
            return channelPromise;
        }
        this.finished = true;
        try {
            this.f32649z.next_in = EmptyArrays.EMPTY_BYTES;
            this.f32649z.next_in_index = 0;
            this.f32649z.avail_in = 0;
            byte[] bArr = new byte[32];
            this.f32649z.next_out = bArr;
            this.f32649z.next_out_index = 0;
            this.f32649z.avail_out = 32;
            int iDeflate = this.f32649z.deflate(4);
            if (iDeflate == 0 || iDeflate == 1) {
                return channelHandlerContext.writeAndFlush(this.f32649z.next_out_index != 0 ? Unpooled.wrappedBuffer(bArr, 0, this.f32649z.next_out_index) : Unpooled.EMPTY_BUFFER, channelPromise);
            }
            channelPromise.setFailure((Throwable) ZlibUtil.deflaterException(this.f32649z, "compression failure", iDeflate));
            return channelPromise;
        } finally {
            this.f32649z.deflateEnd();
            this.f32649z.next_in = null;
            this.f32649z.next_out = null;
        }
    }

    @Override // io.netty.handler.codec.compression.ZlibEncoder
    public ChannelFuture close() {
        return close(ctx().channel().newPromise());
    }

    @Override // io.netty.channel.ChannelHandlerAdapter, io.netty.channel.ChannelHandler
    public void handlerAdded(ChannelHandlerContext channelHandlerContext) throws Exception {
        this.ctx = channelHandlerContext;
    }

    @Override // io.netty.handler.codec.compression.ZlibEncoder
    public boolean isClosed() {
        return this.finished;
    }

    public JZlibEncoder(int i3) {
        this(ZlibWrapper.ZLIB, i3);
    }

    @Override // io.netty.handler.codec.compression.ZlibEncoder
    public ChannelFuture close(final ChannelPromise channelPromise) {
        ChannelHandlerContext channelHandlerContextCtx = ctx();
        EventExecutor eventExecutorExecutor = channelHandlerContextCtx.executor();
        if (eventExecutorExecutor.inEventLoop()) {
            return finishEncode(channelHandlerContextCtx, channelPromise);
        }
        final ChannelPromise channelPromiseNewPromise = channelHandlerContextCtx.newPromise();
        eventExecutorExecutor.execute(new Runnable() { // from class: io.netty.handler.codec.compression.JZlibEncoder.1
            @Override // java.lang.Runnable
            public void run() {
                JZlibEncoder jZlibEncoder = JZlibEncoder.this;
                jZlibEncoder.finishEncode(jZlibEncoder.ctx(), channelPromiseNewPromise).addListener((GenericFutureListener<? extends Future<? super Void>>) new ChannelPromiseNotifier(channelPromise));
            }
        });
        return channelPromiseNewPromise;
    }

    @Override // io.netty.handler.codec.MessageToByteEncoder
    public void encode(ChannelHandlerContext channelHandlerContext, ByteBuf byteBuf, ByteBuf byteBuf2) throws Exception {
        if (this.finished) {
            byteBuf2.writeBytes(byteBuf);
            return;
        }
        int i3 = byteBuf.readableBytes();
        if (i3 == 0) {
            return;
        }
        try {
            boolean zHasArray = byteBuf.hasArray();
            this.f32649z.avail_in = i3;
            if (zHasArray) {
                this.f32649z.next_in = byteBuf.array();
                this.f32649z.next_in_index = byteBuf.arrayOffset() + byteBuf.readerIndex();
            } else {
                byte[] bArr = new byte[i3];
                byteBuf.getBytes(byteBuf.readerIndex(), bArr);
                this.f32649z.next_in = bArr;
                this.f32649z.next_in_index = 0;
            }
            int i10 = this.f32649z.next_in_index;
            int iCeil = ((int) Math.ceil(((double) i3) * 1.001d)) + 12 + this.wrapperOverhead;
            byteBuf2.ensureWritable(iCeil);
            this.f32649z.avail_out = iCeil;
            this.f32649z.next_out = byteBuf2.array();
            this.f32649z.next_out_index = byteBuf2.arrayOffset() + byteBuf2.writerIndex();
            int i11 = this.f32649z.next_out_index;
            try {
                int iDeflate = this.f32649z.deflate(2);
                byteBuf.skipBytes(this.f32649z.next_in_index - i10);
                if (iDeflate != 0) {
                    ZlibUtil.fail(this.f32649z, "compression failure", iDeflate);
                }
                int i12 = this.f32649z.next_out_index - i11;
                if (i12 > 0) {
                    byteBuf2.writerIndex(byteBuf2.writerIndex() + i12);
                }
                this.f32649z.next_in = null;
                this.f32649z.next_out = null;
            } catch (Throwable th) {
                byteBuf.skipBytes(this.f32649z.next_in_index - i10);
                throw th;
            }
        } catch (Throwable th2) {
            this.f32649z.next_in = null;
            this.f32649z.next_out = null;
            throw th2;
        }
    }

    public JZlibEncoder(ZlibWrapper zlibWrapper) {
        this(zlibWrapper, 6);
    }

    public JZlibEncoder(ZlibWrapper zlibWrapper, int i3) {
        this(zlibWrapper, i3, 15, 8);
    }

    public JZlibEncoder(ZlibWrapper zlibWrapper, int i3, int i10, int i11) {
        Deflater deflater = new Deflater();
        this.f32649z = deflater;
        if (i3 < 0 || i3 > 9) {
            throw new IllegalArgumentException(d1.m(i3, "compressionLevel: ", " (expected: 0-9)"));
        }
        if (i10 < 9 || i10 > 15) {
            throw new IllegalArgumentException(d1.m(i10, "windowBits: ", " (expected: 9-15)"));
        }
        if (i11 < 1 || i11 > 9) {
            throw new IllegalArgumentException(d1.m(i11, "memLevel: ", " (expected: 1-9)"));
        }
        if (zlibWrapper != null) {
            ZlibWrapper zlibWrapper2 = ZlibWrapper.ZLIB_OR_NONE;
            if (zlibWrapper != zlibWrapper2) {
                int iInit = deflater.init(i3, i10, i11, ZlibUtil.convertWrapperType(zlibWrapper));
                if (iInit != 0) {
                    ZlibUtil.fail(deflater, "initialization failure", iInit);
                }
                this.wrapperOverhead = ZlibUtil.wrapperOverhead(zlibWrapper);
                return;
            }
            throw new IllegalArgumentException("wrapper '" + zlibWrapper2 + "' is not allowed for compression.");
        }
        throw new NullPointerException("wrapper");
    }

    @Override // io.netty.channel.ChannelOutboundHandlerAdapter, io.netty.channel.ChannelOutboundHandler
    public void close(final ChannelHandlerContext channelHandlerContext, final ChannelPromise channelPromise) {
        ChannelFuture channelFutureFinishEncode = finishEncode(channelHandlerContext, channelHandlerContext.newPromise());
        channelFutureFinishEncode.addListener((GenericFutureListener<? extends Future<? super Void>>) new ChannelFutureListener() { // from class: io.netty.handler.codec.compression.JZlibEncoder.2
            @Override // io.netty.util.concurrent.GenericFutureListener
            public void operationComplete(ChannelFuture channelFuture) throws Exception {
                channelHandlerContext.close(channelPromise);
            }
        });
        if (channelFutureFinishEncode.isDone()) {
            return;
        }
        channelHandlerContext.executor().schedule(new Runnable() { // from class: io.netty.handler.codec.compression.JZlibEncoder.3
            @Override // java.lang.Runnable
            public void run() {
                channelHandlerContext.close(channelPromise);
            }
        }, 10L, TimeUnit.SECONDS);
    }

    public JZlibEncoder(byte[] bArr) {
        this(6, bArr);
    }

    public JZlibEncoder(int i3, byte[] bArr) {
        this(i3, 15, 8, bArr);
    }

    public JZlibEncoder(int i3, int i10, int i11, byte[] bArr) {
        Deflater deflater = new Deflater();
        this.f32649z = deflater;
        if (i3 < 0 || i3 > 9) {
            throw new IllegalArgumentException(d1.m(i3, "compressionLevel: ", " (expected: 0-9)"));
        }
        if (i10 < 9 || i10 > 15) {
            throw new IllegalArgumentException(d1.m(i10, "windowBits: ", " (expected: 9-15)"));
        }
        if (i11 < 1 || i11 > 9) {
            throw new IllegalArgumentException(d1.m(i11, "memLevel: ", " (expected: 1-9)"));
        }
        if (bArr != null) {
            int iDeflateInit = deflater.deflateInit(i3, i10, i11, JZlib.W_ZLIB);
            if (iDeflateInit != 0) {
                ZlibUtil.fail(deflater, "initialization failure", iDeflateInit);
            } else {
                int iDeflateSetDictionary = deflater.deflateSetDictionary(bArr, bArr.length);
                if (iDeflateSetDictionary != 0) {
                    ZlibUtil.fail(deflater, "failed to set the dictionary", iDeflateSetDictionary);
                }
            }
            this.wrapperOverhead = ZlibUtil.wrapperOverhead(ZlibWrapper.ZLIB);
            return;
        }
        throw new NullPointerException("dictionary");
    }
}
