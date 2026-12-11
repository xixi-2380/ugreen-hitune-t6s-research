package io.reactivex.rxjava3.subjects;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
final class ReplaySubject$Node<T> extends AtomicReference<ReplaySubject$Node<T>> {
    private static final long serialVersionUID = 6404226426336033100L;
    final T value;

    public ReplaySubject$Node(T t3) {
        this.value = t3;
    }
}
