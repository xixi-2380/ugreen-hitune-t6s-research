package com.google.common.util.concurrent;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
final class CycleDetectingLockFactory$CycleDetectingReentrantLock extends ReentrantLock implements z {
    private final A lockGraphNode;
    final /* synthetic */ B this$0;

    public /* synthetic */ CycleDetectingLockFactory$CycleDetectingReentrantLock(B b10, A a2, boolean z10, y yVar) {
        this(b10, a2, z10);
    }

    @Override // com.google.common.util.concurrent.z
    public A getLockGraphNode() {
        return null;
    }

    @Override // com.google.common.util.concurrent.z
    public boolean isAcquiredByCurrentThread() {
        return isHeldByCurrentThread();
    }

    @Override // java.util.concurrent.locks.ReentrantLock, java.util.concurrent.locks.Lock
    public void lock() {
        M m2 = B.f22070a;
        throw null;
    }

    @Override // java.util.concurrent.locks.ReentrantLock, java.util.concurrent.locks.Lock
    public void lockInterruptibly() throws InterruptedException {
        M m2 = B.f22070a;
        throw null;
    }

    @Override // java.util.concurrent.locks.ReentrantLock, java.util.concurrent.locks.Lock
    public boolean tryLock() {
        M m2 = B.f22070a;
        throw null;
    }

    @Override // java.util.concurrent.locks.ReentrantLock, java.util.concurrent.locks.Lock
    public void unlock() {
        try {
            super.unlock();
        } finally {
            B.a(this);
        }
    }

    private CycleDetectingLockFactory$CycleDetectingReentrantLock(B b10, A a2, boolean z10) {
        super(z10);
        throw null;
    }

    @Override // java.util.concurrent.locks.ReentrantLock, java.util.concurrent.locks.Lock
    public boolean tryLock(long j, TimeUnit timeUnit) throws InterruptedException {
        M m2 = B.f22070a;
        throw null;
    }
}
