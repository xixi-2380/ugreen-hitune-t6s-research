package io.reactivex.rxjava3.internal.subscribers;

import Ae.d;
import Nb.i;
import io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import io.reactivex.rxjava3.operators.SpscArrayQueue;
import io.reactivex.rxjava3.operators.g;
import io.reactivex.rxjava3.operators.h;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class InnerQueuedSubscriber<T> extends AtomicReference<d> implements i, d {
    private static final long serialVersionUID = 22876611072430776L;
    volatile boolean done;
    int fusionMode;
    final int limit;
    final a parent;
    final int prefetch;
    long produced;
    volatile g queue;

    public InnerQueuedSubscriber(a aVar, int i3) {
        this.parent = aVar;
        this.prefetch = i3;
        this.limit = i3 - (i3 >> 2);
    }

    @Override // Ae.d
    public void cancel() {
        SubscriptionHelper.cancel(this);
    }

    public boolean isDone() {
        return this.done;
    }

    @Override // Ae.c
    public void onComplete() {
        this.parent.innerComplete(this);
    }

    @Override // Ae.c
    public void onError(Throwable th) {
        this.parent.innerError(this, th);
    }

    @Override // Ae.c
    public void onNext(T t3) {
        if (this.fusionMode == 0) {
            this.parent.innerNext(this, t3);
        } else {
            this.parent.drain();
        }
    }

    @Override // Ae.c
    public void onSubscribe(d dVar) {
        if (SubscriptionHelper.setOnce(this, dVar)) {
            if (dVar instanceof io.reactivex.rxjava3.operators.d) {
                io.reactivex.rxjava3.operators.d dVar2 = (io.reactivex.rxjava3.operators.d) dVar;
                int iRequestFusion = dVar2.requestFusion(3);
                if (iRequestFusion == 1) {
                    this.fusionMode = iRequestFusion;
                    this.queue = dVar2;
                    this.done = true;
                    this.parent.innerComplete(this);
                    return;
                }
                if (iRequestFusion == 2) {
                    this.fusionMode = iRequestFusion;
                    this.queue = dVar2;
                    int i3 = this.prefetch;
                    dVar.request(i3 >= 0 ? i3 : Long.MAX_VALUE);
                    return;
                }
            }
            int i10 = this.prefetch;
            this.queue = i10 < 0 ? new h(-i10) : new SpscArrayQueue(i10);
            int i11 = this.prefetch;
            dVar.request(i11 >= 0 ? i11 : Long.MAX_VALUE);
        }
    }

    public g queue() {
        return this.queue;
    }

    @Override // Ae.d
    public void request(long j) {
        if (this.fusionMode != 1) {
            long j2 = this.produced + j;
            if (j2 < this.limit) {
                this.produced = j2;
            } else {
                this.produced = 0L;
                get().request(j2);
            }
        }
    }

    public void setDone() {
        this.done = true;
    }
}
