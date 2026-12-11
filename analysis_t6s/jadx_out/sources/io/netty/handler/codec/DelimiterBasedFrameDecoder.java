package io.netty.handler.codec;

import androidx.compose.foundation.text.o;
import com.alibaba.sdk.android.oss.common.RequestParameters;
import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import java.util.List;
import p167n.B;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public class DelimiterBasedFrameDecoder extends ByteToMessageDecoder {
    private final ByteBuf[] delimiters;
    private boolean discardingTooLongFrame;
    private final boolean failFast;
    private final LineBasedFrameDecoder lineBasedDecoder;
    private final int maxFrameLength;
    private final boolean stripDelimiter;
    private int tooLongFrameLength;

    public DelimiterBasedFrameDecoder(int i3, ByteBuf byteBuf) {
        this(i3, true, byteBuf);
    }

    private void fail(long j) {
        if (j <= 0) {
            throw new TooLongFrameException(o.p(new StringBuilder("frame length exceeds "), this.maxFrameLength, " - discarding"));
        }
        throw new TooLongFrameException("frame length exceeds " + this.maxFrameLength + ": " + j + " - discarded");
    }

    private static int indexOf(ByteBuf byteBuf, ByteBuf byteBuf2) {
        for (int i3 = byteBuf.readerIndex(); i3 < byteBuf.writerIndex(); i3++) {
            int i10 = 0;
            int i11 = i3;
            while (i10 < byteBuf2.capacity() && byteBuf.getByte(i11) == byteBuf2.getByte(i10)) {
                i11++;
                if (i11 == byteBuf.writerIndex() && i10 != byteBuf2.capacity() - 1) {
                    return -1;
                }
                i10++;
            }
            if (i10 == byteBuf2.capacity()) {
                return i3 - byteBuf.readerIndex();
            }
        }
        return -1;
    }

    private static boolean isLineBased(ByteBuf[] byteBufArr) {
        if (byteBufArr.length != 2) {
            return false;
        }
        ByteBuf byteBuf = byteBufArr[0];
        ByteBuf byteBuf2 = byteBufArr[1];
        if (byteBuf.capacity() < byteBuf2.capacity()) {
            byteBuf = byteBufArr[1];
            byteBuf2 = byteBufArr[0];
        }
        return byteBuf.capacity() == 2 && byteBuf2.capacity() == 1 && byteBuf.getByte(0) == 13 && byteBuf.getByte(1) == 10 && byteBuf2.getByte(0) == 10;
    }

    private boolean isSubclass() {
        return getClass() != DelimiterBasedFrameDecoder.class;
    }

    private static void validateDelimiter(ByteBuf byteBuf) {
        if (byteBuf == null) {
            throw new NullPointerException(RequestParameters.DELIMITER);
        }
        if (!byteBuf.isReadable()) {
            throw new IllegalArgumentException("empty delimiter");
        }
    }

    private static void validateMaxFrameLength(int i3) {
        if (i3 <= 0) {
            throw new IllegalArgumentException(B.b(i3, "maxFrameLength must be a positive integer: "));
        }
    }

    @Override // io.netty.handler.codec.ByteToMessageDecoder
    public final void decode(ChannelHandlerContext channelHandlerContext, ByteBuf byteBuf, List<Object> list) throws Exception {
        Object objDecode = decode(channelHandlerContext, byteBuf);
        if (objDecode != null) {
            list.add(objDecode);
        }
    }

    public DelimiterBasedFrameDecoder(int i3, boolean z10, ByteBuf byteBuf) {
        this(i3, z10, true, byteBuf);
    }

    public DelimiterBasedFrameDecoder(int i3, boolean z10, boolean z11, ByteBuf byteBuf) {
        this(i3, z10, z11, byteBuf.slice(byteBuf.readerIndex(), byteBuf.readableBytes()));
    }

    public Object decode(ChannelHandlerContext channelHandlerContext, ByteBuf byteBuf) throws Exception {
        LineBasedFrameDecoder lineBasedFrameDecoder = this.lineBasedDecoder;
        if (lineBasedFrameDecoder != null) {
            return lineBasedFrameDecoder.decode(channelHandlerContext, byteBuf);
        }
        int i3 = Integer.MAX_VALUE;
        ByteBuf byteBuf2 = null;
        for (ByteBuf byteBuf3 : this.delimiters) {
            int iIndexOf = indexOf(byteBuf, byteBuf3);
            if (iIndexOf >= 0 && iIndexOf < i3) {
                byteBuf2 = byteBuf3;
                i3 = iIndexOf;
            }
        }
        if (byteBuf2 != null) {
            int iCapacity = byteBuf2.capacity();
            if (this.discardingTooLongFrame) {
                this.discardingTooLongFrame = false;
                byteBuf.skipBytes(i3 + iCapacity);
                int i10 = this.tooLongFrameLength;
                this.tooLongFrameLength = 0;
                if (!this.failFast) {
                    fail(i10);
                }
                return null;
            }
            if (i3 > this.maxFrameLength) {
                byteBuf.skipBytes(iCapacity + i3);
                fail(i3);
                return null;
            }
            if (this.stripDelimiter) {
                ByteBuf retainedSlice = byteBuf.readRetainedSlice(i3);
                byteBuf.skipBytes(iCapacity);
                return retainedSlice;
            }
            return byteBuf.readRetainedSlice(i3 + iCapacity);
        }
        if (!this.discardingTooLongFrame) {
            if (byteBuf.readableBytes() > this.maxFrameLength) {
                this.tooLongFrameLength = byteBuf.readableBytes();
                byteBuf.skipBytes(byteBuf.readableBytes());
                this.discardingTooLongFrame = true;
                if (this.failFast) {
                    fail(this.tooLongFrameLength);
                }
            }
        } else {
            this.tooLongFrameLength = byteBuf.readableBytes() + this.tooLongFrameLength;
            byteBuf.skipBytes(byteBuf.readableBytes());
        }
        return null;
    }

    public DelimiterBasedFrameDecoder(int i3, ByteBuf... byteBufArr) {
        this(i3, true, byteBufArr);
    }

    public DelimiterBasedFrameDecoder(int i3, boolean z10, ByteBuf... byteBufArr) {
        this(i3, z10, true, byteBufArr);
    }

    public DelimiterBasedFrameDecoder(int i3, boolean z10, boolean z11, ByteBuf... byteBufArr) {
        validateMaxFrameLength(i3);
        if (byteBufArr != null) {
            if (byteBufArr.length != 0) {
                if (isLineBased(byteBufArr) && !isSubclass()) {
                    this.lineBasedDecoder = new LineBasedFrameDecoder(i3, z10, z11);
                    this.delimiters = null;
                } else {
                    this.delimiters = new ByteBuf[byteBufArr.length];
                    for (int i10 = 0; i10 < byteBufArr.length; i10++) {
                        ByteBuf byteBuf = byteBufArr[i10];
                        validateDelimiter(byteBuf);
                        this.delimiters[i10] = byteBuf.slice(byteBuf.readerIndex(), byteBuf.readableBytes());
                    }
                    this.lineBasedDecoder = null;
                }
                this.maxFrameLength = i3;
                this.stripDelimiter = z10;
                this.failFast = z11;
                return;
            }
            throw new IllegalArgumentException("empty delimiters");
        }
        throw new NullPointerException("delimiters");
    }
}
