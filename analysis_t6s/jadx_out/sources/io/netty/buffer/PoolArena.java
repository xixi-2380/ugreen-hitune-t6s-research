package io.netty.buffer;

import androidx.appcompat.widget.d1;
import io.netty.util.internal.LongCounter;
import io.netty.util.internal.PlatformDependent;
import io.netty.util.internal.StringUtil;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import p167n.B;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
abstract class PoolArena<T> implements PoolArenaMetric {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    static final boolean HAS_UNSAFE = PlatformDependent.hasUnsafe();
    static final int numTinySubpagePools = 32;
    private long allocationsNormal;
    private final List<PoolChunkListMetric> chunkListMetrics;
    final int chunkSize;
    private long deallocationsNormal;
    private long deallocationsSmall;
    private long deallocationsTiny;
    final int directMemoryCacheAlignment;
    final int directMemoryCacheAlignmentMask;
    private final int maxOrder;
    final int numSmallSubpagePools;
    final int pageShifts;
    final int pageSize;
    final PooledByteBufAllocator parent;
    private final PoolChunkList<T> q000;
    private final PoolChunkList<T> q025;
    private final PoolChunkList<T> q050;
    private final PoolChunkList<T> q075;
    private final PoolChunkList<T> q100;
    private final PoolChunkList<T> qInit;
    private final PoolSubpage<T>[] smallSubpagePools;
    final int subpageOverflowMask;
    private final LongCounter allocationsTiny = PlatformDependent.newLongCounter();
    private final LongCounter allocationsSmall = PlatformDependent.newLongCounter();
    private final LongCounter allocationsHuge = PlatformDependent.newLongCounter();
    private final LongCounter activeBytesHuge = PlatformDependent.newLongCounter();
    private final LongCounter deallocationsHuge = PlatformDependent.newLongCounter();
    final AtomicInteger numThreadCaches = new AtomicInteger();
    private final PoolSubpage<T>[] tinySubpagePools = newSubpagePoolArray(32);

