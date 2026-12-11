package io.reactivex.rxjava3.internal.operators.flowable;

import com.tencent.bugly.proguard.e0;
import io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
final class FlowableSubscribeOn$SubscribeOnSubscriber<T> extends AtomicReference<Thread> implements Nb.i, Ae.d, Runnable {
    private static final long serialVersionUID = 8094547886072529208L;
    final Ae.c downstream;
    final boolean nonScheduledRequests;
    Ae.b source;
    final Nb.w worker;
    final AtomicReference<Ae.d> upstream = new AtomicReference<>();
    final AtomicLong requested = new AtomicLong();

    public FlowableSubscribeOn$SubscribeOnSubscriber(Ae.c cVar, Nb.w wVar, Ae.b bVar, boolean z10) {
        this.downstream = cVar;
        this.worker = wVar;
        this.source = bVar;
        this.nonScheduledRequests = !z10;
    }

    @Override // Ae.d
    public void cancel() {
        SubscriptionHelper.cancel(this.upstream);
        this.worker.dispose();
    }

    @Override // Ae.c
    public void onComplete() {
        this.downstream.onComplete();
        this.worker.dispose();
    }

    @Override // Ae.c
    public void onError(Throwable th) {
        this.downstream.onError(th);
        this.worker.dispose();
    }

    @Override // Ae.c
    public void onNext(T t3) {
        this.downstream.onNext(t3);
    }

    @Override // Ae.c
    public void onSubscribe(Ae.d dVar) {
        if (SubscriptionHelper.setOnce(this.upstream, dVar)) {
            long andSet = this.requested.getAndSet(0L);
            if (andSet != 0) {
                requestUpstream(andSet, dVar);
            }
        }
    }

    @Override // Ae.d
    public void request(long j) {
        if (SubscriptionHelper.validate(j)) {
            Ae.d dVar = this.upstream.get();
            if (dVar != null) {
                requestUpstream(j, dVar);
                return;
            }
            com.ugreen.unisdk.h6magic.custom.ota.a.d(this.requested, j);
            Ae.d dVar2 = this.upstream.get();
            if (dVar2 != null) {
                long andSet = this.requested.getAndSet(0L);
                if (andSet != 0) {
                    requestUpstream(andSet, dVar2);
                }
            }
        }
    }

    public void requestUpstream(long j, Ae.d dVar) {
        if (this.nonScheduledRequests || Thread.currentThread() == get()) {
            dVar.request(j);
        } else {
            this.worker.a(new e0(j, 1, dVar));
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        lazySet(Thread.currentThread());
        Ae.b bVar = this.source;
        this.source = null;
        bVar.subscribe(this);
    }
}
