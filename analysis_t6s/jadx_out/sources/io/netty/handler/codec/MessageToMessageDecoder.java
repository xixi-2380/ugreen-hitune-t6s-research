package io.netty.handler.codec;

import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelInboundHandlerAdapter;
import io.netty.util.ReferenceCountUtil;
import io.netty.util.internal.TypeParameterMatcher;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class MessageToMessageDecoder<I> extends ChannelInboundHandlerAdapter {
    private final TypeParameterMatcher matcher;

    public MessageToMessageDecoder() {
        this.matcher = TypeParameterMatcher.find(this, MessageToMessageDecoder.class, "I");
    }

    public boolean acceptInboundMessage(Object obj) throws Exception {
        return this.matcher.match(obj);
    }

    @Override // io.netty.channel.ChannelInboundHandlerAdapter, io.netty.channel.ChannelInboundHandler
    public void channelRead(ChannelHandlerContext channelHandlerContext, Object obj) throws Exception {
        CodecOutputList codecOutputListNewInstance = CodecOutputList.newInstance();
        int i3 = 0;
        try {
            try {
                try {
                    if (acceptInboundMessage(obj)) {
                        try {
                            decode(channelHandlerContext, obj, codecOutputListNewInstance);
                            ReferenceCountUtil.release(obj);
                        } catch (Throwable th) {
                            ReferenceCountUtil.release(obj);
                            throw th;
                        }
                    } else {
                        codecOutputListNewInstance.add(obj);
                    }
                    int size = codecOutputListNewInstance.size();
                    while (i3 < size) {
                        channelHandlerContext.fireChannelRead(codecOutputListNewInstance.getUnsafe(i3));
                        i3++;
                    }
                    codecOutputListNewInstance.recycle();
                } catch (Throwable th2) {
                    int size2 = codecOutputListNewInstance.size();
                    while (i3 < size2) {
                        channelHandlerContext.fireChannelRead(codecOutputListNewInstance.getUnsafe(i3));
                        i3++;
                    }
                    codecOutputListNewInstance.recycle();
                    throw th2;
                }
            } catch (Exception e10) {
                throw new DecoderException(e10);
            }
        } catch (DecoderException e11) {
            throw e11;
        }
    }

    public abstract void decode(ChannelHandlerContext channelHandlerContext, I i3, List<Object> list) throws Exception;

    public MessageToMessageDecoder(Class<? extends I> cls) {
        this.matcher = TypeParameterMatcher.get(cls);
    }
}
