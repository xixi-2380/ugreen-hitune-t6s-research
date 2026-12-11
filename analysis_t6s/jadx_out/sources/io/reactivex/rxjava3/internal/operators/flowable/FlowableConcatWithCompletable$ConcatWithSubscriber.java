package io.reactivex.rxjava3.internal.operators.flowable;

import Nb.AbstractC0241a;
import Nb.InterfaceC0243c;
import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
final class FlowableConcatWithCompletable$ConcatWithSubscriber<T> extends AtomicReference<io.reactivex.rxjava3.disposables.b> implements Nb.i, InterfaceC0243c, Ae.d {
    private static final long serialVersionUID = -7346385463600070225L;
    final Ae.c downstream;
    boolean inCompletable;
    Nb.e other;
    Ae.d upstream;

    public FlowableConcatWithCompletable$ConcatWithSubscriber(Ae.c cVar, Nb.e eVar) {
        this.downstream = cVar;
        this.other = eVar;
    }

    @Override // Ae.d
    public void cancel() {
        this.upstream.cancel();
        DisposableHelper.dispose(this);
    }

    @Override // Ae.c
    public void onComplete() {
        if (this.inCompletable) {
            this.downstream.onComplete();
            return;
        }
        this.inCompletable = true;
        this.upstream = SubscriptionHelper.CANCELLED;
        Nb.e eVar = this.other;
        this.other = null;
        ((AbstractC0241a) eVar).g(this);
    }

    @Override // Ae.c
    public void onError(Throwable th) {
        this.downstream.onError(th);
    }

    @Override // Ae.c
    public void onNext(T t3) {
        this.downstream.onNext(t3);
    }

    @Override // Ae.c
    public void onSubscribe(Ae.d dVar) {
        if (SubscriptionHelper.validate(this.upstream, dVar)) {
            this.upstream = dVar;
            this.downstream.onSubscribe(this);
        }
    }

    @Override // Ae.d
    public void request(long j) {
        this.upstream.request(j);
    }

    @Override // Nb.InterfaceC0243c
    public void onSubscribe(io.reactivex.rxjava3.disposables.b bVar) {
        DisposableHelper.setOnce(this, bVar);
    }
}
