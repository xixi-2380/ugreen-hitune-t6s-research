package io.reactivex.rxjava3.internal.operators.flowable;

import io.reactivex.rxjava3.exceptions.MissingBackpressureException;
import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
final class FlowableDebounce$DebounceSubscriber<T, U> extends AtomicLong implements Nb.i, Ae.d {
    private static final long serialVersionUID = 6725975399620862591L;
    final Ob.h debounceSelector;
    final AtomicReference<io.reactivex.rxjava3.disposables.b> debouncer = new AtomicReference<>();
    boolean done;
    final Ae.c downstream;
    volatile long index;
    Ae.d upstream;

    public FlowableDebounce$DebounceSubscriber(Ae.c cVar, Ob.h hVar) {
        this.downstream = cVar;
        this.debounceSelector = hVar;
    }

    @Override // Ae.d
    public void cancel() {
        this.upstream.cancel();
        DisposableHelper.dispose(this.debouncer);
    }

    public void emit(long j, T t3) {
        if (j == this.index) {
            if (get() != 0) {
                this.downstream.onNext(t3);
                com.ugreen.unisdk.h6magic.custom.ota.a.W(this, 1L);
            } else {
                cancel();
                this.downstream.onError(new MissingBackpressureException("Could not deliver value due to lack of requests"));
            }
        }
    }

    @Override // Ae.c
    public void onComplete() {
        if (this.done) {
            return;
        }
        this.done = true;
        io.reactivex.rxjava3.disposables.b bVar = this.debouncer.get();
        if (DisposableHelper.isDisposed(bVar)) {
            return;
        }
        C1859f c1859f = (C1859f) bVar;
        if (c1859f != null) {
            c1859f.a();
        }
        DisposableHelper.dispose(this.debouncer);
        this.downstream.onComplete();
    }

    @Override // Ae.c
    public void onError(Throwable th) {
        DisposableHelper.dispose(this.debouncer);
        this.downstream.onError(th);
    }

    @Override // Ae.c
    public void onNext(T t3) {
        if (this.done) {
            return;
        }
        long j = this.index + 1;
        this.index = j;
        io.reactivex.rxjava3.disposables.b bVar = this.debouncer.get();
        if (bVar != null) {
            bVar.dispose();
        }
        try {
            Object objApply = this.debounceSelector.apply(t3);
            Objects.requireNonNull(objApply, "The publisher supplied is null");
            Ae.b bVar2 = (Ae.b) objApply;
            C1859f c1859f = new C1859f(this, j, t3);
            AtomicReference<io.reactivex.rxjava3.disposables.b> atomicReference = this.debouncer;
            while (!atomicReference.compareAndSet(bVar, c1859f)) {
                if (atomicReference.get() != bVar) {
                    return;
                }
            }
            bVar2.subscribe(c1859f);
        } catch (Throwable th) {
            com.facebook.imagepipeline.nativecode.b.j0(th);
            cancel();
            this.downstream.onError(th);
        }
    }

    @Override // Ae.c
    public void onSubscribe(Ae.d dVar) {
        if (SubscriptionHelper.validate(this.upstream, dVar)) {
            this.upstream = dVar;
            this.downstream.onSubscribe(this);
            dVar.request(Long.MAX_VALUE);
        }
    }

    @Override // Ae.d
    public void request(long j) {
        if (SubscriptionHelper.validate(j)) {
            com.ugreen.unisdk.h6magic.custom.ota.a.d(this, j);
        }
    }
}
