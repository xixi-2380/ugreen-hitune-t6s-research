package io.netty.buffer;

import io.netty.util.internal.PlatformDependent;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
final class UnsafeHeapSwappedByteBuf extends AbstractUnsafeSwappedByteBuf {
    public UnsafeHeapSwappedByteBuf(AbstractByteBuf abstractByteBuf) {
        super(abstractByteBuf);
    }

    private static int idx(ByteBuf byteBuf, int i3) {
        return byteBuf.arrayOffset() + i3;
    }

    @Override // io.netty.buffer.AbstractUnsafeSwappedByteBuf
    public int _getInt(AbstractByteBuf abstractByteBuf, int i3) {
        return PlatformDependent.getInt(abstractByteBuf.array(), idx(abstractByteBuf, i3));
    }

    @Override // io.netty.buffer.AbstractUnsafeSwappedByteBuf
    public long _getLong(AbstractByteBuf abstractByteBuf, int i3) {
        return PlatformDependent.getLong(abstractByteBuf.array(), idx(abstractByteBuf, i3));
    }

    @Override // io.netty.buffer.AbstractUnsafeSwappedByteBuf
    public short _getShort(AbstractByteBuf abstractByteBuf, int i3) {
        return PlatformDependent.getShort(abstractByteBuf.array(), idx(abstractByteBuf, i3));
    }

    @Override // io.netty.buffer.AbstractUnsafeSwappedByteBuf
    public void _setInt(AbstractByteBuf abstractByteBuf, int i3, int i10) {
        PlatformDependent.putInt(abstractByteBuf.array(), idx(abstractByteBuf, i3), i10);
    }

    @Override // io.netty.buffer.AbstractUnsafeSwappedByteBuf
    public void _setLong(AbstractByteBuf abstractByteBuf, int i3, long j) {
        PlatformDependent.putLong(abstractByteBuf.array(), idx(abstractByteBuf, i3), j);
    }

    @Override // io.netty.buffer.AbstractUnsafeSwappedByteBuf
    public void _setShort(AbstractByteBuf abstractByteBuf, int i3, short s10) {
        PlatformDependent.putShort(abstractByteBuf.array(), idx(abstractByteBuf, i3), s10);
    }
}
