package io.netty.buffer;

import io.netty.util.internal.PlatformDependent;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
class UnpooledUnsafeNoCleanerDirectByteBuf extends UnpooledUnsafeDirectByteBuf {
    public UnpooledUnsafeNoCleanerDirectByteBuf(ByteBufAllocator byteBufAllocator, int i3, int i10) {
        super(byteBufAllocator, i3, i10);
    }

    @Override // io.netty.buffer.UnpooledUnsafeDirectByteBuf
    public ByteBuffer allocateDirect(int i3) {
        return PlatformDependent.allocateDirectNoCleaner(i3);
    }

    @Override // io.netty.buffer.UnpooledUnsafeDirectByteBuf, io.netty.buffer.ByteBuf
    public ByteBuf capacity(int i3) {
        checkNewCapacity(i3);
        int iCapacity = capacity();
        if (i3 == iCapacity) {
            return this;
        }
        ByteBuffer byteBufferReallocateDirect = reallocateDirect(this.buffer, i3);
        if (i3 < iCapacity) {
            if (readerIndex() >= i3) {
                setIndex(i3, i3);
            } else if (writerIndex() > i3) {
                writerIndex(i3);
            }
        }
        setByteBuffer(byteBufferReallocateDirect, false);
        return this;
    }

    @Override // io.netty.buffer.UnpooledUnsafeDirectByteBuf
    public void freeDirect(ByteBuffer byteBuffer) {
        PlatformDependent.freeDirectNoCleaner(byteBuffer);
    }

    public ByteBuffer reallocateDirect(ByteBuffer byteBuffer, int i3) {
        return PlatformDependent.reallocateDirectNoCleaner(byteBuffer, i3);
    }
}
