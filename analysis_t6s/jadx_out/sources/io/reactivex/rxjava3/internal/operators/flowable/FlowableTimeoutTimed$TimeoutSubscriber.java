package io.reactivex.rxjava3.internal.operators.flowable;

import com.tencent.bugly.proguard.e0;
import io.reactivex.rxjava3.internal.disposables.SequentialDisposable;
import io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
final class FlowableTimeoutTimed$TimeoutSubscriber<T> extends AtomicLong implements Nb.i, Ae.d, D {
    private static final long serialVersionUID = 3764492702657003550L;
    final Ae.c downstream;
    final long timeout;
    final TimeUnit unit;
    final Nb.w worker;
    final SequentialDisposable task = new SequentialDisposable();
    final AtomicReference<Ae.d> upstream = new AtomicReference<>();
    final AtomicLong requested = new AtomicLong();

    public FlowableTimeoutTimed$TimeoutSubscriber(Ae.c cVar, long j, TimeUnit timeUnit, Nb.w wVar) {
        this.downstream = cVar;
        this.timeout = j;
        this.unit = timeUnit;
        this.worker = wVar;
    }

    @Override // Ae.d
    public void cancel() {
        SubscriptionHelper.cancel(this.upstream);
        this.worker.dispose();
    }

    @Override // Ae.c
    public void onComplete() {
        if (getAndSet(Long.MAX_VALUE) != Long.MAX_VALUE) {
            this.task.dispose();
            this.downstream.onComplete();
            this.worker.dispose();
        }
    }

    @Override // Ae.c
    public void onError(Throwable th) {
        if (getAndSet(Long.MAX_VALUE) == Long.MAX_VALUE) {
            com.ugreen.unisdk.h6magic.custom.ota.a.V(th);
            return;
        }
        this.task.dispose();
        this.downstream.onError(th);
        this.worker.dispose();
    }

    @Override // Ae.c
    public void onNext(T t3) {
        long j = get();
        if (j != Long.MAX_VALUE) {
            long j2 = 1 + j;
            if (compareAndSet(j, j2)) {
                this.task.get().dispose();
                this.downstream.onNext(t3);
                startTimeout(j2);
            }
        }
    }

    @Override // Ae.c
    public void onSubscribe(Ae.d dVar) {
        SubscriptionHelper.deferredSetOnce(this.upstream, this.requested, dVar);
    }

    @Override // io.reactivex.rxjava3.internal.operators.flowable.D
    public void onTimeout(long j) {
        if (compareAndSet(j, Long.MAX_VALUE)) {
            SubscriptionHelper.cancel(this.upstream);
            this.downstream.onError(new TimeoutException(io.reactivex.rxjava3.internal.util.d.e(this.timeout, this.unit)));
            this.worker.dispose();
        }
    }

    @Override // Ae.d
    public void request(long j) {
        SubscriptionHelper.deferredRequest(this.upstream, this.requested, j);
    }

    public void startTimeout(long j) {
        this.task.replace(this.worker.b(new e0(j, this), this.timeout, this.unit));
    }
}
