package io.netty.handler.codec;

import androidx.appcompat.widget.d1;
import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandler;
import io.netty.channel.ChannelHandlerContext;
import io.netty.util.internal.ObjectUtil;
import java.nio.ByteOrder;
import java.util.List;
import p167n.B;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
@ChannelHandler.Sharable
public class LengthFieldPrepender extends MessageToMessageEncoder<ByteBuf> {
    private final ByteOrder byteOrder;
    private final int lengthAdjustment;
    private final int lengthFieldLength;
    private final boolean lengthIncludesLengthFieldLength;

    public LengthFieldPrepender(int i3) {
        this(i3, false);
    }

    @Override // io.netty.handler.codec.MessageToMessageEncoder
    public /* bridge */ /* synthetic */ void encode(ChannelHandlerContext channelHandlerContext, ByteBuf byteBuf, List list) throws Exception {
        encode2(channelHandlerContext, byteBuf, (List<Object>) list);
    }

    public LengthFieldPrepender(int i3, boolean z10) {
        this(i3, 0, z10);
    }

    /* JADX INFO: renamed from: encode, reason: avoid collision after fix types in other method */
    public void encode2(ChannelHandlerContext channelHandlerContext, ByteBuf byteBuf, List<Object> list) throws Exception {
        int i3 = byteBuf.readableBytes() + this.lengthAdjustment;
        if (this.lengthIncludesLengthFieldLength) {
            i3 += this.lengthFieldLength;
        }
        if (i3 < 0) {
            throw new IllegalArgumentException(d1.m(i3, "Adjusted frame length (", ") is less than zero"));
        }
        int i10 = this.lengthFieldLength;
        if (i10 != 1) {
            if (i10 != 2) {
                if (i10 != 3) {
                    if (i10 == 4) {
                        list.add(channelHandlerContext.alloc().buffer(4).order(this.byteOrder).writeInt(i3));
                    } else {
                        if (i10 != 8) {
                            throw new Error("should not reach here");
                        }
                        list.add(channelHandlerContext.alloc().buffer(8).order(this.byteOrder).writeLong(i3));
                    }
                } else {
                    if (i3 >= 16777216) {
                        throw new IllegalArgumentException(B.b(i3, "length does not fit into a medium integer: "));
                    }
                    list.add(channelHandlerContext.alloc().buffer(3).order(this.byteOrder).writeMedium(i3));
                }
            } else {
                if (i3 >= 65536) {
                    throw new IllegalArgumentException(B.b(i3, "length does not fit into a short integer: "));
                }
                list.add(channelHandlerContext.alloc().buffer(2).order(this.byteOrder).writeShort((short) i3));
            }
        } else {
            if (i3 >= 256) {
                throw new IllegalArgumentException(B.b(i3, "length does not fit into a byte: "));
            }
            list.add(channelHandlerContext.alloc().buffer(1).order(this.byteOrder).writeByte((byte) i3));
        }
        list.add(byteBuf.retain());
    }

    public LengthFieldPrepender(int i3, int i10) {
        this(i3, i10, false);
    }

    public LengthFieldPrepender(int i3, int i10, boolean z10) {
        this(ByteOrder.BIG_ENDIAN, i3, i10, z10);
    }

    public LengthFieldPrepender(ByteOrder byteOrder, int i3, int i10, boolean z10) {
        if (i3 != 1 && i3 != 2 && i3 != 3 && i3 != 4 && i3 != 8) {
            throw new IllegalArgumentException(B.b(i3, "lengthFieldLength must be either 1, 2, 3, 4, or 8: "));
        }
        ObjectUtil.checkNotNull(byteOrder, "byteOrder");
        this.byteOrder = byteOrder;
        this.lengthFieldLength = i3;
        this.lengthIncludesLengthFieldLength = z10;
        this.lengthAdjustment = i10;
    }
}
