package io.reactivex.rxjava3.internal.jdk8;

import Ae.c;
import Ae.d;
import Nb.i;
import Ob.h;
import android.content.res.TypedArray;
import android.media.MediaDrm;
import android.media.MediaMetadataRetriever;
import com.facebook.imagepipeline.nativecode.b;
import io.reactivex.rxjava3.exceptions.MissingBackpressureException;
import io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import io.reactivex.rxjava3.internal.util.AtomicThrowable;
import io.reactivex.rxjava3.operators.SpscArrayQueue;
import io.reactivex.rxjava3.operators.g;
import java.util.Iterator;
import java.util.Objects;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.stream.Stream;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
final class FlowableFlatMapStream$FlatMapStreamSubscriber<T, R> extends AtomicInteger implements i, d {
    private static final long serialVersionUID = -5127032662980523968L;
    volatile boolean cancelled;
    int consumed;
    AutoCloseable currentCloseable;
    Iterator<? extends R> currentIterator;
    final c downstream;
    long emitted;
    final h mapper;
    final int prefetch;
    g queue;
    int sourceMode;
    d upstream;
    volatile boolean upstreamDone;
    final AtomicLong requested = new AtomicLong();
    final AtomicThrowable error = new AtomicThrowable();

    public FlowableFlatMapStream$FlatMapStreamSubscriber(c cVar, h hVar, int i3) {
        this.downstream = cVar;
        this.mapper = hVar;
        this.prefetch = i3;
    }

    @Override // Ae.d
    public void cancel() {
        this.cancelled = true;
        this.upstream.cancel();
        drain();
    }

    public void clearCurrentRethrowCloseError() throws Exception {
        boolean zIsTerminated;
        this.currentIterator = null;
        AutoCloseable autoCloseable = this.currentCloseable;
        this.currentCloseable = null;
        if (autoCloseable != null) {
            if (autoCloseable instanceof AutoCloseable) {
                autoCloseable.close();
                return;
            }
            if (!(autoCloseable instanceof ExecutorService)) {
                if (autoCloseable instanceof TypedArray) {
                    ((TypedArray) autoCloseable).recycle();
                    return;
                } else if (autoCloseable instanceof MediaMetadataRetriever) {
                    ((MediaMetadataRetriever) autoCloseable).release();
                    return;
                } else {
                    if (!(autoCloseable instanceof MediaDrm)) {
                        throw new IllegalArgumentException();
                    }
                    ((MediaDrm) autoCloseable).release();
                    return;
                }
            }
            ExecutorService executorService = (ExecutorService) autoCloseable;
            if (executorService == ForkJoinPool.commonPool() || (zIsTerminated = executorService.isTerminated())) {
                return;
            }
            executorService.shutdown();
            boolean z10 = false;
            while (!zIsTerminated) {
                try {
                    zIsTerminated = executorService.awaitTermination(1L, TimeUnit.DAYS);
                } catch (InterruptedException unused) {
                    if (!z10) {
                        executorService.shutdownNow();
                        z10 = true;
                    }
                }
            }
            if (z10) {
                Thread.currentThread().interrupt();
            }
        }
    }

