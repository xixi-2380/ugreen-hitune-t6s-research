package io.netty.buffer;

import D0.c;
import com.google.android.exoplayer2.AbstractC1141j;
import io.netty.util.internal.EmptyArrays;
import io.netty.util.internal.RecyclableArrayList;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.ReadOnlyBufferException;
import java.nio.channels.FileChannel;
import java.nio.channels.GatheringByteChannel;
import java.nio.channels.ScatteringByteChannel;
import java.util.Collections;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
final class FixedCompositeByteBuf extends AbstractReferenceCountedByteBuf {
    private static final ByteBuf[] EMPTY = {Unpooled.EMPTY_BUFFER};
    private final ByteBufAllocator allocator;
    private final Object[] buffers;
    private final int capacity;
    private final boolean direct;
    private final int nioBufferCount;
    private final ByteOrder order;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static final class Component {
        private final ByteBuf buf;
        private final int endOffset;
        private final int index;
        private final int offset;

        public Component(int i3, int i10, ByteBuf byteBuf) {
            this.index = i3;
            this.offset = i10;
            this.endOffset = byteBuf.readableBytes() + i10;
            this.buf = byteBuf;
        }
    }

    public FixedCompositeByteBuf(ByteBufAllocator byteBufAllocator, ByteBuf... byteBufArr) {
        super(Integer.MAX_VALUE);
        if (byteBufArr.length == 0) {
            this.buffers = EMPTY;
            this.order = ByteOrder.BIG_ENDIAN;
            this.nioBufferCount = 1;
            this.capacity = 0;
            this.direct = false;
        } else {
            ByteBuf byteBuf = byteBufArr[0];
            Object[] objArr = new Object[byteBufArr.length];
            this.buffers = objArr;
            objArr[0] = byteBuf;
            int iNioBufferCount = byteBuf.nioBufferCount();
            int i3 = byteBuf.readableBytes();
            this.order = byteBuf.order();
            boolean z10 = true;
            for (int i10 = 1; i10 < byteBufArr.length; i10++) {
                ByteBuf byteBuf2 = byteBufArr[i10];
                if (byteBuf2.order() != this.order) {
                    throw new IllegalArgumentException("All ByteBufs need to have same ByteOrder");
                }
                iNioBufferCount += byteBuf2.nioBufferCount();
                i3 += byteBuf2.readableBytes();
                if (!byteBuf2.isDirect()) {
                    z10 = false;
                }
                this.buffers[i10] = byteBuf2;
            }
            this.nioBufferCount = iNioBufferCount;
            this.capacity = i3;
            this.direct = z10;
        }
        setIndex(0, capacity());
        this.allocator = byteBufAllocator;
    }

    private ByteBuf buffer(int i3) {
        Object obj = this.buffers[i3];
        return obj instanceof ByteBuf ? (ByteBuf) obj : ((Component) obj).buf;
    }

    private Component findComponent(int i3) {
        Component component;
        ByteBuf byteBuf;
        boolean z10;
        int i10 = 0;
        int i11 = 0;
        while (true) {
            Object[] objArr = this.buffers;
            if (i10 >= objArr.length) {
                throw new IllegalStateException();
            }
            Object obj = objArr[i10];
            if (obj instanceof ByteBuf) {
                byteBuf = (ByteBuf) obj;
                z10 = true;
                component = null;
            } else {
                component = (Component) obj;
                byteBuf = component.buf;
                z10 = false;
            }
            i11 += byteBuf.readableBytes();
            if (i3 < i11) {
                if (!z10) {
                    return component;
                }
                Component component2 = new Component(i10, i11 - byteBuf.readableBytes(), byteBuf);
                this.buffers[i10] = component2;
                return component2;
            }
            i10++;
        }
    }

    @Override // io.netty.buffer.AbstractByteBuf
    public byte _getByte(int i3) {
        Component componentFindComponent = findComponent(i3);
        return componentFindComponent.buf.getByte(i3 - componentFindComponent.offset);
    }

    @Override // io.netty.buffer.AbstractByteBuf
    public int _getInt(int i3) {
        Component componentFindComponent = findComponent(i3);
        if (i3 + 4 <= componentFindComponent.endOffset) {
            return componentFindComponent.buf.getInt(i3 - componentFindComponent.offset);
        }
        if (order() == ByteOrder.BIG_ENDIAN) {
            return (_getShort(i3 + 2) & 65535) | ((_getShort(i3) & 65535) << 16);
        }
        return ((_getShort(i3 + 2) & 65535) << 16) | (_getShort(i3) & 65535);
    }

