package io.netty.buffer;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public interface ByteBufAllocator {
    public static final ByteBufAllocator DEFAULT = ByteBufUtil.DEFAULT_ALLOCATOR;

    ByteBuf buffer();

    ByteBuf buffer(int i3);

    ByteBuf buffer(int i3, int i10);

    int calculateNewCapacity(int i3, int i10);

    CompositeByteBuf compositeBuffer();

    CompositeByteBuf compositeBuffer(int i3);

    CompositeByteBuf compositeDirectBuffer();

    CompositeByteBuf compositeDirectBuffer(int i3);

    CompositeByteBuf compositeHeapBuffer();

    CompositeByteBuf compositeHeapBuffer(int i3);

    ByteBuf directBuffer();

    ByteBuf directBuffer(int i3);

    ByteBuf directBuffer(int i3, int i10);

    ByteBuf heapBuffer();

    ByteBuf heapBuffer(int i3);

    ByteBuf heapBuffer(int i3, int i10);

    ByteBuf ioBuffer();

    ByteBuf ioBuffer(int i3);

    ByteBuf ioBuffer(int i3, int i10);

    boolean isDirectBufferPooled();
}
