package io.reactivex.rxjava3.internal.operators.flowable;

import io.reactivex.rxjava3.exceptions.MissingBackpressureException;
import io.reactivex.rxjava3.internal.subscriptions.BasicIntQueueSubscription;
import io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import io.reactivex.rxjava3.operators.SpscArrayQueue;
import java.util.Iterator;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
final class FlowableFlattenIterable$FlattenIterableSubscriber<T, R> extends BasicIntQueueSubscription<R> implements Nb.i {
    private static final long serialVersionUID = -3096000382929934955L;
    volatile boolean cancelled;
    int consumed;
    Iterator<? extends R> current;
    volatile boolean done;
    final Ae.c downstream;
    int fusionMode;
    final int limit;
    final Ob.h mapper;
    final int prefetch;
    io.reactivex.rxjava3.operators.g queue;
    Ae.d upstream;
    final AtomicReference<Throwable> error = new AtomicReference<>();
    final AtomicLong requested = new AtomicLong();

    public FlowableFlattenIterable$FlattenIterableSubscriber(Ae.c cVar, Ob.h hVar, int i3) {
        this.downstream = cVar;
        this.mapper = hVar;
        this.prefetch = i3;
        this.limit = i3 - (i3 >> 2);
    }

    @Override // io.reactivex.rxjava3.internal.subscriptions.BasicIntQueueSubscription, Ae.d
    public void cancel() {
        if (this.cancelled) {
            return;
        }
        this.cancelled = true;
        this.upstream.cancel();
        if (getAndIncrement() == 0) {
            this.queue.clear();
        }
    }

    public boolean checkTerminated(boolean z10, boolean z11, Ae.c cVar, io.reactivex.rxjava3.operators.g gVar) {
        if (this.cancelled) {
            this.current = null;
            gVar.clear();
            return true;
        }
        if (!z10) {
            return false;
        }
        if (this.error.get() == null) {
            if (!z11) {
                return false;
            }
            cVar.onComplete();
            return true;
        }
        Throwable thD = io.reactivex.rxjava3.internal.util.d.d(this.error);
        this.current = null;
        gVar.clear();
        cVar.onError(thD);
        return true;
    }

    @Override // io.reactivex.rxjava3.internal.subscriptions.BasicIntQueueSubscription, io.reactivex.rxjava3.operators.g
    public void clear() {
        this.current = null;
        this.queue.clear();
    }

