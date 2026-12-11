package io.reactivex.rxjava3.internal.operators.flowable;

import io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import io.reactivex.rxjava3.internal.util.AtomicThrowable;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
final class FlowableSwitchMap$SwitchMapSubscriber<T, R> extends AtomicInteger implements Nb.i, Ae.d {
    static final FlowableSwitchMap$SwitchMapInnerSubscriber<Object, Object> CANCELLED;
    private static final long serialVersionUID = -3491074160481096299L;
    final int bufferSize;
    volatile boolean cancelled;
    final boolean delayErrors;
    volatile boolean done;
    final Ae.c downstream;
    final Ob.h mapper;
    volatile long unique;
    Ae.d upstream;
    final AtomicReference<FlowableSwitchMap$SwitchMapInnerSubscriber<T, R>> active = new AtomicReference<>();
    final AtomicLong requested = new AtomicLong();
    final AtomicThrowable errors = new AtomicThrowable();

    static {
        FlowableSwitchMap$SwitchMapInnerSubscriber<Object, Object> flowableSwitchMap$SwitchMapInnerSubscriber = new FlowableSwitchMap$SwitchMapInnerSubscriber<>(null, -1L, 1);
        CANCELLED = flowableSwitchMap$SwitchMapInnerSubscriber;
        flowableSwitchMap$SwitchMapInnerSubscriber.cancel();
    }

    public FlowableSwitchMap$SwitchMapSubscriber(Ae.c cVar, Ob.h hVar, int i3, boolean z10) {
        this.downstream = cVar;
        this.mapper = hVar;
        this.bufferSize = i3;
        this.delayErrors = z10;
    }

    @Override // Ae.d
    public void cancel() {
        if (this.cancelled) {
            return;
        }
        this.cancelled = true;
        this.upstream.cancel();
        disposeInner();
        this.errors.tryTerminateAndReport();
    }

    public void disposeInner() {
        AtomicReference<FlowableSwitchMap$SwitchMapInnerSubscriber<T, R>> atomicReference = this.active;
        FlowableSwitchMap$SwitchMapInnerSubscriber<Object, Object> flowableSwitchMap$SwitchMapInnerSubscriber = CANCELLED;
        FlowableSwitchMap$SwitchMapInnerSubscriber<T, R> andSet = atomicReference.getAndSet((FlowableSwitchMap$SwitchMapInnerSubscriber<T, R>) flowableSwitchMap$SwitchMapInnerSubscriber);
        if (andSet == flowableSwitchMap$SwitchMapInnerSubscriber || andSet == null) {
            return;
        }
        andSet.cancel();
    }

