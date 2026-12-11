package io.reactivex.rxjava3.internal.operators.flowable;

import io.reactivex.rxjava3.exceptions.MissingBackpressureException;
import io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import io.reactivex.rxjava3.operators.SpscArrayQueue;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
final class FlowablePublish$PublishConnection<T> extends AtomicInteger implements Nb.i, io.reactivex.rxjava3.disposables.b {
    static final FlowablePublish$InnerSubscription[] EMPTY = new FlowablePublish$InnerSubscription[0];
    static final FlowablePublish$InnerSubscription[] TERMINATED = new FlowablePublish$InnerSubscription[0];
    private static final long serialVersionUID = -1672047311619175801L;
    final int bufferSize;
    int consumed;
    final AtomicReference<FlowablePublish$PublishConnection<T>> current;
    volatile boolean done;
    Throwable error;
    volatile io.reactivex.rxjava3.operators.g queue;
    int sourceMode;
    final AtomicReference<Ae.d> upstream = new AtomicReference<>();
    final AtomicBoolean connect = new AtomicBoolean();
    final AtomicReference<FlowablePublish$InnerSubscription<T>[]> subscribers = new AtomicReference<>(EMPTY);

    public FlowablePublish$PublishConnection(AtomicReference<FlowablePublish$PublishConnection<T>> atomicReference, int i3) {
        this.current = atomicReference;
        this.bufferSize = i3;
    }

    public boolean add(FlowablePublish$InnerSubscription<T> flowablePublish$InnerSubscription) {
        while (true) {
            FlowablePublish$InnerSubscription<T>[] flowablePublish$InnerSubscriptionArr = this.subscribers.get();
            if (flowablePublish$InnerSubscriptionArr == TERMINATED) {
                return false;
            }
            int length = flowablePublish$InnerSubscriptionArr.length;
            FlowablePublish$InnerSubscription<T>[] flowablePublish$InnerSubscriptionArr2 = new FlowablePublish$InnerSubscription[length + 1];
            System.arraycopy(flowablePublish$InnerSubscriptionArr, 0, flowablePublish$InnerSubscriptionArr2, 0, length);
            flowablePublish$InnerSubscriptionArr2[length] = flowablePublish$InnerSubscription;
            AtomicReference<FlowablePublish$InnerSubscription<T>[]> atomicReference = this.subscribers;
            while (!atomicReference.compareAndSet(flowablePublish$InnerSubscriptionArr, flowablePublish$InnerSubscriptionArr2)) {
                if (atomicReference.get() != flowablePublish$InnerSubscriptionArr) {
                }
            }
            return true;
        }
    }

    public boolean checkTerminated(boolean z10, boolean z11) {
        if (!z10 || !z11) {
            return false;
        }
        Throwable th = this.error;
        if (th != null) {
            signalError(th);
            return true;
        }
        for (FlowablePublish$InnerSubscription<T> flowablePublish$InnerSubscription : this.subscribers.getAndSet(TERMINATED)) {
            if (!flowablePublish$InnerSubscription.isCancelled()) {
                flowablePublish$InnerSubscription.downstream.onComplete();
            }
        }
        return true;
    }

    @Override // io.reactivex.rxjava3.disposables.b
    public void dispose() {
        this.subscribers.getAndSet(TERMINATED);
        AtomicReference<FlowablePublish$PublishConnection<T>> atomicReference = this.current;
        while (!atomicReference.compareAndSet(this, null) && atomicReference.get() == this) {
        }
        SubscriptionHelper.cancel(this.upstream);
    }

    public void drain() {
        if (getAndIncrement() != 0) {
            return;
        }
        io.reactivex.rxjava3.operators.g gVar = this.queue;
        int i3 = this.consumed;
        int i10 = this.bufferSize;
        int i11 = i10 - (i10 >> 2);
        boolean z10 = this.sourceMode != 1;
        io.reactivex.rxjava3.operators.g gVar2 = gVar;
        int i12 = i3;
        int iAddAndGet = 1;
        while (true) {
            if (gVar2 != null) {
                FlowablePublish$InnerSubscription<T>[] flowablePublish$InnerSubscriptionArr = this.subscribers.get();
                long jMin = Long.MAX_VALUE;
                boolean z11 = false;
                for (FlowablePublish$InnerSubscription<T> flowablePublish$InnerSubscription : flowablePublish$InnerSubscriptionArr) {
                    long j = flowablePublish$InnerSubscription.get();
                    if (j != Long.MIN_VALUE) {
                        jMin = Math.min(j - flowablePublish$InnerSubscription.emitted, jMin);
                        z11 = true;
                    }
                }
                long j2 = 0;
                if (!z11) {
                    jMin = 0;
                }
                while (true) {
                    if (jMin != j2) {
                        boolean z12 = this.done;
                        try {
                            Object objPoll = gVar2.poll();
                            boolean z13 = objPoll == null;
                            if (checkTerminated(z12, z13)) {
                                return;
                            }
                            if (!z13) {
                                for (FlowablePublish$InnerSubscription<T> flowablePublish$InnerSubscription2 : flowablePublish$InnerSubscriptionArr) {
                                    if (!flowablePublish$InnerSubscription2.isCancelled()) {
                                        flowablePublish$InnerSubscription2.downstream.onNext(objPoll);
                                        flowablePublish$InnerSubscription2.emitted++;
                                    }
                                }
                                if (z10 && (i12 = i12 + 1) == i11) {
                                    this.upstream.get().request(i11);
                                    i12 = 0;
                                }
                                jMin--;
                                if (flowablePublish$InnerSubscriptionArr == this.subscribers.get()) {
                                    j2 = 0;
                                }
                            }
                        } catch (Throwable th) {
                            com.facebook.imagepipeline.nativecode.b.j0(th);
                            this.upstream.get().cancel();
                            gVar2.clear();
                            this.done = true;
                            signalError(th);
                            return;
                        }
                    }
                    if (checkTerminated(this.done, gVar2.isEmpty())) {
                        return;
                    }
                }
            }
            this.consumed = i12;
            iAddAndGet = addAndGet(-iAddAndGet);
            if (iAddAndGet == 0) {
                return;
            }
            if (gVar2 == null) {
                gVar2 = this.queue;
            }
        }
    }

