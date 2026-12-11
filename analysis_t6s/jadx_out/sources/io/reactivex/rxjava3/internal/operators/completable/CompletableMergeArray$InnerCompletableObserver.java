package io.reactivex.rxjava3.internal.operators.completable;

import Nb.InterfaceC0243c;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
final class CompletableMergeArray$InnerCompletableObserver extends AtomicInteger implements InterfaceC0243c, io.reactivex.rxjava3.disposables.b {
    private static final long serialVersionUID = -8360547806504310570L;
    final InterfaceC0243c downstream;
    final AtomicBoolean once;
    final io.reactivex.rxjava3.disposables.a set;

    public CompletableMergeArray$InnerCompletableObserver(InterfaceC0243c interfaceC0243c, AtomicBoolean atomicBoolean, io.reactivex.rxjava3.disposables.a aVar, int i3) {
        this.downstream = interfaceC0243c;
        this.once = atomicBoolean;
        this.set = aVar;
        lazySet(i3);
    }

    @Override // io.reactivex.rxjava3.disposables.b
    public void dispose() {
        this.set.dispose();
        this.once.set(true);
    }

    @Override // io.reactivex.rxjava3.disposables.b
    public boolean isDisposed() {
        return this.set.f32726b;
    }

    @Override // Nb.InterfaceC0243c
    public void onComplete() {
        if (decrementAndGet() == 0) {
            this.downstream.onComplete();
        }
    }

    @Override // Nb.InterfaceC0243c
    public void onError(Throwable th) {
        this.set.dispose();
        if (this.once.compareAndSet(false, true)) {
            this.downstream.onError(th);
        } else {
            com.ugreen.unisdk.h6magic.custom.ota.a.V(th);
        }
    }

    @Override // Nb.InterfaceC0243c
    public void onSubscribe(io.reactivex.rxjava3.disposables.b bVar) {
        this.set.b(bVar);
    }
}
