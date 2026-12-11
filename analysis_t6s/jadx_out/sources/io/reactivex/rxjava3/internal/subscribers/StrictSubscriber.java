package io.reactivex.rxjava3.internal.subscribers;

import Ae.c;
import Ae.d;
import Nb.i;
import androidx.compose.foundation.text.o;
import io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import io.reactivex.rxjava3.internal.util.AtomicThrowable;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import p078fc.b;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public class StrictSubscriber<T> extends AtomicInteger implements i, d {
    private static final long serialVersionUID = -4945028590049415624L;
    volatile boolean done;
    final c downstream;
    final AtomicThrowable error = new AtomicThrowable();
    final AtomicLong requested = new AtomicLong();
    final AtomicReference<d> upstream = new AtomicReference<>();
    final AtomicBoolean once = new AtomicBoolean();

    public StrictSubscriber(c cVar) {
        this.downstream = cVar;
    }

    @Override // Ae.d
    public void cancel() {
        if (this.done) {
            return;
        }
        SubscriptionHelper.cancel(this.upstream);
    }

    @Override // Ae.c
    public void onComplete() {
        this.done = true;
        b.K(this.downstream, this, this.error);
    }

    @Override // Ae.c
    public void onError(Throwable th) {
        this.done = true;
        b.M(this.downstream, th, this, this.error);
    }

    @Override // Ae.c
    public void onNext(T t3) {
        b.R(this.downstream, t3, this, this.error);
    }

    @Override // Ae.c
    public void onSubscribe(d dVar) {
        if (this.once.compareAndSet(false, true)) {
            this.downstream.onSubscribe(this);
            SubscriptionHelper.deferredSetOnce(this.upstream, this.requested, dVar);
        } else {
            dVar.cancel();
            cancel();
            onError(new IllegalStateException("§2.12 violated: onSubscribe must be called at most once"));
        }
    }

    @Override // Ae.d
    public void request(long j) {
        if (j > 0) {
            SubscriptionHelper.deferredRequest(this.upstream, this.requested, j);
        } else {
            cancel();
            onError(new IllegalArgumentException(o.i(j, "§3.9 violated: positive request amount required but it was ")));
        }
    }
}
