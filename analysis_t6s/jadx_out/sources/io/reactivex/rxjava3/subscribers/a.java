package io.reactivex.rxjava3.subscribers;

import Ae.d;
import Nb.i;
import io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class a implements i, io.reactivex.rxjava3.disposables.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AtomicReference f33143a = new AtomicReference();

    @Override // io.reactivex.rxjava3.disposables.b
    public final void dispose() {
        SubscriptionHelper.cancel(this.f33143a);
    }

    @Override // io.reactivex.rxjava3.disposables.b
    public final boolean isDisposed() {
        return this.f33143a.get() == SubscriptionHelper.CANCELLED;
    }

    @Override // Ae.c
    public final void onSubscribe(d dVar) {
        AtomicReference atomicReference;
        Class<?> cls = getClass();
        Objects.requireNonNull(dVar, "next is null");
        do {
            atomicReference = this.f33143a;
            if (atomicReference.compareAndSet(null, dVar)) {
                ((d) atomicReference.get()).request(Long.MAX_VALUE);
                return;
            }
        } while (atomicReference.get() == null);
        dVar.cancel();
        if (atomicReference.get() != SubscriptionHelper.CANCELLED) {
            p058e3.a.x(cls);
        }
    }
}