    public void drain() {
        boolean z10;
        long j;
        Object objPoll;
        if (getAndIncrement() != 0) {
            return;
        }
        Ae.c cVar = this.downstream;
        int iAddAndGet = 1;
        while (!this.cancelled) {
            if (this.done) {
                if (this.delayErrors) {
                    if (this.active.get() == null) {
                        this.errors.tryTerminateConsumer(cVar);
                        return;
                    }
                } else if (this.errors.get() != null) {
                    disposeInner();
                    this.errors.tryTerminateConsumer(cVar);
                    return;
                } else if (this.active.get() == null) {
                    cVar.onComplete();
                    return;
                }
            }
            FlowableSwitchMap$SwitchMapInnerSubscriber<T, R> flowableSwitchMap$SwitchMapInnerSubscriber = this.active.get();
            io.reactivex.rxjava3.operators.g gVar = flowableSwitchMap$SwitchMapInnerSubscriber != null ? flowableSwitchMap$SwitchMapInnerSubscriber.queue : null;
            if (gVar != null) {
                long j2 = this.requested.get();
                long j3 = 0;
                while (true) {
                    z10 = false;
                    if (j3 == j2) {
                        j = 0;
                        break;
                    }
                    if (!this.cancelled) {
                        boolean z11 = flowableSwitchMap$SwitchMapInnerSubscriber.done;
                        try {
                            objPoll = gVar.poll();
                        } catch (Throwable th) {
                            com.facebook.imagepipeline.nativecode.b.j0(th);
                            flowableSwitchMap$SwitchMapInnerSubscriber.cancel();
                            this.errors.tryAddThrowableOrReport(th);
                            objPoll = null;
                            z11 = true;
                        }
                        boolean z12 = objPoll == null;
                        j = 0;
                        if (flowableSwitchMap$SwitchMapInnerSubscriber == this.active.get()) {
                            if (z11) {
                                if (this.delayErrors) {
                                    if (z12) {
                                        AtomicReference<FlowableSwitchMap$SwitchMapInnerSubscriber<T, R>> atomicReference = this.active;
                                        while (!atomicReference.compareAndSet(flowableSwitchMap$SwitchMapInnerSubscriber, null) && atomicReference.get() == flowableSwitchMap$SwitchMapInnerSubscriber) {
                                        }
                                    }
                                } else if (this.errors.get() != null) {
                                    this.errors.tryTerminateConsumer(cVar);
                                    return;
                                } else if (z12) {
                                    AtomicReference<FlowableSwitchMap$SwitchMapInnerSubscriber<T, R>> atomicReference2 = this.active;
                                    while (!atomicReference2.compareAndSet(flowableSwitchMap$SwitchMapInnerSubscriber, null) && atomicReference2.get() == flowableSwitchMap$SwitchMapInnerSubscriber) {
                                    }
                                }
                            }
                            if (z12) {
                                break;
                            }
                            cVar.onNext(objPoll);
                            j3++;
                        }
                        z10 = true;
                        break;
                    }
                    return;
                }
                if (j3 == j2 && flowableSwitchMap$SwitchMapInnerSubscriber.done) {
                    if (this.delayErrors) {
                        if (gVar.isEmpty()) {
                            AtomicReference<FlowableSwitchMap$SwitchMapInnerSubscriber<T, R>> atomicReference3 = this.active;
                            while (!atomicReference3.compareAndSet(flowableSwitchMap$SwitchMapInnerSubscriber, null) && atomicReference3.get() == flowableSwitchMap$SwitchMapInnerSubscriber) {
                            }
                        }
                    } else if (this.errors.get() != null) {
                        disposeInner();
                        this.errors.tryTerminateConsumer(cVar);
                        return;
                    } else if (gVar.isEmpty()) {
                        AtomicReference<FlowableSwitchMap$SwitchMapInnerSubscriber<T, R>> atomicReference4 = this.active;
                        while (!atomicReference4.compareAndSet(flowableSwitchMap$SwitchMapInnerSubscriber, null) && atomicReference4.get() == flowableSwitchMap$SwitchMapInnerSubscriber) {
                        }
                    }
                }
                if (j3 != j && !this.cancelled) {
                    if (j2 != Long.MAX_VALUE) {
                        this.requested.addAndGet(-j3);
                    }
                    flowableSwitchMap$SwitchMapInnerSubscriber.request(j3);
                }
                if (z10) {
                    continue;
                }
            }
            iAddAndGet = addAndGet(-iAddAndGet);
            if (iAddAndGet == 0) {
                return;
            }
        }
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
        if (this.done || !this.errors.tryAddThrowable(th)) {
            com.ugreen.unisdk.h6magic.custom.ota.a.V(th);
            return;
        }
        if (!this.delayErrors) {
            disposeInner();
        }
        this.done = true;
        drain();
    }

    @Override // Ae.c
    public void onNext(T t3) {
        if (this.done) {
            return;
        }
        long j = this.unique + 1;
        this.unique = j;
        FlowableSwitchMap$SwitchMapInnerSubscriber<T, R> flowableSwitchMap$SwitchMapInnerSubscriber = this.active.get();
        if (flowableSwitchMap$SwitchMapInnerSubscriber != null) {
            flowableSwitchMap$SwitchMapInnerSubscriber.cancel();
        }
        try {
            Object objApply = this.mapper.apply(t3);
            Objects.requireNonNull(objApply, "The publisher returned is null");
            Ae.b bVar = (Ae.b) objApply;
            FlowableSwitchMap$SwitchMapInnerSubscriber<T, R> flowableSwitchMap$SwitchMapInnerSubscriber2 = new FlowableSwitchMap$SwitchMapInnerSubscriber<>(this, j, this.bufferSize);
            while (true) {
                FlowableSwitchMap$SwitchMapInnerSubscriber<T, R> flowableSwitchMap$SwitchMapInnerSubscriber3 = this.active.get();
                if (flowableSwitchMap$SwitchMapInnerSubscriber3 == CANCELLED) {
                    return;
                }
                AtomicReference<FlowableSwitchMap$SwitchMapInnerSubscriber<T, R>> atomicReference = this.active;
                do {
                    if (atomicReference.compareAndSet(flowableSwitchMap$SwitchMapInnerSubscriber3, flowableSwitchMap$SwitchMapInnerSubscriber2)) {
                        bVar.subscribe(flowableSwitchMap$SwitchMapInnerSubscriber2);
                        return;
                    }
                } while (atomicReference.get() == flowableSwitchMap$SwitchMapInnerSubscriber3);
            }
        } catch (Throwable th) {
            com.facebook.imagepipeline.nativecode.b.j0(th);
            this.upstream.cancel();
            onError(th);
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
            if (this.unique == 0) {
                this.upstream.request(Long.MAX_VALUE);
            } else {
                drain();
            }
        }
    }
}
