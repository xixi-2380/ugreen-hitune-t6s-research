package io.reactivex.rxjava3.processors;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
final class ReplayProcessor$Node<T> extends AtomicReference<ReplayProcessor$Node<T>> {
    private static final long serialVersionUID = 6404226426336033100L;
    final T value;

    public ReplayProcessor$Node(T t3) {
        this.value = t3;
    }
}
