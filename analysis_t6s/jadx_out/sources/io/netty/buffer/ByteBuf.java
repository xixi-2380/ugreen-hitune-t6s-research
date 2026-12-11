package io.netty.buffer;

import io.netty.util.ByteProcessor;
import io.netty.util.ReferenceCounted;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.channels.FileChannel;
import java.nio.channels.GatheringByteChannel;
import java.nio.channels.ScatteringByteChannel;
import java.nio.charset.Charset;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class ByteBuf implements ReferenceCounted, Comparable<ByteBuf> {
    public abstract ByteBufAllocator alloc();

    public abstract byte[] array();

    public abstract int arrayOffset();

    public abstract ByteBuf asReadOnly();

    public abstract int bytesBefore(byte b10);

    public abstract int bytesBefore(int i3, byte b10);

    public abstract int bytesBefore(int i3, int i10, byte b10);

    public abstract int capacity();

    public abstract ByteBuf capacity(int i3);

    public abstract ByteBuf clear();

    @Override // java.lang.Comparable
    public abstract int compareTo(ByteBuf byteBuf);

    public abstract ByteBuf copy();

    public abstract ByteBuf copy(int i3, int i10);

    public abstract ByteBuf discardReadBytes();

    public abstract ByteBuf discardSomeReadBytes();

    public abstract ByteBuf duplicate();

    public abstract int ensureWritable(int i3, boolean z10);

    public abstract ByteBuf ensureWritable(int i3);

    public abstract boolean equals(Object obj);

    public abstract int forEachByte(int i3, int i10, ByteProcessor byteProcessor);

    public abstract int forEachByte(ByteProcessor byteProcessor);

    public abstract int forEachByteDesc(int i3, int i10, ByteProcessor byteProcessor);

    public abstract int forEachByteDesc(ByteProcessor byteProcessor);

    public abstract boolean getBoolean(int i3);

    public abstract byte getByte(int i3);

    public abstract int getBytes(int i3, FileChannel fileChannel, long j, int i10) throws IOException;

    public abstract int getBytes(int i3, GatheringByteChannel gatheringByteChannel, int i10) throws IOException;

    public abstract ByteBuf getBytes(int i3, ByteBuf byteBuf);

    public abstract ByteBuf getBytes(int i3, ByteBuf byteBuf, int i10);

    public abstract ByteBuf getBytes(int i3, ByteBuf byteBuf, int i10, int i11);

    public abstract ByteBuf getBytes(int i3, OutputStream outputStream, int i10) throws IOException;

    public abstract ByteBuf getBytes(int i3, ByteBuffer byteBuffer);

    public abstract ByteBuf getBytes(int i3, byte[] bArr);

    public abstract ByteBuf getBytes(int i3, byte[] bArr, int i10, int i11);

    public abstract char getChar(int i3);

    public abstract CharSequence getCharSequence(int i3, int i10, Charset charset);

    public abstract double getDouble(int i3);

    public double getDoubleLE(int i3) {
        return Double.longBitsToDouble(getLongLE(i3));
    }

    public abstract float getFloat(int i3);

    public float getFloatLE(int i3) {
        return Float.intBitsToFloat(getIntLE(i3));
    }

    public abstract int getInt(int i3);

    public abstract int getIntLE(int i3);

    public abstract long getLong(int i3);

    public abstract long getLongLE(int i3);

    public abstract int getMedium(int i3);

    public abstract int getMediumLE(int i3);

    public abstract short getShort(int i3);

    public abstract short getShortLE(int i3);

    public abstract short getUnsignedByte(int i3);

    public abstract long getUnsignedInt(int i3);

    public abstract long getUnsignedIntLE(int i3);

    public abstract int getUnsignedMedium(int i3);

    public abstract int getUnsignedMediumLE(int i3);

    public abstract int getUnsignedShort(int i3);

    public abstract int getUnsignedShortLE(int i3);

    public abstract boolean hasArray();

    public abstract boolean hasMemoryAddress();

    public abstract int hashCode();

    public abstract int indexOf(int i3, int i10, byte b10);

    public abstract ByteBuffer internalNioBuffer(int i3, int i10);

    public abstract boolean isDirect();

    public abstract boolean isReadOnly();

    public abstract boolean isReadable();

    public abstract boolean isReadable(int i3);

    public abstract boolean isWritable();

    public abstract boolean isWritable(int i3);

    public abstract ByteBuf markReaderIndex();

    public abstract ByteBuf markWriterIndex();

    public abstract int maxCapacity();

    public abstract int maxWritableBytes();

    public abstract long memoryAddress();

    public abstract ByteBuffer nioBuffer();

    public abstract ByteBuffer nioBuffer(int i3, int i10);

    public abstract int nioBufferCount();

    public abstract ByteBuffer[] nioBuffers();

    public abstract ByteBuffer[] nioBuffers(int i3, int i10);

    @Deprecated
    public abstract ByteBuf order(ByteOrder byteOrder);

    @Deprecated
    public abstract ByteOrder order();

    public abstract boolean readBoolean();

    public abstract byte readByte();

    public abstract int readBytes(FileChannel fileChannel, long j, int i3) throws IOException;

    public abstract int readBytes(GatheringByteChannel gatheringByteChannel, int i3) throws IOException;

    public abstract ByteBuf readBytes(int i3);

    public abstract ByteBuf readBytes(ByteBuf byteBuf);

    public abstract ByteBuf readBytes(ByteBuf byteBuf, int i3);

    public abstract ByteBuf readBytes(ByteBuf byteBuf, int i3, int i10);

    public abstract ByteBuf readBytes(OutputStream outputStream, int i3) throws IOException;

    public abstract ByteBuf readBytes(ByteBuffer byteBuffer);

    public abstract ByteBuf readBytes(byte[] bArr);

    public abstract ByteBuf readBytes(byte[] bArr, int i3, int i10);

    public abstract char readChar();

    public abstract CharSequence readCharSequence(int i3, Charset charset);

    public abstract double readDouble();

    public double readDoubleLE() {
        return Double.longBitsToDouble(readLongLE());
    }

    public abstract float readFloat();

    public float readFloatLE() {
        return Float.intBitsToFloat(readIntLE());
    }

    public abstract int readInt();

    public abstract int readIntLE();

    public abstract long readLong();

    public abstract long readLongLE();

    public abstract int readMedium();

    public abstract int readMediumLE();

    public abstract ByteBuf readRetainedSlice(int i3);

    public abstract short readShort();

    public abstract short readShortLE();

    public abstract ByteBuf readSlice(int i3);

    public abstract short readUnsignedByte();

    public abstract long readUnsignedInt();

    public abstract long readUnsignedIntLE();

    public abstract int readUnsignedMedium();

    public abstract int readUnsignedMediumLE();

    public abstract int readUnsignedShort();

    public abstract int readUnsignedShortLE();

    public abstract int readableBytes();

    public abstract int readerIndex();

    public abstract ByteBuf readerIndex(int i3);

    public abstract ByteBuf resetReaderIndex();

    public abstract ByteBuf resetWriterIndex();

    @Override // io.netty.util.ReferenceCounted
    public abstract ByteBuf retain();

    @Override // io.netty.util.ReferenceCounted
    public abstract ByteBuf retain(int i3);

    public abstract ByteBuf retainedDuplicate();

    public abstract ByteBuf retainedSlice();

    public abstract ByteBuf retainedSlice(int i3, int i10);

    public abstract ByteBuf setBoolean(int i3, boolean z10);

    public abstract ByteBuf setByte(int i3, int i10);

    public abstract int setBytes(int i3, InputStream inputStream, int i10) throws IOException;

    public abstract int setBytes(int i3, FileChannel fileChannel, long j, int i10) throws IOException;

    public abstract int setBytes(int i3, ScatteringByteChannel scatteringByteChannel, int i10) throws IOException;

    public abstract ByteBuf setBytes(int i3, ByteBuf byteBuf);

    public abstract ByteBuf setBytes(int i3, ByteBuf byteBuf, int i10);

    public abstract ByteBuf setBytes(int i3, ByteBuf byteBuf, int i10, int i11);

    public abstract ByteBuf setBytes(int i3, ByteBuffer byteBuffer);

    public abstract ByteBuf setBytes(int i3, byte[] bArr);

    public abstract ByteBuf setBytes(int i3, byte[] bArr, int i10, int i11);

    public abstract ByteBuf setChar(int i3, int i10);

    public abstract int setCharSequence(int i3, CharSequence charSequence, Charset charset);

    public abstract ByteBuf setDouble(int i3, double d10);

    public ByteBuf setDoubleLE(int i3, double d10) {
        return setLongLE(i3, Double.doubleToRawLongBits(d10));
    }

    public abstract ByteBuf setFloat(int i3, float f10);

    public ByteBuf setFloatLE(int i3, float f10) {
        return setIntLE(i3, Float.floatToRawIntBits(f10));
    }

    public abstract ByteBuf setIndex(int i3, int i10);

    public abstract ByteBuf setInt(int i3, int i10);

    public abstract ByteBuf setIntLE(int i3, int i10);

    public abstract ByteBuf setLong(int i3, long j);

    public abstract ByteBuf setLongLE(int i3, long j);

    public abstract ByteBuf setMedium(int i3, int i10);

    public abstract ByteBuf setMediumLE(int i3, int i10);

    public abstract ByteBuf setShort(int i3, int i10);

    public abstract ByteBuf setShortLE(int i3, int i10);

    public abstract ByteBuf setZero(int i3, int i10);

    public abstract ByteBuf skipBytes(int i3);

    public abstract ByteBuf slice();

    public abstract ByteBuf slice(int i3, int i10);

    public abstract String toString();

    public abstract String toString(int i3, int i10, Charset charset);

    public abstract String toString(Charset charset);

    @Override // io.netty.util.ReferenceCounted
    public abstract ByteBuf touch();

    @Override // io.netty.util.ReferenceCounted
    public abstract ByteBuf touch(Object obj);

    public abstract ByteBuf unwrap();

    public abstract int writableBytes();

    public abstract ByteBuf writeBoolean(boolean z10);

    public abstract ByteBuf writeByte(int i3);

    public abstract int writeBytes(InputStream inputStream, int i3) throws IOException;

    public abstract int writeBytes(FileChannel fileChannel, long j, int i3) throws IOException;

    public abstract int writeBytes(ScatteringByteChannel scatteringByteChannel, int i3) throws IOException;

    public abstract ByteBuf writeBytes(ByteBuf byteBuf);

    public abstract ByteBuf writeBytes(ByteBuf byteBuf, int i3);

    public abstract ByteBuf writeBytes(ByteBuf byteBuf, int i3, int i10);

    public abstract ByteBuf writeBytes(ByteBuffer byteBuffer);

    public abstract ByteBuf writeBytes(byte[] bArr);

    public abstract ByteBuf writeBytes(byte[] bArr, int i3, int i10);

    public abstract ByteBuf writeChar(int i3);

    public abstract int writeCharSequence(CharSequence charSequence, Charset charset);

    public abstract ByteBuf writeDouble(double d10);

    public ByteBuf writeDoubleLE(double d10) {
        return writeLongLE(Double.doubleToRawLongBits(d10));
    }

    public abstract ByteBuf writeFloat(float f10);

    public ByteBuf writeFloatLE(float f10) {
        return writeIntLE(Float.floatToRawIntBits(f10));
    }

    public abstract ByteBuf writeInt(int i3);

    public abstract ByteBuf writeIntLE(int i3);

    public abstract ByteBuf writeLong(long j);

    public abstract ByteBuf writeLongLE(long j);

    public abstract ByteBuf writeMedium(int i3);

    public abstract ByteBuf writeMediumLE(int i3);

    public abstract ByteBuf writeShort(int i3);

    public abstract ByteBuf writeShortLE(int i3);

    public abstract ByteBuf writeZero(int i3);

    public abstract int writerIndex();

    public abstract ByteBuf writerIndex(int i3);
}
