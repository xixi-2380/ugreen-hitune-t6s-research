package io.reactivex.rxjava3.internal.operators.completable;

import Nb.InterfaceC0243c;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
final class CompletableMergeIterable$MergeCompletableObserver extends AtomicBoolean implements InterfaceC0243c, io.reactivex.rxjava3.disposables.b {
    private static final long serialVersionUID = -7730517613164279224L;
    final InterfaceC0243c downstream;
    final io.reactivex.rxjava3.disposables.a set;
    final AtomicInteger wip;

    public CompletableMergeIterable$MergeCompletableObserver(InterfaceC0243c interfaceC0243c, io.reactivex.rxjava3.disposables.a aVar, AtomicInteger atomicInteger) {
        this.downstream = interfaceC0243c;
        this.set = aVar;
        this.wip = atomicInteger;
    }

    @Override // io.reactivex.rxjava3.disposables.b
    public void dispose() {
        this.set.dispose();
        set(true);
    }

    @Override // io.reactivex.rxjava3.disposables.b
    public boolean isDisposed() {
        return this.set.f32726b;
    }

    @Override // Nb.InterfaceC0243c
    public void onComplete() {
        if (this.wip.decrementAndGet() == 0) {
            this.downstream.onComplete();
        }
    }

    @Override // Nb.InterfaceC0243c
    public void onError(Throwable th) {
        this.set.dispose();
        if (compareAndSet(false, true)) {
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