    /* JADX INFO: renamed from: io.netty.buffer.PoolArena$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$io$netty$buffer$PoolArena$SizeClass;

        static {
            int[] iArr = new int[SizeClass.values().length];
            $SwitchMap$io$netty$buffer$PoolArena$SizeClass = iArr;
            try {
                iArr[SizeClass.Normal.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$io$netty$buffer$PoolArena$SizeClass[SizeClass.Small.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$io$netty$buffer$PoolArena$SizeClass[SizeClass.Tiny.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static final class DirectArena extends PoolArena<ByteBuffer> {
        public DirectArena(PooledByteBufAllocator pooledByteBufAllocator, int i3, int i10, int i11, int i12, int i13) {
            super(pooledByteBufAllocator, i3, i10, i11, i12, i13);
        }

        private static ByteBuffer allocateDirect(int i3) {
            return PlatformDependent.useDirectBufferNoCleaner() ? PlatformDependent.allocateDirectNoCleaner(i3) : ByteBuffer.allocateDirect(i3);
        }

        private int offsetCacheLine(ByteBuffer byteBuffer) {
            if (PoolArena.HAS_UNSAFE) {
                return (int) (PlatformDependent.directBufferAddress(byteBuffer) & ((long) this.directMemoryCacheAlignmentMask));
            }
            return 0;
        }

        @Override // io.netty.buffer.PoolArena
        public void destroyChunk(PoolChunk<ByteBuffer> poolChunk) {
            if (PlatformDependent.useDirectBufferNoCleaner()) {
                PlatformDependent.freeDirectNoCleaner(poolChunk.memory);
            } else {
                PlatformDependent.freeDirectBuffer(poolChunk.memory);
            }
        }

        @Override // io.netty.buffer.PoolArena
        public boolean isDirect() {
            return true;
        }

        @Override // io.netty.buffer.PoolArena
        public PooledByteBuf<ByteBuffer> newByteBuf(int i3) {
            return PoolArena.HAS_UNSAFE ? PooledUnsafeDirectByteBuf.newInstance(i3) : PooledDirectByteBuf.newInstance(i3);
        }

        @Override // io.netty.buffer.PoolArena
        public PoolChunk<ByteBuffer> newChunk(int i3, int i10, int i11, int i12) {
            int i13 = this.directMemoryCacheAlignment;
            if (i13 == 0) {
                return new PoolChunk<>(this, allocateDirect(i12), i3, i10, i11, i12, 0);
            }
            ByteBuffer byteBufferAllocateDirect = allocateDirect(i13 + i12);
            return new PoolChunk<>(this, byteBufferAllocateDirect, i3, i10, i11, i12, offsetCacheLine(byteBufferAllocateDirect));
        }

        @Override // io.netty.buffer.PoolArena
        public PoolChunk<ByteBuffer> newUnpooledChunk(int i3) {
            int i10 = this.directMemoryCacheAlignment;
            if (i10 == 0) {
                return new PoolChunk<>(this, allocateDirect(i3), i3, 0);
            }
            ByteBuffer byteBufferAllocateDirect = allocateDirect(i10 + i3);
            return new PoolChunk<>(this, byteBufferAllocateDirect, i3, offsetCacheLine(byteBufferAllocateDirect));
        }

        @Override // io.netty.buffer.PoolArena
        public void memoryCopy(ByteBuffer byteBuffer, int i3, ByteBuffer byteBuffer2, int i10, int i11) {
            if (i11 == 0) {
                return;
            }
            if (PoolArena.HAS_UNSAFE) {
                PlatformDependent.copyMemory(PlatformDependent.directBufferAddress(byteBuffer) + ((long) i3), PlatformDependent.directBufferAddress(byteBuffer2) + ((long) i10), i11);
                return;
            }
            ByteBuffer byteBufferDuplicate = byteBuffer.duplicate();
            ByteBuffer byteBufferDuplicate2 = byteBuffer2.duplicate();
            byteBufferDuplicate.position(i3).limit(i3 + i11);
            byteBufferDuplicate2.position(i10);
            byteBufferDuplicate2.put(byteBufferDuplicate);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static final class HeapArena extends PoolArena<byte[]> {
        public HeapArena(PooledByteBufAllocator pooledByteBufAllocator, int i3, int i10, int i11, int i12, int i13) {
            super(pooledByteBufAllocator, i3, i10, i11, i12, i13);
        }

        private static byte[] newByteArray(int i3) {
            return PlatformDependent.allocateUninitializedArray(i3);
        }

        @Override // io.netty.buffer.PoolArena
        public boolean isDirect() {
            return false;
        }

        @Override // io.netty.buffer.PoolArena
        public PooledByteBuf<byte[]> newByteBuf(int i3) {
            return PoolArena.HAS_UNSAFE ? PooledUnsafeHeapByteBuf.newUnsafeInstance(i3) : PooledHeapByteBuf.newInstance(i3);
        }

        @Override // io.netty.buffer.PoolArena
        public PoolChunk<byte[]> newChunk(int i3, int i10, int i11, int i12) {
            return new PoolChunk<>(this, newByteArray(i12), i3, i10, i11, i12, 0);
        }

        @Override // io.netty.buffer.PoolArena
        public PoolChunk<byte[]> newUnpooledChunk(int i3) {
            return new PoolChunk<>(this, newByteArray(i3), i3, 0);
        }

        @Override // io.netty.buffer.PoolArena
        public void memoryCopy(byte[] bArr, int i3, byte[] bArr2, int i10, int i11) {
            if (i11 == 0) {
                return;
            }
            System.arraycopy(bArr, i3, bArr2, i10, i11);
        }

        @Override // io.netty.buffer.PoolArena
        public void destroyChunk(PoolChunk<byte[]> poolChunk) {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public enum SizeClass {
        Tiny,
        Small,
        Normal
    }

    public PoolArena(PooledByteBufAllocator pooledByteBufAllocator, int i3, int i10, int i11, int i12, int i13) {
        this.parent = pooledByteBufAllocator;
        this.pageSize = i3;
        this.maxOrder = i10;
        this.pageShifts = i11;
        this.chunkSize = i12;
        this.directMemoryCacheAlignment = i13;
        this.directMemoryCacheAlignmentMask = i13 - 1;
        this.subpageOverflowMask = ~(i3 - 1);
        int i14 = 0;
        int i15 = 0;
        while (true) {
            PoolSubpage<T>[] poolSubpageArr = this.tinySubpagePools;
            if (i15 >= poolSubpageArr.length) {
                break;
            }
            poolSubpageArr[i15] = newSubpagePoolHead(i3);
            i15++;
        }
        int i16 = i11 - 9;
        this.numSmallSubpagePools = i16;
        this.smallSubpagePools = newSubpagePoolArray(i16);
        while (true) {
            PoolSubpage<T>[] poolSubpageArr2 = this.smallSubpagePools;
            if (i14 >= poolSubpageArr2.length) {
                PoolChunkList<T> poolChunkList = new PoolChunkList<>(this, null, 100, Integer.MAX_VALUE, i12);
                this.q100 = poolChunkList;
                PoolChunkList<T> poolChunkList2 = new PoolChunkList<>(this, poolChunkList, 75, 100, i12);
                this.q075 = poolChunkList2;
                PoolChunkList<T> poolChunkList3 = new PoolChunkList<>(this, poolChunkList2, 50, 100, i12);
                this.q050 = poolChunkList3;
                PoolChunkList<T> poolChunkList4 = new PoolChunkList<>(this, poolChunkList3, 25, 75, i12);
                this.q025 = poolChunkList4;
                PoolChunkList<T> poolChunkList5 = new PoolChunkList<>(this, poolChunkList4, 1, 50, i12);
                this.q000 = poolChunkList5;
                PoolChunkList<T> poolChunkList6 = new PoolChunkList<>(this, poolChunkList5, Integer.MIN_VALUE, 25, i12);
                this.qInit = poolChunkList6;
                poolChunkList.prevList(poolChunkList2);
                poolChunkList2.prevList(poolChunkList3);
                poolChunkList3.prevList(poolChunkList4);
                poolChunkList4.prevList(poolChunkList5);
                poolChunkList5.prevList(null);
                poolChunkList6.prevList(poolChunkList6);
                ArrayList arrayList = new ArrayList(6);
                arrayList.add(poolChunkList6);
                arrayList.add(poolChunkList5);
                arrayList.add(poolChunkList4);
                arrayList.add(poolChunkList3);
                arrayList.add(poolChunkList2);
                arrayList.add(poolChunkList);
                this.chunkListMetrics = Collections.unmodifiableList(arrayList);
                return;
            }
            poolSubpageArr2[i14] = newSubpagePoolHead(i3);
            i14++;
        }
    }

    private void allocateHuge(PooledByteBuf<T> pooledByteBuf, int i3) {
        PoolChunk<T> poolChunkNewUnpooledChunk = newUnpooledChunk(i3);
        this.activeBytesHuge.add(poolChunkNewUnpooledChunk.chunkSize());
        pooledByteBuf.initUnpooled(poolChunkNewUnpooledChunk, i3);
        this.allocationsHuge.increment();
    }

    private void allocateNormal(PooledByteBuf<T> pooledByteBuf, int i3, int i10) {
        if (this.q050.allocate(pooledByteBuf, i3, i10) || this.q025.allocate(pooledByteBuf, i3, i10) || this.q000.allocate(pooledByteBuf, i3, i10) || this.qInit.allocate(pooledByteBuf, i3, i10) || this.q075.allocate(pooledByteBuf, i3, i10)) {
            return;
        }
        PoolChunk<T> poolChunkNewChunk = newChunk(this.pageSize, this.maxOrder, this.pageShifts, this.chunkSize);
        poolChunkNewChunk.initBuf(pooledByteBuf, poolChunkNewChunk.allocate(i10), i3);
        this.qInit.add(poolChunkNewChunk);
    }

    private static void appendPoolSubPages(StringBuilder sb2, PoolSubpage<?>[] poolSubpageArr) {
        for (int i3 = 0; i3 < poolSubpageArr.length; i3++) {
            PoolSubpage<?> poolSubpage = poolSubpageArr[i3];
            if (poolSubpage.next != poolSubpage) {
                sb2.append(StringUtil.NEWLINE);
                sb2.append(i3);
                sb2.append(": ");
                PoolSubpage poolSubpage2 = poolSubpage.next;
                do {
                    sb2.append(poolSubpage2);
                    poolSubpage2 = poolSubpage2.next;
                } while (poolSubpage2 != poolSubpage);
            }
        }
    }

    private void destroyPoolChunkLists(PoolChunkList<T>... poolChunkListArr) {
        for (PoolChunkList<T> poolChunkList : poolChunkListArr) {
            poolChunkList.destroy(this);
        }
    }

    private static void destroyPoolSubPages(PoolSubpage<?>[] poolSubpageArr) {
        for (PoolSubpage<?> poolSubpage : poolSubpageArr) {
            poolSubpage.destroy();
        }
    }

    private void incTinySmallAllocation(boolean z10) {
        if (z10) {
            this.allocationsTiny.increment();
        } else {
            this.allocationsSmall.increment();
        }
    }

    public static boolean isTiny(int i3) {
        return (i3 & (-512)) == 0;
    }

    private PoolSubpage<T>[] newSubpagePoolArray(int i3) {
        return new PoolSubpage[i3];
    }

    private PoolSubpage<T> newSubpagePoolHead(int i3) {
        PoolSubpage<T> poolSubpage = new PoolSubpage<>(i3);
        poolSubpage.prev = poolSubpage;
        poolSubpage.next = poolSubpage;
        return poolSubpage;
    }

    private SizeClass sizeClass(int i3) {
        if (isTinyOrSmall(i3)) {
            return isTiny(i3) ? SizeClass.Tiny : SizeClass.Small;
        }
        return SizeClass.Normal;
    }

    public static int smallIdx(int i3) {
        int i10 = i3 >>> 10;
        int i11 = 0;
        while (i10 != 0) {
            i10 >>>= 1;
            i11++;
        }
        return i11;
    }

    private static List<PoolSubpageMetric> subPageMetricList(PoolSubpage<?>[] poolSubpageArr) {
        ArrayList arrayList = new ArrayList();
        for (PoolSubpage<?> poolSubpage : poolSubpageArr) {
            PoolSubpage poolSubpage2 = poolSubpage.next;
            if (poolSubpage2 != poolSubpage) {
                do {
                    arrayList.add(poolSubpage2);
                    poolSubpage2 = poolSubpage2.next;
                } while (poolSubpage2 != poolSubpage);
            }
        }
        return arrayList;
    }

    public static int tinyIdx(int i3) {
        return i3 >>> 4;
    }

    public int alignCapacity(int i3) {
        int i10 = this.directMemoryCacheAlignmentMask & i3;
        return i10 == 0 ? i3 : (i3 + this.directMemoryCacheAlignment) - i10;
    }

    public PooledByteBuf<T> allocate(PoolThreadCache poolThreadCache, int i3, int i10) {
        PooledByteBuf<T> pooledByteBufNewByteBuf = newByteBuf(i10);
        allocate(poolThreadCache, pooledByteBufNewByteBuf, i3);
        return pooledByteBufNewByteBuf;
    }

    @Override // io.netty.buffer.PoolArenaMetric
    public List<PoolChunkListMetric> chunkLists() {
        return this.chunkListMetrics;
    }

    public abstract void destroyChunk(PoolChunk<T> poolChunk);

    public final void finalize() throws Throwable {
        try {
            super.finalize();
            destroyPoolSubPages(this.smallSubpagePools);
            destroyPoolSubPages(this.tinySubpagePools);
            destroyPoolChunkLists(this.qInit, this.q000, this.q025, this.q050, this.q075, this.q100);
        } catch (Throwable th) {
            destroyPoolSubPages(this.smallSubpagePools);
            destroyPoolSubPages(this.tinySubpagePools);
            destroyPoolChunkLists(this.qInit, this.q000, this.q025, this.q050, this.q075, this.q100);
            throw th;
        }
    }

    public PoolSubpage<T> findSubpagePoolHead(int i3) {
        PoolSubpage<T>[] poolSubpageArr;
        int i10;
        if (isTiny(i3)) {
            i10 = i3 >>> 4;
            poolSubpageArr = this.tinySubpagePools;
        } else {
            int i11 = i3 >>> 10;
            int i12 = 0;
            while (i11 != 0) {
                i11 >>>= 1;
                i12++;
            }
            int i13 = i12;
            poolSubpageArr = this.smallSubpagePools;
            i10 = i13;
        }
        return poolSubpageArr[i10];
    }

    public void free(PoolChunk<T> poolChunk, long j, int i3, PoolThreadCache poolThreadCache) {
        if (poolChunk.unpooled) {
            int iChunkSize = poolChunk.chunkSize();
            destroyChunk(poolChunk);
            this.activeBytesHuge.add(-iChunkSize);
            this.deallocationsHuge.increment();
            return;
        }
        SizeClass sizeClass = sizeClass(i3);
        if (poolThreadCache == null || !poolThreadCache.add(this, poolChunk, j, i3, sizeClass)) {
            freeChunk(poolChunk, j, sizeClass);
        }
    }

    public void freeChunk(PoolChunk<T> poolChunk, long j, SizeClass sizeClass) {
        boolean zFree;
        synchronized (this) {
            try {
                int i3 = AnonymousClass1.$SwitchMap$io$netty$buffer$PoolArena$SizeClass[sizeClass.ordinal()];
                if (i3 == 1) {
                    this.deallocationsNormal++;
                } else if (i3 == 2) {
                    this.deallocationsSmall++;
                } else {
                    if (i3 != 3) {
                        throw new Error();
                    }
                    this.deallocationsTiny++;
                }
                zFree = poolChunk.parent.free(poolChunk, j);
            } catch (Throwable th) {
                throw th;
            }
        }
        if (zFree) {
            return;
        }
        destroyChunk(poolChunk);
    }

    public abstract boolean isDirect();

    public boolean isTinyOrSmall(int i3) {
        return (i3 & this.subpageOverflowMask) == 0;
    }

    public abstract void memoryCopy(T t3, int i3, T t8, int i10, int i11);

    public abstract PooledByteBuf<T> newByteBuf(int i3);

    public abstract PoolChunk<T> newChunk(int i3, int i10, int i11, int i12);

    public abstract PoolChunk<T> newUnpooledChunk(int i3);

    public int normalizeCapacity(int i3) {
        if (i3 < 0) {
            throw new IllegalArgumentException(d1.m(i3, "capacity: ", " (expected: 0+)"));
        }
        if (i3 >= this.chunkSize) {
            if (this.directMemoryCacheAlignment != 0) {
                return alignCapacity(i3);
            }
        } else {
            if (!isTiny(i3)) {
                int i10 = i3 - 1;
                int i11 = i10 | (i10 >>> 1);
                int i12 = i11 | (i11 >>> 2);
                int i13 = i12 | (i12 >>> 4);
                int i14 = i13 | (i13 >>> 8);
                int i15 = (i14 | (i14 >>> 16)) + 1;
                return i15 < 0 ? i15 >>> 1 : i15;
            }
            if (this.directMemoryCacheAlignment > 0) {
                return alignCapacity(i3);
            }
            if ((i3 & 15) != 0) {
                return (i3 & (-16)) + 16;
            }
        }
        return i3;
    }

    @Override // io.netty.buffer.PoolArenaMetric
    public long numActiveAllocations() {
        long j;
        long jValue = (this.allocationsHuge.value() + (this.allocationsSmall.value() + this.allocationsTiny.value())) - this.deallocationsHuge.value();
        synchronized (this) {
            j = (this.allocationsNormal - ((this.deallocationsTiny + this.deallocationsSmall) + this.deallocationsNormal)) + jValue;
        }
        return Math.max(j, 0L);
    }

    @Override // io.netty.buffer.PoolArenaMetric
    public long numActiveBytes() {
        long jValue = this.activeBytesHuge.value();
        synchronized (this) {
            for (int i3 = 0; i3 < this.chunkListMetrics.size(); i3++) {
                try {
                    Iterator<PoolChunkMetric> it = this.chunkListMetrics.get(i3).iterator();
                    while (it.hasNext()) {
                        jValue += (long) it.next().chunkSize();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return Math.max(0L, jValue);
    }

    @Override // io.netty.buffer.PoolArenaMetric
    public long numActiveHugeAllocations() {
        return Math.max(numHugeAllocations() - numHugeDeallocations(), 0L);
    }

    @Override // io.netty.buffer.PoolArenaMetric
    public long numActiveNormalAllocations() {
        long j;
        synchronized (this) {
            j = this.allocationsNormal - this.deallocationsNormal;
        }
        return Math.max(j, 0L);
    }

    @Override // io.netty.buffer.PoolArenaMetric
    public long numActiveSmallAllocations() {
        return Math.max(numSmallAllocations() - numSmallDeallocations(), 0L);
    }

    @Override // io.netty.buffer.PoolArenaMetric
    public long numActiveTinyAllocations() {
        return Math.max(numTinyAllocations() - numTinyDeallocations(), 0L);
    }

    @Override // io.netty.buffer.PoolArenaMetric
    public long numAllocations() {
        long j;
        synchronized (this) {
            j = this.allocationsNormal;
        }
        return this.allocationsHuge.value() + this.allocationsSmall.value() + this.allocationsTiny.value() + j;
    }

    @Override // io.netty.buffer.PoolArenaMetric
    public int numChunkLists() {
        return this.chunkListMetrics.size();
    }

    @Override // io.netty.buffer.PoolArenaMetric
    public long numDeallocations() {
        long j;
        synchronized (this) {
            j = this.deallocationsTiny + this.deallocationsSmall + this.deallocationsNormal;
        }
        return this.deallocationsHuge.value() + j;
    }

    @Override // io.netty.buffer.PoolArenaMetric
    public long numHugeAllocations() {
        return this.allocationsHuge.value();
    }

    @Override // io.netty.buffer.PoolArenaMetric
    public long numHugeDeallocations() {
        return this.deallocationsHuge.value();
    }

    @Override // io.netty.buffer.PoolArenaMetric
    public synchronized long numNormalAllocations() {
        return this.allocationsNormal;
    }

    @Override // io.netty.buffer.PoolArenaMetric
    public synchronized long numNormalDeallocations() {
        return this.deallocationsNormal;
    }

    @Override // io.netty.buffer.PoolArenaMetric
    public long numSmallAllocations() {
        return this.allocationsSmall.value();
    }

    @Override // io.netty.buffer.PoolArenaMetric
    public synchronized long numSmallDeallocations() {
        return this.deallocationsSmall;
    }

    @Override // io.netty.buffer.PoolArenaMetric
    public int numSmallSubpages() {
        return this.smallSubpagePools.length;
    }

    @Override // io.netty.buffer.PoolArenaMetric
    public int numThreadCaches() {
        return this.numThreadCaches.get();
    }

    @Override // io.netty.buffer.PoolArenaMetric
    public long numTinyAllocations() {
        return this.allocationsTiny.value();
    }

    @Override // io.netty.buffer.PoolArenaMetric
    public synchronized long numTinyDeallocations() {
        return this.deallocationsTiny;
    }

    @Override // io.netty.buffer.PoolArenaMetric
    public int numTinySubpages() {
        return this.tinySubpagePools.length;
    }

    public void reallocate(PooledByteBuf<T> pooledByteBuf, int i3, boolean z10) {
        if (i3 < 0 || i3 > pooledByteBuf.maxCapacity()) {
            throw new IllegalArgumentException(B.b(i3, "newCapacity: "));
        }
        int i10 = pooledByteBuf.length;
        if (i10 == i3) {
            return;
        }
        PoolChunk<T> poolChunk = pooledByteBuf.chunk;
        long j = pooledByteBuf.handle;
        T t3 = pooledByteBuf.memory;
        int i11 = pooledByteBuf.offset;
        int i12 = pooledByteBuf.maxLength;
        int i13 = pooledByteBuf.readerIndex();
        int iWriterIndex = pooledByteBuf.writerIndex();
        allocate(this.parent.threadCache(), pooledByteBuf, i3);
        if (i3 > i10) {
            memoryCopy(t3, i11, pooledByteBuf.memory, pooledByteBuf.offset, i10);
        } else if (i3 < i10) {
            if (i13 < i3) {
                if (iWriterIndex > i3) {
                    iWriterIndex = i3;
                }
                memoryCopy(t3, i11 + i13, pooledByteBuf.memory, pooledByteBuf.offset + i13, iWriterIndex - i13);
            } else {
                i13 = i3;
                iWriterIndex = i13;
            }
        }
        pooledByteBuf.setIndex(i13, iWriterIndex);
        if (z10) {
            free(poolChunk, j, i12, pooledByteBuf.cache);
        }
    }

    @Override // io.netty.buffer.PoolArenaMetric
    public List<PoolSubpageMetric> smallSubpages() {
        return subPageMetricList(this.smallSubpagePools);
    }

    @Override // io.netty.buffer.PoolArenaMetric
    public List<PoolSubpageMetric> tinySubpages() {
        return subPageMetricList(this.tinySubpagePools);
    }

    public synchronized String toString() {
        StringBuilder sb2;
        sb2 = new StringBuilder();
        sb2.append("Chunk(s) at 0~25%:");
        String str = StringUtil.NEWLINE;
        sb2.append(str);
        sb2.append(this.qInit);
        sb2.append(str);
        sb2.append("Chunk(s) at 0~50%:");
        sb2.append(str);
        sb2.append(this.q000);
        sb2.append(str);
        sb2.append("Chunk(s) at 25~75%:");
        sb2.append(str);
        sb2.append(this.q025);
        sb2.append(str);
        sb2.append("Chunk(s) at 50~100%:");
        sb2.append(str);
        sb2.append(this.q050);
        sb2.append(str);
        sb2.append("Chunk(s) at 75~100%:");
        sb2.append(str);
        sb2.append(this.q075);
        sb2.append(str);
        sb2.append("Chunk(s) at 100%:");
        sb2.append(str);
        sb2.append(this.q100);
        sb2.append(str);
        sb2.append("tiny subpages:");
        appendPoolSubPages(sb2, this.tinySubpagePools);
        sb2.append(str);
        sb2.append("small subpages:");
        appendPoolSubPages(sb2, this.smallSubpagePools);
        sb2.append(str);
        return sb2.toString();
    }

    private void allocate(PoolThreadCache poolThreadCache, PooledByteBuf<T> pooledByteBuf, int i3) {
        int iSmallIdx;
        PoolSubpage<T>[] poolSubpageArr;
        int iNormalizeCapacity = normalizeCapacity(i3);
        if (isTinyOrSmall(iNormalizeCapacity)) {
            boolean zIsTiny = isTiny(iNormalizeCapacity);
            if (zIsTiny) {
                if (poolThreadCache.allocateTiny(this, pooledByteBuf, i3, iNormalizeCapacity)) {
                    return;
                }
                iSmallIdx = tinyIdx(iNormalizeCapacity);
                poolSubpageArr = this.tinySubpagePools;
            } else {
                if (poolThreadCache.allocateSmall(this, pooledByteBuf, i3, iNormalizeCapacity)) {
                    return;
                }
                iSmallIdx = smallIdx(iNormalizeCapacity);
                poolSubpageArr = this.smallSubpagePools;
            }
            PoolSubpage<T> poolSubpage = poolSubpageArr[iSmallIdx];
            synchronized (poolSubpage) {
                try {
                    PoolSubpage<T> poolSubpage2 = poolSubpage.next;
                    if (poolSubpage2 != poolSubpage) {
                        poolSubpage2.chunk.initBufWithSubpage(pooledByteBuf, poolSubpage2.allocate(), i3);
                        incTinySmallAllocation(zIsTiny);
                        return;
                    } else {
                        synchronized (this) {
                            allocateNormal(pooledByteBuf, i3, iNormalizeCapacity);
                        }
                        incTinySmallAllocation(zIsTiny);
                        return;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        if (iNormalizeCapacity <= this.chunkSize) {
            if (poolThreadCache.allocateNormal(this, pooledByteBuf, i3, iNormalizeCapacity)) {
                return;
            }
            synchronized (this) {
                allocateNormal(pooledByteBuf, i3, iNormalizeCapacity);
                this.allocationsNormal++;
            }
            return;
        }
        allocateHuge(pooledByteBuf, i3);
    }
}