    @Override // io.netty.buffer.AbstractByteBuf
    public int _getIntLE(int i3) {
        Component componentFindComponent = findComponent(i3);
        if (i3 + 4 <= componentFindComponent.endOffset) {
            return componentFindComponent.buf.getIntLE(i3 - componentFindComponent.offset);
        }
        if (order() == ByteOrder.BIG_ENDIAN) {
            return ((_getShortLE(i3 + 2) & 65535) << 16) | (_getShortLE(i3) & 65535);
        }
        return (_getShortLE(i3 + 2) & 65535) | ((_getShortLE(i3) & 65535) << 16);
    }

    @Override // io.netty.buffer.AbstractByteBuf
    public long _getLong(int i3) {
        Component componentFindComponent = findComponent(i3);
        if (i3 + 8 <= componentFindComponent.endOffset) {
            return componentFindComponent.buf.getLong(i3 - componentFindComponent.offset);
        }
        return order() == ByteOrder.BIG_ENDIAN ? ((((long) _getInt(i3)) & 4294967295L) << 32) | (((long) _getInt(i3 + 4)) & 4294967295L) : (((long) _getInt(i3)) & 4294967295L) | ((4294967295L & ((long) _getInt(i3 + 4))) << 32);
    }

    @Override // io.netty.buffer.AbstractByteBuf
    public long _getLongLE(int i3) {
        Component componentFindComponent = findComponent(i3);
        if (i3 + 8 <= componentFindComponent.endOffset) {
            return componentFindComponent.buf.getLongLE(i3 - componentFindComponent.offset);
        }
        return order() == ByteOrder.BIG_ENDIAN ? (((long) _getIntLE(i3)) & 4294967295L) | ((4294967295L & ((long) _getIntLE(i3 + 4))) << 32) : ((((long) _getIntLE(i3)) & 4294967295L) << 32) | (((long) _getIntLE(i3 + 4)) & 4294967295L);
    }

    @Override // io.netty.buffer.AbstractByteBuf
    public short _getShort(int i3) {
        Component componentFindComponent = findComponent(i3);
        if (i3 + 2 <= componentFindComponent.endOffset) {
            return componentFindComponent.buf.getShort(i3 - componentFindComponent.offset);
        }
        if (order() == ByteOrder.BIG_ENDIAN) {
            return (short) ((_getByte(i3 + 1) & 255) | ((_getByte(i3) & 255) << 8));
        }
        return (short) (((_getByte(i3 + 1) & 255) << 8) | (_getByte(i3) & 255));
    }

    @Override // io.netty.buffer.AbstractByteBuf
    public short _getShortLE(int i3) {
        Component componentFindComponent = findComponent(i3);
        if (i3 + 2 <= componentFindComponent.endOffset) {
            return componentFindComponent.buf.getShortLE(i3 - componentFindComponent.offset);
        }
        if (order() == ByteOrder.BIG_ENDIAN) {
            return (short) (((_getByte(i3 + 1) & 255) << 8) | (_getByte(i3) & 255));
        }
        return (short) ((_getByte(i3 + 1) & 255) | ((_getByte(i3) & 255) << 8));
    }

    @Override // io.netty.buffer.AbstractByteBuf
    public int _getUnsignedMedium(int i3) {
        Component componentFindComponent = findComponent(i3);
        if (i3 + 3 <= componentFindComponent.endOffset) {
            return componentFindComponent.buf.getUnsignedMedium(i3 - componentFindComponent.offset);
        }
        if (order() == ByteOrder.BIG_ENDIAN) {
            return (_getByte(i3 + 2) & 255) | ((_getShort(i3) & 65535) << 8);
        }
        return ((_getByte(i3 + 2) & 255) << 16) | (_getShort(i3) & 65535);
    }

    @Override // io.netty.buffer.AbstractByteBuf
    public int _getUnsignedMediumLE(int i3) {
        Component componentFindComponent = findComponent(i3);
        if (i3 + 3 <= componentFindComponent.endOffset) {
            return componentFindComponent.buf.getUnsignedMediumLE(i3 - componentFindComponent.offset);
        }
        if (order() == ByteOrder.BIG_ENDIAN) {
            return ((_getByte(i3 + 2) & 255) << 16) | (_getShortLE(i3) & 65535);
        }
        return (_getByte(i3 + 2) & 255) | ((_getShortLE(i3) & 65535) << 8);
    }

