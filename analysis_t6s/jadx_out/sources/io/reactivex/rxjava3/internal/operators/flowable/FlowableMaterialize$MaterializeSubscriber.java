package io.reactivex.rxjava3.internal.operators.flowable;

import io.reactivex.rxjava3.internal.subscribers.SinglePostCompleteSubscriber;
import io.reactivex.rxjava3.internal.util.NotificationLite;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
final class FlowableMaterialize$MaterializeSubscriber<T> extends SinglePostCompleteSubscriber<T, Nb.n> {
    private static final long serialVersionUID = -3740826063558713822L;

    public FlowableMaterialize$MaterializeSubscriber(Ae.c cVar) {
        super(cVar);
    }

    @Override // io.reactivex.rxjava3.internal.subscribers.SinglePostCompleteSubscriber, Ae.c
    public void onComplete() {
        complete(Nb.n.f3827b);
    }

    @Override // io.reactivex.rxjava3.internal.subscribers.SinglePostCompleteSubscriber, Ae.c
    public void onError(Throwable th) {
        Objects.requireNonNull(th, "error is null");
        complete(new Nb.n(NotificationLite.error(th)));
    }

    @Override // io.reactivex.rxjava3.internal.subscribers.SinglePostCompleteSubscriber, Ae.c
    public void onNext(T t3) {
        this.produced++;
        Ae.c cVar = this.downstream;
        Objects.requireNonNull(t3, "value is null");
        cVar.onNext(new Nb.n(t3));
    }

    @Override // io.reactivex.rxjava3.internal.subscribers.SinglePostCompleteSubscriber
    public void onDrop(Nb.n nVar) {
        if (NotificationLite.isError(nVar.f3828a)) {
            Object obj = nVar.f3828a;
            com.ugreen.unisdk.h6magic.custom.ota.a.V(NotificationLite.isError(obj) ? NotificationLite.getError(obj) : null);
        }
    }
}
