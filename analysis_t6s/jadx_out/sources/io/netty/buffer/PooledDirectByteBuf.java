package io.netty.buffer;

import io.netty.util.Recycler;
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
final class PooledDirectByteBuf extends PooledByteBuf<ByteBuffer> {
    private static final Recycler<PooledDirectByteBuf> RECYCLER = new Recycler<PooledDirectByteBuf>() { // from class: io.netty.buffer.PooledDirectByteBuf.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // io.netty.util.Recycler
        public PooledDirectByteBuf newObject(Recycler.Handle<PooledDirectByteBuf> handle) {
            return new PooledDirectByteBuf(handle, 0);
        }
    };

    public static PooledDirectByteBuf newInstance(int i3) {
        PooledDirectByteBuf pooledDirectByteBuf = RECYCLER.get();
        pooledDirectByteBuf.reuse(i3);
        return pooledDirectByteBuf;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // io.netty.buffer.AbstractByteBuf
    public byte _getByte(int i3) {
        return ((ByteBuffer) this.memory).get(idx(i3));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // io.netty.buffer.AbstractByteBuf
    public int _getInt(int i3) {
        return ((ByteBuffer) this.memory).getInt(idx(i3));
    }

    @Override // io.netty.buffer.AbstractByteBuf
    public int _getIntLE(int i3) {
        return ByteBufUtil.swapInt(_getInt(i3));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // io.netty.buffer.AbstractByteBuf
    public long _getLong(int i3) {
        return ((ByteBuffer) this.memory).getLong(idx(i3));
    }

    @Override // io.netty.buffer.AbstractByteBuf
    public long _getLongLE(int i3) {
        return ByteBufUtil.swapLong(_getLong(i3));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // io.netty.buffer.AbstractByteBuf
    public short _getShort(int i3) {
        return ((ByteBuffer) this.memory).getShort(idx(i3));
    }

    @Override // io.netty.buffer.AbstractByteBuf
    public short _getShortLE(int i3) {
        return ByteBufUtil.swapShort(_getShort(i3));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // io.netty.buffer.AbstractByteBuf
    public int _getUnsignedMedium(int i3) {
        int iIdx = idx(i3);
        return (((ByteBuffer) this.memory).get(iIdx + 2) & 255) | ((((ByteBuffer) this.memory).get(iIdx) & 255) << 16) | ((((ByteBuffer) this.memory).get(iIdx + 1) & 255) << 8);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // io.netty.buffer.AbstractByteBuf
    public int _getUnsignedMediumLE(int i3) {
        int iIdx = idx(i3);
        return ((((ByteBuffer) this.memory).get(iIdx + 2) & 255) << 16) | (((ByteBuffer) this.memory).get(iIdx) & 255) | ((((ByteBuffer) this.memory).get(iIdx + 1) & 255) << 8);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // io.netty.buffer.AbstractByteBuf
    public void _setByte(int i3, int i10) {
        ((ByteBuffer) this.memory).put(idx(i3), (byte) i10);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // io.netty.buffer.AbstractByteBuf
    public void _setInt(int i3, int i10) {
        ((ByteBuffer) this.memory).putInt(idx(i3), i10);
    }

    @Override // io.netty.buffer.AbstractByteBuf
    public void _setIntLE(int i3, int i10) {
        _setInt(i3, ByteBufUtil.swapInt(i10));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // io.netty.buffer.AbstractByteBuf
    public void _setLong(int i3, long j) {
        ((ByteBuffer) this.memory).putLong(idx(i3), j);
    }

    @Override // io.netty.buffer.AbstractByteBuf
    public void _setLongLE(int i3, long j) {
        _setLong(i3, ByteBufUtil.swapLong(j));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // io.netty.buffer.AbstractByteBuf
    public void _setMedium(int i3, int i10) {
        int iIdx = idx(i3);
        ((ByteBuffer) this.memory).put(iIdx, (byte) (i10 >>> 16));
        ((ByteBuffer) this.memory).put(iIdx + 1, (byte) (i10 >>> 8));
        ((ByteBuffer) this.memory).put(iIdx + 2, (byte) i10);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // io.netty.buffer.AbstractByteBuf
    public void _setMediumLE(int i3, int i10) {
        int iIdx = idx(i3);
        ((ByteBuffer) this.memory).put(iIdx, (byte) i10);
        ((ByteBuffer) this.memory).put(iIdx + 1, (byte) (i10 >>> 8));
        ((ByteBuffer) this.memory).put(iIdx + 2, (byte) (i10 >>> 16));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // io.netty.buffer.AbstractByteBuf
    public void _setShort(int i3, int i10) {
        ((ByteBuffer) this.memory).putShort(idx(i3), (short) i10);
    }

    @Override // io.netty.buffer.AbstractByteBuf
    public void _setShortLE(int i3, int i10) {
        _setShort(i3, ByteBufUtil.swapShort((short) i10));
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
        checkIndex(i3, i10);
        ByteBuf byteBufDirectBuffer = alloc().directBuffer(i10, maxCapacity());
        byteBufDirectBuffer.writeBytes(this, i3, i10);
        return byteBufDirectBuffer;
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf getBytes(int i3, ByteBuf byteBuf, int i10, int i11) {
        checkDstIndex(i3, i11, i10, byteBuf.capacity());
        if (byteBuf.hasArray()) {
            getBytes(i3, byteBuf.array(), byteBuf.arrayOffset() + i10, i11);
            return this;
        }
        if (byteBuf.nioBufferCount() <= 0) {
            byteBuf.setBytes(i10, this, i3, i11);
            return this;
        }
        ByteBuffer[] byteBufferArrNioBuffers = byteBuf.nioBuffers(i10, i11);
        for (ByteBuffer byteBuffer : byteBufferArrNioBuffers) {
            int iRemaining = byteBuffer.remaining();
            getBytes(i3, byteBuffer);
            i3 += iRemaining;
        }
        return this;
    }

    @Override // io.netty.buffer.ByteBuf
    public boolean hasArray() {
        return false;
    }

    @Override // io.netty.buffer.ByteBuf
    public boolean hasMemoryAddress() {
        return false;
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
        throw new UnsupportedOperationException();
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
    public ByteBuf readBytes(byte[] bArr, int i3, int i10) {
        checkReadableBytes(i10);
        getBytes(this.readerIndex, bArr, i3, i10, true);
        this.readerIndex += i10;
        return this;
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf setBytes(int i3, ByteBuf byteBuf, int i10, int i11) {
        checkSrcIndex(i3, i11, i10, byteBuf.capacity());
        if (byteBuf.hasArray()) {
            setBytes(i3, byteBuf.array(), byteBuf.arrayOffset() + i10, i11);
            return this;
        }
        if (byteBuf.nioBufferCount() <= 0) {
            byteBuf.getBytes(i10, this, i3, i11);
            return this;
        }
        ByteBuffer[] byteBufferArrNioBuffers = byteBuf.nioBuffers(i10, i11);
        for (ByteBuffer byteBuffer : byteBufferArrNioBuffers) {
            int iRemaining = byteBuffer.remaining();
            setBytes(i3, byteBuffer);
            i3 += iRemaining;
        }
        return this;
    }

    private PooledDirectByteBuf(Recycler.Handle<PooledDirectByteBuf> handle, int i3) {
        super(handle, i3);
    }

    @Override // io.netty.buffer.PooledByteBuf
    public ByteBuffer newInternalNioBuffer(ByteBuffer byteBuffer) {
        return byteBuffer.duplicate();
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public ByteBuf readBytes(ByteBuffer byteBuffer) {
        int iRemaining = byteBuffer.remaining();
        checkReadableBytes(iRemaining);
        getBytes(this.readerIndex, byteBuffer, true);
        this.readerIndex += iRemaining;
        return this;
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public ByteBuf readBytes(OutputStream outputStream, int i3) throws IOException {
        checkReadableBytes(i3);
        getBytes(this.readerIndex, outputStream, i3, true);
        this.readerIndex += i3;
        return this;
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf getBytes(int i3, byte[] bArr, int i10, int i11) {
        getBytes(i3, bArr, i10, i11, false);
        return this;
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf setBytes(int i3, byte[] bArr, int i10, int i11) {
        checkSrcIndex(i3, i11, i10, bArr.length);
        ByteBuffer byteBufferInternalNioBuffer = internalNioBuffer();
        int iIdx = idx(i3);
        byteBufferInternalNioBuffer.clear().position(iIdx).limit(iIdx + i11);
        byteBufferInternalNioBuffer.put(bArr, i10, i11);
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void getBytes(int i3, byte[] bArr, int i10, int i11, boolean z10) {
        ByteBuffer byteBufferDuplicate;
        checkDstIndex(i3, i11, i10, bArr.length);
        if (z10) {
            byteBufferDuplicate = internalNioBuffer();
        } else {
            byteBufferDuplicate = ((ByteBuffer) this.memory).duplicate();
        }
        int iIdx = idx(i3);
        byteBufferDuplicate.clear().position(iIdx).limit(iIdx + i11);
        byteBufferDuplicate.get(bArr, i10, i11);
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public int readBytes(GatheringByteChannel gatheringByteChannel, int i3) throws IOException {
        checkReadableBytes(i3);
        int bytes = getBytes(this.readerIndex, gatheringByteChannel, i3, true);
        this.readerIndex += bytes;
        return bytes;
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public int readBytes(FileChannel fileChannel, long j, int i3) throws IOException {
        checkReadableBytes(i3);
        int bytes = getBytes(this.readerIndex, fileChannel, j, i3, true);
        this.readerIndex += bytes;
        return bytes;
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf setBytes(int i3, ByteBuffer byteBuffer) {
        checkIndex(i3, byteBuffer.remaining());
        ByteBuffer byteBufferInternalNioBuffer = internalNioBuffer();
        if (byteBuffer == byteBufferInternalNioBuffer) {
            byteBuffer = byteBuffer.duplicate();
        }
        int iIdx = idx(i3);
        byteBufferInternalNioBuffer.clear().position(iIdx).limit(byteBuffer.remaining() + iIdx);
        byteBufferInternalNioBuffer.put(byteBuffer);
        return this;
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf getBytes(int i3, ByteBuffer byteBuffer) {
        getBytes(i3, byteBuffer, false);
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void getBytes(int i3, ByteBuffer byteBuffer, boolean z10) {
        ByteBuffer byteBufferDuplicate;
        checkIndex(i3, byteBuffer.remaining());
        if (z10) {
            byteBufferDuplicate = internalNioBuffer();
        } else {
            byteBufferDuplicate = ((ByteBuffer) this.memory).duplicate();
        }
        int iIdx = idx(i3);
        byteBufferDuplicate.clear().position(iIdx).limit(byteBuffer.remaining() + iIdx);
        byteBuffer.put(byteBufferDuplicate);
    }

    @Override // io.netty.buffer.ByteBuf
    public int setBytes(int i3, InputStream inputStream, int i10) throws IOException {
        checkIndex(i3, i10);
        byte[] bArr = new byte[i10];
        int i11 = inputStream.read(bArr);
        if (i11 <= 0) {
            return i11;
        }
        ByteBuffer byteBufferInternalNioBuffer = internalNioBuffer();
        byteBufferInternalNioBuffer.clear().position(idx(i3));
        byteBufferInternalNioBuffer.put(bArr, 0, i11);
        return i11;
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf getBytes(int i3, OutputStream outputStream, int i10) throws IOException {
        getBytes(i3, outputStream, i10, false);
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void getBytes(int i3, OutputStream outputStream, int i10, boolean z10) throws IOException {
        checkIndex(i3, i10);
        if (i10 == 0) {
            return;
        }
        ByteBufUtil.readBytes(alloc(), z10 ? internalNioBuffer() : ((ByteBuffer) this.memory).duplicate(), idx(i3), i10, outputStream);
    }

    @Override // io.netty.buffer.ByteBuf
    public int getBytes(int i3, GatheringByteChannel gatheringByteChannel, int i10) throws IOException {
        return getBytes(i3, gatheringByteChannel, i10, false);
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