    public void consumedOne(boolean z10) {
        if (z10) {
            int i3 = this.consumed + 1;
            if (i3 != this.limit) {
                this.consumed = i3;
            } else {
                this.consumed = 0;
                this.upstream.request(i3);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:70:0x0127 A[PHI: r6
  0x0127: PHI (r6v4 java.util.Iterator<? extends R>) = (r6v3 java.util.Iterator<? extends R>), (r6v6 java.util.Iterator<? extends R>) binds: [B:31:0x0081, B:68:0x0122] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:89:0x012e A[SYNTHETIC] */
    public void drain() {
        if (getAndIncrement() != 0) {
            return;
        }
        Ae.c cVar = this.downstream;
        io.reactivex.rxjava3.operators.g gVar = this.queue;
        boolean z10 = true;
        boolean z11 = this.fusionMode != 1;
        Iterator<? extends R> it = this.current;
        int iAddAndGet = 1;
        while (true) {
            if (it == null) {
                boolean z12 = this.done;
                try {
                    Object objPoll = gVar.poll();
                    if (checkTerminated(z12, objPoll == null ? z10 : false, cVar, gVar)) {
                        return;
                    }
                    if (objPoll != null) {
                        try {
                            it = ((Iterable) this.mapper.apply(objPoll)).iterator();
                            if (it.hasNext()) {
                                this.current = it;
                            } else {
                                consumedOne(z11);
                                it = null;
                            }
                        } catch (Throwable th) {
                            com.facebook.imagepipeline.nativecode.b.j0(th);
                            this.upstream.cancel();
                            io.reactivex.rxjava3.internal.util.d.a(this.error, th);
                            cVar.onError(io.reactivex.rxjava3.internal.util.d.d(this.error));
                            return;
                        }
                    }
                } catch (Throwable th2) {
                    com.facebook.imagepipeline.nativecode.b.j0(th2);
                    this.upstream.cancel();
                    io.reactivex.rxjava3.internal.util.d.a(this.error, th2);
                    Throwable thD = io.reactivex.rxjava3.internal.util.d.d(this.error);
                    this.current = null;
                    gVar.clear();
                    cVar.onError(thD);
                    return;
                }
            }
            if (it != null) {
                long j = this.requested.get();
                long j2 = 0;
                while (j2 != j) {
                    if (checkTerminated(this.done, false, cVar, gVar)) {
                        return;
                    }
                    try {
                        R next = it.next();
                        Objects.requireNonNull(next, "The iterator returned a null value");
                        cVar.onNext(next);
                        if (checkTerminated(this.done, false, cVar, gVar)) {
                            return;
                        }
                        j2++;
                        try {
                            if (!it.hasNext()) {
                                consumedOne(z11);
                                this.current = null;
                                it = null;
                                break;
                            }
                        } catch (Throwable th3) {
                            com.facebook.imagepipeline.nativecode.b.j0(th3);
                            this.current = null;
                            this.upstream.cancel();
                            io.reactivex.rxjava3.internal.util.d.a(this.error, th3);
                            cVar.onError(io.reactivex.rxjava3.internal.util.d.d(this.error));
                            return;
                        }
                    } catch (Throwable th4) {
                        com.facebook.imagepipeline.nativecode.b.j0(th4);
                        this.current = null;
                        this.upstream.cancel();
                        io.reactivex.rxjava3.internal.util.d.a(this.error, th4);
                        cVar.onError(io.reactivex.rxjava3.internal.util.d.d(this.error));
                        return;
                    }
                }
                if (j2 == j) {
                    if (checkTerminated(this.done, gVar.isEmpty() && it == null, cVar, gVar)) {
                        return;
                    }
                }
                if (j2 != 0 && j != Long.MAX_VALUE) {
                    this.requested.addAndGet(-j2);
                }
                if (it != null) {
                    iAddAndGet = addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                }
            } else {
                iAddAndGet = addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            }
            z10 = true;
        }
    }

    @Override // io.reactivex.rxjava3.internal.subscriptions.BasicIntQueueSubscription, io.reactivex.rxjava3.operators.g
    public boolean isEmpty() {
        return this.current == null && this.queue.isEmpty();
    }

    @Override // Ae.c
    public void onComplete() {
        if (this.done) {
            return;
        }
        this.done = true;
        drain();
    }

    @Override // Ae.c
    public void onError(Throwable th) {
        if (this.done || !io.reactivex.rxjava3.internal.util.d.a(this.error, th)) {
            com.ugreen.unisdk.h6magic.custom.ota.a.V(th);
        } else {
            this.done = true;
            drain();
        }
    }

    @Override // Ae.c
    public void onNext(T t3) {
        if (this.done) {
            return;
        }
        if (this.fusionMode != 0 || this.queue.offer(t3)) {
            drain();
        } else {
            onError(new MissingBackpressureException("Queue is full?!"));
        }
    }

    @Override // Ae.c
    public void onSubscribe(Ae.d dVar) {
        if (SubscriptionHelper.validate(this.upstream, dVar)) {
            this.upstream = dVar;
            if (dVar instanceof io.reactivex.rxjava3.operators.d) {
                io.reactivex.rxjava3.operators.d dVar2 = (io.reactivex.rxjava3.operators.d) dVar;
                int iRequestFusion = dVar2.requestFusion(3);
                if (iRequestFusion == 1) {
                    this.fusionMode = iRequestFusion;
                    this.queue = dVar2;
                    this.done = true;
                    this.downstream.onSubscribe(this);
                    return;
                }
                if (iRequestFusion == 2) {
                    this.fusionMode = iRequestFusion;
                    this.queue = dVar2;
                    this.downstream.onSubscribe(this);
                    dVar.request(this.prefetch);
                    return;
                }
            }
            this.queue = new SpscArrayQueue(this.prefetch);
            this.downstream.onSubscribe(this);
            dVar.request(this.prefetch);
        }
    }

    @Override // io.reactivex.rxjava3.internal.subscriptions.BasicIntQueueSubscription, io.reactivex.rxjava3.operators.g
    public R poll() throws Throwable {
        Iterator<? extends R> it = this.current;
        while (it == null) {
            Object objPoll = this.queue.poll();
            if (objPoll != null) {
                it = ((Iterable) this.mapper.apply(objPoll)).iterator();
                if (it.hasNext()) {
                    this.current = it;
                    break;
                }
                it = null;
            } else {
                return null;
            }
        }
        R next = it.next();
        Objects.requireNonNull(next, "The iterator returned a null value");
        if (!it.hasNext()) {
            this.current = null;
        }
        return next;
    }

    @Override // io.reactivex.rxjava3.internal.subscriptions.BasicIntQueueSubscription, Ae.d
    public void request(long j) {
        if (SubscriptionHelper.validate(j)) {
            com.ugreen.unisdk.h6magic.custom.ota.a.d(this.requested, j);
            drain();
        }
    }

    @Override // io.reactivex.rxjava3.internal.subscriptions.BasicIntQueueSubscription, io.reactivex.rxjava3.operators.c
    public int requestFusion(int i3) {
        return ((i3 & 1) == 0 || this.fusionMode != 1) ? 0 : 1;
    }
}
