package io.reactivex.rxjava3.internal.operators.maybe;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReferenceArray;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
final class MaybeMergeArray$MpscFillOnceSimpleQueue<T> extends AtomicReferenceArray<T> implements i {
    private static final long serialVersionUID = -7969063454040569579L;
    int consumerIndex;
    final AtomicInteger producerIndex;

    public MaybeMergeArray$MpscFillOnceSimpleQueue(int i3) {
        super(i3);
        this.producerIndex = new AtomicInteger();
    }

    @Override // io.reactivex.rxjava3.operators.g
    public void clear() {
        while (poll() != null && !isEmpty()) {
        }
    }

    @Override // io.reactivex.rxjava3.internal.operators.maybe.i
    public int consumerIndex() {
        return this.consumerIndex;
    }

    @Override // io.reactivex.rxjava3.internal.operators.maybe.i
    public void drop() {
        int i3 = this.consumerIndex;
        lazySet(i3, null);
        this.consumerIndex = i3 + 1;
    }

    @Override // io.reactivex.rxjava3.operators.g
    public boolean isEmpty() {
        return this.consumerIndex == producerIndex();
    }

    @Override // io.reactivex.rxjava3.operators.g
    public boolean offer(T t3) {
        Objects.requireNonNull(t3, "value is null");
        int andIncrement = this.producerIndex.getAndIncrement();
        if (andIncrement >= length()) {
            return false;
        }
        lazySet(andIncrement, t3);
        return true;
    }

    @Override // io.reactivex.rxjava3.internal.operators.maybe.i
    public T peek() {
        int i3 = this.consumerIndex;
        if (i3 == length()) {
            return null;
        }
        return get(i3);
    }

    @Override // io.reactivex.rxjava3.operators.g
    public T poll() {
        int i3 = this.consumerIndex;
        if (i3 == length()) {
            return null;
        }
        AtomicInteger atomicInteger = this.producerIndex;
        do {
            T t3 = get(i3);
            if (t3 != null) {
                this.consumerIndex = i3 + 1;
                lazySet(i3, null);
                return t3;
            }
        } while (atomicInteger.get() != i3);
        return null;
    }

    @Override // io.reactivex.rxjava3.internal.operators.maybe.i
    public int producerIndex() {
        return this.producerIndex.get();
    }

    public boolean offer(T t3, T t8) {
        throw new UnsupportedOperationException();
    }
}
