package io.netty.handler.codec.compression;

import androidx.appcompat.widget.d1;
import io.netty.buffer.ByteBuf;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
final class Bzip2BitWriter {
    private long bitBuffer;
    private int bitCount;

    public void flush(ByteBuf byteBuf) {
        int i3 = this.bitCount;
        if (i3 > 0) {
            long j = this.bitBuffer;
            int i10 = 64 - i3;
            if (i3 <= 8) {
                byteBuf.writeByte((int) ((j >>> i10) << (8 - i3)));
                return;
            }
            if (i3 <= 16) {
                byteBuf.writeShort((int) ((j >>> i10) << (16 - i3)));
            } else if (i3 <= 24) {
                byteBuf.writeMedium((int) ((j >>> i10) << (24 - i3)));
            } else {
                byteBuf.writeInt((int) ((j >>> i10) << (32 - i3)));
            }
        }
    }

    public void writeBits(ByteBuf byteBuf, int i3, long j) {
        if (i3 < 0 || i3 > 32) {
            throw new IllegalArgumentException(d1.m(i3, "count: ", " (expected: 0-32)"));
        }
        int i10 = this.bitCount;
        long j2 = ((j << (64 - i3)) >>> i10) | this.bitBuffer;
        int i11 = i10 + i3;
        if (i11 >= 32) {
            byteBuf.writeInt((int) (j2 >>> 32));
            j2 <<= 32;
            i11 -= 32;
        }
        this.bitBuffer = j2;
        this.bitCount = i11;
    }

    public void writeBoolean(ByteBuf byteBuf, boolean z10) {
        int i3 = this.bitCount + 1;
        long j = 0;
        long j2 = this.bitBuffer | (z10 ? 1 << (64 - i3) : 0L);
        if (i3 == 32) {
            byteBuf.writeInt((int) (j2 >>> 32));
            i3 = 0;
        } else {
            j = j2;
        }
        this.bitBuffer = j;
        this.bitCount = i3;
    }

    public void writeInt(ByteBuf byteBuf, int i3) {
        writeBits(byteBuf, 32, i3);
    }

    public void writeUnary(ByteBuf byteBuf, int i3) {
        if (i3 < 0) {
            throw new IllegalArgumentException(d1.m(i3, "value: ", " (expected 0 or more)"));
        }
        while (true) {
            int i10 = i3 - 1;
            if (i3 <= 0) {
                writeBoolean(byteBuf, false);
                return;
            } else {
                writeBoolean(byteBuf, true);
                i3 = i10;
            }
        }
    }
}
