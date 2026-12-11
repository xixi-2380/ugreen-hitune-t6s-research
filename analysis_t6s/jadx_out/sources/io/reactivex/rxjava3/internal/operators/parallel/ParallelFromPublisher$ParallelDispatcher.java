package io.reactivex.rxjava3.internal.operators.parallel;

import Ae.c;
import Ae.d;
import Nb.i;
import com.facebook.imagepipeline.nativecode.b;
import io.reactivex.rxjava3.exceptions.MissingBackpressureException;
import io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import io.reactivex.rxjava3.operators.SpscArrayQueue;
import io.reactivex.rxjava3.operators.g;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLongArray;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
final class ParallelFromPublisher$ParallelDispatcher<T> extends AtomicInteger implements i {
    private static final long serialVersionUID = -4470634016609963609L;
    volatile boolean cancelled;
    volatile boolean done;
    final long[] emissions;
    Throwable error;
    int index;
    final int limit;
    final int prefetch;
    int produced;
    g queue;
    final AtomicLongArray requests;
    int sourceMode;
    final AtomicInteger subscriberCount = new AtomicInteger();
    final c[] subscribers;
    d upstream;

    public ParallelFromPublisher$ParallelDispatcher(c[] cVarArr, int i3) {
        this.subscribers = cVarArr;
        this.prefetch = i3;
        this.limit = i3 - (i3 >> 2);
        int length = cVarArr.length;
        int i10 = length + length;
        AtomicLongArray atomicLongArray = new AtomicLongArray(i10 + 1);
        this.requests = atomicLongArray;
        atomicLongArray.lazySet(i10, length);
        this.emissions = new long[length];
    }

    public void cancel(int i3) {
        if (this.requests.decrementAndGet(i3) == 0) {
            this.cancelled = true;
            this.upstream.cancel();
            if (getAndIncrement() == 0) {
                this.queue.clear();
            }
        }
    }

    public void drain() {
        if (getAndIncrement() != 0) {
            return;
        }
        if (this.sourceMode == 1) {
            drainSync();
        } else {
            drainAsync();
        }
    }

    public void drainAsync() {
        Throwable th;
        g gVar = this.queue;
        c[] cVarArr = this.subscribers;
        AtomicLongArray atomicLongArray = this.requests;
        long[] jArr = this.emissions;
        int length = jArr.length;
        int i3 = this.index;
        int i10 = this.produced;
        int iAddAndGet = 1;
        while (true) {
            int i11 = 0;
            int i12 = 0;
            do {
                if (this.cancelled) {
                    gVar.clear();
                    return;
                }
                boolean z10 = this.done;
                if (z10 && (th = this.error) != null) {
                    gVar.clear();
                    int length2 = cVarArr.length;
                    while (i11 < length2) {
                        cVarArr[i11].onError(th);
                        i11++;
                    }
                    return;
                }
                boolean zIsEmpty = gVar.isEmpty();
                if (z10 && zIsEmpty) {
                    int length3 = cVarArr.length;
                    while (i11 < length3) {
                        cVarArr[i11].onComplete();
                        i11++;
                    }
                    return;
                }
                if (zIsEmpty) {
                    break;
                }
                long j = atomicLongArray.get(i3);
                long j2 = jArr[i3];
                if (j == j2 || atomicLongArray.get(length + i3) != 0) {
                    i12++;
                } else {
                    try {
                        Object objPoll = gVar.poll();
                        if (objPoll == null) {
                            break;
                        }
                        cVarArr[i3].onNext(objPoll);
                        jArr[i3] = j2 + 1;
                        i10++;
                        if (i10 == this.limit) {
                            this.upstream.request(i10);
                            i10 = 0;
                        }
                        i12 = 0;
                    } catch (Throwable th2) {
                        b.j0(th2);
                        this.upstream.cancel();
                        int length4 = cVarArr.length;
                        while (i11 < length4) {
                            cVarArr[i11].onError(th2);
                            i11++;
                        }
                        return;
                    }
                }
                i3++;
                if (i3 == length) {
                    i3 = 0;
                }
            } while (i12 != length);
            int i13 = get();
            if (i13 == iAddAndGet) {
                this.index = i3;
                this.produced = i10;
                iAddAndGet = addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            } else {
                iAddAndGet = i13;
            }
        }
    }

    public void drainSync() {
        g gVar = this.queue;
        c[] cVarArr = this.subscribers;
        AtomicLongArray atomicLongArray = this.requests;
        long[] jArr = this.emissions;
        int length = jArr.length;
        int i3 = this.index;
        int iAddAndGet = 1;
        while (true) {
            int i10 = 0;
            int i11 = 0;
            do {
                if (this.cancelled) {
                    gVar.clear();
                    return;
                }
                if (gVar.isEmpty()) {
                    int length2 = cVarArr.length;
                    while (i10 < length2) {
                        cVarArr[i10].onComplete();
                        i10++;
                    }
                    return;
                }
                long j = atomicLongArray.get(i3);
                long j2 = jArr[i3];
                if (j == j2 || atomicLongArray.get(length + i3) != 0) {
                    i11++;
                } else {
                    try {
                        Object objPoll = gVar.poll();
                        if (objPoll == null) {
                            int length3 = cVarArr.length;
                            while (i10 < length3) {
                                cVarArr[i10].onComplete();
                                i10++;
                            }
                            return;
                        }
                        cVarArr[i3].onNext(objPoll);
                        jArr[i3] = j2 + 1;
                        i11 = 0;
                    } catch (Throwable th) {
                        b.j0(th);
                        this.upstream.cancel();
                        int length4 = cVarArr.length;
                        while (i10 < length4) {
                            cVarArr[i10].onError(th);
                            i10++;
                        }
                        return;
                    }
                }
                i3++;
                if (i3 == length) {
                    i3 = 0;
                }
            } while (i11 != length);
            int i12 = get();
            if (i12 == iAddAndGet) {
                this.index = i3;
                iAddAndGet = addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            } else {
                iAddAndGet = i12;
            }
        }
    }

    @Override // Ae.c
    public void onComplete() {
        this.done = true;
        drain();
    }

    @Override // Ae.c
    public void onError(Throwable th) {
        this.error = th;
        this.done = true;
        drain();
    }

    @Override // Ae.c
    public void onNext(T t3) {
        if (this.sourceMode != 0 || this.queue.offer(t3)) {
            drain();
        } else {
            this.upstream.cancel();
            onError(new MissingBackpressureException("Queue is full?"));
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
                    this.done = true;
                    setupSubscribers();
                    drain();
                    return;
                }
                if (iRequestFusion == 2) {
                    this.sourceMode = iRequestFusion;
                    this.queue = dVar2;
                    setupSubscribers();
                    dVar.request(this.prefetch);
                    return;
                }
            }
            this.queue = new SpscArrayQueue(this.prefetch);
            setupSubscribers();
            dVar.request(this.prefetch);
        }
    }

    public void setupSubscribers() {
        c[] cVarArr = this.subscribers;
        int length = cVarArr.length;
        int i3 = 0;
        while (i3 < length) {
            int i10 = i3 + 1;
            this.subscriberCount.lazySet(i10);
            cVarArr[i3].onSubscribe(new a(this, i3, length));
            i3 = i10;
        }
    }
}
