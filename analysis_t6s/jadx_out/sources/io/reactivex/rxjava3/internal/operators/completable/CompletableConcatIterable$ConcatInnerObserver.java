package io.reactivex.rxjava3.internal.operators.completable;

import Nb.AbstractC0241a;
import Nb.InterfaceC0243c;
import io.reactivex.rxjava3.internal.disposables.SequentialDisposable;
import java.util.Iterator;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
final class CompletableConcatIterable$ConcatInnerObserver extends AtomicInteger implements InterfaceC0243c {
    private static final long serialVersionUID = -7965400327305809232L;
    final InterfaceC0243c downstream;

    /* JADX INFO: renamed from: sd, reason: collision with root package name */
    final SequentialDisposable f32753sd = new SequentialDisposable();
    final Iterator<? extends Nb.e> sources;

    public CompletableConcatIterable$ConcatInnerObserver(InterfaceC0243c interfaceC0243c, Iterator<? extends Nb.e> it) {
        this.downstream = interfaceC0243c;
        this.sources = it;
    }

    public void next() {
        if (!this.f32753sd.isDisposed() && getAndIncrement() == 0) {
            Iterator<? extends Nb.e> it = this.sources;
            while (!this.f32753sd.isDisposed()) {
                try {
                    if (!it.hasNext()) {
                        this.downstream.onComplete();
                        return;
                    }
                    try {
                        Nb.e next = it.next();
                        Objects.requireNonNull(next, "The CompletableSource returned is null");
                        ((AbstractC0241a) next).g(this);
                        if (decrementAndGet() == 0) {
                            return;
                        }
                    } catch (Throwable th) {
                        com.facebook.imagepipeline.nativecode.b.j0(th);
                        this.downstream.onError(th);
                        return;
                    }
                } catch (Throwable th2) {
                    com.facebook.imagepipeline.nativecode.b.j0(th2);
                    this.downstream.onError(th2);
                    return;
                }
            }
        }
    }

    @Override // Nb.InterfaceC0243c
    public void onComplete() {
        next();
    }

    @Override // Nb.InterfaceC0243c
    public void onError(Throwable th) {
        this.downstream.onError(th);
    }

    @Override // Nb.InterfaceC0243c
    public void onSubscribe(io.reactivex.rxjava3.disposables.b bVar) {
        this.f32753sd.replace(bVar);
    }
}
