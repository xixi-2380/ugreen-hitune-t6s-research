package io.netty.buffer;

import androidx.compose.foundation.text.o;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
final class PoolSubpage<T> implements PoolSubpageMetric {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private final long[] bitmap;
    private int bitmapLength;
    final PoolChunk<T> chunk;
    boolean doNotDestroy;
    int elemSize;
    private int maxNumElems;
    private final int memoryMapIdx;
    PoolSubpage<T> next;
    private int nextAvail;
    private int numAvail;
    private final int pageSize;
    PoolSubpage<T> prev;
    private final int runOffset;

    public PoolSubpage(int i3) {
        this.chunk = null;
        this.memoryMapIdx = -1;
        this.runOffset = -1;
        this.elemSize = -1;
        this.pageSize = i3;
        this.bitmap = null;
    }

    private void addToPool(PoolSubpage<T> poolSubpage) {
        this.prev = poolSubpage;
        PoolSubpage<T> poolSubpage2 = poolSubpage.next;
        this.next = poolSubpage2;
        poolSubpage2.prev = this;
        poolSubpage.next = this;
    }

    private int findNextAvail() {
        long[] jArr = this.bitmap;
        int i3 = this.bitmapLength;
        for (int i10 = 0; i10 < i3; i10++) {
            long j = jArr[i10];
            if ((~j) != 0) {
                return findNextAvail0(i10, j);
            }
        }
        return -1;
    }

    private int findNextAvail0(int i3, long j) {
        int i10 = this.maxNumElems;
        int i11 = i3 << 6;
        for (int i12 = 0; i12 < 64; i12++) {
            if ((1 & j) == 0) {
                int i13 = i11 | i12;
                if (i13 < i10) {
                    return i13;
                }
                return -1;
            }
            j >>>= 1;
        }
        return -1;
    }

    private int getNextAvail() {
        int i3 = this.nextAvail;
        if (i3 < 0) {
            return findNextAvail();
        }
        this.nextAvail = -1;
        return i3;
    }

    private void removeFromPool() {
        PoolSubpage<T> poolSubpage = this.prev;
        poolSubpage.next = this.next;
        this.next.prev = poolSubpage;
        this.next = null;
        this.prev = null;
    }

    private void setNextAvail(int i3) {
        this.nextAvail = i3;
    }

    private long toHandle(int i3) {
        return (((long) i3) << 32) | 4611686018427387904L | ((long) this.memoryMapIdx);
    }

    public long allocate() {
        if (this.elemSize == 0) {
            return toHandle(0);
        }
        if (this.numAvail == 0 || !this.doNotDestroy) {
            return -1L;
        }
        int nextAvail = getNextAvail();
        int i3 = nextAvail >>> 6;
        long[] jArr = this.bitmap;
        jArr[i3] = jArr[i3] | (1 << (nextAvail & 63));
        int i10 = this.numAvail - 1;
        this.numAvail = i10;
        if (i10 == 0) {
            removeFromPool();
        }
        return toHandle(nextAvail);
    }

    public void destroy() {
        PoolChunk<T> poolChunk = this.chunk;
        if (poolChunk != null) {
            poolChunk.destroy();
        }
    }

    @Override // io.netty.buffer.PoolSubpageMetric
    public int elementSize() {
        int i3;
        synchronized (this.chunk.arena) {
            i3 = this.elemSize;
        }
        return i3;
    }

    public boolean free(PoolSubpage<T> poolSubpage, int i3) {
        if (this.elemSize == 0) {
            return true;
        }
        int i10 = i3 >>> 6;
        long[] jArr = this.bitmap;
        jArr[i10] = jArr[i10] ^ (1 << (i3 & 63));
        setNextAvail(i3);
        int i11 = this.numAvail;
        int i12 = i11 + 1;
        this.numAvail = i12;
        if (i11 == 0) {
            addToPool(poolSubpage);
            return true;
        }
        if (i12 != this.maxNumElems || this.prev == this.next) {
            return true;
        }
        this.doNotDestroy = false;
        removeFromPool();
        return false;
    }

    public void init(PoolSubpage<T> poolSubpage, int i3) {
        this.doNotDestroy = true;
        this.elemSize = i3;
        if (i3 != 0) {
            int i10 = this.pageSize / i3;
            this.numAvail = i10;
            this.maxNumElems = i10;
            this.nextAvail = 0;
            int i11 = i10 >>> 6;
            this.bitmapLength = i11;
            if ((i10 & 63) != 0) {
                this.bitmapLength = i11 + 1;
            }
            for (int i12 = 0; i12 < this.bitmapLength; i12++) {
                this.bitmap[i12] = 0;
            }
        }
        addToPool(poolSubpage);
    }

    @Override // io.netty.buffer.PoolSubpageMetric
    public int maxNumElements() {
        int i3;
        synchronized (this.chunk.arena) {
            i3 = this.maxNumElems;
        }
        return i3;
    }

    @Override // io.netty.buffer.PoolSubpageMetric
    public int numAvailable() {
        int i3;
        synchronized (this.chunk.arena) {
            i3 = this.numAvail;
        }
        return i3;
    }

    @Override // io.netty.buffer.PoolSubpageMetric
    public int pageSize() {
        return this.pageSize;
    }

    public String toString() {
        int i3;
        int i10;
        boolean z10;
        int i11;
        synchronized (this.chunk.arena) {
            if (this.doNotDestroy) {
                i3 = this.maxNumElems;
                i10 = this.numAvail;
                z10 = true;
                i11 = this.elemSize;
            } else {
                z10 = false;
                i3 = -1;
                i10 = -1;
                i11 = -1;
            }
        }
        if (!z10) {
            return o.p(new StringBuilder("("), this.memoryMapIdx, ": not in use)");
        }
        return "(" + this.memoryMapIdx + ": " + (i3 - i10) + '/' + i3 + ", offset: " + this.runOffset + ", length: " + this.pageSize + ", elemSize: " + i11 + ')';
    }

    public PoolSubpage(PoolSubpage<T> poolSubpage, PoolChunk<T> poolChunk, int i3, int i10, int i11, int i12) {
        this.chunk = poolChunk;
        this.memoryMapIdx = i3;
        this.runOffset = i10;
        this.pageSize = i11;
        this.bitmap = new long[i11 >>> 10];
        init(poolSubpage, i12);
    }
}
