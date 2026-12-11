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
class PooledHeapByteBuf extends PooledByteBuf<byte[]> {
    private static final Recycler<PooledHeapByteBuf> RECYCLER = new Recycler<PooledHeapByteBuf>() { // from class: io.netty.buffer.PooledHeapByteBuf.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // io.netty.util.Recycler
        public PooledHeapByteBuf newObject(Recycler.Handle<PooledHeapByteBuf> handle) {
            return new PooledHeapByteBuf(handle, 0);
        }
    };

    public PooledHeapByteBuf(Recycler.Handle<? extends PooledHeapByteBuf> handle, int i3) {
        super(handle, i3);
    }

    public static PooledHeapByteBuf newInstance(int i3) {
        PooledHeapByteBuf pooledHeapByteBuf = RECYCLER.get();
        pooledHeapByteBuf.reuse(i3);
        return pooledHeapByteBuf;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // io.netty.buffer.AbstractByteBuf
    public byte _getByte(int i3) {
        return HeapByteBufUtil.getByte((byte[]) this.memory, idx(i3));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // io.netty.buffer.AbstractByteBuf
    public int _getInt(int i3) {
        return HeapByteBufUtil.getInt((byte[]) this.memory, idx(i3));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // io.netty.buffer.AbstractByteBuf
    public int _getIntLE(int i3) {
        return HeapByteBufUtil.getIntLE((byte[]) this.memory, idx(i3));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // io.netty.buffer.AbstractByteBuf
    public long _getLong(int i3) {
        return HeapByteBufUtil.getLong((byte[]) this.memory, idx(i3));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // io.netty.buffer.AbstractByteBuf
    public long _getLongLE(int i3) {
        return HeapByteBufUtil.getLongLE((byte[]) this.memory, idx(i3));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // io.netty.buffer.AbstractByteBuf
    public short _getShort(int i3) {
        return HeapByteBufUtil.getShort((byte[]) this.memory, idx(i3));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // io.netty.buffer.AbstractByteBuf
    public short _getShortLE(int i3) {
        return HeapByteBufUtil.getShortLE((byte[]) this.memory, idx(i3));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // io.netty.buffer.AbstractByteBuf
    public int _getUnsignedMedium(int i3) {
        return HeapByteBufUtil.getUnsignedMedium((byte[]) this.memory, idx(i3));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // io.netty.buffer.AbstractByteBuf
    public int _getUnsignedMediumLE(int i3) {
        return HeapByteBufUtil.getUnsignedMediumLE((byte[]) this.memory, idx(i3));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // io.netty.buffer.AbstractByteBuf
    public void _setByte(int i3, int i10) {
        HeapByteBufUtil.setByte((byte[]) this.memory, idx(i3), i10);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // io.netty.buffer.AbstractByteBuf
    public void _setInt(int i3, int i10) {
        HeapByteBufUtil.setInt((byte[]) this.memory, idx(i3), i10);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // io.netty.buffer.AbstractByteBuf
    public void _setIntLE(int i3, int i10) {
        HeapByteBufUtil.setIntLE((byte[]) this.memory, idx(i3), i10);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // io.netty.buffer.AbstractByteBuf
    public void _setLong(int i3, long j) {
        HeapByteBufUtil.setLong((byte[]) this.memory, idx(i3), j);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // io.netty.buffer.AbstractByteBuf
    public void _setLongLE(int i3, long j) {
        HeapByteBufUtil.setLongLE((byte[]) this.memory, idx(i3), j);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // io.netty.buffer.AbstractByteBuf
    public void _setMedium(int i3, int i10) {
        HeapByteBufUtil.setMedium((byte[]) this.memory, idx(i3), i10);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // io.netty.buffer.AbstractByteBuf
    public void _setMediumLE(int i3, int i10) {
        HeapByteBufUtil.setMediumLE((byte[]) this.memory, idx(i3), i10);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // io.netty.buffer.AbstractByteBuf
    public void _setShort(int i3, int i10) {
        HeapByteBufUtil.setShort((byte[]) this.memory, idx(i3), i10);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // io.netty.buffer.AbstractByteBuf
    public void _setShortLE(int i3, int i10) {
        HeapByteBufUtil.setShortLE((byte[]) this.memory, idx(i3), i10);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // io.netty.buffer.ByteBuf
    public final byte[] array() {
        ensureAccessible();
        return (byte[]) this.memory;
    }

    @Override // io.netty.buffer.ByteBuf
    public final int arrayOffset() {
        return this.offset;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // io.netty.buffer.ByteBuf
    public final ByteBuf copy(int i3, int i10) {
        checkIndex(i3, i10);
        ByteBuf byteBufHeapBuffer = alloc().heapBuffer(i10, maxCapacity());
        byteBufHeapBuffer.writeBytes((byte[]) this.memory, idx(i3), i10);
        return byteBufHeapBuffer;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // io.netty.buffer.ByteBuf
    public final ByteBuf getBytes(int i3, ByteBuf byteBuf, int i10, int i11) {
        checkDstIndex(i3, i11, i10, byteBuf.capacity());
        if (byteBuf.hasMemoryAddress()) {
            PlatformDependent.copyMemory((byte[]) this.memory, idx(i3), ((long) i10) + byteBuf.memoryAddress(), i11);
            return this;
        }
        if (byteBuf.hasArray()) {
            getBytes(i3, byteBuf.array(), byteBuf.arrayOffset() + i10, i11);
            return this;
        }
        byteBuf.setBytes(i10, (byte[]) this.memory, idx(i3), i11);
        return this;
    }

    @Override // io.netty.buffer.ByteBuf
    public final boolean hasArray() {
        return true;
    }

    @Override // io.netty.buffer.ByteBuf
    public final boolean hasMemoryAddress() {
        return false;
    }

    @Override // io.netty.buffer.ByteBuf
    public final ByteBuffer internalNioBuffer(int i3, int i10) {
        checkIndex(i3, i10);
        int iIdx = idx(i3);
        return (ByteBuffer) internalNioBuffer().clear().position(iIdx).limit(iIdx + i10);
    }

    @Override // io.netty.buffer.ByteBuf
    public final boolean isDirect() {
        return false;
    }

    @Override // io.netty.buffer.ByteBuf
    public final long memoryAddress() {
        throw new UnsupportedOperationException();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // io.netty.buffer.ByteBuf
    public final ByteBuffer nioBuffer(int i3, int i10) {
        checkIndex(i3, i10);
        return ByteBuffer.wrap((byte[]) this.memory, idx(i3), i10).slice();
    }

    @Override // io.netty.buffer.ByteBuf
    public final int nioBufferCount() {
        return 1;
    }

    @Override // io.netty.buffer.ByteBuf
    public final ByteBuffer[] nioBuffers(int i3, int i10) {
        return new ByteBuffer[]{nioBuffer(i3, i10)};
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public final int readBytes(GatheringByteChannel gatheringByteChannel, int i3) throws IOException {
        checkReadableBytes(i3);
        int bytes = getBytes(this.readerIndex, gatheringByteChannel, i3, true);
        this.readerIndex += bytes;
        return bytes;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // io.netty.buffer.ByteBuf
    public final ByteBuf setBytes(int i3, ByteBuf byteBuf, int i10, int i11) {
        checkSrcIndex(i3, i11, i10, byteBuf.capacity());
        if (byteBuf.hasMemoryAddress()) {
            PlatformDependent.copyMemory(byteBuf.memoryAddress() + ((long) i10), (byte[]) this.memory, idx(i3), i11);
            return this;
        }
        if (byteBuf.hasArray()) {
            setBytes(i3, byteBuf.array(), byteBuf.arrayOffset() + i10, i11);
            return this;
        }
        byteBuf.getBytes(i10, (byte[]) this.memory, idx(i3), i11);
        return this;
    }

    @Override // io.netty.buffer.PooledByteBuf
    public final ByteBuffer newInternalNioBuffer(byte[] bArr) {
        return ByteBuffer.wrap(bArr);
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public final int readBytes(FileChannel fileChannel, long j, int i3) throws IOException {
        checkReadableBytes(i3);
        int bytes = getBytes(this.readerIndex, fileChannel, j, i3, true);
        this.readerIndex += bytes;
        return bytes;
    }

    @Override // io.netty.buffer.ByteBuf
    public final ByteBuf getBytes(int i3, byte[] bArr, int i10, int i11) {
        checkDstIndex(i3, i11, i10, bArr.length);
        System.arraycopy(this.memory, idx(i3), bArr, i10, i11);
        return this;
    }

    @Override // io.netty.buffer.ByteBuf
    public final ByteBuf setBytes(int i3, byte[] bArr, int i10, int i11) {
        checkSrcIndex(i3, i11, i10, bArr.length);
        System.arraycopy(bArr, i10, this.memory, idx(i3), i11);
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // io.netty.buffer.ByteBuf
    public final ByteBuf getBytes(int i3, ByteBuffer byteBuffer) {
        checkIndex(i3, byteBuffer.remaining());
        byteBuffer.put((byte[]) this.memory, idx(i3), byteBuffer.remaining());
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // io.netty.buffer.ByteBuf
    public final ByteBuf setBytes(int i3, ByteBuffer byteBuffer) {
        int iRemaining = byteBuffer.remaining();
        checkIndex(i3, iRemaining);
        byteBuffer.get((byte[]) this.memory, idx(i3), iRemaining);
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // io.netty.buffer.ByteBuf
    public final ByteBuf getBytes(int i3, OutputStream outputStream, int i10) throws IOException {
        checkIndex(i3, i10);
        outputStream.write((byte[]) this.memory, idx(i3), i10);
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // io.netty.buffer.ByteBuf
    public final int setBytes(int i3, InputStream inputStream, int i10) throws IOException {
        checkIndex(i3, i10);
        return inputStream.read((byte[]) this.memory, idx(i3), i10);
    }

    @Override // io.netty.buffer.ByteBuf
    public final int getBytes(int i3, GatheringByteChannel gatheringByteChannel, int i10) throws IOException {
        return getBytes(i3, gatheringByteChannel, i10, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private int getBytes(int i3, GatheringByteChannel gatheringByteChannel, int i10, boolean z10) throws IOException {
        ByteBuffer byteBufferWrap;
        checkIndex(i3, i10);
        int iIdx = idx(i3);
        if (z10) {
            byteBufferWrap = internalNioBuffer();
        } else {
            byteBufferWrap = ByteBuffer.wrap((byte[]) this.memory);
        }
        return gatheringByteChannel.write((ByteBuffer) byteBufferWrap.clear().position(iIdx).limit(iIdx + i10));
    }

    @Override // io.netty.buffer.ByteBuf
    public final int setBytes(int i3, ScatteringByteChannel scatteringByteChannel, int i10) throws IOException {
        checkIndex(i3, i10);
        int iIdx = idx(i3);
        try {
            return scatteringByteChannel.read((ByteBuffer) internalNioBuffer().clear().position(iIdx).limit(iIdx + i10));
        } catch (ClosedChannelException unused) {
            return -1;
        }
    }

    @Override // io.netty.buffer.ByteBuf
    public final int setBytes(int i3, FileChannel fileChannel, long j, int i10) throws IOException {
        checkIndex(i3, i10);
        int iIdx = idx(i3);
        try {
            return fileChannel.read((ByteBuffer) internalNioBuffer().clear().position(iIdx).limit(iIdx + i10), j);
        } catch (ClosedChannelException unused) {
            return -1;
        }
    }

    @Override // io.netty.buffer.ByteBuf
    public final int getBytes(int i3, FileChannel fileChannel, long j, int i10) throws IOException {
        return getBytes(i3, fileChannel, j, i10, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private int getBytes(int i3, FileChannel fileChannel, long j, int i10, boolean z10) throws IOException {
        checkIndex(i3, i10);
        int iIdx = idx(i3);
        return fileChannel.write((ByteBuffer) (z10 ? internalNioBuffer() : ByteBuffer.wrap((byte[]) this.memory)).clear().position(iIdx).limit(iIdx + i10), j);
    }
}
