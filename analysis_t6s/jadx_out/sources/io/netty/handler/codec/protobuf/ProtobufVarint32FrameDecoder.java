package io.netty.handler.codec.protobuf;

import com.realsil.sdk.bbpro.params.Mmi;
import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.ByteToMessageDecoder;
import io.netty.handler.codec.CorruptedFrameException;
import io.netty.handler.codec.memcache.binary.BinaryMemcacheOpcodes;
import java.util.List;
import p167n.B;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public class ProtobufVarint32FrameDecoder extends ByteToMessageDecoder {
    private static int readRawVarint32(ByteBuf byteBuf) {
        int i3;
        if (!byteBuf.isReadable()) {
            return 0;
        }
        byteBuf.markReaderIndex();
        byte b10 = byteBuf.readByte();
        if (b10 >= 0) {
            return b10;
        }
        int i10 = b10 & Mmi.BBPro.AU_MMI_RWS_ENGAGED_COUNT;
        if (!byteBuf.isReadable()) {
            byteBuf.resetReaderIndex();
            return 0;
        }
        byte b11 = byteBuf.readByte();
        if (b11 >= 0) {
            i3 = b11 << 7;
        } else {
            i10 |= (b11 & Mmi.BBPro.AU_MMI_RWS_ENGAGED_COUNT) << 7;
            if (!byteBuf.isReadable()) {
                byteBuf.resetReaderIndex();
                return 0;
            }
            byte b12 = byteBuf.readByte();
            if (b12 >= 0) {
                i3 = b12 << 14;
            } else {
                i10 |= (b12 & Mmi.BBPro.AU_MMI_RWS_ENGAGED_COUNT) << 14;
                if (!byteBuf.isReadable()) {
                    byteBuf.resetReaderIndex();
                    return 0;
                }
                byte b13 = byteBuf.readByte();
                if (b13 < 0) {
                    int i11 = i10 | ((b13 & Mmi.BBPro.AU_MMI_RWS_ENGAGED_COUNT) << 21);
                    if (!byteBuf.isReadable()) {
                        byteBuf.resetReaderIndex();
                        return 0;
                    }
                    byte b14 = byteBuf.readByte();
                    int i12 = i11 | (b14 << BinaryMemcacheOpcodes.TOUCH);
                    if (b14 >= 0) {
                        return i12;
                    }
                    throw new CorruptedFrameException("malformed varint.");
                }
                i3 = b13 << 21;
            }
        }
        return i3 | i10;
    }

    @Override // io.netty.handler.codec.ByteToMessageDecoder
    public void decode(ChannelHandlerContext channelHandlerContext, ByteBuf byteBuf, List<Object> list) throws Exception {
        byteBuf.markReaderIndex();
        int i3 = byteBuf.readerIndex();
        int rawVarint32 = readRawVarint32(byteBuf);
        if (i3 == byteBuf.readerIndex()) {
            return;
        }
        if (rawVarint32 < 0) {
            throw new CorruptedFrameException(B.b(rawVarint32, "negative length: "));
        }
        if (byteBuf.readableBytes() < rawVarint32) {
            byteBuf.resetReaderIndex();
        } else {
            list.add(byteBuf.readRetainedSlice(rawVarint32));
        }
    }
}
