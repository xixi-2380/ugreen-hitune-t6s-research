package io.reactivex.rxjava3.internal.operators.mixed;

import Ae.d;
import Nb.InterfaceC0243c;
import Nb.i;
import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
final class CompletableAndThenPublisher$AndThenPublisherSubscriber<R> extends AtomicReference<d> implements i, InterfaceC0243c, d {
    private static final long serialVersionUID = -8948264376121066672L;
    final Ae.c downstream;
    Ae.b other;
    final AtomicLong requested = new AtomicLong();
    io.reactivex.rxjava3.disposables.b upstream;

    public CompletableAndThenPublisher$AndThenPublisherSubscriber(Ae.c cVar, Ae.b bVar) {
        this.downstream = cVar;
        this.other = bVar;
    }

    @Override // Ae.d
    public void cancel() {
        this.upstream.dispose();
        SubscriptionHelper.cancel(this);
    }

    @Override // Ae.c
    public void onComplete() {
        Ae.b bVar = this.other;
        if (bVar == null) {
            this.downstream.onComplete();
        } else {
            this.other = null;
            bVar.subscribe(this);
        }
    }

    @Override // Ae.c
    public void onError(Throwable th) {
        this.downstream.onError(th);
    }

    @Override // Ae.c
    public void onNext(R r3) {
        this.downstream.onNext(r3);
    }

    @Override // Nb.InterfaceC0243c
    public void onSubscribe(io.reactivex.rxjava3.disposables.b bVar) {
        if (DisposableHelper.validate(this.upstream, bVar)) {
            this.upstream = bVar;
            this.downstream.onSubscribe(this);
        }
    }

    @Override // Ae.d
    public void request(long j) {
        SubscriptionHelper.deferredRequest(this, this.requested, j);
    }

    @Override // Ae.c
    public void onSubscribe(d dVar) {
        SubscriptionHelper.deferredSetOnce(this, this.requested, dVar);
    }
}
