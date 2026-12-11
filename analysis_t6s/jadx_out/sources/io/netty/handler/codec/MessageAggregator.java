package io.netty.handler.codec;

import androidx.appcompat.widget.d1;
import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufHolder;
import io.netty.buffer.CompositeByteBuf;
import io.netty.buffer.Unpooled;
import io.netty.channel.ChannelFuture;
import io.netty.channel.ChannelFutureListener;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelPipeline;
import io.netty.util.ReferenceCountUtil;
import io.netty.util.concurrent.Future;
import io.netty.util.concurrent.GenericFutureListener;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class MessageAggregator<I, S, C extends ByteBufHolder, O extends ByteBufHolder> extends MessageToMessageDecoder<I> {
    private static final int DEFAULT_MAX_COMPOSITEBUFFER_COMPONENTS = 1024;
    private ChannelFutureListener continueResponseWriteListener;
    private ChannelHandlerContext ctx;
    private O currentMessage;
    private boolean handlingOversizedMessage;
    private final int maxContentLength;
    private int maxCumulationBufferComponents;

    public MessageAggregator(int i3) {
        this.maxCumulationBufferComponents = 1024;
        validateMaxContentLength(i3);
        this.maxContentLength = i3;
    }

    private static void appendPartialContent(CompositeByteBuf compositeByteBuf, ByteBuf byteBuf) {
        if (byteBuf.isReadable()) {
            compositeByteBuf.addComponent(true, byteBuf.retain());
        }
    }

    private void invokeHandleOversizedMessage(ChannelHandlerContext channelHandlerContext, S s10) throws Exception {
        this.handlingOversizedMessage = true;
        this.currentMessage = null;
        try {
            handleOversizedMessage(channelHandlerContext, s10);
        } finally {
            ReferenceCountUtil.release(s10);
        }
    }

    private void releaseCurrentMessage() {
        O o3 = this.currentMessage;
        if (o3 != null) {
            o3.release();
            this.currentMessage = null;
            this.handlingOversizedMessage = false;
        }
    }

    private static void validateMaxContentLength(int i3) {
        if (i3 < 0) {
            throw new IllegalArgumentException(d1.m(i3, "maxContentLength: ", " (expected: >= 0)"));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // io.netty.handler.codec.MessageToMessageDecoder
    public boolean acceptInboundMessage(Object obj) throws Exception {
        if (super.acceptInboundMessage(obj)) {
            return (isContentMessage(obj) || isStartMessage(obj)) && !isAggregated(obj);
        }
        return false;
    }

    public abstract O beginAggregation(S s10, ByteBuf byteBuf) throws Exception;

    @Override // io.netty.channel.ChannelInboundHandlerAdapter, io.netty.channel.ChannelInboundHandler
    public void channelInactive(ChannelHandlerContext channelHandlerContext) throws Exception {
        try {
            super.channelInactive(channelHandlerContext);
        } finally {
            releaseCurrentMessage();
        }
    }

    @Override // io.netty.channel.ChannelInboundHandlerAdapter, io.netty.channel.ChannelInboundHandler
    public void channelReadComplete(ChannelHandlerContext channelHandlerContext) throws Exception {
        if (this.currentMessage != null && !channelHandlerContext.channel().config().isAutoRead()) {
            channelHandlerContext.read();
        }
        channelHandlerContext.fireChannelReadComplete();
    }

    public abstract boolean closeAfterContinueResponse(Object obj) throws Exception;

    public final ChannelHandlerContext ctx() {
        ChannelHandlerContext channelHandlerContext = this.ctx;
        if (channelHandlerContext != null) {
            return channelHandlerContext;
        }
        throw new IllegalStateException("not added to a pipeline yet");
    }

    @Override // io.netty.handler.codec.MessageToMessageDecoder
    public void decode(final ChannelHandlerContext channelHandlerContext, I i3, List<Object> list) throws Exception {
        boolean zIsLastContentMessage;
        if (!isStartMessage(i3)) {
            if (!isContentMessage(i3)) {
                throw new MessageAggregationException();
            }
            O o3 = this.currentMessage;
            if (o3 == null) {
                return;
            }
            CompositeByteBuf compositeByteBuf = (CompositeByteBuf) o3.content();
            ByteBufHolder byteBufHolder = (ByteBufHolder) i3;
            if (compositeByteBuf.readableBytes() > this.maxContentLength - byteBufHolder.content().readableBytes()) {
                invokeHandleOversizedMessage(channelHandlerContext, this.currentMessage);
                return;
            }
            appendPartialContent(compositeByteBuf, byteBufHolder.content());
            aggregate(this.currentMessage, byteBufHolder);
            if (byteBufHolder instanceof DecoderResultProvider) {
                DecoderResult decoderResult = ((DecoderResultProvider) byteBufHolder).decoderResult();
                if (decoderResult.isSuccess()) {
                    zIsLastContentMessage = isLastContentMessage(byteBufHolder);
                } else {
                    O o5 = this.currentMessage;
                    if (o5 instanceof DecoderResultProvider) {
                        ((DecoderResultProvider) o5).setDecoderResult(DecoderResult.failure(decoderResult.cause()));
                    }
                    zIsLastContentMessage = true;
                }
            } else {
                zIsLastContentMessage = isLastContentMessage(byteBufHolder);
            }
            if (zIsLastContentMessage) {
                finishAggregation(this.currentMessage);
                list.add(this.currentMessage);
                this.currentMessage = null;
                return;
            }
            return;
        }
        this.handlingOversizedMessage = false;
        O o8 = this.currentMessage;
        if (o8 != null) {
            o8.release();
            this.currentMessage = null;
            throw new MessageAggregationException();
        }
        Object objNewContinueResponse = newContinueResponse(i3, this.maxContentLength, channelHandlerContext.pipeline());
        if (objNewContinueResponse != null) {
            ChannelFutureListener channelFutureListener = this.continueResponseWriteListener;
            if (channelFutureListener == null) {
                channelFutureListener = new ChannelFutureListener() { // from class: io.netty.handler.codec.MessageAggregator.1
                    @Override // io.netty.util.concurrent.GenericFutureListener
                    public void operationComplete(ChannelFuture channelFuture) throws Exception {
                        if (channelFuture.isSuccess()) {
                            return;
                        }
                        channelHandlerContext.fireExceptionCaught(channelFuture.cause());
                    }
                };
                this.continueResponseWriteListener = channelFutureListener;
            }
            boolean zCloseAfterContinueResponse = closeAfterContinueResponse(objNewContinueResponse);
            this.handlingOversizedMessage = ignoreContentAfterContinueResponse(objNewContinueResponse);
            Future<Void> futureAddListener = channelHandlerContext.writeAndFlush(objNewContinueResponse).addListener((GenericFutureListener<? extends Future<? super Void>>) channelFutureListener);
            if (zCloseAfterContinueResponse) {
                futureAddListener.addListener((GenericFutureListener<? extends Future<? super Void>>) ChannelFutureListener.CLOSE);
                return;
            } else if (this.handlingOversizedMessage) {
                return;
            }
        } else if (isContentLengthInvalid(i3, this.maxContentLength)) {
            invokeHandleOversizedMessage(channelHandlerContext, i3);
            return;
        }
        if ((i3 instanceof DecoderResultProvider) && !((DecoderResultProvider) i3).decoderResult().isSuccess()) {
            ByteBufHolder byteBufHolderBeginAggregation = i3 instanceof ByteBufHolder ? beginAggregation(i3, ((ByteBufHolder) i3).content().retain()) : beginAggregation(i3, Unpooled.EMPTY_BUFFER);
            finishAggregation(byteBufHolderBeginAggregation);
            list.add(byteBufHolderBeginAggregation);
        } else {
            CompositeByteBuf compositeByteBufCompositeBuffer = channelHandlerContext.alloc().compositeBuffer(this.maxCumulationBufferComponents);
            if (i3 instanceof ByteBufHolder) {
                appendPartialContent(compositeByteBufCompositeBuffer, ((ByteBufHolder) i3).content());
            }
            this.currentMessage = (O) beginAggregation(i3, compositeByteBufCompositeBuffer);
        }
    }

    public void handleOversizedMessage(ChannelHandlerContext channelHandlerContext, S s10) throws Exception {
        channelHandlerContext.fireExceptionCaught((Throwable) new TooLongFrameException("content length exceeded " + maxContentLength() + " bytes."));
    }

    @Override // io.netty.channel.ChannelHandlerAdapter, io.netty.channel.ChannelHandler
    public void handlerAdded(ChannelHandlerContext channelHandlerContext) throws Exception {
        this.ctx = channelHandlerContext;
    }

    @Override // io.netty.channel.ChannelHandlerAdapter, io.netty.channel.ChannelHandler
    public void handlerRemoved(ChannelHandlerContext channelHandlerContext) throws Exception {
        try {
            super.handlerRemoved(channelHandlerContext);
        } finally {
            releaseCurrentMessage();
        }
    }

    public abstract boolean ignoreContentAfterContinueResponse(Object obj) throws Exception;

    public abstract boolean isAggregated(I i3) throws Exception;

    public abstract boolean isContentLengthInvalid(S s10, int i3) throws Exception;

    public abstract boolean isContentMessage(I i3) throws Exception;

    @Deprecated
    public final boolean isHandlingOversizedMessage() {
        return this.handlingOversizedMessage;
    }

    public abstract boolean isLastContentMessage(C c) throws Exception;

    public abstract boolean isStartMessage(I i3) throws Exception;

    public final int maxContentLength() {
        return this.maxContentLength;
    }

    public final int maxCumulationBufferComponents() {
        return this.maxCumulationBufferComponents;
    }

    public abstract Object newContinueResponse(S s10, int i3, ChannelPipeline channelPipeline) throws Exception;

    public final void setMaxCumulationBufferComponents(int i3) {
        if (i3 < 2) {
            throw new IllegalArgumentException(d1.m(i3, "maxCumulationBufferComponents: ", " (expected: >= 2)"));
        }
        if (this.ctx != null) {
            throw new IllegalStateException("decoder properties cannot be changed once the decoder is added to a pipeline.");
        }
        this.maxCumulationBufferComponents = i3;
    }

    public MessageAggregator(int i3, Class<? extends I> cls) {
        super(cls);
        this.maxCumulationBufferComponents = 1024;
        validateMaxContentLength(i3);
        this.maxContentLength = i3;
    }

    public void finishAggregation(O o3) throws Exception {
    }

    public void aggregate(O o3, C c) throws Exception {
    }
}
