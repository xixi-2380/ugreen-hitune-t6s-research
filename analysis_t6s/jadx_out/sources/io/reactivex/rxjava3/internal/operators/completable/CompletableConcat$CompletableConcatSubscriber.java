package io.reactivex.rxjava3.internal.operators.completable;

import Nb.AbstractC0241a;
import Nb.InterfaceC0243c;
import io.reactivex.rxjava3.exceptions.MissingBackpressureException;
import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import io.reactivex.rxjava3.operators.SpscArrayQueue;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
final class CompletableConcat$CompletableConcatSubscriber extends AtomicInteger implements Nb.i, io.reactivex.rxjava3.disposables.b {
    private static final long serialVersionUID = 9032184911934499404L;
    volatile boolean active;
    int consumed;
    volatile boolean done;
    final InterfaceC0243c downstream;
    final int limit;
    final int prefetch;
    io.reactivex.rxjava3.operators.g queue;
    int sourceFused;
    Ae.d upstream;
    final ConcatInnerObserver inner = new ConcatInnerObserver(this);
    final AtomicBoolean once = new AtomicBoolean();

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static final class ConcatInnerObserver extends AtomicReference<io.reactivex.rxjava3.disposables.b> implements InterfaceC0243c {
        private static final long serialVersionUID = -5454794857847146511L;
        final CompletableConcat$CompletableConcatSubscriber parent;

        public ConcatInnerObserver(CompletableConcat$CompletableConcatSubscriber completableConcat$CompletableConcatSubscriber) {
            this.parent = completableConcat$CompletableConcatSubscriber;
        }

        @Override // Nb.InterfaceC0243c
        public void onComplete() {
            this.parent.innerComplete();
        }

        @Override // Nb.InterfaceC0243c
        public void onError(Throwable th) {
            this.parent.innerError(th);
        }

        @Override // Nb.InterfaceC0243c
        public void onSubscribe(io.reactivex.rxjava3.disposables.b bVar) {
            DisposableHelper.replace(this, bVar);
        }
    }

    public CompletableConcat$CompletableConcatSubscriber(InterfaceC0243c interfaceC0243c, int i3) {
        this.downstream = interfaceC0243c;
        this.prefetch = i3;
        this.limit = i3 - (i3 >> 2);
    }

    @Override // io.reactivex.rxjava3.disposables.b
    public void dispose() {
        this.upstream.cancel();
        DisposableHelper.dispose(this.inner);
    }

    public void drain() {
        if (getAndIncrement() != 0) {
            return;
        }
        while (!isDisposed()) {
            if (!this.active) {
                boolean z10 = this.done;
                try {
                    Nb.e eVar = (Nb.e) this.queue.poll();
                    boolean z11 = eVar == null;
                    if (z10 && z11) {
                        this.downstream.onComplete();
                        return;
                    } else if (!z11) {
                        this.active = true;
                        ((AbstractC0241a) eVar).g(this.inner);
                        request();
                    }
                } catch (Throwable th) {
                    com.facebook.imagepipeline.nativecode.b.j0(th);
                    innerError(th);
                    return;
                }
            }
            if (decrementAndGet() == 0) {
                return;
            }
        }
    }

    public void innerComplete() {
        this.active = false;
        drain();
    }

    public void innerError(Throwable th) {
        if (!this.once.compareAndSet(false, true)) {
            com.ugreen.unisdk.h6magic.custom.ota.a.V(th);
        } else {
            this.upstream.cancel();
            this.downstream.onError(th);
        }
    }

    @Override // io.reactivex.rxjava3.disposables.b
    public boolean isDisposed() {
        return DisposableHelper.isDisposed(this.inner.get());
    }

    @Override // Ae.c
    public void onComplete() {
        this.done = true;
        drain();
    }

    @Override // Ae.c
    public void onError(Throwable th) {
        if (!this.once.compareAndSet(false, true)) {
            com.ugreen.unisdk.h6magic.custom.ota.a.V(th);
        } else {
            DisposableHelper.dispose(this.inner);
            this.downstream.onError(th);
        }
    }

    @Override // Ae.c
    public void onSubscribe(Ae.d dVar) {
        if (SubscriptionHelper.validate(this.upstream, dVar)) {
            this.upstream = dVar;
            int i3 = this.prefetch;
            long j = i3 == Integer.MAX_VALUE ? Long.MAX_VALUE : i3;
            if (dVar instanceof io.reactivex.rxjava3.operators.d) {
                io.reactivex.rxjava3.operators.d dVar2 = (io.reactivex.rxjava3.operators.d) dVar;
                int iRequestFusion = dVar2.requestFusion(3);
                if (iRequestFusion == 1) {
                    this.sourceFused = iRequestFusion;
                    this.queue = dVar2;
                    this.done = true;
                    this.downstream.onSubscribe(this);
                    drain();
                    return;
                }
                if (iRequestFusion == 2) {
                    this.sourceFused = iRequestFusion;
                    this.queue = dVar2;
                    this.downstream.onSubscribe(this);
                    dVar.request(j);
                    return;
                }
            }
            if (this.prefetch == Integer.MAX_VALUE) {
                this.queue = new io.reactivex.rxjava3.operators.h(Nb.g.f3826a);
            } else {
                this.queue = new SpscArrayQueue(this.prefetch);
            }
            this.downstream.onSubscribe(this);
            dVar.request(j);
        }
    }

    public void request() {
        if (this.sourceFused != 1) {
            int i3 = this.consumed + 1;
            if (i3 != this.limit) {
                this.consumed = i3;
            } else {
                this.consumed = 0;
                this.upstream.request(i3);
            }
        }
    }

    @Override // Ae.c
    public void onNext(Nb.e eVar) {
        if (this.sourceFused != 0 || this.queue.offer(eVar)) {
            drain();
        } else {
            onError(new MissingBackpressureException());
        }
    }
}
