package io.reactivex.rxjava3.internal.operators.flowable;

import io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
abstract class FlowableWindowTimed$AbstractWindowSubscriber<T> extends AtomicInteger implements Nb.i, Ae.d {
    private static final long serialVersionUID = 5724293814035355511L;
    final int bufferSize;
    volatile boolean done;
    final Ae.c downstream;
    long emitted;
    Throwable error;
    final long timespan;
    final TimeUnit unit;
    Ae.d upstream;
    volatile boolean upstreamCancelled;
    final io.reactivex.rxjava3.operators.f queue = new io.reactivex.rxjava3.internal.queue.a();
    final AtomicLong requested = new AtomicLong();
    final AtomicBoolean downstreamCancelled = new AtomicBoolean();
    final AtomicInteger windowCount = new AtomicInteger(1);

    public FlowableWindowTimed$AbstractWindowSubscriber(Ae.c cVar, long j, TimeUnit timeUnit, int i3) {
        this.downstream = cVar;
        this.timespan = j;
        this.unit = timeUnit;
        this.bufferSize = i3;
    }

    @Override // Ae.d
    public final void cancel() {
        if (this.downstreamCancelled.compareAndSet(false, true)) {
            windowDone();
        }
    }

    public abstract void cleanupResources();

    public abstract void createFirstWindow();

    public abstract void drain();

    @Override // Ae.c
    public final void onComplete() {
        this.done = true;
        drain();
    }

    @Override // Ae.c
    public final void onError(Throwable th) {
        this.error = th;
        this.done = true;
        drain();
    }

    @Override // Ae.c
    public final void onNext(T t3) {
        this.queue.offer(t3);
        drain();
    }

    @Override // Ae.c
    public final void onSubscribe(Ae.d dVar) {
        if (SubscriptionHelper.validate(this.upstream, dVar)) {
            this.upstream = dVar;
            this.downstream.onSubscribe(this);
            createFirstWindow();
        }
    }

    @Override // Ae.d
    public final void request(long j) {
        if (SubscriptionHelper.validate(j)) {
            com.ugreen.unisdk.h6magic.custom.ota.a.d(this.requested, j);
        }
    }

    public final void windowDone() {
        if (this.windowCount.decrementAndGet() == 0) {
            cleanupResources();
            this.upstream.cancel();
            this.upstreamCancelled = true;
            drain();
        }
    }
}
