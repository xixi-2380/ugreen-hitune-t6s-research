package io.netty.handler.codec.compression;

import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.MessageToByteEncoder;
import java.util.zip.Adler32;
import java.util.zip.Checksum;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public class FastLzFrameEncoder extends MessageToByteEncoder<ByteBuf> {
    private final Checksum checksum;
    private final int level;

    public FastLzFrameEncoder() {
        this(0, null);
    }

    public FastLzFrameEncoder(int i3) {
        this(i3, null);
    }

    /* JADX WARN: Code duplicated, block: B:33:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:34:0x00d4  */
    @Override // io.netty.handler.codec.MessageToByteEncoder
    public void encode(ChannelHandlerContext channelHandlerContext, ByteBuf byteBuf, ByteBuf byteBuf2) throws Exception {
        int i3;
        byte[] bArrArray;
        int iArrayOffset;
        int iCompress;
        int i10;
        int i11;
        int i12;
        byte[] bArrArray2;
        int iArrayOffset2;
        Checksum checksum = this.checksum;
        while (byteBuf.isReadable()) {
            int i13 = byteBuf.readerIndex();
            int iMin = Math.min(byteBuf.readableBytes(), 65535);
            int iWriterIndex = byteBuf2.writerIndex();
            byteBuf2.setMedium(iWriterIndex, 4607066);
            int i14 = iWriterIndex + 4;
            int i15 = i14 + (checksum != null ? 4 : 0);
            if (iMin < 32) {
                byteBuf2.ensureWritable(i15 + 2 + iMin);
                byte[] bArrArray3 = byteBuf2.array();
                int iArrayOffset3 = byteBuf2.arrayOffset() + i15 + 2;
                if (checksum != null) {
                    if (byteBuf.hasArray()) {
                        bArrArray2 = byteBuf.array();
                        iArrayOffset2 = byteBuf.arrayOffset() + i13;
                    } else {
                        bArrArray2 = new byte[iMin];
                        byteBuf.getBytes(i13, bArrArray2);
                        iArrayOffset2 = 0;
                    }
                    checksum.reset();
                    checksum.update(bArrArray2, iArrayOffset2, iMin);
                    i3 = i15;
                    byteBuf2.setInt(i14, (int) checksum.getValue());
                    System.arraycopy(bArrArray2, iArrayOffset2, bArrArray3, iArrayOffset3, iMin);
                } else {
                    i3 = i15;
                    byteBuf.getBytes(i13, bArrArray3, iArrayOffset3, iMin);
                }
            } else {
                i3 = i15;
                if (byteBuf.hasArray()) {
                    bArrArray = byteBuf.array();
                    iArrayOffset = byteBuf.arrayOffset() + i13;
                } else {
                    bArrArray = new byte[iMin];
                    byteBuf.getBytes(i13, bArrArray);
                    iArrayOffset = 0;
                }
                if (checksum != null) {
                    checksum.reset();
                    checksum.update(bArrArray, iArrayOffset, iMin);
                    byteBuf2.setInt(i14, (int) checksum.getValue());
                }
                byteBuf2.ensureWritable(i3 + 4 + FastLz.calculateOutputBufferLength(iMin));
                byte[] bArrArray4 = byteBuf2.array();
                int iArrayOffset4 = byteBuf2.arrayOffset() + i3;
                iCompress = FastLz.compress(bArrArray, iArrayOffset, iMin, bArrArray4, iArrayOffset4 + 4, this.level);
                if (iCompress < iMin) {
                    byteBuf2.setShort(i3, iCompress);
                    i10 = i3 + 2;
                    i11 = 1;
                } else {
                    System.arraycopy(bArrArray, iArrayOffset, bArrArray4, iArrayOffset4 + 2, iMin);
                }
                byteBuf2.setShort(i10, iMin);
                int i16 = iWriterIndex + 3;
                if (checksum != null) {
                    i12 = 16;
                } else {
                    i12 = 0;
                }
                byteBuf2.setByte(i16, i11 | i12);
                byteBuf2.writerIndex(i10 + 2 + iCompress);
                byteBuf.skipBytes(iMin);
            }
            iCompress = iMin;
            i10 = i3;
            i11 = 0;
            byteBuf2.setShort(i10, iMin);
            int i17 = iWriterIndex + 3;
            if (checksum != null) {
                i12 = 16;
            } else {
                i12 = 0;
            }
            byteBuf2.setByte(i17, i11 | i12);
            byteBuf2.writerIndex(i10 + 2 + iCompress);
            byteBuf.skipBytes(iMin);
        }
    }

    public FastLzFrameEncoder(boolean z10) {
        this(0, z10 ? new Adler32() : null);
    }

    public FastLzFrameEncoder(int i3, Checksum checksum) {
        super(false);
        if (i3 != 0 && i3 != 1 && i3 != 2) {
            throw new IllegalArgumentException(String.format("level: %d (expected: %d or %d or %d)", Integer.valueOf(i3), 0, 1, 2));
        }
        this.level = i3;
        this.checksum = checksum;
    }
}
