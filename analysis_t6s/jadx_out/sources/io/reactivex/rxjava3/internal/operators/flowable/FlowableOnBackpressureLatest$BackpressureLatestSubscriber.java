package io.reactivex.rxjava3.internal.operators.flowable;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
final class FlowableOnBackpressureLatest$BackpressureLatestSubscriber<T> extends AbstractBackpressureThrottlingSubscriber<T, T> {
    private static final long serialVersionUID = 163080509307634843L;

    public FlowableOnBackpressureLatest$BackpressureLatestSubscriber(Ae.c cVar) {
        super(cVar);
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // io.reactivex.rxjava3.internal.operators.flowable.AbstractBackpressureThrottlingSubscriber, Ae.c
    public void onNext(T t3) {
        this.current.lazySet((R) t3);
        drain();
    }
}
