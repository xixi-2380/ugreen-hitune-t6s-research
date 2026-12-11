package io.netty.buffer;

import D0.c;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
final class PoolChunk<T> implements PoolChunkMetric {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final int INTEGER_SIZE_MINUS_ONE = 31;
    final PoolArena<T> arena;
    private final int chunkSize;
    private final byte[] depthMap;
    private int freeBytes;
    private final int log2ChunkSize;
    private final int maxOrder;
    private final int maxSubpageAllocs;
    final T memory;
    private final byte[] memoryMap;
    PoolChunk<T> next;
    final int offset;
    private final int pageShifts;
    private final int pageSize;
    PoolChunkList<T> parent;
    PoolChunk<T> prev;
    private final int subpageOverflowMask;
    private final PoolSubpage<T>[] subpages;
    final boolean unpooled;
    private final byte unusable;

    public PoolChunk(PoolArena<T> poolArena, T t3, int i3, int i10, int i11, int i12, int i13) {
        this.unpooled = false;
        this.arena = poolArena;
        this.memory = t3;
        this.pageSize = i3;
        this.pageShifts = i11;
        this.maxOrder = i10;
        this.chunkSize = i12;
        this.offset = i13;
        this.unusable = (byte) (i10 + 1);
        this.log2ChunkSize = log2(i12);
        this.subpageOverflowMask = ~(i3 - 1);
        this.freeBytes = i12;
        int i14 = 1 << i10;
        this.maxSubpageAllocs = i14;
        byte[] bArr = new byte[i14 << 1];
        this.memoryMap = bArr;
        this.depthMap = new byte[bArr.length];
        int i15 = 1;
        for (int i16 = 0; i16 <= i10; i16++) {
            int i17 = 1 << i16;
            for (int i18 = 0; i18 < i17; i18++) {
                byte b10 = (byte) i16;
                this.memoryMap[i15] = b10;
                this.depthMap[i15] = b10;
                i15++;
            }
        }
        this.subpages = newSubpageArray(this.maxSubpageAllocs);
    }

    private int allocateNode(int i3) {
        int i10 = 1;
        int i11 = -(1 << i3);
        byte bValue = value(1);
        if (bValue > i3) {
            return -1;
        }
        while (true) {
            if (bValue >= i3 && (i10 & i11) != 0) {
                value(i10);
                setValue(i10, this.unusable);
                updateParentsAlloc(i10);
                return i10;
            }
            i10 <<= 1;
            bValue = value(i10);
            if (bValue > i3) {
                i10 ^= 1;
                bValue = value(i10);
            }
        }
    }

    private long allocateRun(int i3) {
        int iAllocateNode = allocateNode(this.maxOrder - (log2(i3) - this.pageShifts));
        if (iAllocateNode < 0) {
            return iAllocateNode;
        }
        this.freeBytes -= runLength(iAllocateNode);
        return iAllocateNode;
    }

