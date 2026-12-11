package io.reactivex.rxjava3.internal.operators.maybe;

import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
final class MaybeMergeArray$ClqSimpleQueue<T> extends ConcurrentLinkedQueue<T> implements i {
    private static final long serialVersionUID = -4025173261791142821L;
    int consumerIndex;
    final AtomicInteger producerIndex = new AtomicInteger();

    @Override // io.reactivex.rxjava3.internal.operators.maybe.i
    public int consumerIndex() {
        return this.consumerIndex;
    }

    @Override // io.reactivex.rxjava3.internal.operators.maybe.i
    public void drop() {
        poll();
    }

    public boolean offer(T t3, T t8) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.concurrent.ConcurrentLinkedQueue, java.util.Queue, io.reactivex.rxjava3.operators.g
    public T poll() {
        T t3 = (T) super.poll();
        if (t3 != null) {
            this.consumerIndex++;
        }
        return t3;
    }

    @Override // io.reactivex.rxjava3.internal.operators.maybe.i
    public int producerIndex() {
        return this.producerIndex.get();
    }

    @Override // java.util.concurrent.ConcurrentLinkedQueue, java.util.Queue, io.reactivex.rxjava3.operators.g
    public boolean offer(T t3) {
        this.producerIndex.getAndIncrement();
        return super.offer(t3);
    }
}
