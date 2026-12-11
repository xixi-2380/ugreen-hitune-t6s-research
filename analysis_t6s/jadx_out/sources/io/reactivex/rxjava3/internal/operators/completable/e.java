package io.reactivex.rxjava3.internal.operators.completable;

import Nb.InterfaceC0243c;
import io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class e implements Nb.i, io.reactivex.rxjava3.disposables.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InterfaceC0243c f32759a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Ae.d f32760b;

    public e(InterfaceC0243c interfaceC0243c) {
        this.f32759a = interfaceC0243c;
    }

    @Override // io.reactivex.rxjava3.disposables.b
    public final void dispose() {
        this.f32760b.cancel();
        this.f32760b = SubscriptionHelper.CANCELLED;
    }

    @Override // io.reactivex.rxjava3.disposables.b
    public final boolean isDisposed() {
        return this.f32760b == SubscriptionHelper.CANCELLED;
    }

    @Override // Ae.c
    public final void onComplete() {
        this.f32759a.onComplete();
    }

    @Override // Ae.c
    public final void onError(Throwable th) {
        this.f32759a.onError(th);
    }

    @Override // Ae.c
    public final void onSubscribe(Ae.d dVar) {
        if (SubscriptionHelper.validate(this.f32760b, dVar)) {
            this.f32760b = dVar;
            this.f32759a.onSubscribe(this);
            dVar.request(Long.MAX_VALUE);
        }
    }

    @Override // Ae.c
    public final void onNext(Object obj) {
    }
}
