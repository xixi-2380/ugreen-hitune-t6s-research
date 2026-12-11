package io.netty.handler.codec;

import D0.c;
import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import io.netty.util.ByteProcessor;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public class LineBasedFrameDecoder extends ByteToMessageDecoder {
    private int discardedBytes;
    private boolean discarding;
    private final boolean failFast;
    private final int maxLength;
    private int offset;
    private final boolean stripDelimiter;

    public LineBasedFrameDecoder(int i3) {
        this(i3, true, false);
    }

    private void fail(ChannelHandlerContext channelHandlerContext, int i3) {
        fail(channelHandlerContext, String.valueOf(i3));
    }

    private int findEndOfLine(ByteBuf byteBuf) {
        int i3 = byteBuf.readableBytes();
        int i10 = byteBuf.readerIndex();
        int i11 = this.offset;
        int iForEachByte = byteBuf.forEachByte(i10 + i11, i3 - i11, ByteProcessor.FIND_LF);
        if (iForEachByte >= 0) {
            this.offset = 0;
            return (iForEachByte <= 0 || byteBuf.getByte(iForEachByte + (-1)) != 13) ? iForEachByte : iForEachByte - 1;
        }
        this.offset = i3;
        return iForEachByte;
    }

    @Override // io.netty.handler.codec.ByteToMessageDecoder
    public final void decode(ChannelHandlerContext channelHandlerContext, ByteBuf byteBuf, List<Object> list) throws Exception {
        Object objDecode = decode(channelHandlerContext, byteBuf);
        if (objDecode != null) {
            list.add(objDecode);
        }
    }

    public LineBasedFrameDecoder(int i3, boolean z10, boolean z11) {
        this.maxLength = i3;
        this.failFast = z11;
        this.stripDelimiter = z10;
    }

    private void fail(ChannelHandlerContext channelHandlerContext, String str) {
        channelHandlerContext.fireExceptionCaught((Throwable) new TooLongFrameException(c.m(c.s("frame length (", str, ") exceeds the allowed maximum ("), this.maxLength, ')')));
    }

    public Object decode(ChannelHandlerContext channelHandlerContext, ByteBuf byteBuf) throws Exception {
        int iFindEndOfLine = findEndOfLine(byteBuf);
        if (this.discarding) {
            if (iFindEndOfLine >= 0) {
                int i3 = (this.discardedBytes + iFindEndOfLine) - byteBuf.readerIndex();
                byteBuf.readerIndex(iFindEndOfLine + (byteBuf.getByte(iFindEndOfLine) != 13 ? 1 : 2));
                this.discardedBytes = 0;
                this.discarding = false;
                if (!this.failFast) {
                    fail(channelHandlerContext, i3);
                }
            } else {
                this.discardedBytes = byteBuf.readableBytes() + this.discardedBytes;
                byteBuf.readerIndex(byteBuf.writerIndex());
            }
            return null;
        }
        if (iFindEndOfLine >= 0) {
            int i10 = iFindEndOfLine - byteBuf.readerIndex();
            int i11 = byteBuf.getByte(iFindEndOfLine) != 13 ? 1 : 2;
            if (i10 > this.maxLength) {
                byteBuf.readerIndex(iFindEndOfLine + i11);
                fail(channelHandlerContext, i10);
                return null;
            }
            if (this.stripDelimiter) {
                ByteBuf retainedSlice = byteBuf.readRetainedSlice(i10);
                byteBuf.skipBytes(i11);
                return retainedSlice;
            }
            return byteBuf.readRetainedSlice(i10 + i11);
        }
        int i12 = byteBuf.readableBytes();
        if (i12 > this.maxLength) {
            this.discardedBytes = i12;
            byteBuf.readerIndex(byteBuf.writerIndex());
            this.discarding = true;
            this.offset = 0;
            if (this.failFast) {
                fail(channelHandlerContext, "over " + this.discardedBytes);
            }
        }
        return null;
    }
}
