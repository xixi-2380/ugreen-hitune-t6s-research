package io.netty.handler.codec.spdy;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufAllocator;
import java.nio.ByteOrder;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public class SpdyFrameEncoder {
    private final int version;

    public SpdyFrameEncoder(SpdyVersion spdyVersion) {
        if (spdyVersion == null) {
            throw new NullPointerException("spdyVersion");
        }
        this.version = spdyVersion.getVersion();
    }

    private void writeControlFrameHeader(ByteBuf byteBuf, int i3, byte b10, int i10) {
        byteBuf.writeShort(this.version | 32768);
        byteBuf.writeShort(i3);
        byteBuf.writeByte(b10);
        byteBuf.writeMedium(i10);
    }

    public ByteBuf encodeDataFrame(ByteBufAllocator byteBufAllocator, int i3, boolean z10, ByteBuf byteBuf) {
        int i10 = byteBuf.readableBytes();
        ByteBuf byteBufOrder = byteBufAllocator.ioBuffer(i10 + 8).order(ByteOrder.BIG_ENDIAN);
        byteBufOrder.writeInt(i3 & Integer.MAX_VALUE);
        byteBufOrder.writeByte(z10 ? 1 : 0);
        byteBufOrder.writeMedium(i10);
        byteBufOrder.writeBytes(byteBuf, byteBuf.readerIndex(), i10);
        return byteBufOrder;
    }

    public ByteBuf encodeGoAwayFrame(ByteBufAllocator byteBufAllocator, int i3, int i10) {
        ByteBuf byteBufOrder = byteBufAllocator.ioBuffer(16).order(ByteOrder.BIG_ENDIAN);
        writeControlFrameHeader(byteBufOrder, 7, (byte) 0, 8);
        byteBufOrder.writeInt(i3);
        byteBufOrder.writeInt(i10);
        return byteBufOrder;
    }

    public ByteBuf encodeHeadersFrame(ByteBufAllocator byteBufAllocator, int i3, boolean z10, ByteBuf byteBuf) {
        int i10 = byteBuf.readableBytes();
        ByteBuf byteBufOrder = byteBufAllocator.ioBuffer(i10 + 12).order(ByteOrder.BIG_ENDIAN);
        writeControlFrameHeader(byteBufOrder, 8, z10 ? (byte) 1 : (byte) 0, i10 + 4);
        byteBufOrder.writeInt(i3);
        byteBufOrder.writeBytes(byteBuf, byteBuf.readerIndex(), i10);
        return byteBufOrder;
    }

    public ByteBuf encodePingFrame(ByteBufAllocator byteBufAllocator, int i3) {
        ByteBuf byteBufOrder = byteBufAllocator.ioBuffer(12).order(ByteOrder.BIG_ENDIAN);
        writeControlFrameHeader(byteBufOrder, 6, (byte) 0, 4);
        byteBufOrder.writeInt(i3);
        return byteBufOrder;
    }

    public ByteBuf encodeRstStreamFrame(ByteBufAllocator byteBufAllocator, int i3, int i10) {
        ByteBuf byteBufOrder = byteBufAllocator.ioBuffer(16).order(ByteOrder.BIG_ENDIAN);
        writeControlFrameHeader(byteBufOrder, 3, (byte) 0, 8);
        byteBufOrder.writeInt(i3);
        byteBufOrder.writeInt(i10);
        return byteBufOrder;
    }

    public ByteBuf encodeSettingsFrame(ByteBufAllocator byteBufAllocator, SpdySettingsFrame spdySettingsFrame) {
        Set<Integer> setIds = spdySettingsFrame.ids();
        int size = setIds.size();
        boolean zClearPreviouslyPersistedSettings = spdySettingsFrame.clearPreviouslyPersistedSettings();
        int i3 = size * 8;
        ByteBuf byteBufOrder = byteBufAllocator.ioBuffer(i3 + 12).order(ByteOrder.BIG_ENDIAN);
        writeControlFrameHeader(byteBufOrder, 4, zClearPreviouslyPersistedSettings ? (byte) 1 : (byte) 0, i3 + 4);
        byteBufOrder.writeInt(size);
        for (Integer num : setIds) {
            byte b10 = spdySettingsFrame.isPersistValue(num.intValue()) ? (byte) 1 : (byte) 0;
            if (spdySettingsFrame.isPersisted(num.intValue())) {
                b10 = (byte) (b10 | 2);
            }
            byteBufOrder.writeByte(b10);
            byteBufOrder.writeMedium(num.intValue());
            byteBufOrder.writeInt(spdySettingsFrame.getValue(num.intValue()));
        }
        return byteBufOrder;
    }

    public ByteBuf encodeSynReplyFrame(ByteBufAllocator byteBufAllocator, int i3, boolean z10, ByteBuf byteBuf) {
        int i10 = byteBuf.readableBytes();
        ByteBuf byteBufOrder = byteBufAllocator.ioBuffer(i10 + 12).order(ByteOrder.BIG_ENDIAN);
        writeControlFrameHeader(byteBufOrder, 2, z10 ? (byte) 1 : (byte) 0, i10 + 4);
        byteBufOrder.writeInt(i3);
        byteBufOrder.writeBytes(byteBuf, byteBuf.readerIndex(), i10);
        return byteBufOrder;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ByteBuf encodeSynStreamFrame(ByteBufAllocator byteBufAllocator, int i3, int i10, byte b10, boolean z10, boolean z11, ByteBuf byteBuf) {
        int i11 = byteBuf.readableBytes();
        byte b11 = z10;
        if (z11) {
            b11 = (byte) (z10 | 2);
        }
        ByteBuf byteBufOrder = byteBufAllocator.ioBuffer(i11 + 18).order(ByteOrder.BIG_ENDIAN);
        writeControlFrameHeader(byteBufOrder, 1, b11, i11 + 10);
        byteBufOrder.writeInt(i3);
        byteBufOrder.writeInt(i10);
        byteBufOrder.writeShort((b10 & 255) << 13);
        byteBufOrder.writeBytes(byteBuf, byteBuf.readerIndex(), i11);
        return byteBufOrder;
    }

    public ByteBuf encodeWindowUpdateFrame(ByteBufAllocator byteBufAllocator, int i3, int i10) {
        ByteBuf byteBufOrder = byteBufAllocator.ioBuffer(16).order(ByteOrder.BIG_ENDIAN);
        writeControlFrameHeader(byteBufOrder, 9, (byte) 0, 8);
        byteBufOrder.writeInt(i3);
        byteBufOrder.writeInt(i10);
        return byteBufOrder;
    }
}
