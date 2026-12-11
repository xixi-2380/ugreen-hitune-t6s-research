package io.netty.buffer;

import io.netty.util.ByteProcessor;
import io.netty.util.Recycler;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.channels.GatheringByteChannel;
import java.nio.channels.ScatteringByteChannel;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
final class PooledSlicedByteBuf extends AbstractPooledDerivedByteBuf {
    private static final Recycler<PooledSlicedByteBuf> RECYCLER = new Recycler<PooledSlicedByteBuf>() { // from class: io.netty.buffer.PooledSlicedByteBuf.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // io.netty.util.Recycler
        public PooledSlicedByteBuf newObject(Recycler.Handle<PooledSlicedByteBuf> handle) {
            return new PooledSlicedByteBuf(handle);
        }
    };
    int adjustment;

    private int idx(int i3) {
        return i3 + this.adjustment;
    }

    public static PooledSlicedByteBuf newInstance(AbstractByteBuf abstractByteBuf, ByteBuf byteBuf, int i3, int i10) {
        AbstractUnpooledSlicedByteBuf.checkSliceOutOfBounds(i3, i10, abstractByteBuf);
        return newInstance0(abstractByteBuf, byteBuf, i3, i10);
    }

    private static PooledSlicedByteBuf newInstance0(AbstractByteBuf abstractByteBuf, ByteBuf byteBuf, int i3, int i10) {
        PooledSlicedByteBuf pooledSlicedByteBuf = RECYCLER.get();
        pooledSlicedByteBuf.init(abstractByteBuf, byteBuf, 0, i10, i10);
        pooledSlicedByteBuf.discardMarks();
        pooledSlicedByteBuf.adjustment = i3;
        return pooledSlicedByteBuf;
    }

    @Override // io.netty.buffer.AbstractByteBuf
    public byte _getByte(int i3) {
        return unwrap()._getByte(idx(i3));
    }

    @Override // io.netty.buffer.AbstractByteBuf
    public int _getInt(int i3) {
        return unwrap()._getInt(idx(i3));
    }

    @Override // io.netty.buffer.AbstractByteBuf
    public int _getIntLE(int i3) {
        return unwrap()._getIntLE(idx(i3));
    }

    @Override // io.netty.buffer.AbstractByteBuf
    public long _getLong(int i3) {
        return unwrap()._getLong(idx(i3));
    }

    @Override // io.netty.buffer.AbstractByteBuf
    public long _getLongLE(int i3) {
        return unwrap()._getLongLE(idx(i3));
    }

    @Override // io.netty.buffer.AbstractByteBuf
    public short _getShort(int i3) {
        return unwrap()._getShort(idx(i3));
    }

    @Override // io.netty.buffer.AbstractByteBuf
    public short _getShortLE(int i3) {
        return unwrap()._getShortLE(idx(i3));
    }

    @Override // io.netty.buffer.AbstractByteBuf
    public int _getUnsignedMedium(int i3) {
        return unwrap()._getUnsignedMedium(idx(i3));
    }

    @Override // io.netty.buffer.AbstractByteBuf
    public int _getUnsignedMediumLE(int i3) {
        return unwrap()._getUnsignedMediumLE(idx(i3));
    }

    @Override // io.netty.buffer.AbstractByteBuf
    public void _setByte(int i3, int i10) {
        unwrap()._setByte(idx(i3), i10);
    }

    @Override // io.netty.buffer.AbstractByteBuf
    public void _setInt(int i3, int i10) {
        unwrap()._setInt(idx(i3), i10);
    }

    @Override // io.netty.buffer.AbstractByteBuf
    public void _setIntLE(int i3, int i10) {
        unwrap()._setIntLE(idx(i3), i10);
    }

    @Override // io.netty.buffer.AbstractByteBuf
    public void _setLong(int i3, long j) {
        unwrap()._setLong(idx(i3), j);
    }

    @Override // io.netty.buffer.AbstractByteBuf
    public void _setLongLE(int i3, long j) {
        unwrap().setLongLE(idx(i3), j);
    }

    @Override // io.netty.buffer.AbstractByteBuf
    public void _setMedium(int i3, int i10) {
        unwrap()._setMedium(idx(i3), i10);
    }

