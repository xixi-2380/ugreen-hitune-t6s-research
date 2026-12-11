package io.netty.buffer;

import io.netty.util.internal.PlatformDependent;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.channels.ClosedChannelException;
import java.nio.channels.FileChannel;
import java.nio.channels.GatheringByteChannel;
import java.nio.channels.ScatteringByteChannel;
import p167n.B;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public class UnpooledDirectByteBuf extends AbstractReferenceCountedByteBuf {
    private final ByteBufAllocator alloc;
    private ByteBuffer buffer;
    private int capacity;
    private boolean doNotFree;
    private ByteBuffer tmpNioBuf;

    public UnpooledDirectByteBuf(ByteBufAllocator byteBufAllocator, int i3, int i10) {
        super(i10);
        if (byteBufAllocator == null) {
            throw new NullPointerException("alloc");
        }
        if (i3 < 0) {
            throw new IllegalArgumentException(B.b(i3, "initialCapacity: "));
        }
        if (i10 < 0) {
            throw new IllegalArgumentException(B.b(i10, "maxCapacity: "));
        }
        if (i3 > i10) {
            throw new IllegalArgumentException(String.format("initialCapacity(%d) > maxCapacity(%d)", Integer.valueOf(i3), Integer.valueOf(i10)));
        }
        this.alloc = byteBufAllocator;
        setByteBuffer(ByteBuffer.allocateDirect(i3));
    }

    private void setByteBuffer(ByteBuffer byteBuffer) {
        ByteBuffer byteBuffer2 = this.buffer;
        if (byteBuffer2 != null) {
            if (this.doNotFree) {
                this.doNotFree = false;
            } else {
                freeDirect(byteBuffer2);
            }
        }
        this.buffer = byteBuffer;
        this.tmpNioBuf = null;
        this.capacity = byteBuffer.remaining();
    }

    @Override // io.netty.buffer.AbstractByteBuf
    public byte _getByte(int i3) {
        return this.buffer.get(i3);
    }

    @Override // io.netty.buffer.AbstractByteBuf
    public int _getInt(int i3) {
        return this.buffer.getInt(i3);
    }

    @Override // io.netty.buffer.AbstractByteBuf
    public int _getIntLE(int i3) {
        return ByteBufUtil.swapInt(this.buffer.getInt(i3));
    }

    @Override // io.netty.buffer.AbstractByteBuf
    public long _getLong(int i3) {
        return this.buffer.getLong(i3);
    }

    @Override // io.netty.buffer.AbstractByteBuf
    public long _getLongLE(int i3) {
        return ByteBufUtil.swapLong(this.buffer.getLong(i3));
    }

    @Override // io.netty.buffer.AbstractByteBuf
    public short _getShort(int i3) {
        return this.buffer.getShort(i3);
    }

    @Override // io.netty.buffer.AbstractByteBuf
    public short _getShortLE(int i3) {
        return ByteBufUtil.swapShort(this.buffer.getShort(i3));
    }

    @Override // io.netty.buffer.AbstractByteBuf
    public int _getUnsignedMedium(int i3) {
        return (getByte(i3 + 2) & 255) | ((getByte(i3) & 255) << 16) | ((getByte(i3 + 1) & 255) << 8);
    }

    @Override // io.netty.buffer.AbstractByteBuf
    public int _getUnsignedMediumLE(int i3) {
        return ((getByte(i3 + 2) & 255) << 16) | (getByte(i3) & 255) | ((getByte(i3 + 1) & 255) << 8);
    }

    @Override // io.netty.buffer.AbstractByteBuf
    public void _setByte(int i3, int i10) {
        this.buffer.put(i3, (byte) i10);
    }

    @Override // io.netty.buffer.AbstractByteBuf
    public void _setInt(int i3, int i10) {
        this.buffer.putInt(i3, i10);
    }

    @Override // io.netty.buffer.AbstractByteBuf
    public void _setIntLE(int i3, int i10) {
        this.buffer.putInt(i3, ByteBufUtil.swapInt(i10));
    }

    @Override // io.netty.buffer.AbstractByteBuf
    public void _setLong(int i3, long j) {
        this.buffer.putLong(i3, j);
    }

    @Override // io.netty.buffer.AbstractByteBuf
    public void _setLongLE(int i3, long j) {
        this.buffer.putLong(i3, ByteBufUtil.swapLong(j));
    }

    @Override // io.netty.buffer.AbstractByteBuf
    public void _setMedium(int i3, int i10) {
        setByte(i3, (byte) (i10 >>> 16));
        setByte(i3 + 1, (byte) (i10 >>> 8));
        setByte(i3 + 2, (byte) i10);
    }

    @Override // io.netty.buffer.AbstractByteBuf
    public void _setMediumLE(int i3, int i10) {
        setByte(i3, (byte) i10);
        setByte(i3 + 1, (byte) (i10 >>> 8));
        setByte(i3 + 2, (byte) (i10 >>> 16));
    }

    @Override // io.netty.buffer.AbstractByteBuf
    public void _setShort(int i3, int i10) {
        this.buffer.putShort(i3, (short) i10);
    }

    @Override // io.netty.buffer.AbstractByteBuf
    public void _setShortLE(int i3, int i10) {
        this.buffer.putShort(i3, ByteBufUtil.swapShort((short) i10));
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBufAllocator alloc() {
        return this.alloc;
    }

    public ByteBuffer allocateDirect(int i3) {
        return ByteBuffer.allocateDirect(i3);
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
    public int capacity() {
        return this.capacity;
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf copy(int i3, int i10) {
        ensureAccessible();
        try {
            return alloc().directBuffer(i10, maxCapacity()).writeBytes((ByteBuffer) this.buffer.duplicate().clear().position(i3).limit(i3 + i10));
        } catch (IllegalArgumentException unused) {
            throw new IndexOutOfBoundsException("Too many bytes to read - Need " + (i3 + i10));
        }
    }

    @Override // io.netty.buffer.AbstractReferenceCountedByteBuf
    public void deallocate() {
        ByteBuffer byteBuffer = this.buffer;
        if (byteBuffer == null) {
            return;
        }
        this.buffer = null;
        if (this.doNotFree) {
            return;
        }
        freeDirect(byteBuffer);
    }

    public void freeDirect(ByteBuffer byteBuffer) {
        PlatformDependent.freeDirectBuffer(byteBuffer);
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public byte getByte(int i3) {
        ensureAccessible();
        return _getByte(i3);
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

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public int getInt(int i3) {
        ensureAccessible();
        return _getInt(i3);
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public long getLong(int i3) {
        ensureAccessible();
        return _getLong(i3);
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public short getShort(int i3) {
        ensureAccessible();
        return _getShort(i3);
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public int getUnsignedMedium(int i3) {
        ensureAccessible();
        return _getUnsignedMedium(i3);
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
        return (ByteBuffer) internalNioBuffer().clear().position(i3).limit(i3 + i10);
    }

    @Override // io.netty.buffer.ByteBuf
    public boolean isDirect() {
        return true;
    }

    @Override // io.netty.buffer.ByteBuf
    public long memoryAddress() {
        throw new UnsupportedOperationException();
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuffer nioBuffer(int i3, int i10) {
        checkIndex(i3, i10);
        return ((ByteBuffer) this.buffer.duplicate().position(i3).limit(i3 + i10)).slice();
    }

    @Override // io.netty.buffer.ByteBuf
    public int nioBufferCount() {
        return 1;
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuffer[] nioBuffers(int i3, int i10) {
        return new ByteBuffer[]{nioBuffer(i3, i10)};
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteOrder order() {
        return ByteOrder.BIG_ENDIAN;
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public ByteBuf readBytes(byte[] bArr, int i3, int i10) {
        checkReadableBytes(i10);
        getBytes(this.readerIndex, bArr, i3, i10, true);
        this.readerIndex += i10;
        return this;
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public ByteBuf setByte(int i3, int i10) {
        ensureAccessible();
        _setByte(i3, i10);
        return this;
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf setBytes(int i3, ByteBuf byteBuf, int i10, int i11) {
        checkSrcIndex(i3, i11, i10, byteBuf.capacity());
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

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public ByteBuf setInt(int i3, int i10) {
        ensureAccessible();
        _setInt(i3, i10);
        return this;
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public ByteBuf setLong(int i3, long j) {
        ensureAccessible();
        _setLong(i3, j);
        return this;
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public ByteBuf setMedium(int i3, int i10) {
        ensureAccessible();
        _setMedium(i3, i10);
        return this;
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public ByteBuf setShort(int i3, int i10) {
        ensureAccessible();
        _setShort(i3, i10);
        return this;
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf unwrap() {
        return null;
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf capacity(int i3) {
        checkNewCapacity(i3);
        int i10 = readerIndex();
        int iWriterIndex = writerIndex();
        int i11 = this.capacity;
        if (i3 > i11) {
            ByteBuffer byteBuffer = this.buffer;
            ByteBuffer byteBufferAllocateDirect = allocateDirect(i3);
            byteBuffer.position(0).limit(byteBuffer.capacity());
            byteBufferAllocateDirect.position(0).limit(byteBuffer.capacity());
            byteBufferAllocateDirect.put(byteBuffer);
            byteBufferAllocateDirect.clear();
            setByteBuffer(byteBufferAllocateDirect);
            return this;
        }
        if (i3 < i11) {
            ByteBuffer byteBuffer2 = this.buffer;
            ByteBuffer byteBufferAllocateDirect2 = allocateDirect(i3);
            if (i10 < i3) {
                if (iWriterIndex > i3) {
                    writerIndex(i3);
                } else {
                    i3 = iWriterIndex;
                }
                byteBuffer2.position(i10).limit(i3);
                byteBufferAllocateDirect2.position(i10).limit(i3);
                byteBufferAllocateDirect2.put(byteBuffer2);
                byteBufferAllocateDirect2.clear();
            } else {
                setIndex(i3, i3);
            }
            setByteBuffer(byteBufferAllocateDirect2);
        }
        return this;
    }

    private ByteBuffer internalNioBuffer() {
        ByteBuffer byteBuffer = this.tmpNioBuf;
        if (byteBuffer != null) {
            return byteBuffer;
        }
        ByteBuffer byteBufferDuplicate = this.buffer.duplicate();
        this.tmpNioBuf = byteBufferDuplicate;
        return byteBufferDuplicate;
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public ByteBuf readBytes(ByteBuffer byteBuffer) {
        int iRemaining = byteBuffer.remaining();
        checkReadableBytes(iRemaining);
        getBytes(this.readerIndex, byteBuffer, true);
        this.readerIndex += iRemaining;
        return this;
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf setBytes(int i3, byte[] bArr, int i10, int i11) {
        checkSrcIndex(i3, i11, i10, bArr.length);
        ByteBuffer byteBufferInternalNioBuffer = internalNioBuffer();
        byteBufferInternalNioBuffer.clear().position(i3).limit(i3 + i11);
        byteBufferInternalNioBuffer.put(bArr, i10, i11);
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

    private void getBytes(int i3, byte[] bArr, int i10, int i11, boolean z10) {
        ByteBuffer byteBufferDuplicate;
        checkDstIndex(i3, i11, i10, bArr.length);
        if (z10) {
            byteBufferDuplicate = internalNioBuffer();
        } else {
            byteBufferDuplicate = this.buffer.duplicate();
        }
        byteBufferDuplicate.clear().position(i3).limit(i3 + i11);
        byteBufferDuplicate.get(bArr, i10, i11);
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public int readBytes(GatheringByteChannel gatheringByteChannel, int i3) throws IOException {
        checkReadableBytes(i3);
        int bytes = getBytes(this.readerIndex, gatheringByteChannel, i3, true);
        this.readerIndex += bytes;
        return bytes;
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf setBytes(int i3, ByteBuffer byteBuffer) {
        ensureAccessible();
        ByteBuffer byteBufferInternalNioBuffer = internalNioBuffer();
        if (byteBuffer == byteBufferInternalNioBuffer) {
            byteBuffer = byteBuffer.duplicate();
        }
        byteBufferInternalNioBuffer.clear().position(i3).limit(byteBuffer.remaining() + i3);
        byteBufferInternalNioBuffer.put(byteBuffer);
        return this;
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public int readBytes(FileChannel fileChannel, long j, int i3) throws IOException {
        checkReadableBytes(i3);
        int bytes = getBytes(this.readerIndex, fileChannel, j, i3, true);
        this.readerIndex += bytes;
        return bytes;
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf getBytes(int i3, ByteBuffer byteBuffer) {
        getBytes(i3, byteBuffer, false);
        return this;
    }

    private void getBytes(int i3, ByteBuffer byteBuffer, boolean z10) {
        ByteBuffer byteBufferDuplicate;
        checkIndex(i3, byteBuffer.remaining());
        if (z10) {
            byteBufferDuplicate = internalNioBuffer();
        } else {
            byteBufferDuplicate = this.buffer.duplicate();
        }
        byteBufferDuplicate.clear().position(i3).limit(byteBuffer.remaining() + i3);
        byteBuffer.put(byteBufferDuplicate);
    }

    @Override // io.netty.buffer.ByteBuf
    public int setBytes(int i3, InputStream inputStream, int i10) throws IOException {
        ensureAccessible();
        if (this.buffer.hasArray()) {
            return inputStream.read(this.buffer.array(), this.buffer.arrayOffset() + i3, i10);
        }
        byte[] bArr = new byte[i10];
        int i11 = inputStream.read(bArr);
        if (i11 <= 0) {
            return i11;
        }
        ByteBuffer byteBufferInternalNioBuffer = internalNioBuffer();
        byteBufferInternalNioBuffer.clear().position(i3);
        byteBufferInternalNioBuffer.put(bArr, 0, i11);
        return i11;
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf getBytes(int i3, OutputStream outputStream, int i10) throws IOException {
        getBytes(i3, outputStream, i10, false);
        return this;
    }

    public UnpooledDirectByteBuf(ByteBufAllocator byteBufAllocator, ByteBuffer byteBuffer, int i3) {
        super(i3);
        if (byteBufAllocator == null) {
            throw new NullPointerException("alloc");
        }
        if (byteBuffer != null) {
            if (byteBuffer.isDirect()) {
                if (!byteBuffer.isReadOnly()) {
                    int iRemaining = byteBuffer.remaining();
                    if (iRemaining <= i3) {
                        this.alloc = byteBufAllocator;
                        this.doNotFree = true;
                        setByteBuffer(byteBuffer.slice().order(ByteOrder.BIG_ENDIAN));
                        writerIndex(iRemaining);
                        return;
                    }
                    throw new IllegalArgumentException(String.format("initialCapacity(%d) > maxCapacity(%d)", Integer.valueOf(iRemaining), Integer.valueOf(i3)));
                }
                throw new IllegalArgumentException("initialBuffer is a read-only buffer.");
            }
            throw new IllegalArgumentException("initialBuffer is not a direct buffer.");
        }
        throw new NullPointerException("initialBuffer");
    }

    private void getBytes(int i3, OutputStream outputStream, int i10, boolean z10) throws IOException {
        ensureAccessible();
        if (i10 == 0) {
            return;
        }
        ByteBufUtil.readBytes(alloc(), z10 ? internalNioBuffer() : this.buffer.duplicate(), i3, i10, outputStream);
    }

    @Override // io.netty.buffer.ByteBuf
    public int getBytes(int i3, GatheringByteChannel gatheringByteChannel, int i10) throws IOException {
        return getBytes(i3, gatheringByteChannel, i10, false);
    }

    @Override // io.netty.buffer.ByteBuf
    public int setBytes(int i3, ScatteringByteChannel scatteringByteChannel, int i10) throws IOException {
        ensureAccessible();
        internalNioBuffer().clear().position(i3).limit(i3 + i10);
        try {
            return scatteringByteChannel.read(this.tmpNioBuf);
        } catch (ClosedChannelException unused) {
            return -1;
        }
    }

    private int getBytes(int i3, GatheringByteChannel gatheringByteChannel, int i10, boolean z10) throws IOException {
        ByteBuffer byteBufferDuplicate;
        ensureAccessible();
        if (i10 == 0) {
            return 0;
        }
        if (z10) {
            byteBufferDuplicate = internalNioBuffer();
        } else {
            byteBufferDuplicate = this.buffer.duplicate();
        }
        byteBufferDuplicate.clear().position(i3).limit(i3 + i10);
        return gatheringByteChannel.write(byteBufferDuplicate);
    }

    @Override // io.netty.buffer.ByteBuf
    public int setBytes(int i3, FileChannel fileChannel, long j, int i10) throws IOException {
        ensureAccessible();
        internalNioBuffer().clear().position(i3).limit(i3 + i10);
        try {
            return fileChannel.read(this.tmpNioBuf, j);
        } catch (ClosedChannelException unused) {
            return -1;
        }
    }

    @Override // io.netty.buffer.ByteBuf
    public int getBytes(int i3, FileChannel fileChannel, long j, int i10) throws IOException {
        return getBytes(i3, fileChannel, j, i10, false);
    }

    private int getBytes(int i3, FileChannel fileChannel, long j, int i10, boolean z10) throws IOException {
        ensureAccessible();
        if (i10 == 0) {
            return 0;
        }
        ByteBuffer byteBufferInternalNioBuffer = z10 ? internalNioBuffer() : this.buffer.duplicate();
        byteBufferInternalNioBuffer.clear().position(i3).limit(i3 + i10);
        return fileChannel.write(byteBufferInternalNioBuffer, j);
    }
}
