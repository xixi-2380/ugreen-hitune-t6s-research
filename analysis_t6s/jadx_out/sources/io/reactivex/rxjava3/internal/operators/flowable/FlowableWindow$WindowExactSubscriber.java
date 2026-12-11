package io.reactivex.rxjava3.internal.operators.flowable;

import io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
final class FlowableWindow$WindowExactSubscriber<T> extends AtomicInteger implements Nb.i, Ae.d, Runnable {
    private static final long serialVersionUID = -2365647875069161133L;
    final int bufferSize;
    final Ae.c downstream;
    long index;
    final AtomicBoolean once;
    final long size;
    Ae.d upstream;
    io.reactivex.rxjava3.processors.h window;

    public FlowableWindow$WindowExactSubscriber(Ae.c cVar, long j, int i3) {
        super(1);
        this.downstream = cVar;
        this.size = j;
        this.once = new AtomicBoolean();
        this.bufferSize = i3;
    }

    @Override // Ae.d
    public void cancel() {
        if (this.once.compareAndSet(false, true)) {
            run();
        }
    }

    @Override // Ae.c
    public void onComplete() {
        io.reactivex.rxjava3.processors.h hVar = this.window;
        if (hVar != null) {
            this.window = null;
            hVar.onComplete();
        }
        this.downstream.onComplete();
    }

    @Override // Ae.c
    public void onError(Throwable th) {
        io.reactivex.rxjava3.processors.h hVar = this.window;
        if (hVar != null) {
            this.window = null;
            hVar.onError(th);
        }
        this.downstream.onError(th);
    }

    @Override // Ae.c
    public void onNext(T t3) {
        z zVar;
        long j = this.index;
        io.reactivex.rxjava3.processors.h hVarG = this.window;
        if (j == 0) {
            getAndIncrement();
            hVarG = io.reactivex.rxjava3.processors.h.g(this.bufferSize, this);
            this.window = hVarG;
            zVar = new z(hVarG);
            this.downstream.onNext(zVar);
        } else {
            zVar = null;
        }
        long j2 = j + 1;
        hVarG.onNext(t3);
        if (j2 == this.size) {
            this.index = 0L;
            this.window = null;
            hVarG.onComplete();
        } else {
            this.index = j2;
        }
        if (zVar == null || !zVar.f()) {
            return;
        }
        ((io.reactivex.rxjava3.processors.c) zVar.c).onComplete();
    }

    @Override // Ae.c
    public void onSubscribe(Ae.d dVar) {
        if (SubscriptionHelper.validate(this.upstream, dVar)) {
            this.upstream = dVar;
            this.downstream.onSubscribe(this);
        }
    }

    @Override // Ae.d
    public void request(long j) {
        if (SubscriptionHelper.validate(j)) {
            this.upstream.request(com.ugreen.unisdk.h6magic.custom.ota.a.T(this.size, j));
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        if (decrementAndGet() == 0) {
            this.upstream.cancel();
        }
    }
}
