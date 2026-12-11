package io.reactivex.rxjava3.internal.subscribers;

import Ae.d;
import Nb.i;
import Ob.g;
import io.reactivex.rxjava3.disposables.b;
import io.reactivex.rxjava3.disposables.c;
import io.reactivex.rxjava3.exceptions.CompositeException;
import io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class DisposableAutoReleaseSubscriber<T> extends AtomicReference<d> implements i, b {
    private static final long serialVersionUID = 8924480688481408726L;
    final AtomicReference<c> composite;
    final Ob.a onComplete;
    final g onError;
    final g onNext;

    public DisposableAutoReleaseSubscriber(c cVar, g gVar, g gVar2, Ob.a aVar) {
        this.onNext = gVar;
        this.onError = gVar2;
        this.onComplete = aVar;
        this.composite = new AtomicReference<>(cVar);
    }

    @Override // io.reactivex.rxjava3.disposables.b
    public void dispose() {
        SubscriptionHelper.cancel(this);
        removeSelf();
    }

    public boolean hasCustomOnError() {
        return this.onError != io.reactivex.rxjava3.internal.functions.c.f32734e;
    }

    @Override // io.reactivex.rxjava3.disposables.b
    public boolean isDisposed() {
        return SubscriptionHelper.CANCELLED == get();
    }

    @Override // Ae.c
    public void onComplete() {
        d dVar = get();
        SubscriptionHelper subscriptionHelper = SubscriptionHelper.CANCELLED;
        if (dVar != subscriptionHelper) {
            lazySet(subscriptionHelper);
            try {
                this.onComplete.run();
            } catch (Throwable th) {
                com.facebook.imagepipeline.nativecode.b.j0(th);
                com.ugreen.unisdk.h6magic.custom.ota.a.V(th);
            }
        }
        removeSelf();
    }

    @Override // Ae.c
    public void onError(Throwable th) {
        d dVar = get();
        SubscriptionHelper subscriptionHelper = SubscriptionHelper.CANCELLED;
        if (dVar != subscriptionHelper) {
            lazySet(subscriptionHelper);
            try {
                this.onError.accept(th);
            } catch (Throwable th2) {
                com.facebook.imagepipeline.nativecode.b.j0(th2);
                com.ugreen.unisdk.h6magic.custom.ota.a.V(new CompositeException(th, th2));
            }
        } else {
            com.ugreen.unisdk.h6magic.custom.ota.a.V(th);
        }
        removeSelf();
    }

    @Override // Ae.c
    public void onNext(T t3) {
        if (get() != SubscriptionHelper.CANCELLED) {
            try {
                this.onNext.accept(t3);
            } catch (Throwable th) {
                com.facebook.imagepipeline.nativecode.b.j0(th);
                get().cancel();
                onError(th);
            }
        }
    }

    @Override // Ae.c
    public void onSubscribe(d dVar) {
        if (SubscriptionHelper.setOnce(this, dVar)) {
            dVar.request(Long.MAX_VALUE);
        }
    }

    public void removeSelf() {
        c andSet = this.composite.getAndSet(null);
        if (andSet != null) {
            andSet.c(this);
        }
    }
}
