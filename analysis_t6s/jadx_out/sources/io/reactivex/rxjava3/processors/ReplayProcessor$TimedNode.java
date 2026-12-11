package io.reactivex.rxjava3.processors;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
final class ReplayProcessor$TimedNode<T> extends AtomicReference<ReplayProcessor$TimedNode<T>> {
    private static final long serialVersionUID = 6404226426336033100L;
    final long time;
    final T value;

    public ReplayProcessor$TimedNode(T t3, long j) {
        this.value = t3;
        this.time = j;
    }
}
