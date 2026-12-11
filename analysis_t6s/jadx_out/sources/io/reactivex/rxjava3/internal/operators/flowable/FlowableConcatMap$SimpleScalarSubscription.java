package io.reactivex.rxjava3.internal.operators.flowable;

import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
final class FlowableConcatMap$SimpleScalarSubscription<T> extends AtomicBoolean implements Ae.d {
    private static final long serialVersionUID = -7606889335172043256L;
    final Ae.c downstream;
    final T value;

    public FlowableConcatMap$SimpleScalarSubscription(T t3, Ae.c cVar) {
        this.value = t3;
        this.downstream = cVar;
    }

    @Override // Ae.d
    public void request(long j) {
        if (j <= 0 || !compareAndSet(false, true)) {
            return;
        }
        Ae.c cVar = this.downstream;
        cVar.onNext(this.value);
        cVar.onComplete();
    }

    @Override // Ae.d
    public void cancel() {
    }
}
