package io.netty.buffer;

import io.netty.util.internal.PlatformDependent;
import java.nio.ByteBuffer;
import p167n.B;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
final class ReadOnlyUnsafeDirectByteBuf extends ReadOnlyByteBufferBuf {
    private final long memoryAddress;

    public ReadOnlyUnsafeDirectByteBuf(ByteBufAllocator byteBufAllocator, ByteBuffer byteBuffer) {
        super(byteBufAllocator, byteBuffer);
        this.memoryAddress = PlatformDependent.directBufferAddress(this.buffer);
    }

    private long addr(int i3) {
        return this.memoryAddress + ((long) i3);
    }

    @Override // io.netty.buffer.ReadOnlyByteBufferBuf, io.netty.buffer.AbstractByteBuf
    public byte _getByte(int i3) {
        return UnsafeByteBufUtil.getByte(addr(i3));
    }

    @Override // io.netty.buffer.ReadOnlyByteBufferBuf, io.netty.buffer.AbstractByteBuf
    public int _getInt(int i3) {
        return UnsafeByteBufUtil.getInt(addr(i3));
    }

    @Override // io.netty.buffer.ReadOnlyByteBufferBuf, io.netty.buffer.AbstractByteBuf
    public long _getLong(int i3) {
        return UnsafeByteBufUtil.getLong(addr(i3));
    }

    @Override // io.netty.buffer.ReadOnlyByteBufferBuf, io.netty.buffer.AbstractByteBuf
    public short _getShort(int i3) {
        return UnsafeByteBufUtil.getShort(addr(i3));
    }

    @Override // io.netty.buffer.ReadOnlyByteBufferBuf, io.netty.buffer.AbstractByteBuf
    public int _getUnsignedMedium(int i3) {
        return UnsafeByteBufUtil.getUnsignedMedium(addr(i3));
    }

    @Override // io.netty.buffer.ReadOnlyByteBufferBuf, io.netty.buffer.ByteBuf
    public ByteBuf copy(int i3, int i10) {
        checkIndex(i3, i10);
        ByteBuf byteBufDirectBuffer = alloc().directBuffer(i10, maxCapacity());
        if (i10 != 0) {
            if (byteBufDirectBuffer.hasMemoryAddress()) {
                PlatformDependent.copyMemory(addr(i3), byteBufDirectBuffer.memoryAddress(), i10);
                byteBufDirectBuffer.setIndex(0, i10);
                return byteBufDirectBuffer;
            }
            byteBufDirectBuffer.writeBytes(this, i3, i10);
        }
        return byteBufDirectBuffer;
    }

    @Override // io.netty.buffer.ReadOnlyByteBufferBuf, io.netty.buffer.ByteBuf
    public ByteBuf getBytes(int i3, ByteBuf byteBuf, int i10, int i11) {
        checkIndex(i3, i11);
        if (byteBuf == null) {
            throw new NullPointerException("dst");
        }
        if (i10 < 0 || i10 > byteBuf.capacity() - i11) {
            throw new IndexOutOfBoundsException(B.b(i10, "dstIndex: "));
        }
        if (byteBuf.hasMemoryAddress()) {
            PlatformDependent.copyMemory(addr(i3), ((long) i10) + byteBuf.memoryAddress(), i11);
            return this;
        }
        if (byteBuf.hasArray()) {
            PlatformDependent.copyMemory(addr(i3), byteBuf.array(), byteBuf.arrayOffset() + i10, i11);
            return this;
        }
        byteBuf.setBytes(i10, this, i3, i11);
        return this;
    }

    @Override // io.netty.buffer.ReadOnlyByteBufferBuf, io.netty.buffer.ByteBuf
    public boolean hasMemoryAddress() {
        return true;
    }

    @Override // io.netty.buffer.ReadOnlyByteBufferBuf, io.netty.buffer.ByteBuf
    public long memoryAddress() {
        return this.memoryAddress;
    }

    @Override // io.netty.buffer.ReadOnlyByteBufferBuf, io.netty.buffer.ByteBuf
    public ByteBuf getBytes(int i3, byte[] bArr, int i10, int i11) {
        checkIndex(i3, i11);
        if (bArr != null) {
            if (i10 < 0 || i10 > bArr.length - i11) {
                throw new IndexOutOfBoundsException(String.format("dstIndex: %d, length: %d (expected: range(0, %d))", Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(bArr.length)));
            }
            if (i11 != 0) {
                PlatformDependent.copyMemory(addr(i3), bArr, i10, i11);
            }
            return this;
        }
        throw new NullPointerException("dst");
    }

    @Override // io.netty.buffer.ReadOnlyByteBufferBuf, io.netty.buffer.ByteBuf
    public ByteBuf getBytes(int i3, ByteBuffer byteBuffer) {
        checkIndex(i3);
        if (byteBuffer != null) {
            int iMin = Math.min(capacity() - i3, byteBuffer.remaining());
            ByteBuffer byteBufferInternalNioBuffer = internalNioBuffer();
            byteBufferInternalNioBuffer.clear().position(i3).limit(i3 + iMin);
            byteBuffer.put(byteBufferInternalNioBuffer);
            return this;
        }
        throw new NullPointerException("dst");
    }
}
