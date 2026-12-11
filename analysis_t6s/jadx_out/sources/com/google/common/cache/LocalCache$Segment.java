package com.google.common.cache;

import com.google.common.util.concurrent.ExecutionError;
import com.google.common.util.concurrent.UncheckedExecutionException;
import com.google.j2objc.annotations.Weak;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.locks.ReentrantLock;
import java.util.logging.Level;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
class LocalCache$Segment<K, V> extends ReentrantLock {
    final Queue<S> accessQueue;
    volatile int count;
    final ReferenceQueue<K> keyReferenceQueue;

    @Weak
    final M map;
    final long maxSegmentWeight;
    int modCount;
    final AtomicInteger readCount = new AtomicInteger();
    final Queue<S> recencyQueue;
    final InterfaceC1163b statsCounter;
    volatile AtomicReferenceArray<S> table;
    int threshold;
    long totalWeight;
    final ReferenceQueue<V> valueReferenceQueue;
    final Queue<S> writeQueue;

    public LocalCache$Segment(M m2, int i3, long j, InterfaceC1163b interfaceC1163b) {
        this.map = m2;
        this.maxSegmentWeight = j;
        interfaceC1163b.getClass();
        this.statsCounter = interfaceC1163b;
        initTable(newEntryArray(i3));
        LocalCache$Strength localCache$Strength = m2.f21561g;
        LocalCache$Strength localCache$Strength2 = LocalCache$Strength.STRONG;
        this.keyReferenceQueue = localCache$Strength != localCache$Strength2 ? new ReferenceQueue<>() : null;
        this.valueReferenceQueue = m2.f21562h != localCache$Strength2 ? new ReferenceQueue<>() : null;
        this.recencyQueue = (m2.b() || m2.a()) ? new ConcurrentLinkedQueue<>() : M.x;
        this.writeQueue = m2.c() ? new r(1) : M.x;
        this.accessQueue = (m2.b() || m2.a()) ? new r(0) : M.x;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void lambda$loadAsync$0(Object obj, int i3, C1181u c1181u, com.google.common.util.concurrent.N n6) {
        try {
            getAndRecordStats(obj, i3, c1181u, n6);
        } catch (Throwable th) {
            M.f21555v.log(Level.WARNING, "Exception thrown during refresh", th);
            c1181u.f21620b.k(th);
        }
    }

    public void cleanUp() {
        runLockedCleanup(this.map.f21567o.a());
        runUnlockedCleanup();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void clear() {
        if (this.count == 0) {
            return;
        }
        lock();
        try {
            preWriteCleanup(this.map.f21567o.a());
            AtomicReferenceArray<S> atomicReferenceArray = this.table;
            for (int i3 = 0; i3 < atomicReferenceArray.length(); i3++) {
                for (S next = atomicReferenceArray.get(i3); next != null; next = next.getNext()) {
                    if (next.getValueReference().isActive()) {
                        Object key = next.getKey();
                        Object obj = next.getValueReference().get();
                        try {
                            enqueueNotification(key, next.getHash(), obj, next.getValueReference().d(), (key == null || obj == null) ? RemovalCause.COLLECTED : RemovalCause.EXPLICIT);
                        } catch (Throwable th) {
                            th = th;
                            unlock();
                            postWriteCleanup();
                            throw th;
                        }
                    }
                }
            }
            for (int i10 = 0; i10 < atomicReferenceArray.length(); i10++) {
                atomicReferenceArray.set(i10, null);
            }
            clearReferenceQueues();
            this.writeQueue.clear();
            this.accessQueue.clear();
            this.readCount.set(0);
            this.modCount++;
            this.count = 0;
            unlock();
            postWriteCleanup();
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public void clearKeyReferenceQueue() {
        while (this.keyReferenceQueue.poll() != null) {
        }
    }

    public void clearReferenceQueues() {
        LocalCache$Strength localCache$Strength = this.map.f21561g;
        LocalCache$Strength localCache$Strength2 = LocalCache$Strength.STRONG;
        if (localCache$Strength != localCache$Strength2) {
            clearKeyReferenceQueue();
        }
        if (this.map.f21562h != localCache$Strength2) {
            clearValueReferenceQueue();
        }
    }

    public void clearValueReferenceQueue() {
        while (this.valueReferenceQueue.poll() != null) {
        }
    }

    public boolean containsKey(Object obj, int i3) {
        try {
            if (this.count == 0) {
                return false;
            }
            S liveEntry = getLiveEntry(obj, i3, this.map.f21567o.a());
            if (liveEntry == null) {
                return false;
            }
            return liveEntry.getValueReference().get() != null;
        } finally {
            postReadCleanup();
        }
    }

    public boolean containsValue(Object obj) {
        try {
            if (this.count != 0) {
                long jA = this.map.f21567o.a();
                AtomicReferenceArray<S> atomicReferenceArray = this.table;
                int length = atomicReferenceArray.length();
                for (int i3 = 0; i3 < length; i3++) {
                    for (S next = atomicReferenceArray.get(i3); next != null; next = next.getNext()) {
                        V liveValue = getLiveValue(next, jA);
                        if (liveValue != null && this.map.f21560f.equivalent(obj, liveValue)) {
                            return true;
                        }
                    }
                }
            }
            return false;
        } finally {
            postReadCleanup();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public S copyEntry(S s10, S s11) {
        Object key = s10.getKey();
        if (key == null) {
            return null;
        }
        C valueReference = s10.getValueReference();
        Object obj = valueReference.get();
        if (obj == null && valueReference.isActive()) {
            return null;
        }
        S sCopyEntry = this.map.f21568p.copyEntry(this, s10, s11, key);
        sCopyEntry.setValueReference(valueReference.e(this.valueReferenceQueue, obj, sCopyEntry));
        return sCopyEntry;
    }

    public void drainKeyReferenceQueue() throws Throwable {
        int i3 = 0;
        do {
            Reference<? extends K> referencePoll = this.keyReferenceQueue.poll();
            if (referencePoll == null) {
                return;
            }
            S s10 = (S) referencePoll;
            M m2 = this.map;
            m2.getClass();
            int hash = s10.getHash();
            m2.g(hash).reclaimKey(s10, hash);
            i3++;
        } while (i3 != 16);
    }

    public void drainRecencyQueue() {
        while (true) {
            S sPoll = this.recencyQueue.poll();
            if (sPoll == null) {
                return;
            }
            if (this.accessQueue.contains(sPoll)) {
                this.accessQueue.add(sPoll);
            }
        }
    }

    public void drainReferenceQueues() throws Throwable {
        LocalCache$Strength localCache$Strength = this.map.f21561g;
        LocalCache$Strength localCache$Strength2 = LocalCache$Strength.STRONG;
        if (localCache$Strength != localCache$Strength2) {
            drainKeyReferenceQueue();
        }
        if (this.map.f21562h != localCache$Strength2) {
            drainValueReferenceQueue();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void drainValueReferenceQueue() throws Throwable {
        int i3 = 0;
        do {
            Reference<? extends V> referencePoll = this.valueReferenceQueue.poll();
            if (referencePoll == null) {
                return;
            }
            C c = (C) referencePoll;
            M m2 = this.map;
            m2.getClass();
            S sB = c.b();
            int hash = sB.getHash();
            m2.g(hash).reclaimValue(sB.getKey(), hash, c);
            i3++;
        } while (i3 != 16);
    }

    public void enqueueNotification(K k, int i3, V v3, int i10, RemovalCause removalCause) {
        this.totalWeight -= (long) i10;
        if (removalCause.wasEvicted()) {
            this.statsCounter.c();
        }
        if (this.map.f21565m != M.x) {
            this.map.f21565m.offer(RemovalNotification.create(k, v3, removalCause));
        }
    }

    public void evictEntries(S s10) {
        if (this.map.a()) {
            drainRecencyQueue();
            if (s10.getValueReference().d() > this.maxSegmentWeight && !removeEntry(s10, s10.getHash(), RemovalCause.SIZE)) {
                throw new AssertionError();
            }
            while (this.totalWeight > this.maxSegmentWeight) {
                S nextEvictable = getNextEvictable();
                if (!removeEntry(nextEvictable, nextEvictable.getHash(), RemovalCause.SIZE)) {
                    throw new AssertionError();
                }
            }
        }
    }

    public void expand() {
        AtomicReferenceArray<S> atomicReferenceArray = this.table;
        int length = atomicReferenceArray.length();
        if (length >= 1073741824) {
            return;
        }
        int i3 = this.count;
        AtomicReferenceArray<S> atomicReferenceArrayNewEntryArray = newEntryArray(length << 1);
        this.threshold = (atomicReferenceArrayNewEntryArray.length() * 3) / 4;
        int length2 = atomicReferenceArrayNewEntryArray.length() - 1;
        for (int i10 = 0; i10 < length; i10++) {
            S next = atomicReferenceArray.get(i10);
            if (next != null) {
                S next2 = next.getNext();
                int hash = next.getHash() & length2;
                if (next2 == null) {
                    atomicReferenceArrayNewEntryArray.set(hash, next);
                } else {
                    S s10 = next;
                    while (next2 != null) {
                        int hash2 = next2.getHash() & length2;
                        if (hash2 != hash) {
                            s10 = next2;
                            hash = hash2;
                        }
                        next2 = next2.getNext();
                    }
                    atomicReferenceArrayNewEntryArray.set(hash, s10);
                    while (next != s10) {
                        int hash3 = next.getHash() & length2;
                        S sCopyEntry = copyEntry(next, atomicReferenceArrayNewEntryArray.get(hash3));
                        if (sCopyEntry != null) {
                            atomicReferenceArrayNewEntryArray.set(hash3, sCopyEntry);
                        } else {
                            removeCollectedEntry(next);
                            i3--;
                        }
                        next = next.getNext();
                    }
                }
            }
        }
        this.table = atomicReferenceArrayNewEntryArray;
        this.count = i3;
    }

    public void expireEntries(long j) {
        S sPeek;
        S sPeek2;
        drainRecencyQueue();
        do {
            sPeek = this.writeQueue.peek();
            if (sPeek == null || !this.map.e(sPeek, j)) {
                do {
                    sPeek2 = this.accessQueue.peek();
                    if (sPeek2 == null || !this.map.e(sPeek2, j)) {
                        return;
                    }
                } while (removeEntry(sPeek2, sPeek2.getHash(), RemovalCause.EXPIRED));
                throw new AssertionError();
            }
        } while (removeEntry(sPeek, sPeek.getHash(), RemovalCause.EXPIRED));
        throw new AssertionError();
    }

    public V get(K k, int i3, AbstractC1170i abstractC1170i) throws Throwable {
        K k2;
        S entry;
        k.getClass();
        abstractC1170i.getClass();
        try {
            try {
                try {
                    if (this.count != 0 && (entry = getEntry(k, i3)) != null) {
                        long jA = this.map.f21567o.a();
                        V liveValue = getLiveValue(entry, jA);
                        if (liveValue != null) {
                            recordRead(entry, jA);
                            this.statsCounter.a(1);
                            V vScheduleRefresh = scheduleRefresh(entry, k, i3, liveValue, jA, abstractC1170i);
                            postReadCleanup();
                            return vScheduleRefresh;
                        }
                        k2 = k;
                        C valueReference = entry.getValueReference();
                        if (valueReference.a()) {
                            V vWaitForLoadingValue = waitForLoadingValue(entry, k2, valueReference);
                            postReadCleanup();
                            return vWaitForLoadingValue;
                        }
                        ExecutionException executionException = e;
                        Throwable cause = executionException.getCause();
                        if (cause instanceof Error) {
                            throw new ExecutionError((Error) cause);
                        }
                        if (cause instanceof RuntimeException) {
                            throw new UncheckedExecutionException(cause);
                        }
                        throw executionException;
                    }
                    k2 = k;
                    V vLockedGetOrLoad = lockedGetOrLoad(k2, i3, abstractC1170i);
                    postReadCleanup();
                    return vLockedGetOrLoad;
                } catch (ExecutionException e10) {
                    e = e10;
                }
            } catch (Throwable th) {
                th = th;
                Throwable th2 = th;
                postReadCleanup();
                throw th2;
            }
        } catch (ExecutionException e11) {
            e = e11;
        } catch (Throwable th3) {
            th = th3;
            Throwable th4 = th;
            postReadCleanup();
            throw th4;
        }
    }

    public V getAndRecordStats(K k, int i3, C1181u c1181u, com.google.common.util.concurrent.N n6) throws Throwable {
        V v3;
        try {
            v3 = (V) com.google.common.util.concurrent.H.h(n6);
            try {
                if (v3 == null) {
                    throw new CacheLoader$InvalidCacheLoadException("CacheLoader returned null for key " + k + ".");
                }
                InterfaceC1163b interfaceC1163b = this.statsCounter;
                com.google.common.base.B b10 = c1181u.c;
                TimeUnit timeUnit = TimeUnit.NANOSECONDS;
                b10.getClass();
                interfaceC1163b.e(timeUnit.convert(b10.f21504b ? (System.nanoTime() - b10.c) + 0 : 0L, timeUnit));
                storeLoadedValue(k, i3, c1181u, v3);
                return v3;
            } catch (Throwable th) {
                th = th;
                if (v3 == null) {
                    InterfaceC1163b interfaceC1163b2 = this.statsCounter;
                    com.google.common.base.B b11 = c1181u.c;
                    TimeUnit timeUnit2 = TimeUnit.NANOSECONDS;
                    b11.getClass();
                    interfaceC1163b2.d(timeUnit2.convert(b11.f21504b ? (System.nanoTime() - b11.c) + 0 : 0L, timeUnit2));
                    removeLoadingValue(k, i3, c1181u);
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            v3 = null;
        }
    }

    public S getEntry(Object obj, int i3) {
        for (S first = getFirst(i3); first != null; first = first.getNext()) {
            if (first.getHash() == i3) {
                Object key = first.getKey();
                if (key == null) {
                    tryDrainReferenceQueues();
                } else if (this.map.f21559e.equivalent(obj, key)) {
                    return first;
                }
            }
        }
        return null;
    }

    public S getFirst(int i3) {
        AtomicReferenceArray<S> atomicReferenceArray = this.table;
        return atomicReferenceArray.get(i3 & (atomicReferenceArray.length() - 1));
    }

    public S getLiveEntry(Object obj, int i3, long j) {
        S entry = getEntry(obj, i3);
        if (entry == null) {
            return null;
        }
        if (!this.map.e(entry, j)) {
            return entry;
        }
        tryExpireEntries(j);
        return null;
    }

    public V getLiveValue(S s10, long j) {
        if (s10.getKey() == null) {
            tryDrainReferenceQueues();
            return null;
        }
        V v3 = (V) s10.getValueReference().get();
        if (v3 == null) {
            tryDrainReferenceQueues();
            return null;
        }
        if (!this.map.e(s10, j)) {
            return v3;
        }
        tryExpireEntries(j);
        return null;
    }

    public S getNextEvictable() {
        for (S s10 : this.accessQueue) {
            if (s10.getValueReference().d() > 0) {
                return s10;
            }
        }
        throw new AssertionError();
    }

    public void initTable(AtomicReferenceArray<S> atomicReferenceArray) {
        int length = (atomicReferenceArray.length() * 3) / 4;
        this.threshold = length;
        if (this.map.j == CacheBuilder$OneWeigher.INSTANCE && length == this.maxSegmentWeight) {
            this.threshold = length + 1;
        }
        this.table = atomicReferenceArray;
    }

    public C1181u insertLoadingValueReference(K k, int i3, boolean z10) {
        lock();
        try {
            long jA = this.map.f21567o.a();
            preWriteCleanup(jA);
            AtomicReferenceArray<S> atomicReferenceArray = this.table;
            int length = (atomicReferenceArray.length() - 1) & i3;
            S s10 = atomicReferenceArray.get(length);
            for (S next = s10; next != null; next = next.getNext()) {
                Object key = next.getKey();
                if (next.getHash() == i3 && key != null && this.map.f21559e.equivalent(k, key)) {
                    C valueReference = next.getValueReference();
                    if (!valueReference.a()) {
                        if (z10) {
                            long writeTime = jA - next.getWriteTime();
                            this.map.getClass();
                            if (writeTime < 0) {
                            }
                        }
                        this.modCount++;
                        C1181u c1181u = new C1181u(valueReference);
                        next.setValueReference(c1181u);
                        return c1181u;
                    }
                    return null;
                }
            }
            this.modCount++;
            C1181u c1181u2 = new C1181u();
            S sNewEntry = newEntry(k, i3, s10);
            sNewEntry.setValueReference(c1181u2);
            atomicReferenceArray.set(length, sNewEntry);
            return c1181u2;
        } finally {
            unlock();
            postWriteCleanup();
        }
    }

    public com.google.common.util.concurrent.N loadAsync(final K k, final int i3, final C1181u c1181u, AbstractC1170i abstractC1170i) {
        final com.google.common.util.concurrent.N nG = c1181u.g(k, abstractC1170i);
        nG.f(new Runnable() { // from class: com.google.common.cache.w
            @Override // java.lang.Runnable
            public final void run() {
                this.f21622a.lambda$loadAsync$0(k, i3, c1181u, nG);
            }
        }, com.google.common.util.concurrent.H.d());
        return nG;
    }

    public V loadSync(K k, int i3, C1181u c1181u, AbstractC1170i abstractC1170i) throws ExecutionException {
        return getAndRecordStats(k, i3, c1181u, c1181u.g(k, abstractC1170i));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public V lockedGetOrLoad(K k, int i3, AbstractC1170i abstractC1170i) throws ExecutionException {
        C1181u c1181u;
        boolean z10;
        C valueReference;
        V v3;
        int i10 = i3;
        lock();
        try {
            long jA = this.map.f21567o.a();
            preWriteCleanup(jA);
            int i11 = this.count - 1;
            AtomicReferenceArray<S> atomicReferenceArray = this.table;
            int length = i10 & (atomicReferenceArray.length() - 1);
            S s10 = atomicReferenceArray.get(length);
            S sNewEntry = s10;
            while (true) {
                c1181u = null;
                if (sNewEntry == null) {
                    z10 = true;
                    valueReference = null;
                    break;
                }
                long j = jA;
                Object key = sNewEntry.getKey();
                if (sNewEntry.getHash() == i10 && key != null && this.map.f21559e.equivalent(k, key)) {
                    valueReference = sNewEntry.getValueReference();
                    if (!valueReference.a()) {
                        V v8 = (V) valueReference.get();
                        if (v8 == null) {
                            enqueueNotification(key, i10, v8, valueReference.d(), RemovalCause.COLLECTED);
                            i10 = i3;
                        } else {
                            if (!this.map.e(sNewEntry, j)) {
                                recordLockedRead(sNewEntry, j);
                                this.statsCounter.a(1);
                                unlock();
                                postWriteCleanup();
                                return v8;
                            }
                            i10 = i3;
                            enqueueNotification(key, i10, v8, valueReference.d(), RemovalCause.EXPIRED);
                        }
                        this.writeQueue.remove(sNewEntry);
                        this.accessQueue.remove(sNewEntry);
                        this.count = i11;
                        z10 = true;
                        break;
                    }
                    z10 = false;
                    break;
                }
                sNewEntry = sNewEntry.getNext();
                jA = j;
            }
            if (z10) {
                c1181u = new C1181u();
                if (sNewEntry == null) {
                    sNewEntry = newEntry(k, i10, s10);
                    sNewEntry.setValueReference(c1181u);
                    atomicReferenceArray.set(length, sNewEntry);
                } else {
                    sNewEntry.setValueReference(c1181u);
                }
            }
            unlock();
            postWriteCleanup();
            if (!z10) {
                return (V) waitForLoadingValue(sNewEntry, k, valueReference);
            }
            try {
                synchronized (sNewEntry) {
                    v3 = (V) loadSync(k, i10, c1181u, abstractC1170i);
                }
                this.statsCounter.b(1);
                return v3;
            } catch (Throwable th) {
                this.statsCounter.b(1);
                throw th;
            }
        } catch (Throwable th2) {
            unlock();
            postWriteCleanup();
            throw th2;
        }
    }

    public S newEntry(K k, int i3, S s10) {
        LocalCache$EntryFactory localCache$EntryFactory = this.map.f21568p;
        k.getClass();
        return localCache$EntryFactory.newEntry(this, k, i3, s10);
    }

    public AtomicReferenceArray<S> newEntryArray(int i3) {
        return new AtomicReferenceArray<>(i3);
    }

    public void postReadCleanup() {
        if ((this.readCount.incrementAndGet() & 63) == 0) {
            cleanUp();
        }
    }

    public void postWriteCleanup() {
        runUnlockedCleanup();
    }

    public void preWriteCleanup(long j) {
        runLockedCleanup(j);
    }

    public V put(K k, int i3, V v3, boolean z10) {
        S s10;
        int i10;
        lock();
        try {
            long jA = this.map.f21567o.a();
            preWriteCleanup(jA);
            if (this.count + 1 > this.threshold) {
                expand();
            }
            AtomicReferenceArray<S> atomicReferenceArray = this.table;
            int length = i3 & (atomicReferenceArray.length() - 1);
            S s11 = atomicReferenceArray.get(length);
            S next = s11;
            while (next != null) {
                Object key = next.getKey();
                if (next.getHash() == i3 && key != null && this.map.f21559e.equivalent(k, key)) {
                    C valueReference = next.getValueReference();
                    V v8 = (V) valueReference.get();
                    if (v8 != null) {
                        long j = jA;
                        S s12 = next;
                        if (z10) {
                            recordLockedRead(s12, j);
                            return v8;
                        }
                        this.modCount++;
                        enqueueNotification(k, i3, v8, valueReference.d(), RemovalCause.REPLACED);
                        setValue(s12, k, v3, j);
                        evictEntries(s12);
                        return v8;
                    }
                    this.modCount++;
                    if (valueReference.isActive()) {
                        enqueueNotification(k, i3, v8, valueReference.d(), RemovalCause.COLLECTED);
                        S s13 = next;
                        setValue(s13, k, v3, jA);
                        i10 = this.count;
                        s10 = s13;
                    } else {
                        S s14 = next;
                        setValue(s14, k, v3, jA);
                        s10 = s14;
                        i10 = this.count + 1;
                    }
                    this.count = i10;
                    evictEntries(s10);
                    return null;
                }
                long j2 = jA;
                next = next.getNext();
                jA = j2;
            }
            this.modCount++;
            S sNewEntry = newEntry(k, i3, s11);
            setValue(sNewEntry, k, v3, jA);
            atomicReferenceArray.set(length, sNewEntry);
            this.count++;
            evictEntries(sNewEntry);
            return null;
        } finally {
            unlock();
            postWriteCleanup();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean reclaimKey(S s10, int i3) throws Throwable {
        lock();
        try {
            AtomicReferenceArray<S> atomicReferenceArray = this.table;
            int length = (atomicReferenceArray.length() - 1) & i3;
            S s11 = atomicReferenceArray.get(length);
            S next = s11;
            while (next != null) {
                if (next == s10) {
                    this.modCount++;
                    S sRemoveValueFromChain = removeValueFromChain(s11, next, next.getKey(), i3, next.getValueReference().get(), next.getValueReference(), RemovalCause.COLLECTED);
                    int i10 = this.count - 1;
                    atomicReferenceArray.set(length, sRemoveValueFromChain);
                    this.count = i10;
                    unlock();
                    postWriteCleanup();
                    return true;
                }
                int i11 = i3;
                try {
                    next = next.getNext();
                    i3 = i11;
                } catch (Throwable th) {
                    th = th;
                }
                th = th;
                Throwable th2 = th;
                unlock();
                postWriteCleanup();
                throw th2;
            }
            unlock();
            postWriteCleanup();
            return false;
        } catch (Throwable th3) {
            th = th3;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean reclaimValue(K k, int i3, C c) throws Throwable {
        lock();
        try {
            AtomicReferenceArray<S> atomicReferenceArray = this.table;
            int length = (atomicReferenceArray.length() - 1) & i3;
            S s10 = atomicReferenceArray.get(length);
            S next = s10;
            while (next != null) {
                Object key = next.getKey();
                if (next.getHash() == i3 && key != null && this.map.f21559e.equivalent(k, key)) {
                    if (next.getValueReference() != c) {
                        unlock();
                        if (!isHeldByCurrentThread()) {
                            postWriteCleanup();
                        }
                        return false;
                    }
                    this.modCount++;
                    S sRemoveValueFromChain = removeValueFromChain(s10, next, key, i3, c.get(), c, RemovalCause.COLLECTED);
                    int i10 = this.count - 1;
                    atomicReferenceArray.set(length, sRemoveValueFromChain);
                    this.count = i10;
                    unlock();
                    if (!isHeldByCurrentThread()) {
                        postWriteCleanup();
                    }
                    return true;
                }
                int i11 = i3;
                C c10 = c;
                try {
                    next = next.getNext();
                    i3 = i11;
                    c = c10;
                } catch (Throwable th) {
                    th = th;
                }
                th = th;
                Throwable th2 = th;
                unlock();
                if (isHeldByCurrentThread()) {
                    throw th2;
                }
                postWriteCleanup();
                throw th2;
            }
            unlock();
            if (!isHeldByCurrentThread()) {
                postWriteCleanup();
            }
            return false;
        } catch (Throwable th3) {
            th = th3;
        }
    }

    public void recordLockedRead(S s10, long j) {
        if (this.map.b()) {
            s10.setAccessTime(j);
        }
        this.accessQueue.add(s10);
    }

    public void recordRead(S s10, long j) {
        if (this.map.b()) {
            s10.setAccessTime(j);
        }
        this.recencyQueue.add(s10);
    }

    public void recordWrite(S s10, int i3, long j) {
        drainRecencyQueue();
        this.totalWeight += (long) i3;
        if (this.map.b()) {
            s10.setAccessTime(j);
        }
        if (this.map.c()) {
            s10.setWriteTime(j);
        }
        this.accessQueue.add(s10);
        this.writeQueue.add(s10);
    }

    public V refresh(K k, int i3, AbstractC1170i abstractC1170i, boolean z10) {
        C1181u c1181uInsertLoadingValueReference = insertLoadingValueReference(k, i3, z10);
        if (c1181uInsertLoadingValueReference == null) {
            return null;
        }
        com.google.common.util.concurrent.N nLoadAsync = loadAsync(k, i3, c1181uInsertLoadingValueReference, abstractC1170i);
        if (nLoadAsync.isDone()) {
            try {
                return (V) com.google.common.util.concurrent.H.h(nLoadAsync);
            } catch (Throwable unused) {
            }
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public V remove(Object obj, int i3) throws Throwable {
        Throwable th;
        RemovalCause removalCause;
        lock();
        try {
            preWriteCleanup(this.map.f21567o.a());
            AtomicReferenceArray<S> atomicReferenceArray = this.table;
            int length = (atomicReferenceArray.length() - 1) & i3;
            S s10 = atomicReferenceArray.get(length);
            S next = s10;
            while (next != null) {
                Object key = next.getKey();
                if (next.getHash() == i3 && key != null && this.map.f21559e.equivalent(obj, key)) {
                    C valueReference = next.getValueReference();
                    V v3 = (V) valueReference.get();
                    if (v3 == null) {
                        if (!valueReference.isActive()) {
                            break;
                        }
                        removalCause = RemovalCause.COLLECTED;
                    } else {
                        try {
                            removalCause = RemovalCause.EXPLICIT;
                        } catch (Throwable th2) {
                            th = th2;
                        }
                    }
                    RemovalCause removalCause2 = removalCause;
                    this.modCount++;
                    S sRemoveValueFromChain = removeValueFromChain(s10, next, key, i3, v3, valueReference, removalCause2);
                    int i10 = this.count - 1;
                    atomicReferenceArray.set(length, sRemoveValueFromChain);
                    this.count = i10;
                    unlock();
                    postWriteCleanup();
                    return v3;
                }
                int i11 = i3;
                try {
                    next = next.getNext();
                    i3 = i11;
                } catch (Throwable th3) {
                    th = th3;
                }
                th = th3;
                th = th;
                unlock();
                postWriteCleanup();
                throw th;
            }
            unlock();
            postWriteCleanup();
            return null;
        } catch (Throwable th4) {
            th = th4;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void removeCollectedEntry(S s10) {
        enqueueNotification(s10.getKey(), s10.getHash(), s10.getValueReference().get(), s10.getValueReference().d(), RemovalCause.COLLECTED);
        this.writeQueue.remove(s10);
        this.accessQueue.remove(s10);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean removeEntry(S s10, int i3, RemovalCause removalCause) {
        AtomicReferenceArray<S> atomicReferenceArray = this.table;
        int length = (atomicReferenceArray.length() - 1) & i3;
        S s11 = atomicReferenceArray.get(length);
        for (S next = s11; next != null; next = next.getNext()) {
            if (next == s10) {
                this.modCount++;
                S sRemoveValueFromChain = removeValueFromChain(s11, next, next.getKey(), i3, next.getValueReference().get(), next.getValueReference(), removalCause);
                int i10 = this.count - 1;
                atomicReferenceArray.set(length, sRemoveValueFromChain);
                this.count = i10;
                return true;
            }
        }
        return false;
    }

    public S removeEntryFromChain(S s10, S s11) {
        int i3 = this.count;
        S next = s11.getNext();
        while (s10 != s11) {
            S sCopyEntry = copyEntry(s10, next);
            if (sCopyEntry != null) {
                next = sCopyEntry;
            } else {
                removeCollectedEntry(s10);
                i3--;
            }
            s10 = s10.getNext();
        }
        this.count = i3;
        return next;
    }

    public boolean removeLoadingValue(K k, int i3, C1181u c1181u) {
        lock();
        try {
            AtomicReferenceArray<S> atomicReferenceArray = this.table;
            int length = (atomicReferenceArray.length() - 1) & i3;
            S s10 = atomicReferenceArray.get(length);
            for (S next = s10; next != null; next = next.getNext()) {
                Object key = next.getKey();
                if (next.getHash() == i3 && key != null && this.map.f21559e.equivalent(k, key)) {
                    if (next.getValueReference() != c1181u) {
                        break;
                    }
                    if (c1181u.f21619a.isActive()) {
                        next.setValueReference(c1181u.f21619a);
                    } else {
                        atomicReferenceArray.set(length, removeEntryFromChain(s10, next));
                    }
                    return true;
                }
            }
            return false;
        } finally {
            unlock();
            postWriteCleanup();
        }
    }

    public S removeValueFromChain(S s10, S s11, K k, int i3, V v3, C c, RemovalCause removalCause) {
        enqueueNotification(k, i3, v3, c.d(), removalCause);
        this.writeQueue.remove(s11);
        this.accessQueue.remove(s11);
        if (!c.a()) {
            return removeEntryFromChain(s10, s11);
        }
        c.c(null);
        return s10;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean replace(K k, int i3, V v3, V v8) {
        int i10 = i3;
        lock();
        try {
            long jA = this.map.f21567o.a();
            preWriteCleanup(jA);
            AtomicReferenceArray<S> atomicReferenceArray = this.table;
            int length = i10 & (atomicReferenceArray.length() - 1);
            S s10 = atomicReferenceArray.get(length);
            S next = s10;
            while (next != null) {
                S s11 = next;
                Object key = s11.getKey();
                if (s11.getHash() == i10 && key != null && this.map.f21559e.equivalent(k, key)) {
                    long j = jA;
                    C valueReference = s11.getValueReference();
                    Object obj = valueReference.get();
                    if (obj != null) {
                        if (!this.map.f21560f.equivalent(v3, obj)) {
                            recordLockedRead(s11, j);
                            break;
                        }
                        this.modCount++;
                        enqueueNotification(k, i3, obj, valueReference.d(), RemovalCause.REPLACED);
                        setValue(s11, k, v8, j);
                        evictEntries(s11);
                        unlock();
                        postWriteCleanup();
                        return true;
                    }
                    if (!valueReference.isActive()) {
                        break;
                    }
                    this.modCount++;
                    S sRemoveValueFromChain = removeValueFromChain(s10, s11, key, i10, obj, valueReference, RemovalCause.COLLECTED);
                    int i11 = this.count - 1;
                    atomicReferenceArray.set(length, sRemoveValueFromChain);
                    this.count = i11;
                    break;
                }
                S s12 = s10;
                long j2 = jA;
                next = s11.getNext();
                s10 = s12;
                i10 = i3;
                jA = j2;
            }
            unlock();
            postWriteCleanup();
            return false;
        } catch (Throwable th) {
            unlock();
            postWriteCleanup();
            throw th;
        }
    }

    public void runLockedCleanup(long j) {
        if (tryLock()) {
            try {
                drainReferenceQueues();
                expireEntries(j);
                this.readCount.set(0);
            } finally {
                unlock();
            }
        }
    }

    public void runUnlockedCleanup() {
        if (isHeldByCurrentThread()) {
            return;
        }
        M m2 = this.map;
        while (true) {
            RemovalNotification removalNotification = (RemovalNotification) m2.f21565m.poll();
            if (removalNotification == null) {
                return;
            }
            try {
                m2.f21566n.onRemoval(removalNotification);
            } catch (Throwable th) {
                M.f21555v.log(Level.WARNING, "Exception thrown by removal listener", th);
            }
        }
    }

    public V scheduleRefresh(S s10, K k, int i3, V v3, long j, AbstractC1170i abstractC1170i) {
        this.map.getClass();
        return v3;
    }

    public void setValue(S s10, K k, V v3, long j) {
        C valueReference = s10.getValueReference();
        int iWeigh = this.map.j.weigh(k, v3);
        com.google.common.base.y.q("Weights must be non-negative", iWeigh >= 0);
        s10.setValueReference(this.map.f21562h.referenceValue(this, s10, v3, iWeigh));
        recordWrite(s10, iWeigh, j);
        valueReference.c(v3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean storeLoadedValue(K k, int i3, C1181u c1181u, V v3) {
        lock();
        try {
            long jA = this.map.f21567o.a();
            preWriteCleanup(jA);
            int i10 = this.count + 1;
            if (i10 > this.threshold) {
                expand();
                i10 = this.count + 1;
            }
            int i11 = i10;
            AtomicReferenceArray<S> atomicReferenceArray = this.table;
            int length = i3 & (atomicReferenceArray.length() - 1);
            S s10 = atomicReferenceArray.get(length);
            for (S next = s10; next != null; next = next.getNext()) {
                Object key = next.getKey();
                if (next.getHash() == i3 && key != null && this.map.f21559e.equivalent(k, key)) {
                    C valueReference = next.getValueReference();
                    Object obj = valueReference.get();
                    if (c1181u != valueReference && (obj != null || valueReference == M.w)) {
                        enqueueNotification(k, i3, v3, 0, RemovalCause.REPLACED);
                        return false;
                    }
                    this.modCount++;
                    if (c1181u.f21619a.isActive()) {
                        enqueueNotification(k, i3, obj, c1181u.f21619a.d(), obj == null ? RemovalCause.COLLECTED : RemovalCause.REPLACED);
                        i11--;
                    }
                    S s11 = next;
                    setValue(s11, k, v3, jA);
                    this.count = i11;
                    evictEntries(s11);
                    return true;
                }
            }
            this.modCount++;
            S sNewEntry = newEntry(k, i3, s10);
            setValue(sNewEntry, k, v3, jA);
            atomicReferenceArray.set(length, sNewEntry);
            this.count = i11;
            evictEntries(sNewEntry);
            return true;
        } finally {
            unlock();
            postWriteCleanup();
        }
    }

    public void tryDrainReferenceQueues() {
        if (tryLock()) {
            try {
                drainReferenceQueues();
            } finally {
                unlock();
            }
        }
    }

    public void tryExpireEntries(long j) {
        if (tryLock()) {
            try {
                expireEntries(j);
            } finally {
                unlock();
            }
        }
    }

    public V waitForLoadingValue(S s10, K k, C c) throws ExecutionException {
        if (!c.a()) {
            throw new AssertionError();
        }
        com.google.common.base.y.p(k, "Recursive load of: %s", !Thread.holdsLock(s10));
        try {
            V v3 = (V) c.f();
            if (v3 != null) {
                recordRead(s10, this.map.f21567o.a());
                this.statsCounter.b(1);
                return v3;
            }
            throw new CacheLoader$InvalidCacheLoadException("CacheLoader returned null for key " + k + ".");
        } catch (Throwable th) {
            this.statsCounter.b(1);
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public V get(Object obj, int i3) {
        try {
            if (this.count != 0) {
                long jA = this.map.f21567o.a();
                S liveEntry = getLiveEntry(obj, i3, jA);
                if (liveEntry == null) {
                    return null;
                }
                Object obj2 = liveEntry.getValueReference().get();
                if (obj2 != null) {
                    recordRead(liveEntry, jA);
                    return (V) scheduleRefresh(liveEntry, liveEntry.getKey(), i3, obj2, jA, this.map.f21570r);
                }
                tryDrainReferenceQueues();
            }
            return null;
        } finally {
            postReadCleanup();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean remove(Object obj, int i3, Object obj2) throws Throwable {
        Throwable th;
        RemovalCause removalCause;
        lock();
        try {
            preWriteCleanup(this.map.f21567o.a());
            AtomicReferenceArray<S> atomicReferenceArray = this.table;
            int length = (atomicReferenceArray.length() - 1) & i3;
            S s10 = atomicReferenceArray.get(length);
            S next = s10;
            while (next != null) {
                Object key = next.getKey();
                if (next.getHash() == i3 && key != null && this.map.f21559e.equivalent(obj, key)) {
                    C valueReference = next.getValueReference();
                    Object obj3 = valueReference.get();
                    if (this.map.f21560f.equivalent(obj2, obj3)) {
                        try {
                            removalCause = RemovalCause.EXPLICIT;
                        } catch (Throwable th2) {
                            th = th2;
                        }
                    } else {
                        if (obj3 != null || !valueReference.isActive()) {
                            break;
                            break;
                        }
                        removalCause = RemovalCause.COLLECTED;
                    }
                    RemovalCause removalCause2 = removalCause;
                    this.modCount++;
                    S sRemoveValueFromChain = removeValueFromChain(s10, next, key, i3, obj3, valueReference, removalCause2);
                    int i10 = this.count - 1;
                    atomicReferenceArray.set(length, sRemoveValueFromChain);
                    this.count = i10;
                    boolean z10 = removalCause2 == RemovalCause.EXPLICIT;
                    unlock();
                    postWriteCleanup();
                    return z10;
                }
                int i11 = i3;
                try {
                    next = next.getNext();
                    i3 = i11;
                } catch (Throwable th3) {
                    th = th3;
                }
                th = th3;
                th = th;
                unlock();
                postWriteCleanup();
                throw th;
            }
            unlock();
            postWriteCleanup();
            return false;
        } catch (Throwable th4) {
            th = th4;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public V replace(K k, int i3, V v3) {
        lock();
        try {
            long jA = this.map.f21567o.a();
            preWriteCleanup(jA);
            AtomicReferenceArray<S> atomicReferenceArray = this.table;
            int length = i3 & (atomicReferenceArray.length() - 1);
            S s10 = atomicReferenceArray.get(length);
            S next = s10;
            while (next != null) {
                Object key = next.getKey();
                if (next.getHash() == i3 && key != null && this.map.f21559e.equivalent(k, key)) {
                    long j = jA;
                    C valueReference = next.getValueReference();
                    V v8 = (V) valueReference.get();
                    if (v8 == null) {
                        if (!valueReference.isActive()) {
                            break;
                        }
                        this.modCount++;
                        S sRemoveValueFromChain = removeValueFromChain(s10, next, key, i3, v8, valueReference, RemovalCause.COLLECTED);
                        int i10 = this.count - 1;
                        atomicReferenceArray.set(length, sRemoveValueFromChain);
                        this.count = i10;
                        break;
                    }
                    S s11 = next;
                    this.modCount++;
                    enqueueNotification(k, i3, v8, valueReference.d(), RemovalCause.REPLACED);
                    setValue(s11, k, v3, j);
                    evictEntries(s11);
                    unlock();
                    postWriteCleanup();
                    return v8;
                }
                S s12 = s10;
                long j2 = jA;
                next = next.getNext();
                s10 = s12;
                jA = j2;
            }
            unlock();
            postWriteCleanup();
            return null;
        } catch (Throwable th) {
            unlock();
            postWriteCleanup();
            throw th;
        }
    }
}