    @Override // io.netty.buffer.AbstractByteBuf
    public void _setMediumLE(int i3, int i10) {
        unwrap()._setMediumLE(idx(i3), i10);
    }

    @Override // io.netty.buffer.AbstractByteBuf
    public void _setShort(int i3, int i10) {
        unwrap()._setShort(idx(i3), i10);
    }

    @Override // io.netty.buffer.AbstractByteBuf
    public void _setShortLE(int i3, int i10) {
        unwrap()._setShortLE(idx(i3), i10);
    }

    @Override // io.netty.buffer.ByteBuf
    public int arrayOffset() {
        return idx(unwrap().arrayOffset());
    }

    @Override // io.netty.buffer.ByteBuf
    public int capacity() {
        return maxCapacity();
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf copy(int i3, int i10) {
        checkIndex0(i3, i10);
        return unwrap().copy(idx(i3), i10);
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public ByteBuf duplicate() {
        return duplicate0().setIndex(idx(readerIndex()), idx(writerIndex()));
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public int forEachByte(int i3, int i10, ByteProcessor byteProcessor) {
        checkIndex0(i3, i10);
        int iForEachByte = unwrap().forEachByte(idx(i3), i10, byteProcessor);
        int i11 = this.adjustment;
        if (iForEachByte < i11) {
            return -1;
        }
        return iForEachByte - i11;
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public int forEachByteDesc(int i3, int i10, ByteProcessor byteProcessor) {
        checkIndex0(i3, i10);
        int iForEachByteDesc = unwrap().forEachByteDesc(idx(i3), i10, byteProcessor);
        int i11 = this.adjustment;
        if (iForEachByteDesc < i11) {
            return -1;
        }
        return iForEachByteDesc - i11;
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public byte getByte(int i3) {
        checkIndex0(i3, 1);
        return unwrap().getByte(idx(i3));
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf getBytes(int i3, ByteBuf byteBuf, int i10, int i11) {
        checkIndex0(i3, i11);
        unwrap().getBytes(idx(i3), byteBuf, i10, i11);
        return this;
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public int getInt(int i3) {
        checkIndex0(i3, 4);
        return unwrap().getInt(idx(i3));
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public int getIntLE(int i3) {
        checkIndex0(i3, 4);
        return unwrap().getIntLE(idx(i3));
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public long getLong(int i3) {
        checkIndex0(i3, 8);
        return unwrap().getLong(idx(i3));
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public long getLongLE(int i3) {
        checkIndex0(i3, 8);
        return unwrap().getLongLE(idx(i3));
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public short getShort(int i3) {
        checkIndex0(i3, 2);
        return unwrap().getShort(idx(i3));
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public short getShortLE(int i3) {
        checkIndex0(i3, 2);
        return unwrap().getShortLE(idx(i3));
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public int getUnsignedMedium(int i3) {
        checkIndex0(i3, 3);
        return unwrap().getUnsignedMedium(idx(i3));
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public int getUnsignedMediumLE(int i3) {
        checkIndex0(i3, 3);
        return unwrap().getUnsignedMediumLE(idx(i3));
    }

    @Override // io.netty.buffer.ByteBuf
    public long memoryAddress() {
        return unwrap().memoryAddress() + ((long) this.adjustment);
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuffer nioBuffer(int i3, int i10) {
        checkIndex0(i3, i10);
        return unwrap().nioBuffer(idx(i3), i10);
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuffer[] nioBuffers(int i3, int i10) {
        checkIndex0(i3, i10);
        return unwrap().nioBuffers(idx(i3), i10);
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public ByteBuf retainedDuplicate() {
        return PooledDuplicatedByteBuf.newInstance(unwrap(), this, idx(readerIndex()), idx(writerIndex()));
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public ByteBuf retainedSlice(int i3, int i10) {
        checkIndex0(i3, i10);
        return newInstance0(unwrap(), this, idx(i3), i10);
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public ByteBuf setByte(int i3, int i10) {
        checkIndex0(i3, 1);
        unwrap().setByte(idx(i3), i10);
        return this;
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf setBytes(int i3, byte[] bArr, int i10, int i11) {
        checkIndex0(i3, i11);
        unwrap().setBytes(idx(i3), bArr, i10, i11);
        return this;
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public ByteBuf setInt(int i3, int i10) {
        checkIndex0(i3, 4);
        unwrap().setInt(idx(i3), i10);
        return this;
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public ByteBuf setIntLE(int i3, int i10) {
        checkIndex0(i3, 4);
        unwrap().setIntLE(idx(i3), i10);
        return this;
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public ByteBuf setLong(int i3, long j) {
        checkIndex0(i3, 8);
        unwrap().setLong(idx(i3), j);
        return this;
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public ByteBuf setLongLE(int i3, long j) {
        checkIndex0(i3, 8);
        unwrap().setLongLE(idx(i3), j);
        return this;
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public ByteBuf setMedium(int i3, int i10) {
        checkIndex0(i3, 3);
        unwrap().setMedium(idx(i3), i10);
        return this;
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public ByteBuf setMediumLE(int i3, int i10) {
        checkIndex0(i3, 3);
        unwrap().setMediumLE(idx(i3), i10);
        return this;
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public ByteBuf setShort(int i3, int i10) {
        checkIndex0(i3, 2);
        unwrap().setShort(idx(i3), i10);
        return this;
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public ByteBuf setShortLE(int i3, int i10) {
        checkIndex0(i3, 2);
        unwrap().setShortLE(idx(i3), i10);
        return this;
    }

    @Override // io.netty.buffer.AbstractPooledDerivedByteBuf, io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public ByteBuf slice(int i3, int i10) {
        checkIndex0(i3, i10);
        return super.slice(idx(i3), i10);
    }

    private PooledSlicedByteBuf(Recycler.Handle<PooledSlicedByteBuf> handle) {
        super(handle);
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf capacity(int i3) {
        throw new UnsupportedOperationException("sliced buffer");
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf getBytes(int i3, byte[] bArr, int i10, int i11) {
        checkIndex0(i3, i11);
        unwrap().getBytes(idx(i3), bArr, i10, i11);
        return this;
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf setBytes(int i3, ByteBuf byteBuf, int i10, int i11) {
        checkIndex0(i3, i11);
        unwrap().setBytes(idx(i3), byteBuf, i10, i11);
        return this;
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf getBytes(int i3, ByteBuffer byteBuffer) {
        checkIndex0(i3, byteBuffer.remaining());
        unwrap().getBytes(idx(i3), byteBuffer);
        return this;
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf setBytes(int i3, ByteBuffer byteBuffer) {
        checkIndex0(i3, byteBuffer.remaining());
        unwrap().setBytes(idx(i3), byteBuffer);
        return this;
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf getBytes(int i3, OutputStream outputStream, int i10) throws IOException {
        checkIndex0(i3, i10);
        unwrap().getBytes(idx(i3), outputStream, i10);
        return this;
    }

    @Override // io.netty.buffer.ByteBuf
    public int setBytes(int i3, InputStream inputStream, int i10) throws IOException {
        checkIndex0(i3, i10);
        return unwrap().setBytes(idx(i3), inputStream, i10);
    }

    @Override // io.netty.buffer.ByteBuf
    public int getBytes(int i3, GatheringByteChannel gatheringByteChannel, int i10) throws IOException {
        checkIndex0(i3, i10);
        return unwrap().getBytes(idx(i3), gatheringByteChannel, i10);
    }

    @Override // io.netty.buffer.ByteBuf
    public int setBytes(int i3, ScatteringByteChannel scatteringByteChannel, int i10) throws IOException {
        checkIndex0(i3, i10);
        return unwrap().setBytes(idx(i3), scatteringByteChannel, i10);
    }

    @Override // io.netty.buffer.ByteBuf
    public int getBytes(int i3, FileChannel fileChannel, long j, int i10) throws IOException {
        checkIndex0(i3, i10);
        return unwrap().getBytes(idx(i3), fileChannel, j, i10);
    }

    @Override // io.netty.buffer.ByteBuf
    public int setBytes(int i3, FileChannel fileChannel, long j, int i10) throws IOException {
        checkIndex0(i3, i10);
        return unwrap().setBytes(idx(i3), fileChannel, j, i10);
    }
}
