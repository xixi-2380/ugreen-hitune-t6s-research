package io.reactivex.rxjava3.internal.operators.flowable;

import io.reactivex.rxjava3.exceptions.MissingBackpressureException;
import io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import io.reactivex.rxjava3.operators.SpscArrayQueue;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
final class FlowableSequenceEqual$EqualSubscriber<T> extends AtomicReference<Ae.d> implements Nb.i {
    private static final long serialVersionUID = 4804128302091633067L;
    volatile boolean done;
    final int limit;
    final A parent;
    final int prefetch;
    long produced;
    volatile io.reactivex.rxjava3.operators.g queue;
    int sourceMode;

    public FlowableSequenceEqual$EqualSubscriber(A a2, int i3) {
        this.parent = a2;
        this.limit = i3 - (i3 >> 2);
        this.prefetch = i3;
    }

    public void cancel() {
        SubscriptionHelper.cancel(this);
    }

    public void clear() {
        io.reactivex.rxjava3.operators.g gVar = this.queue;
        if (gVar != null) {
            gVar.clear();
        }
    }

    @Override // Ae.c
    public void onComplete() {
        this.done = true;
        this.parent.drain();
    }

    @Override // Ae.c
    public void onError(Throwable th) {
        this.parent.innerError(th);
    }

    @Override // Ae.c
    public void onNext(T t3) {
        if (this.sourceMode != 0 || this.queue.offer(t3)) {
            this.parent.drain();
        } else {
            onError(new MissingBackpressureException());
        }
    }

    @Override // Ae.c
    public void onSubscribe(Ae.d dVar) {
        if (SubscriptionHelper.setOnce(this, dVar)) {
            if (dVar instanceof io.reactivex.rxjava3.operators.d) {
                io.reactivex.rxjava3.operators.d dVar2 = (io.reactivex.rxjava3.operators.d) dVar;
                int iRequestFusion = dVar2.requestFusion(3);
                if (iRequestFusion == 1) {
                    this.sourceMode = iRequestFusion;
                    this.queue = dVar2;
                    this.done = true;
                    this.parent.drain();
                    return;
                }
                if (iRequestFusion == 2) {
                    this.sourceMode = iRequestFusion;
                    this.queue = dVar2;
                    dVar.request(this.prefetch);
                    return;
                }
            }
            this.queue = new SpscArrayQueue(this.prefetch);
            dVar.request(this.prefetch);
        }
    }

    public void request() {
        if (this.sourceMode != 1) {
            long j = this.produced + 1;
            if (j < this.limit) {
                this.produced = j;
            } else {
                this.produced = 0L;
                get().request(j);
            }
        }
    }
}