    @Override // io.netty.buffer.AbstractByteBuf
    public void _setByte(int i3, int i10) {
        throw new ReadOnlyBufferException();
    }

    @Override // io.netty.buffer.AbstractByteBuf
    public void _setInt(int i3, int i10) {
        throw new ReadOnlyBufferException();
    }

    @Override // io.netty.buffer.AbstractByteBuf
    public void _setIntLE(int i3, int i10) {
        throw new ReadOnlyBufferException();
    }

    @Override // io.netty.buffer.AbstractByteBuf
    public void _setLong(int i3, long j) {
        throw new ReadOnlyBufferException();
    }

    @Override // io.netty.buffer.AbstractByteBuf
    public void _setLongLE(int i3, long j) {
        throw new ReadOnlyBufferException();
    }

    @Override // io.netty.buffer.AbstractByteBuf
    public void _setMedium(int i3, int i10) {
        throw new ReadOnlyBufferException();
    }

    @Override // io.netty.buffer.AbstractByteBuf
    public void _setMediumLE(int i3, int i10) {
        throw new ReadOnlyBufferException();
    }

    @Override // io.netty.buffer.AbstractByteBuf
    public void _setShort(int i3, int i10) {
        throw new ReadOnlyBufferException();
    }

    @Override // io.netty.buffer.AbstractByteBuf
    public void _setShortLE(int i3, int i10) {
        throw new ReadOnlyBufferException();
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBufAllocator alloc() {
        return this.allocator;
    }

    @Override // io.netty.buffer.ByteBuf
    public byte[] array() {
        int length = this.buffers.length;
        if (length == 0) {
            return EmptyArrays.EMPTY_BYTES;
        }
        if (length == 1) {
            return buffer(0).array();
        }
        throw new UnsupportedOperationException();
    }

    @Override // io.netty.buffer.ByteBuf
    public int arrayOffset() {
        int length = this.buffers.length;
        if (length == 0) {
            return 0;
        }
        if (length == 1) {
            return buffer(0).arrayOffset();
        }
        throw new UnsupportedOperationException();
    }

    @Override // io.netty.buffer.ByteBuf
    public int capacity() {
        return this.capacity;
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf copy(int i3, int i10) {
        checkIndex(i3, i10);
        ByteBuf byteBufBuffer = alloc().buffer(i10);
        try {
            byteBufBuffer.writeBytes(this, i3, i10);
            return byteBufBuffer;
        } catch (Throwable th) {
            byteBufBuffer.release();
            throw th;
        }
    }

    @Override // io.netty.buffer.AbstractReferenceCountedByteBuf
    public void deallocate() {
        for (int i3 = 0; i3 < this.buffers.length; i3++) {
            buffer(i3).release();
        }
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public ByteBuf discardReadBytes() {
        throw new ReadOnlyBufferException();
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public byte getByte(int i3) {
        return _getByte(i3);
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf getBytes(int i3, byte[] bArr, int i10, int i11) {
        checkDstIndex(i3, i11, i10, bArr.length);
        if (i11 != 0) {
            Component componentFindComponent = findComponent(i3);
            int i12 = componentFindComponent.index;
            int i13 = componentFindComponent.offset;
            ByteBuf byteBufBuffer = componentFindComponent.buf;
            while (true) {
                int i14 = i3 - i13;
                int iMin = Math.min(i11, byteBufBuffer.readableBytes() - i14);
                byteBufBuffer.getBytes(i14, bArr, i10, iMin);
                i3 += iMin;
                i10 += iMin;
                i11 -= iMin;
                i13 += byteBufBuffer.readableBytes();
                if (i11 <= 0) {
                    break;
                }
                i12++;
                byteBufBuffer = buffer(i12);
            }
        }
        return this;
    }

    @Override // io.netty.buffer.ByteBuf
    public boolean hasArray() {
        int length = this.buffers.length;
        if (length == 0) {
            return true;
        }
        if (length != 1) {
            return false;
        }
        return buffer(0).hasArray();
    }

    @Override // io.netty.buffer.ByteBuf
    public boolean hasMemoryAddress() {
        int length = this.buffers.length;
        if (length == 0) {
            return Unpooled.EMPTY_BUFFER.hasMemoryAddress();
        }
        if (length != 1) {
            return false;
        }
        return buffer(0).hasMemoryAddress();
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuffer internalNioBuffer(int i3, int i10) {
        if (this.buffers.length == 1) {
            return buffer(0).internalNioBuffer(i3, i10);
        }
        throw new UnsupportedOperationException();
    }

    @Override // io.netty.buffer.ByteBuf
    public boolean isDirect() {
        return this.direct;
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public boolean isWritable() {
        return false;
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public int maxCapacity() {
        return this.capacity;
    }

    @Override // io.netty.buffer.ByteBuf
    public long memoryAddress() {
        int length = this.buffers.length;
        if (length == 0) {
            return Unpooled.EMPTY_BUFFER.memoryAddress();
        }
        if (length == 1) {
            return buffer(0).memoryAddress();
        }
        throw new UnsupportedOperationException();
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuffer nioBuffer(int i3, int i10) {
        checkIndex(i3, i10);
        if (this.buffers.length == 1) {
            ByteBuf byteBufBuffer = buffer(0);
            if (byteBufBuffer.nioBufferCount() == 1) {
                return byteBufBuffer.nioBuffer(i3, i10);
            }
        }
        ByteBuffer byteBufferOrder = ByteBuffer.allocate(i10).order(order());
        for (ByteBuffer byteBuffer : nioBuffers(i3, i10)) {
            byteBufferOrder.put(byteBuffer);
        }
        byteBufferOrder.flip();
        return byteBufferOrder;
    }

    @Override // io.netty.buffer.ByteBuf
    public int nioBufferCount() {
        return this.nioBufferCount;
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuffer[] nioBuffers(int i3, int i10) {
        checkIndex(i3, i10);
        if (i10 == 0) {
            return EmptyArrays.EMPTY_BYTE_BUFFERS;
        }
        RecyclableArrayList recyclableArrayListNewInstance = RecyclableArrayList.newInstance(this.buffers.length);
        try {
            Component componentFindComponent = findComponent(i3);
            int i11 = componentFindComponent.index;
            int i12 = componentFindComponent.offset;
            ByteBuf byteBufBuffer = componentFindComponent.buf;
            while (true) {
                int i13 = i3 - i12;
                int iMin = Math.min(i10, byteBufBuffer.readableBytes() - i13);
                int iNioBufferCount = byteBufBuffer.nioBufferCount();
                if (iNioBufferCount == 0) {
                    throw new UnsupportedOperationException();
                }
                if (iNioBufferCount != 1) {
                    Collections.addAll(recyclableArrayListNewInstance, byteBufBuffer.nioBuffers(i13, iMin));
                } else {
                    recyclableArrayListNewInstance.add(byteBufBuffer.nioBuffer(i13, iMin));
                }
                i3 += iMin;
                i10 -= iMin;
                i12 += byteBufBuffer.readableBytes();
                if (i10 <= 0) {
                    ByteBuffer[] byteBufferArr = (ByteBuffer[]) recyclableArrayListNewInstance.toArray(new ByteBuffer[recyclableArrayListNewInstance.size()]);
                    recyclableArrayListNewInstance.recycle();
                    return byteBufferArr;
                }
                i11++;
                byteBufBuffer = buffer(i11);
            }
        } catch (Throwable th) {
            recyclableArrayListNewInstance.recycle();
            throw th;
        }
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteOrder order() {
        return this.order;
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public ByteBuf setByte(int i3, int i10) {
        throw new ReadOnlyBufferException();
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf setBytes(int i3, ByteBuf byteBuf, int i10, int i11) {
        throw new ReadOnlyBufferException();
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public ByteBuf setInt(int i3, int i10) {
        throw new ReadOnlyBufferException();
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public ByteBuf setLong(int i3, long j) {
        throw new ReadOnlyBufferException();
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public ByteBuf setMedium(int i3, int i10) {
        throw new ReadOnlyBufferException();
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public ByteBuf setShort(int i3, int i10) {
        throw new ReadOnlyBufferException();
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public String toString() {
        return c.m(c.r(AbstractC1141j.l(1, 0, super.toString()), ", components="), this.buffers.length, ')');
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf unwrap() {
        return null;
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf capacity(int i3) {
        throw new ReadOnlyBufferException();
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public boolean isWritable(int i3) {
        return false;
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf setBytes(int i3, byte[] bArr, int i10, int i11) {
        throw new ReadOnlyBufferException();
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf setBytes(int i3, ByteBuffer byteBuffer) {
        throw new ReadOnlyBufferException();
    }

    @Override // io.netty.buffer.ByteBuf
    public int setBytes(int i3, InputStream inputStream, int i10) {
        throw new ReadOnlyBufferException();
    }

    @Override // io.netty.buffer.ByteBuf
    public int setBytes(int i3, ScatteringByteChannel scatteringByteChannel, int i10) {
        throw new ReadOnlyBufferException();
    }

    @Override // io.netty.buffer.ByteBuf
    public int setBytes(int i3, FileChannel fileChannel, long j, int i10) {
        throw new ReadOnlyBufferException();
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf getBytes(int i3, ByteBuffer byteBuffer) {
        int iLimit = byteBuffer.limit();
        int iRemaining = byteBuffer.remaining();
        checkIndex(i3, iRemaining);
        if (iRemaining == 0) {
            return this;
        }
        try {
            Component componentFindComponent = findComponent(i3);
            int i10 = componentFindComponent.index;
            int i11 = componentFindComponent.offset;
            ByteBuf byteBufBuffer = componentFindComponent.buf;
            while (true) {
                int i12 = i3 - i11;
                int iMin = Math.min(iRemaining, byteBufBuffer.readableBytes() - i12);
                byteBuffer.limit(byteBuffer.position() + iMin);
                byteBufBuffer.getBytes(i12, byteBuffer);
                i3 += iMin;
                iRemaining -= iMin;
                i11 += byteBufBuffer.readableBytes();
                if (iRemaining <= 0) {
                    byteBuffer.limit(iLimit);
                    return this;
                }
                i10++;
                byteBufBuffer = buffer(i10);
            }
        } catch (Throwable th) {
            byteBuffer.limit(iLimit);
            throw th;
        }
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf getBytes(int i3, ByteBuf byteBuf, int i10, int i11) {
        checkDstIndex(i3, i11, i10, byteBuf.capacity());
        if (i11 != 0) {
            Component componentFindComponent = findComponent(i3);
            int i12 = componentFindComponent.index;
            int i13 = componentFindComponent.offset;
            ByteBuf byteBufBuffer = componentFindComponent.buf;
            while (true) {
                int i14 = i3 - i13;
                int iMin = Math.min(i11, byteBufBuffer.readableBytes() - i14);
                byteBufBuffer.getBytes(i14, byteBuf, i10, iMin);
                i3 += iMin;
                i10 += iMin;
                i11 -= iMin;
                i13 += byteBufBuffer.readableBytes();
                if (i11 <= 0) {
                    break;
                }
                i12++;
                byteBufBuffer = buffer(i12);
            }
        }
        return this;
    }

    @Override // io.netty.buffer.ByteBuf
    public int getBytes(int i3, GatheringByteChannel gatheringByteChannel, int i10) throws IOException {
        if (nioBufferCount() == 1) {
            return gatheringByteChannel.write(internalNioBuffer(i3, i10));
        }
        long jWrite = gatheringByteChannel.write(nioBuffers(i3, i10));
        if (jWrite > 2147483647L) {
            return Integer.MAX_VALUE;
        }
        return (int) jWrite;
    }

    @Override // io.netty.buffer.ByteBuf
    public int getBytes(int i3, FileChannel fileChannel, long j, int i10) throws IOException {
        if (nioBufferCount() == 1) {
            return fileChannel.write(internalNioBuffer(i3, i10), j);
        }
        long jWrite = 0;
        for (ByteBuffer byteBuffer : nioBuffers(i3, i10)) {
            jWrite += (long) fileChannel.write(byteBuffer, j + jWrite);
        }
        if (jWrite > 2147483647L) {
            return Integer.MAX_VALUE;
        }
        return (int) jWrite;
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf getBytes(int i3, OutputStream outputStream, int i10) throws IOException {
        checkIndex(i3, i10);
        if (i10 != 0) {
            Component componentFindComponent = findComponent(i3);
            int i11 = componentFindComponent.index;
            int i12 = componentFindComponent.offset;
            ByteBuf byteBufBuffer = componentFindComponent.buf;
            while (true) {
                int i13 = i3 - i12;
                int iMin = Math.min(i10, byteBufBuffer.readableBytes() - i13);
                byteBufBuffer.getBytes(i13, outputStream, iMin);
                i3 += iMin;
                i10 -= iMin;
                i12 += byteBufBuffer.readableBytes();
                if (i10 <= 0) {
                    break;
                }
                i11++;
                byteBufBuffer = buffer(i11);
            }
        }
        return this;
    }
}
