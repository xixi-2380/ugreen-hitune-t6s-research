package com.google.common.util.concurrent;

import com.google.j2objc.annotations.Weak;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
final class CycleDetectingLockFactory$CycleDetectingReentrantReadWriteLock extends ReentrantReadWriteLock implements z {
    private final A lockGraphNode;
    private final CycleDetectingLockFactory$CycleDetectingReentrantReadLock readLock;
    final /* synthetic */ B this$0;
    private final CycleDetectingLockFactory$CycleDetectingReentrantWriteLock writeLock;

    public /* synthetic */ CycleDetectingLockFactory$CycleDetectingReentrantReadWriteLock(B b10, A a2, boolean z10, y yVar) {
        this(b10, a2, z10);
    }

    @Override // com.google.common.util.concurrent.z
    public A getLockGraphNode() {
        return null;
    }

    @Override // com.google.common.util.concurrent.z
    public boolean isAcquiredByCurrentThread() {
        return isWriteLockedByCurrentThread() || getReadHoldCount() > 0;
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [com.google.common.util.concurrent.CycleDetectingLockFactory$CycleDetectingReentrantReadLock] */
    /* JADX WARN: Type inference failed for: r2v2, types: [com.google.common.util.concurrent.CycleDetectingLockFactory$CycleDetectingReentrantWriteLock] */
    private CycleDetectingLockFactory$CycleDetectingReentrantReadWriteLock(final B b10, A a2, boolean z10) {
        super(z10);
        this.readLock = new ReentrantReadWriteLock.ReadLock(b10, this) { // from class: com.google.common.util.concurrent.CycleDetectingLockFactory$CycleDetectingReentrantReadLock

            @Weak
            final CycleDetectingLockFactory$CycleDetectingReentrantReadWriteLock readWriteLock;
            final /* synthetic */ B this$0;

            {
                super(this);
                this.readWriteLock = this;
            }

            @Override // java.util.concurrent.locks.ReentrantReadWriteLock.ReadLock, java.util.concurrent.locks.Lock
            public void lock() {
                M m2 = B.f22070a;
                throw null;
            }

            @Override // java.util.concurrent.locks.ReentrantReadWriteLock.ReadLock, java.util.concurrent.locks.Lock
            public void lockInterruptibly() throws InterruptedException {
                M m2 = B.f22070a;
                throw null;
            }

            @Override // java.util.concurrent.locks.ReentrantReadWriteLock.ReadLock, java.util.concurrent.locks.Lock
            public boolean tryLock() {
                M m2 = B.f22070a;
                throw null;
            }

            @Override // java.util.concurrent.locks.ReentrantReadWriteLock.ReadLock, java.util.concurrent.locks.Lock
            public void unlock() {
                try {
                    super.unlock();
                } finally {
                    B.a(this.readWriteLock);
                }
            }

            @Override // java.util.concurrent.locks.ReentrantReadWriteLock.ReadLock, java.util.concurrent.locks.Lock
            public boolean tryLock(long j, TimeUnit timeUnit) throws InterruptedException {
                M m2 = B.f22070a;
                throw null;
            }
        };
        this.writeLock = new ReentrantReadWriteLock.WriteLock(b10, this) { // from class: com.google.common.util.concurrent.CycleDetectingLockFactory$CycleDetectingReentrantWriteLock

            @Weak
            final CycleDetectingLockFactory$CycleDetectingReentrantReadWriteLock readWriteLock;
            final /* synthetic */ B this$0;

            {
                super(this);
                this.readWriteLock = this;
            }

            @Override // java.util.concurrent.locks.ReentrantReadWriteLock.WriteLock, java.util.concurrent.locks.Lock
            public void lock() {
                M m2 = B.f22070a;
                throw null;
            }

            @Override // java.util.concurrent.locks.ReentrantReadWriteLock.WriteLock, java.util.concurrent.locks.Lock
            public void lockInterruptibly() throws InterruptedException {
                M m2 = B.f22070a;
                throw null;
            }

            @Override // java.util.concurrent.locks.ReentrantReadWriteLock.WriteLock, java.util.concurrent.locks.Lock
            public boolean tryLock() {
                M m2 = B.f22070a;
                throw null;
            }

            @Override // java.util.concurrent.locks.ReentrantReadWriteLock.WriteLock, java.util.concurrent.locks.Lock
            public void unlock() {
                try {
                    super.unlock();
                } finally {
                    B.a(this.readWriteLock);
                }
            }

            @Override // java.util.concurrent.locks.ReentrantReadWriteLock.WriteLock, java.util.concurrent.locks.Lock
            public boolean tryLock(long j, TimeUnit timeUnit) throws InterruptedException {
                M m2 = B.f22070a;
                throw null;
            }
        };
        throw null;
    }

    @Override // java.util.concurrent.locks.ReentrantReadWriteLock, java.util.concurrent.locks.ReadWriteLock
    public ReentrantReadWriteLock.ReadLock readLock() {
        return this.readLock;
    }

    @Override // java.util.concurrent.locks.ReentrantReadWriteLock, java.util.concurrent.locks.ReadWriteLock
    public ReentrantReadWriteLock.WriteLock writeLock() {
        return this.writeLock;
    }
}
