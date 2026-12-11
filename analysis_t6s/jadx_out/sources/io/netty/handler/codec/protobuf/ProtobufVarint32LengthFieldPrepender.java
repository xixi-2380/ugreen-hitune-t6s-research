package io.netty.handler.codec.protobuf;

import com.jieli.lib.gif.GifError;
import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandler;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.MessageToByteEncoder;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
@ChannelHandler.Sharable
public class ProtobufVarint32LengthFieldPrepender extends MessageToByteEncoder<ByteBuf> {
    public static int computeRawVarint32Size(int i3) {
        if ((i3 & GifError.ERR_UNKNOWN_MODE) == 0) {
            return 1;
        }
        if ((i3 & (-16384)) == 0) {
            return 2;
        }
        if (((-2097152) & i3) == 0) {
            return 3;
        }
        return (i3 & (-268435456)) == 0 ? 4 : 5;
    }

    public static void writeRawVarint32(ByteBuf byteBuf, int i3) {
        while ((i3 & GifError.ERR_UNKNOWN_MODE) != 0) {
            byteBuf.writeByte((i3 & 127) | 128);
            i3 >>>= 7;
        }
        byteBuf.writeByte(i3);
    }

    @Override // io.netty.handler.codec.MessageToByteEncoder
    public void encode(ChannelHandlerContext channelHandlerContext, ByteBuf byteBuf, ByteBuf byteBuf2) throws Exception {
        int i3 = byteBuf.readableBytes();
        byteBuf2.ensureWritable(computeRawVarint32Size(i3) + i3);
        writeRawVarint32(byteBuf2, i3);
        byteBuf2.writeBytes(byteBuf, byteBuf.readerIndex(), i3);
    }
}
