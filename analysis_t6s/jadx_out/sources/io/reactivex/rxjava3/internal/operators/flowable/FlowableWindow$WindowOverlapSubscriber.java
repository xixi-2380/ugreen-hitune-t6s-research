package io.reactivex.rxjava3.internal.operators.flowable;

import io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
final class FlowableWindow$WindowOverlapSubscriber<T> extends AtomicInteger implements Nb.i, Ae.d, Runnable {
    private static final long serialVersionUID = 2428527070996323976L;
    final int bufferSize;
    volatile boolean cancelled;
    volatile boolean done;
    final Ae.c downstream;
    Throwable error;
    final AtomicBoolean firstRequest;
    long index;
    final AtomicBoolean once;
    long produced;
    final io.reactivex.rxjava3.operators.h queue;
    final AtomicLong requested;
    final long size;
    final long skip;
    Ae.d upstream;
    final ArrayDeque<io.reactivex.rxjava3.processors.h> windows;
    final AtomicInteger wip;

    public FlowableWindow$WindowOverlapSubscriber(Ae.c cVar, long j, long j2, int i3) {
        super(1);
        this.downstream = cVar;
        this.size = j;
        this.skip = j2;
        this.queue = new io.reactivex.rxjava3.operators.h(i3);
        this.windows = new ArrayDeque<>();
        this.once = new AtomicBoolean();
        this.firstRequest = new AtomicBoolean();
        this.requested = new AtomicLong();
        this.wip = new AtomicInteger();
        this.bufferSize = i3;
    }

    @Override // Ae.d
    public void cancel() {
        this.cancelled = true;
        if (this.once.compareAndSet(false, true)) {
            run();
        }
        drain();
    }

    public boolean checkTerminated(boolean z10, boolean z11, Ae.c cVar, io.reactivex.rxjava3.operators.h hVar) {
        if (!z10) {
            return false;
        }
        Throwable th = this.error;
        if (th != null) {
            hVar.clear();
            cVar.onError(th);
            return true;
        }
        if (!z11) {
            return false;
        }
        cVar.onComplete();
        return true;
    }

    public void drain() {
        if (this.wip.getAndIncrement() != 0) {
            return;
        }
        Ae.c cVar = this.downstream;
        io.reactivex.rxjava3.operators.h hVar = this.queue;
        int iAddAndGet = 1;
        while (true) {
            if (this.cancelled) {
                while (true) {
                    io.reactivex.rxjava3.processors.h hVar2 = (io.reactivex.rxjava3.processors.h) hVar.poll();
                    if (hVar2 == null) {
                        break;
                    } else {
                        hVar2.onComplete();
                    }
                }
            } else {
                long j = this.requested.get();
                long j2 = 0;
                while (true) {
                    if (j2 != j) {
                        boolean z10 = this.done;
                        io.reactivex.rxjava3.processors.h hVar3 = (io.reactivex.rxjava3.processors.h) hVar.poll();
                        boolean z11 = hVar3 == null;
                        if (this.cancelled) {
                            continue;
                        } else {
                            if (checkTerminated(z10, z11, cVar, hVar)) {
                                return;
                            }
                            if (!z11) {
                                z zVar = new z(hVar3);
                                cVar.onNext(zVar);
                                if (zVar.f()) {
                                    hVar3.onComplete();
                                }
                                j2++;
                            }
                        }
                    }
                    if (j2 == j) {
                        if (this.cancelled) {
                            continue;
                        } else if (checkTerminated(this.done, hVar.isEmpty(), cVar, hVar)) {
                            return;
                        }
                    }
                    if (j2 != 0 && j != Long.MAX_VALUE) {
                        this.requested.addAndGet(-j2);
                    }
                }
            }
            iAddAndGet = this.wip.addAndGet(-iAddAndGet);
            if (iAddAndGet == 0) {
                return;
            }
        }
    }

    @Override // Ae.c
    public void onComplete() {
        Iterator<io.reactivex.rxjava3.processors.h> it = this.windows.iterator();
        while (it.hasNext()) {
            it.next().onComplete();
        }
        this.windows.clear();
        this.done = true;
        drain();
    }

    @Override // Ae.c
    public void onError(Throwable th) {
        Iterator<io.reactivex.rxjava3.processors.h> it = this.windows.iterator();
        while (it.hasNext()) {
            it.next().onError(th);
        }
        this.windows.clear();
        this.error = th;
        this.done = true;
        drain();
    }

    @Override // Ae.c
    public void onNext(T t3) {
        io.reactivex.rxjava3.processors.h hVarG;
        long j = this.index;
        if (j != 0 || this.cancelled) {
            hVarG = null;
        } else {
            getAndIncrement();
            hVarG = io.reactivex.rxjava3.processors.h.g(this.bufferSize, this);
            this.windows.offer(hVarG);
        }
        long j2 = j + 1;
        Iterator<io.reactivex.rxjava3.processors.h> it = this.windows.iterator();
        while (it.hasNext()) {
            it.next().onNext(t3);
        }
        if (hVarG != null) {
            this.queue.offer(hVarG);
            drain();
        }
        long j3 = this.produced + 1;
        if (j3 == this.size) {
            this.produced = j3 - this.skip;
            io.reactivex.rxjava3.processors.h hVarPoll = this.windows.poll();
            if (hVarPoll != null) {
                hVarPoll.onComplete();
            }
        } else {
            this.produced = j3;
        }
        if (j2 == this.skip) {
            this.index = 0L;
        } else {
            this.index = j2;
        }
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
            com.ugreen.unisdk.h6magic.custom.ota.a.d(this.requested, j);
            if (this.firstRequest.get() || !this.firstRequest.compareAndSet(false, true)) {
                this.upstream.request(com.ugreen.unisdk.h6magic.custom.ota.a.T(this.skip, j));
            } else {
                this.upstream.request(com.ugreen.unisdk.h6magic.custom.ota.a.f(this.size, com.ugreen.unisdk.h6magic.custom.ota.a.T(this.skip, j - 1)));
            }
            drain();
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        if (decrementAndGet() == 0) {
            this.upstream.cancel();
        }
    }
}
