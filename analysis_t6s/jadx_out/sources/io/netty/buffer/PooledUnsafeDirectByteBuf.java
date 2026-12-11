package io.netty.buffer;

import io.netty.util.Recycler;
import io.netty.util.internal.PlatformDependent;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.channels.ClosedChannelException;
import java.nio.channels.FileChannel;
import java.nio.channels.GatheringByteChannel;
import java.nio.channels.ScatteringByteChannel;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
final class PooledUnsafeDirectByteBuf extends PooledByteBuf<ByteBuffer> {
    private static final Recycler<PooledUnsafeDirectByteBuf> RECYCLER = new Recycler<PooledUnsafeDirectByteBuf>() { // from class: io.netty.buffer.PooledUnsafeDirectByteBuf.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // io.netty.util.Recycler
        public PooledUnsafeDirectByteBuf newObject(Recycler.Handle<PooledUnsafeDirectByteBuf> handle) {
            return new PooledUnsafeDirectByteBuf(handle, 0);
        }
    };
    private long memoryAddress;

    private long addr(int i3) {
        return this.memoryAddress + ((long) i3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void initMemoryAddress() {
        this.memoryAddress = PlatformDependent.directBufferAddress((ByteBuffer) this.memory) + ((long) this.offset);
    }

    public static PooledUnsafeDirectByteBuf newInstance(int i3) {
        PooledUnsafeDirectByteBuf pooledUnsafeDirectByteBuf = RECYCLER.get();
        pooledUnsafeDirectByteBuf.reuse(i3);
        return pooledUnsafeDirectByteBuf;
    }

    @Override // io.netty.buffer.AbstractByteBuf
    public byte _getByte(int i3) {
        return UnsafeByteBufUtil.getByte(addr(i3));
    }

    @Override // io.netty.buffer.AbstractByteBuf
    public int _getInt(int i3) {
        return UnsafeByteBufUtil.getInt(addr(i3));
    }

    @Override // io.netty.buffer.AbstractByteBuf
    public int _getIntLE(int i3) {
        return UnsafeByteBufUtil.getIntLE(addr(i3));
    }

    @Override // io.netty.buffer.AbstractByteBuf
    public long _getLong(int i3) {
        return UnsafeByteBufUtil.getLong(addr(i3));
    }

    @Override // io.netty.buffer.AbstractByteBuf
    public long _getLongLE(int i3) {
        return UnsafeByteBufUtil.getLongLE(addr(i3));
    }

    @Override // io.netty.buffer.AbstractByteBuf
    public short _getShort(int i3) {
        return UnsafeByteBufUtil.getShort(addr(i3));
    }

    @Override // io.netty.buffer.AbstractByteBuf
    public short _getShortLE(int i3) {
        return UnsafeByteBufUtil.getShortLE(addr(i3));
    }

    @Override // io.netty.buffer.AbstractByteBuf
    public int _getUnsignedMedium(int i3) {
        return UnsafeByteBufUtil.getUnsignedMedium(addr(i3));
    }

    @Override // io.netty.buffer.AbstractByteBuf
    public int _getUnsignedMediumLE(int i3) {
        return UnsafeByteBufUtil.getUnsignedMediumLE(addr(i3));
    }

    @Override // io.netty.buffer.AbstractByteBuf
    public void _setByte(int i3, int i10) {
        UnsafeByteBufUtil.setByte(addr(i3), (byte) i10);
    }

    @Override // io.netty.buffer.AbstractByteBuf
    public void _setInt(int i3, int i10) {
        UnsafeByteBufUtil.setInt(addr(i3), i10);
    }

    @Override // io.netty.buffer.AbstractByteBuf
    public void _setIntLE(int i3, int i10) {
        UnsafeByteBufUtil.setIntLE(addr(i3), i10);
    }

    @Override // io.netty.buffer.AbstractByteBuf
    public void _setLong(int i3, long j) {
        UnsafeByteBufUtil.setLong(addr(i3), j);
    }

    @Override // io.netty.buffer.AbstractByteBuf
    public void _setLongLE(int i3, long j) {
        UnsafeByteBufUtil.setLongLE(addr(i3), j);
    }

    @Override // io.netty.buffer.AbstractByteBuf
    public void _setMedium(int i3, int i10) {
        UnsafeByteBufUtil.setMedium(addr(i3), i10);
    }

    @Override // io.netty.buffer.AbstractByteBuf
    public void _setMediumLE(int i3, int i10) {
        UnsafeByteBufUtil.setMediumLE(addr(i3), i10);
    }

    @Override // io.netty.buffer.AbstractByteBuf
    public void _setShort(int i3, int i10) {
        UnsafeByteBufUtil.setShort(addr(i3), i10);
    }

    @Override // io.netty.buffer.AbstractByteBuf
    public void _setShortLE(int i3, int i10) {
        UnsafeByteBufUtil.setShortLE(addr(i3), i10);
    }

    @Override // io.netty.buffer.ByteBuf
    public byte[] array() {
        throw new UnsupportedOperationException("direct buffer");
    }

    @Override // io.netty.buffer.ByteBuf
    public int arrayOffset() {
        throw new UnsupportedOperationException("direct buffer");
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf copy(int i3, int i10) {
        return UnsafeByteBufUtil.copy(this, addr(i3), i3, i10);
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf getBytes(int i3, ByteBuf byteBuf, int i10, int i11) {
        UnsafeByteBufUtil.getBytes(this, addr(i3), i3, byteBuf, i10, i11);
        return this;
    }

    @Override // io.netty.buffer.ByteBuf
    public boolean hasArray() {
        return false;
    }

    @Override // io.netty.buffer.ByteBuf
    public boolean hasMemoryAddress() {
        return true;
    }

    @Override // io.netty.buffer.PooledByteBuf
    public void init(PoolChunk<ByteBuffer> poolChunk, long j, int i3, int i10, int i11, PoolThreadCache poolThreadCache) {
        super.init(poolChunk, j, i3, i10, i11, poolThreadCache);
        initMemoryAddress();
    }

    @Override // io.netty.buffer.PooledByteBuf
    public void initUnpooled(PoolChunk<ByteBuffer> poolChunk, int i3) {
        super.initUnpooled(poolChunk, i3);
        initMemoryAddress();
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuffer internalNioBuffer(int i3, int i10) {
        checkIndex(i3, i10);
        int iIdx = idx(i3);
        return (ByteBuffer) internalNioBuffer().clear().position(iIdx).limit(iIdx + i10);
    }

    @Override // io.netty.buffer.ByteBuf
    public boolean isDirect() {
        return true;
    }

    @Override // io.netty.buffer.ByteBuf
    public long memoryAddress() {
        ensureAccessible();
        return this.memoryAddress;
    }

    @Override // io.netty.buffer.AbstractByteBuf
    public SwappedByteBuf newSwappedByteBuf() {
        return PlatformDependent.isUnaligned() ? new UnsafeDirectSwappedByteBuf(this) : super.newSwappedByteBuf();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // io.netty.buffer.ByteBuf
    public ByteBuffer nioBuffer(int i3, int i10) {
        checkIndex(i3, i10);
        int iIdx = idx(i3);
        return ((ByteBuffer) ((ByteBuffer) this.memory).duplicate().position(iIdx).limit(iIdx + i10)).slice();
    }

    @Override // io.netty.buffer.ByteBuf
    public int nioBufferCount() {
        return 1;
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuffer[] nioBuffers(int i3, int i10) {
        return new ByteBuffer[]{nioBuffer(i3, i10)};
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public ByteBuf readBytes(ByteBuffer byteBuffer) {
        int iRemaining = byteBuffer.remaining();
        checkReadableBytes(iRemaining);
        getBytes(this.readerIndex, byteBuffer);
        this.readerIndex += iRemaining;
        return this;
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf setBytes(int i3, ByteBuf byteBuf, int i10, int i11) {
        UnsafeByteBufUtil.setBytes(this, addr(i3), i3, byteBuf, i10, i11);
        return this;
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public ByteBuf setZero(int i3, int i10) {
        checkIndex(i3, i10);
        UnsafeByteBufUtil.setZero(addr(i3), i10);
        return this;
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public ByteBuf writeZero(int i3) {
        ensureWritable(i3);
        int i10 = this.writerIndex;
        UnsafeByteBufUtil.setZero(addr(i10), i3);
        this.writerIndex = i10 + i3;
        return this;
    }

    private PooledUnsafeDirectByteBuf(Recycler.Handle<PooledUnsafeDirectByteBuf> handle, int i3) {
        super(handle, i3);
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf getBytes(int i3, byte[] bArr, int i10, int i11) {
        UnsafeByteBufUtil.getBytes(this, addr(i3), i3, bArr, i10, i11);
        return this;
    }

    @Override // io.netty.buffer.PooledByteBuf
    public ByteBuffer newInternalNioBuffer(ByteBuffer byteBuffer) {
        return byteBuffer.duplicate();
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf setBytes(int i3, byte[] bArr, int i10, int i11) {
        UnsafeByteBufUtil.setBytes(this, addr(i3), i3, bArr, i10, i11);
        return this;
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf getBytes(int i3, ByteBuffer byteBuffer) {
        UnsafeByteBufUtil.getBytes(this, addr(i3), i3, byteBuffer);
        return this;
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf setBytes(int i3, ByteBuffer byteBuffer) {
        UnsafeByteBufUtil.setBytes(this, addr(i3), i3, byteBuffer);
        return this;
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf getBytes(int i3, OutputStream outputStream, int i10) throws IOException {
        UnsafeByteBufUtil.getBytes(this, addr(i3), i3, outputStream, i10);
        return this;
    }

    @Override // io.netty.buffer.ByteBuf
    public int setBytes(int i3, InputStream inputStream, int i10) throws IOException {
        return UnsafeByteBufUtil.setBytes(this, addr(i3), i3, inputStream, i10);
    }

    @Override // io.netty.buffer.ByteBuf
    public int getBytes(int i3, GatheringByteChannel gatheringByteChannel, int i10) throws IOException {
        return getBytes(i3, gatheringByteChannel, i10, false);
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public int readBytes(GatheringByteChannel gatheringByteChannel, int i3) throws IOException {
        checkReadableBytes(i3);
        int bytes = getBytes(this.readerIndex, gatheringByteChannel, i3, true);
        this.readerIndex += bytes;
        return bytes;
    }

    @Override // io.netty.buffer.ByteBuf
    public int setBytes(int i3, ScatteringByteChannel scatteringByteChannel, int i10) throws IOException {
        checkIndex(i3, i10);
        ByteBuffer byteBufferInternalNioBuffer = internalNioBuffer();
        int iIdx = idx(i3);
        byteBufferInternalNioBuffer.clear().position(iIdx).limit(iIdx + i10);
        try {
            return scatteringByteChannel.read(byteBufferInternalNioBuffer);
        } catch (ClosedChannelException unused) {
            return -1;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private int getBytes(int i3, GatheringByteChannel gatheringByteChannel, int i10, boolean z10) throws IOException {
        ByteBuffer byteBufferDuplicate;
        checkIndex(i3, i10);
        if (i10 == 0) {
            return 0;
        }
        if (z10) {
            byteBufferDuplicate = internalNioBuffer();
        } else {
            byteBufferDuplicate = ((ByteBuffer) this.memory).duplicate();
        }
        int iIdx = idx(i3);
        byteBufferDuplicate.clear().position(iIdx).limit(iIdx + i10);
        return gatheringByteChannel.write(byteBufferDuplicate);
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public int readBytes(FileChannel fileChannel, long j, int i3) throws IOException {
        checkReadableBytes(i3);
        int bytes = getBytes(this.readerIndex, fileChannel, j, i3, true);
        this.readerIndex += bytes;
        return bytes;
    }

    @Override // io.netty.buffer.ByteBuf
    public int setBytes(int i3, FileChannel fileChannel, long j, int i10) throws IOException {
        checkIndex(i3, i10);
        ByteBuffer byteBufferInternalNioBuffer = internalNioBuffer();
        int iIdx = idx(i3);
        byteBufferInternalNioBuffer.clear().position(iIdx).limit(iIdx + i10);
        try {
            return fileChannel.read(byteBufferInternalNioBuffer, j);
        } catch (ClosedChannelException unused) {
            return -1;
        }
    }

    @Override // io.netty.buffer.ByteBuf
    public int getBytes(int i3, FileChannel fileChannel, long j, int i10) throws IOException {
        return getBytes(i3, fileChannel, j, i10, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private int getBytes(int i3, FileChannel fileChannel, long j, int i10, boolean z10) throws IOException {
        checkIndex(i3, i10);
        if (i10 == 0) {
            return 0;
        }
        ByteBuffer byteBufferInternalNioBuffer = z10 ? internalNioBuffer() : ((ByteBuffer) this.memory).duplicate();
        int iIdx = idx(i3);
        byteBufferInternalNioBuffer.clear().position(iIdx).limit(iIdx + i10);
        return fileChannel.write(byteBufferInternalNioBuffer, j);
    }
}
