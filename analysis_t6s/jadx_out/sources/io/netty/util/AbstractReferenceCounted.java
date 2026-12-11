package io.netty.util;

import io.netty.util.internal.ObjectUtil;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractReferenceCounted implements ReferenceCounted {
    private static final AtomicIntegerFieldUpdater<AbstractReferenceCounted> refCntUpdater = AtomicIntegerFieldUpdater.newUpdater(AbstractReferenceCounted.class, "refCnt");
    private volatile int refCnt = 1;

    private boolean release0(int i3) {
        AtomicIntegerFieldUpdater<AbstractReferenceCounted> atomicIntegerFieldUpdater = refCntUpdater;
        int andAdd = atomicIntegerFieldUpdater.getAndAdd(this, -i3);
        if (andAdd == i3) {
            deallocate();
            return true;
        }
        if (andAdd >= i3 && andAdd - i3 <= andAdd) {
            return false;
        }
        atomicIntegerFieldUpdater.getAndAdd(this, i3);
        throw new IllegalReferenceCountException(andAdd, i3);
    }

    private ReferenceCounted retain0(int i3) {
        AtomicIntegerFieldUpdater<AbstractReferenceCounted> atomicIntegerFieldUpdater = refCntUpdater;
        int andAdd = atomicIntegerFieldUpdater.getAndAdd(this, i3);
        if (andAdd > 0 && andAdd + i3 >= andAdd) {
            return this;
        }
        atomicIntegerFieldUpdater.getAndAdd(this, -i3);
        throw new IllegalReferenceCountException(andAdd, i3);
    }

    public abstract void deallocate();

    @Override // io.netty.util.ReferenceCounted
    public final int refCnt() {
        return this.refCnt;
    }

    @Override // io.netty.util.ReferenceCounted
    public boolean release() {
        return release0(1);
    }

    @Override // io.netty.util.ReferenceCounted
    public ReferenceCounted retain() {
        return retain0(1);
    }

    public final void setRefCnt(int i3) {
        refCntUpdater.set(this, i3);
    }

    @Override // io.netty.util.ReferenceCounted
    public ReferenceCounted touch() {
        return touch(null);
    }

    @Override // io.netty.util.ReferenceCounted
    public boolean release(int i3) {
        return release0(ObjectUtil.checkPositive(i3, "decrement"));
    }

    @Override // io.netty.util.ReferenceCounted
    public ReferenceCounted retain(int i3) {
        return retain0(ObjectUtil.checkPositive(i3, "increment"));
    }
}
