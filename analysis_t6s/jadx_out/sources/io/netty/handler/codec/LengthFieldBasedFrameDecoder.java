package io.netty.handler.codec;

import androidx.compose.foundation.text.o;
import androidx.media3.common.d;
import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import java.nio.ByteOrder;
import java.util.List;
import p167n.B;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public class LengthFieldBasedFrameDecoder extends ByteToMessageDecoder {
    private final ByteOrder byteOrder;
    private long bytesToDiscard;
    private boolean discardingTooLongFrame;
    private final boolean failFast;
    private final int initialBytesToStrip;
    private final int lengthAdjustment;
    private final int lengthFieldEndOffset;
    private final int lengthFieldLength;
    private final int lengthFieldOffset;
    private final int maxFrameLength;
    private long tooLongFrameLength;

    public LengthFieldBasedFrameDecoder(int i3, int i10, int i11) {
        this(i3, i10, i11, 0, 0);
    }

    private void discardingTooLongFrame(ByteBuf byteBuf) {
        long j = this.bytesToDiscard;
        int iMin = (int) Math.min(j, byteBuf.readableBytes());
        byteBuf.skipBytes(iMin);
        this.bytesToDiscard = j - ((long) iMin);
        failIfNecessary(false);
    }

    private void exceededFrameLength(ByteBuf byteBuf, long j) {
        long j2 = j - ((long) byteBuf.readableBytes());
        this.tooLongFrameLength = j;
        if (j2 < 0) {
            byteBuf.skipBytes((int) j);
        } else {
            this.discardingTooLongFrame = true;
            this.bytesToDiscard = j2;
            byteBuf.skipBytes(byteBuf.readableBytes());
        }
        failIfNecessary(true);
    }

    private void fail(long j) {
        if (j <= 0) {
            throw new TooLongFrameException(o.p(new StringBuilder("Adjusted frame length exceeds "), this.maxFrameLength, " - discarding"));
        }
        throw new TooLongFrameException("Adjusted frame length exceeds " + this.maxFrameLength + ": " + j + " - discarded");
    }

    private void failIfNecessary(boolean z10) {
        if (this.bytesToDiscard != 0) {
            if (this.failFast && z10) {
                fail(this.tooLongFrameLength);
                return;
            }
            return;
        }
        long j = this.tooLongFrameLength;
        this.tooLongFrameLength = 0L;
        this.discardingTooLongFrame = false;
        if (!this.failFast || z10) {
            fail(j);
        }
    }

    private static void failOnFrameLengthLessThanInitialBytesToStrip(ByteBuf byteBuf, long j, int i3) {
        byteBuf.skipBytes((int) j);
        throw new CorruptedFrameException("Adjusted frame length (" + j + ") is less than initialBytesToStrip: " + i3);
    }

    private static void failOnFrameLengthLessThanLengthFieldEndOffset(ByteBuf byteBuf, long j, int i3) {
        byteBuf.skipBytes(i3);
        throw new CorruptedFrameException("Adjusted frame length (" + j + ") is less than lengthFieldEndOffset: " + i3);
    }

    private static void failOnNegativeLengthField(ByteBuf byteBuf, long j, int i3) {
        byteBuf.skipBytes(i3);
        throw new CorruptedFrameException(o.i(j, "negative pre-adjustment length field: "));
    }

    @Override // io.netty.handler.codec.ByteToMessageDecoder
    public final void decode(ChannelHandlerContext channelHandlerContext, ByteBuf byteBuf, List<Object> list) throws Exception {
        Object objDecode = decode(channelHandlerContext, byteBuf);
        if (objDecode != null) {
            list.add(objDecode);
        }
    }

    public ByteBuf extractFrame(ChannelHandlerContext channelHandlerContext, ByteBuf byteBuf, int i3, int i10) {
        return byteBuf.retainedSlice(i3, i10);
    }

    public long getUnadjustedFrameLength(ByteBuf byteBuf, int i3, int i10, ByteOrder byteOrder) {
        int unsignedByte;
        ByteBuf byteBufOrder = byteBuf.order(byteOrder);
        if (i10 == 1) {
            unsignedByte = byteBufOrder.getUnsignedByte(i3);
        } else if (i10 == 2) {
            unsignedByte = byteBufOrder.getUnsignedShort(i3);
        } else {
            if (i10 != 3) {
                if (i10 == 4) {
                    return byteBufOrder.getUnsignedInt(i3);
                }
                if (i10 == 8) {
                    return byteBufOrder.getLong(i3);
                }
                throw new DecoderException(o.p(new StringBuilder("unsupported lengthFieldLength: "), this.lengthFieldLength, " (expected: 1, 2, 3, 4, or 8)"));
            }
            unsignedByte = byteBufOrder.getUnsignedMedium(i3);
        }
        return unsignedByte;
    }

    public LengthFieldBasedFrameDecoder(int i3, int i10, int i11, int i12, int i13) {
        this(i3, i10, i11, i12, i13, true);
    }

    public LengthFieldBasedFrameDecoder(int i3, int i10, int i11, int i12, int i13, boolean z10) {
        this(ByteOrder.BIG_ENDIAN, i3, i10, i11, i12, i13, z10);
    }

    public Object decode(ChannelHandlerContext channelHandlerContext, ByteBuf byteBuf) throws Exception {
        if (this.discardingTooLongFrame) {
            discardingTooLongFrame(byteBuf);
        }
        if (byteBuf.readableBytes() < this.lengthFieldEndOffset) {
            return null;
        }
        long unadjustedFrameLength = getUnadjustedFrameLength(byteBuf, byteBuf.readerIndex() + this.lengthFieldOffset, this.lengthFieldLength, this.byteOrder);
        if (unadjustedFrameLength < 0) {
            failOnNegativeLengthField(byteBuf, unadjustedFrameLength, this.lengthFieldEndOffset);
        }
        int i3 = this.lengthAdjustment;
        int i10 = this.lengthFieldEndOffset;
        long j = unadjustedFrameLength + ((long) (i3 + i10));
        if (j < i10) {
            failOnFrameLengthLessThanLengthFieldEndOffset(byteBuf, j, i10);
        }
        if (j > this.maxFrameLength) {
            exceededFrameLength(byteBuf, j);
            return null;
        }
        int i11 = (int) j;
        if (byteBuf.readableBytes() < i11) {
            return null;
        }
        int i12 = this.initialBytesToStrip;
        if (i12 > i11) {
            failOnFrameLengthLessThanInitialBytesToStrip(byteBuf, j, i12);
        }
        byteBuf.skipBytes(this.initialBytesToStrip);
        int i13 = byteBuf.readerIndex();
        int i14 = i11 - this.initialBytesToStrip;
        ByteBuf byteBufExtractFrame = extractFrame(channelHandlerContext, byteBuf, i13, i14);
        byteBuf.readerIndex(i13 + i14);
        return byteBufExtractFrame;
    }

    public LengthFieldBasedFrameDecoder(ByteOrder byteOrder, int i3, int i10, int i11, int i12, int i13, boolean z10) {
        if (byteOrder == null) {
            throw new NullPointerException("byteOrder");
        }
        if (i3 <= 0) {
            throw new IllegalArgumentException(B.b(i3, "maxFrameLength must be a positive integer: "));
        }
        if (i10 < 0) {
            throw new IllegalArgumentException(B.b(i10, "lengthFieldOffset must be a non-negative integer: "));
        }
        if (i13 < 0) {
            throw new IllegalArgumentException(B.b(i13, "initialBytesToStrip must be a non-negative integer: "));
        }
        if (i10 <= i3 - i11) {
            this.byteOrder = byteOrder;
            this.maxFrameLength = i3;
            this.lengthFieldOffset = i10;
            this.lengthFieldLength = i11;
            this.lengthAdjustment = i12;
            this.lengthFieldEndOffset = i10 + i11;
            this.initialBytesToStrip = i13;
            this.failFast = z10;
            return;
        }
        throw new IllegalArgumentException(o.p(d.l(i3, i10, "maxFrameLength (", ") must be equal to or greater than lengthFieldOffset (", ") + lengthFieldLength ("), i11, ")."));
    }
}
