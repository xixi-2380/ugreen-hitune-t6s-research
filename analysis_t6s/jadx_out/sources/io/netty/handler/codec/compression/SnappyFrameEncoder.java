package io.netty.handler.codec.compression;

import com.realsil.sdk.bbpro.params.Mmi;
import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.MessageToByteEncoder;
import p167n.B;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public class SnappyFrameEncoder extends MessageToByteEncoder<ByteBuf> {
    private static final int MIN_COMPRESSIBLE_LENGTH = 18;
    private static final byte[] STREAM_START = {-1, 6, 0, 0, Mmi.AU_MMI_RWS_DISCONNECT, 78, Mmi.AU_MMI_AUDIO_EQ_PREVIOUS, Mmi.AU_MMI_DISC_LINK_AND_ENTER_PAIRING_MODE, 112, Mmi.AU_MMI_DEV_DISCONNECT_ALL_LINK};
    private final Snappy snappy = new Snappy();
    private boolean started;

    private static void calculateAndWriteChecksum(ByteBuf byteBuf, ByteBuf byteBuf2) {
        byteBuf2.writeIntLE(Snappy.calculateChecksum(byteBuf));
    }

    private static void setChunkLength(ByteBuf byteBuf, int i3) {
        int iWriterIndex = (byteBuf.writerIndex() - i3) - 3;
        if ((iWriterIndex >>> 24) != 0) {
            throw new CompressionException(B.b(iWriterIndex, "compressed data too large: "));
        }
        byteBuf.setMediumLE(i3, iWriterIndex);
    }

    private static void writeChunkLength(ByteBuf byteBuf, int i3) {
        byteBuf.writeMediumLE(i3);
    }

    private static void writeUnencodedChunk(ByteBuf byteBuf, ByteBuf byteBuf2, int i3) {
        byteBuf2.writeByte(1);
        writeChunkLength(byteBuf2, i3 + 4);
        calculateAndWriteChecksum(byteBuf, byteBuf2);
        byteBuf2.writeBytes(byteBuf, i3);
    }

    @Override // io.netty.handler.codec.MessageToByteEncoder
    public void encode(ChannelHandlerContext channelHandlerContext, ByteBuf byteBuf, ByteBuf byteBuf2) throws Exception {
        if (!byteBuf.isReadable()) {
            return;
        }
        if (!this.started) {
            this.started = true;
            byteBuf2.writeBytes(STREAM_START);
        }
        int i3 = byteBuf.readableBytes();
        if (i3 <= 18) {
            writeUnencodedChunk(byteBuf, byteBuf2, i3);
            return;
        }
        while (true) {
            int iWriterIndex = byteBuf2.writerIndex() + 1;
            if (i3 < 18) {
                writeUnencodedChunk(byteBuf.readSlice(i3), byteBuf2, i3);
                return;
            }
            byteBuf2.writeInt(0);
            if (i3 <= 32767) {
                ByteBuf slice = byteBuf.readSlice(i3);
                calculateAndWriteChecksum(slice, byteBuf2);
                this.snappy.encode(slice, byteBuf2, i3);
                setChunkLength(byteBuf2, iWriterIndex);
                return;
            }
            ByteBuf slice2 = byteBuf.readSlice(32767);
            calculateAndWriteChecksum(slice2, byteBuf2);
            this.snappy.encode(slice2, byteBuf2, 32767);
            setChunkLength(byteBuf2, iWriterIndex);
            i3 -= 32767;
        }
    }
}