    public void clearCurrentSuppressCloseError() {
        try {
            clearCurrentRethrowCloseError();
        } catch (Throwable th) {
            b.j0(th);
            com.ugreen.unisdk.h6magic.custom.ota.a.V(th);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0 */
    /* JADX WARN: Type inference failed for: r12v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r12v2 */
    /* JADX WARN: Type inference failed for: r16v0 */
    /* JADX WARN: Type inference failed for: r16v1 */
    /* JADX WARN: Type inference failed for: r16v2 */
    public void drain() {
        if (getAndIncrement() != 0) {
            return;
        }
        c cVar = this.downstream;
        g gVar = this.queue;
        AtomicThrowable atomicThrowable = this.error;
        Iterator<? extends R> it = this.currentIterator;
        long j = this.requested.get();
        long j2 = this.emitted;
        int i3 = this.prefetch;
        int i10 = i3 - (i3 >> 2);
        int i11 = 0;
        ?? r12 = 1;
        boolean z10 = this.sourceMode != 1;
        long j3 = j2;
        int iAddAndGet = 1;
        long j9 = j;
        Iterator<? extends R> it2 = it;
        while (true) {
            if (this.cancelled) {
                gVar.clear();
                clearCurrentSuppressCloseError();
            } else {
                boolean z11 = this.upstreamDone;
                if (atomicThrowable.get() != null) {
                    cVar.onError(atomicThrowable.get());
                    this.cancelled = r12;
                } else if (it2 == null) {
                    try {
                        Object objPoll = gVar.poll();
                        ?? r16 = objPoll == null ? r12 : i11;
                        if (z11 && r16 != 0) {
                            cVar.onComplete();
                            this.cancelled = r12;
                        } else if (r16 == 0) {
                            if (z10) {
                                int i12 = this.consumed + r12;
                                this.consumed = i12;
                                if (i12 == i10) {
                                    this.consumed = i11;
                                    this.upstream.request(i10);
                                }
                            }
                            try {
                                Object objApply = this.mapper.apply(objPoll);
                                Objects.requireNonNull(objApply, "The mapper returned a null Stream");
                                Stream stream = (Stream) objApply;
                                it2 = stream.iterator();
                                if (it2.hasNext()) {
                                    this.currentIterator = it2;
                                    this.currentCloseable = stream;
                                } else {
                                    it2 = null;
                                }
                            } catch (Throwable th) {
                                b.j0(th);
                                trySignalError(cVar, th);
                            }
                        }
                        if (it2 == null && j3 != j9) {
                            try {
                                R next = it2.next();
                                Objects.requireNonNull(next, "The Stream.Iterator returned a null value");
                                if (!this.cancelled) {
                                    cVar.onNext(next);
                                    j3++;
                                    if (!this.cancelled) {
                                        try {
                                            if (!it2.hasNext()) {
                                                try {
                                                    clearCurrentRethrowCloseError();
                                                    it2 = null;
                                                } catch (Throwable th2) {
                                                    th = th2;
                                                    it2 = null;
                                                    b.j0(th);
                                                    trySignalError(cVar, th);
                                                }
                                            }
                                        } catch (Throwable th3) {
                                            th = th3;
                                        }
                                    }
                                }
                            } catch (Throwable th4) {
                                b.j0(th4);
                                trySignalError(cVar, th4);
                            }
                        }
                    } catch (Throwable th5) {
                        b.j0(th5);
                        trySignalError(cVar, th5);
                    }
                } else if (it2 == null) {
                }
                i11 = 0;
                r12 = 1;
            }
            this.emitted = j3;
            iAddAndGet = addAndGet(-iAddAndGet);
            if (iAddAndGet == 0) {
                return;
            }
            j9 = this.requested.get();
            i11 = 0;
            r12 = 1;
        }
    }

    @Override // Ae.c
    public void onComplete() {
        this.upstreamDone = true;
        drain();
    }

    @Override // Ae.c
    public void onError(Throwable th) {
        if (!this.error.compareAndSet(null, th)) {
            com.ugreen.unisdk.h6magic.custom.ota.a.V(th);
        } else {
            this.upstreamDone = true;
            drain();
        }
    }

    @Override // Ae.c
    public void onNext(T t3) {
        if (this.sourceMode == 2 || this.queue.offer(t3)) {
            drain();
        } else {
            this.upstream.cancel();
            onError(new MissingBackpressureException("Queue full?!"));
        }
    }

    @Override // Ae.c
    public void onSubscribe(d dVar) {
        if (SubscriptionHelper.validate(this.upstream, dVar)) {
            this.upstream = dVar;
            if (dVar instanceof io.reactivex.rxjava3.operators.d) {
                io.reactivex.rxjava3.operators.d dVar2 = (io.reactivex.rxjava3.operators.d) dVar;
                int iRequestFusion = dVar2.requestFusion(7);
                if (iRequestFusion == 1) {
                    this.sourceMode = iRequestFusion;
                    this.queue = dVar2;
                    this.upstreamDone = true;
                    this.downstream.onSubscribe(this);
                    return;
                }
                if (iRequestFusion == 2) {
                    this.sourceMode = iRequestFusion;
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

    @Override // Ae.d
    public void request(long j) {
        if (SubscriptionHelper.validate(j)) {
            com.ugreen.unisdk.h6magic.custom.ota.a.d(this.requested, j);
            drain();
        }
    }

    public void trySignalError(c cVar, Throwable th) {
        if (!this.error.compareAndSet(null, th)) {
            com.ugreen.unisdk.h6magic.custom.ota.a.V(th);
            return;
        }
        this.upstream.cancel();
        this.cancelled = true;
        cVar.onError(th);
    }
}
