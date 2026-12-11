package io.reactivex.rxjava3.internal.operators.flowable;

import io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class H extends Nb.g implements Nb.i, io.reactivex.rxjava3.disposables.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final FlowableWindowBoundarySelector$WindowBoundaryMainSubscriber f32790b;
    public final io.reactivex.rxjava3.processors.h c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AtomicReference f32791d = new AtomicReference();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final AtomicBoolean f32792e = new AtomicBoolean();

    public H(FlowableWindowBoundarySelector$WindowBoundaryMainSubscriber flowableWindowBoundarySelector$WindowBoundaryMainSubscriber, io.reactivex.rxjava3.processors.h hVar) {
        this.f32790b = flowableWindowBoundarySelector$WindowBoundaryMainSubscriber;
        this.c = hVar;
    }

    @Override // Nb.g
    public final void c(Nb.i iVar) {
        this.c.subscribe(iVar);
        this.f32792e.set(true);
    }

    @Override // io.reactivex.rxjava3.disposables.b
    public final void dispose() {
        SubscriptionHelper.cancel(this.f32791d);
    }

    @Override // io.reactivex.rxjava3.disposables.b
    public final boolean isDisposed() {
        return this.f32791d.get() == SubscriptionHelper.CANCELLED;
    }

    @Override // Ae.c
    public final void onComplete() {
        this.f32790b.close(this);
    }

    @Override // Ae.c
    public final void onError(Throwable th) {
        if (isDisposed()) {
            com.ugreen.unisdk.h6magic.custom.ota.a.V(th);
        } else {
            this.f32790b.closeError(th);
        }
    }

    @Override // Ae.c
    public final void onNext(Object obj) {
        if (SubscriptionHelper.cancel(this.f32791d)) {
            this.f32790b.close(this);
        }
    }

    @Override // Ae.c
    public final void onSubscribe(Ae.d dVar) {
        if (SubscriptionHelper.setOnce(this.f32791d, dVar)) {
            dVar.request(Long.MAX_VALUE);
        }
    }
}
