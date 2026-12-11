package io.reactivex.rxjava3.internal.operators.flowable;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
abstract class FlowableCreate$NoOverflowBaseAsyncEmitter<T> extends FlowableCreate$BaseEmitter<T> {
    private static final long serialVersionUID = 4127754106204442833L;

    public FlowableCreate$NoOverflowBaseAsyncEmitter(Ae.c cVar) {
        super(cVar);
    }

    @Override // io.reactivex.rxjava3.internal.operators.flowable.FlowableCreate$BaseEmitter, Nb.f
    public final void onNext(T t3) {
        if (isCancelled()) {
            return;
        }
        if (t3 == null) {
            onError(io.reactivex.rxjava3.internal.util.d.b("onNext called with a null value."));
        } else if (get() == 0) {
            onOverflow();
        } else {
            this.downstream.onNext(t3);
            com.ugreen.unisdk.h6magic.custom.ota.a.W(this, 1L);
        }
    }

    public abstract void onOverflow();
}
