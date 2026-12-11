package io.reactivex.rxjava3.internal.queue;

import io.reactivex.rxjava3.operators.f;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class a implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AtomicReference f33021a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AtomicReference f33022b;

    public a() {
        AtomicReference atomicReference = new AtomicReference();
        this.f33021a = atomicReference;
        AtomicReference atomicReference2 = new AtomicReference();
        this.f33022b = atomicReference2;
        MpscLinkedQueue$LinkedQueueNode mpscLinkedQueue$LinkedQueueNode = new MpscLinkedQueue$LinkedQueueNode();
        atomicReference2.lazySet(mpscLinkedQueue$LinkedQueueNode);
    }

    @Override // io.reactivex.rxjava3.operators.g
    public final void clear() {
        while (poll() != null && !isEmpty()) {
        }
    }

    @Override // io.reactivex.rxjava3.operators.g
    public final boolean isEmpty() {
        return ((MpscLinkedQueue$LinkedQueueNode) this.f33022b.get()) == ((MpscLinkedQueue$LinkedQueueNode) this.f33021a.get());
    }

    @Override // io.reactivex.rxjava3.operators.g
    public final boolean offer(Object obj) {
        if (obj == null) {
            throw new NullPointerException("Null is not a valid element");
        }
        MpscLinkedQueue$LinkedQueueNode mpscLinkedQueue$LinkedQueueNode = new MpscLinkedQueue$LinkedQueueNode(obj);
        ((MpscLinkedQueue$LinkedQueueNode) this.f33021a.getAndSet(mpscLinkedQueue$LinkedQueueNode)).soNext(mpscLinkedQueue$LinkedQueueNode);
        return true;
    }

    @Override // io.reactivex.rxjava3.operators.g
    public final Object poll() {
        MpscLinkedQueue$LinkedQueueNode mpscLinkedQueue$LinkedQueueNodeLvNext;
        AtomicReference atomicReference = this.f33022b;
        MpscLinkedQueue$LinkedQueueNode mpscLinkedQueue$LinkedQueueNode = (MpscLinkedQueue$LinkedQueueNode) atomicReference.get();
        MpscLinkedQueue$LinkedQueueNode mpscLinkedQueue$LinkedQueueNodeLvNext2 = mpscLinkedQueue$LinkedQueueNode.lvNext();
        if (mpscLinkedQueue$LinkedQueueNodeLvNext2 != null) {
            Object andNullValue = mpscLinkedQueue$LinkedQueueNodeLvNext2.getAndNullValue();
            atomicReference.lazySet(mpscLinkedQueue$LinkedQueueNodeLvNext2);
            return andNullValue;
        }
        if (mpscLinkedQueue$LinkedQueueNode == ((MpscLinkedQueue$LinkedQueueNode) this.f33021a.get())) {
            return null;
        }
        do {
            mpscLinkedQueue$LinkedQueueNodeLvNext = mpscLinkedQueue$LinkedQueueNode.lvNext();
        } while (mpscLinkedQueue$LinkedQueueNodeLvNext == null);
        Object andNullValue2 = mpscLinkedQueue$LinkedQueueNodeLvNext.getAndNullValue();
        atomicReference.lazySet(mpscLinkedQueue$LinkedQueueNodeLvNext);
        return andNullValue2;
    }
}
