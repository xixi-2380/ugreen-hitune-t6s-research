package io.netty.buffer;

import io.netty.util.Recycler;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
abstract class PooledByteBuf<T> extends AbstractReferenceCountedByteBuf {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private ByteBufAllocator allocator;
    PoolThreadCache cache;
    protected PoolChunk<T> chunk;
    protected long handle;
    protected int length;
    int maxLength;
    protected T memory;
    protected int offset;
    private final Recycler.Handle<PooledByteBuf<T>> recyclerHandle;
    private ByteBuffer tmpNioBuf;

    /* JADX WARN: Multi-variable type inference failed */
    public PooledByteBuf(Recycler.Handle<? extends PooledByteBuf<T>> handle, int i3) {
        super(i3);
        this.recyclerHandle = handle;
    }

    private void init0(PoolChunk<T> poolChunk, long j, int i3, int i10, int i11, PoolThreadCache poolThreadCache) {
        this.chunk = poolChunk;
        this.memory = poolChunk.memory;
        this.allocator = poolChunk.arena.parent;
        this.cache = poolThreadCache;
        this.handle = j;
        this.offset = i3;
        this.length = i10;
        this.maxLength = i11;
        this.tmpNioBuf = null;
    }

    private void recycle() {
        this.recyclerHandle.recycle(this);
    }

    @Override // io.netty.buffer.ByteBuf
    public final ByteBufAllocator alloc() {
        return this.allocator;
    }

    @Override // io.netty.buffer.ByteBuf
    public final int capacity() {
        return this.length;
    }

    @Override // io.netty.buffer.AbstractReferenceCountedByteBuf
    public final void deallocate() {
        long j = this.handle;
        if (j >= 0) {
            this.handle = -1L;
            this.memory = null;
            this.tmpNioBuf = null;
            PoolChunk<T> poolChunk = this.chunk;
            poolChunk.arena.free(poolChunk, j, this.maxLength, this.cache);
            this.chunk = null;
            recycle();
        }
    }

    public final int idx(int i3) {
        return this.offset + i3;
    }

    public void init(PoolChunk<T> poolChunk, long j, int i3, int i10, int i11, PoolThreadCache poolThreadCache) {
        init0(poolChunk, j, i3, i10, i11, poolThreadCache);
    }

    public void initUnpooled(PoolChunk<T> poolChunk, int i3) {
        init0(poolChunk, 0L, poolChunk.offset, i3, i3, null);
    }

    public final ByteBuffer internalNioBuffer() {
        ByteBuffer byteBuffer = this.tmpNioBuf;
        if (byteBuffer != null) {
            return byteBuffer;
        }
        ByteBuffer byteBufferNewInternalNioBuffer = newInternalNioBuffer(this.memory);
        this.tmpNioBuf = byteBufferNewInternalNioBuffer;
        return byteBufferNewInternalNioBuffer;
    }

    public abstract ByteBuffer newInternalNioBuffer(T t3);

    @Override // io.netty.buffer.ByteBuf
    public final ByteOrder order() {
        return ByteOrder.BIG_ENDIAN;
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public final ByteBuf retainedDuplicate() {
        return PooledDuplicatedByteBuf.newInstance(this, this, readerIndex(), writerIndex());
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public final ByteBuf retainedSlice() {
        int i3 = readerIndex();
        return retainedSlice(i3, writerIndex() - i3);
    }

    public final void reuse(int i3) {
        maxCapacity(i3);
        setRefCnt(1);
        setIndex0(0, 0);
        discardMarks();
    }

    @Override // io.netty.buffer.ByteBuf
    public final ByteBuf unwrap() {
        return null;
    }

    @Override // io.netty.buffer.ByteBuf
    public final ByteBuf capacity(int i3) {
        checkNewCapacity(i3);
        PoolChunk<T> poolChunk = this.chunk;
        if (!poolChunk.unpooled) {
            int i10 = this.length;
            if (i3 > i10) {
                if (i3 <= this.maxLength) {
                    this.length = i3;
                    return this;
                }
            } else if (i3 < i10) {
                int i11 = this.maxLength;
                if (i3 > (i11 >>> 1)) {
                    if (i11 > 512) {
                        this.length = i3;
                        setIndex(Math.min(readerIndex(), i3), Math.min(writerIndex(), i3));
                        return this;
                    }
                    if (i3 > i11 - 16) {
                        this.length = i3;
                        setIndex(Math.min(readerIndex(), i3), Math.min(writerIndex(), i3));
                        return this;
                    }
                }
            }
            poolChunk.arena.reallocate(this, i3, true);
        } else if (i3 != this.length) {
            poolChunk.arena.reallocate(this, i3, true);
        }
        return this;
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public final ByteBuf retainedSlice(int i3, int i10) {
        return PooledSlicedByteBuf.newInstance(this, this, i3, i10);
    }
}