    private long allocateSubpage(int i3) {
        PoolSubpage<T> poolSubpageFindSubpagePoolHead = this.arena.findSubpagePoolHead(i3);
        synchronized (poolSubpageFindSubpagePoolHead) {
            try {
                int iAllocateNode = allocateNode(this.maxOrder);
                if (iAllocateNode < 0) {
                    return iAllocateNode;
                }
                PoolSubpage<T>[] poolSubpageArr = this.subpages;
                int i10 = this.pageSize;
                this.freeBytes -= i10;
                int iSubpageIdx = subpageIdx(iAllocateNode);
                PoolSubpage<T> poolSubpage = poolSubpageArr[iSubpageIdx];
                if (poolSubpage == null) {
                    poolSubpage = new PoolSubpage<>(poolSubpageFindSubpagePoolHead, this, iAllocateNode, runOffset(iAllocateNode), i10, i3);
                    poolSubpageArr[iSubpageIdx] = poolSubpage;
                } else {
                    poolSubpage.init(poolSubpageFindSubpagePoolHead, i3);
                }
                return poolSubpage.allocate();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private static int bitmapIdx(long j) {
        return (int) (j >>> 32);
    }

    private byte depth(int i3) {
        return this.depthMap[i3];
    }

    private static int log2(int i3) {
        return 31 - Integer.numberOfLeadingZeros(i3);
    }

    private static int memoryMapIdx(long j) {
        return (int) j;
    }

    private PoolSubpage<T>[] newSubpageArray(int i3) {
        return new PoolSubpage[i3];
    }

    private int runLength(int i3) {
        return 1 << (this.log2ChunkSize - depth(i3));
    }

    private int runOffset(int i3) {
        return ((1 << depth(i3)) ^ i3) * runLength(i3);
    }

    private void setValue(int i3, byte b10) {
        this.memoryMap[i3] = b10;
    }

    private int subpageIdx(int i3) {
        return i3 ^ this.maxSubpageAllocs;
    }

    private void updateParentsAlloc(int i3) {
        while (i3 > 1) {
            int i10 = i3 >>> 1;
            byte bValue = value(i3);
            byte bValue2 = value(i3 ^ 1);
            if (bValue >= bValue2) {
                bValue = bValue2;
            }
            setValue(i10, bValue);
            i3 = i10;
        }
    }

    private void updateParentsFree(int i3) {
        int iDepth = depth(i3) + 1;
        while (i3 > 1) {
            int i10 = i3 >>> 1;
            byte bValue = value(i3);
            byte bValue2 = value(i3 ^ 1);
            int i11 = iDepth - 1;
            if (bValue == i11 && bValue2 == i11) {
                setValue(i10, (byte) (iDepth - 2));
            } else {
                if (bValue >= bValue2) {
                    bValue = bValue2;
                }
                setValue(i10, bValue);
            }
            i3 = i10;
            iDepth = i11;
        }
    }

    private byte value(int i3) {
        return this.memoryMap[i3];
    }

    public long allocate(int i3) {
        return (this.subpageOverflowMask & i3) != 0 ? allocateRun(i3) : allocateSubpage(i3);
    }

    @Override // io.netty.buffer.PoolChunkMetric
    public int chunkSize() {
        return this.chunkSize;
    }

    public void destroy() {
        this.arena.destroyChunk(this);
    }

    public void free(long j) {
        int iMemoryMapIdx = memoryMapIdx(j);
        int iBitmapIdx = bitmapIdx(j);
        if (iBitmapIdx != 0) {
            PoolSubpage<T> poolSubpage = this.subpages[subpageIdx(iMemoryMapIdx)];
            PoolSubpage<T> poolSubpageFindSubpagePoolHead = this.arena.findSubpagePoolHead(poolSubpage.elemSize);
            synchronized (poolSubpageFindSubpagePoolHead) {
                try {
                    if (poolSubpage.free(poolSubpageFindSubpagePoolHead, iBitmapIdx & 1073741823)) {
                        return;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        this.freeBytes += runLength(iMemoryMapIdx);
        setValue(iMemoryMapIdx, depth(iMemoryMapIdx));
        updateParentsFree(iMemoryMapIdx);
    }

    @Override // io.netty.buffer.PoolChunkMetric
    public int freeBytes() {
        int i3;
        synchronized (this.arena) {
            i3 = this.freeBytes;
        }
        return i3;
    }

    public void initBuf(PooledByteBuf<T> pooledByteBuf, long j, int i3) {
        int iMemoryMapIdx = memoryMapIdx(j);
        int iBitmapIdx = bitmapIdx(j);
        if (iBitmapIdx != 0) {
            initBufWithSubpage(pooledByteBuf, j, iBitmapIdx, i3);
        } else {
            value(iMemoryMapIdx);
            pooledByteBuf.init(this, j, runOffset(iMemoryMapIdx) + this.offset, i3, runLength(iMemoryMapIdx), this.arena.parent.threadCache());
        }
    }

    public void initBufWithSubpage(PooledByteBuf<T> pooledByteBuf, long j, int i3) {
        initBufWithSubpage(pooledByteBuf, j, bitmapIdx(j), i3);
    }

    public String toString() {
        int i3;
        synchronized (this.arena) {
            i3 = this.freeBytes;
        }
        StringBuilder sb2 = new StringBuilder("Chunk(");
        sb2.append(Integer.toHexString(System.identityHashCode(this)));
        sb2.append(": ");
        sb2.append(usage(i3));
        sb2.append("%, ");
        sb2.append(this.chunkSize - i3);
        sb2.append('/');
        return c.m(sb2, this.chunkSize, ')');
    }

    @Override // io.netty.buffer.PoolChunkMetric
    public int usage() {
        int i3;
        synchronized (this.arena) {
            i3 = this.freeBytes;
        }
        return usage(i3);
    }

    private void initBufWithSubpage(PooledByteBuf<T> pooledByteBuf, long j, int i3, int i10) {
        int iMemoryMapIdx = memoryMapIdx(j);
        PoolSubpage<T> poolSubpage = this.subpages[subpageIdx(iMemoryMapIdx)];
        int iRunOffset = runOffset(iMemoryMapIdx);
        int i11 = poolSubpage.elemSize;
        pooledByteBuf.init(this, j, ((i3 & 1073741823) * i11) + iRunOffset + this.offset, i10, i11, this.arena.parent.threadCache());
    }

    private int usage(int i3) {
        if (i3 == 0) {
            return 100;
        }
        int i10 = (int) ((((long) i3) * 100) / ((long) this.chunkSize));
        if (i10 == 0) {
            return 99;
        }
        return 100 - i10;
    }

    public PoolChunk(PoolArena<T> poolArena, T t3, int i3, int i10) {
        this.unpooled = true;
        this.arena = poolArena;
        this.memory = t3;
        this.offset = i10;
        this.memoryMap = null;
        this.depthMap = null;
        this.subpages = null;
        this.subpageOverflowMask = 0;
        this.pageSize = 0;
        this.pageShifts = 0;
        this.maxOrder = 0;
        this.unusable = (byte) 1;
        this.chunkSize = i3;
        this.log2ChunkSize = log2(i3);
        this.maxSubpageAllocs = 0;
    }
}