    @Override // io.reactivex.rxjava3.disposables.b
    public boolean isDisposed() {
        return this.subscribers.get() == TERMINATED;
    }

    @Override // Ae.c
    public void onComplete() {
        this.done = true;
        drain();
    }

    @Override // Ae.c
    public void onError(Throwable th) {
        if (this.done) {
            com.ugreen.unisdk.h6magic.custom.ota.a.V(th);
            return;
        }
        this.error = th;
        this.done = true;
        drain();
    }

    @Override // Ae.c
    public void onNext(T t3) {
        if (this.sourceMode != 0 || this.queue.offer(t3)) {
            drain();
        } else {
            onError(new MissingBackpressureException("Prefetch queue is full?!"));
        }
    }

    @Override // Ae.c
    public void onSubscribe(Ae.d dVar) {
        if (SubscriptionHelper.setOnce(this.upstream, dVar)) {
            if (dVar instanceof io.reactivex.rxjava3.operators.d) {
                io.reactivex.rxjava3.operators.d dVar2 = (io.reactivex.rxjava3.operators.d) dVar;
                int iRequestFusion = dVar2.requestFusion(7);
                if (iRequestFusion == 1) {
                    this.sourceMode = iRequestFusion;
                    this.queue = dVar2;
                    this.done = true;
                    drain();
                    return;
                }
                if (iRequestFusion == 2) {
                    this.sourceMode = iRequestFusion;
                    this.queue = dVar2;
                    dVar.request(this.bufferSize);
                    return;
                }
            }
            this.queue = new SpscArrayQueue(this.bufferSize);
            dVar.request(this.bufferSize);
        }
    }

    public void remove(FlowablePublish$InnerSubscription<T> flowablePublish$InnerSubscription) {
        FlowablePublish$InnerSubscription<T>[] flowablePublish$InnerSubscriptionArr;
        while (true) {
            FlowablePublish$InnerSubscription<T>[] flowablePublish$InnerSubscriptionArr2 = this.subscribers.get();
            int length = flowablePublish$InnerSubscriptionArr2.length;
            if (length == 0) {
                return;
            }
            int i3 = 0;
            while (true) {
                if (i3 >= length) {
                    i3 = -1;
                    break;
                } else if (flowablePublish$InnerSubscriptionArr2[i3] == flowablePublish$InnerSubscription) {
                    break;
                } else {
                    i3++;
                }
            }
            if (i3 < 0) {
                return;
            }
            if (length == 1) {
                flowablePublish$InnerSubscriptionArr = EMPTY;
            } else {
                FlowablePublish$InnerSubscription<T>[] flowablePublish$InnerSubscriptionArr3 = new FlowablePublish$InnerSubscription[length - 1];
                System.arraycopy(flowablePublish$InnerSubscriptionArr2, 0, flowablePublish$InnerSubscriptionArr3, 0, i3);
                System.arraycopy(flowablePublish$InnerSubscriptionArr2, i3 + 1, flowablePublish$InnerSubscriptionArr3, i3, (length - i3) - 1);
                flowablePublish$InnerSubscriptionArr = flowablePublish$InnerSubscriptionArr3;
            }
            AtomicReference<FlowablePublish$InnerSubscription<T>[]> atomicReference = this.subscribers;
            while (!atomicReference.compareAndSet(flowablePublish$InnerSubscriptionArr2, flowablePublish$InnerSubscriptionArr)) {
                if (atomicReference.get() != flowablePublish$InnerSubscriptionArr2) {
                }
            }
            return;
        }
    }

    public void signalError(Throwable th) {
        for (FlowablePublish$InnerSubscription<T> flowablePublish$InnerSubscription : this.subscribers.getAndSet(TERMINATED)) {
            if (!flowablePublish$InnerSubscription.isCancelled()) {
                flowablePublish$InnerSubscription.downstream.onError(th);
            }
        }
    }
}
