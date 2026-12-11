package io.netty.handler.codec.compression;

import androidx.appcompat.widget.d1;
import io.netty.buffer.ByteBuf;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
class Bzip2BitReader {
    private static final int MAX_COUNT_OF_READABLE_BYTES = 268435455;
    private long bitBuffer;
    private int bitCount;
    private ByteBuf in;

    public boolean hasReadableBits(int i3) {
        if (i3 >= 0) {
            return this.bitCount >= i3 || ((this.in.readableBytes() << 3) & Integer.MAX_VALUE) >= i3 - this.bitCount;
        }
        throw new IllegalArgumentException(d1.m(i3, "count: ", " (expected value greater than 0)"));
    }

    public boolean hasReadableBytes(int i3) {
        if (i3 < 0 || i3 > MAX_COUNT_OF_READABLE_BYTES) {
            throw new IllegalArgumentException(d1.m(i3, "count: ", " (expected: 0-268435455)"));
        }
        return hasReadableBits(i3 << 3);
    }

    public boolean isReadable() {
        return this.bitCount > 0 || this.in.isReadable();
    }

    public int readBits(int i3) {
        long unsignedByte;
        int i10;
        if (i3 < 0 || i3 > 32) {
            throw new IllegalArgumentException(d1.m(i3, "count: ", " (expected: 0-32 )"));
        }
        int i11 = this.bitCount;
        long j = this.bitBuffer;
        if (i11 < i3) {
            int i12 = this.in.readableBytes();
            if (i12 == 1) {
                unsignedByte = this.in.readUnsignedByte();
                i10 = 8;
            } else if (i12 == 2) {
                unsignedByte = this.in.readUnsignedShort();
                i10 = 16;
            } else if (i12 != 3) {
                unsignedByte = this.in.readUnsignedInt();
                i10 = 32;
            } else {
                unsignedByte = this.in.readUnsignedMedium();
                i10 = 24;
            }
            j = (j << i10) | unsignedByte;
            i11 += i10;
            this.bitBuffer = j;
        }
        int i13 = i11 - i3;
        this.bitCount = i13;
        return (int) ((j >>> i13) & (i3 != 32 ? (1 << i3) - 1 : 4294967295L));
    }

    public boolean readBoolean() {
        return readBits(1) != 0;
    }

    public int readInt() {
        return readBits(32);
    }

    public void refill() {
        this.bitBuffer = (this.bitBuffer << 8) | ((long) this.in.readUnsignedByte());
        this.bitCount += 8;
    }

    public void setByteBuf(ByteBuf byteBuf) {
        this.in = byteBuf;
    }
}
