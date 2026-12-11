package io.reactivex.rxjava3.internal.operators.flowable;

import io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import io.reactivex.rxjava3.internal.util.AtomicThrowable;
import java.util.Arrays;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
final class FlowableZip$ZipCoordinator<T, R> extends AtomicInteger implements Ae.d {
    private static final long serialVersionUID = -2434867452883857743L;
    volatile boolean cancelled;
    final Object[] current;
    final boolean delayErrors;
    final Ae.c downstream;
    final AtomicThrowable errors;
    final AtomicLong requested;
    final FlowableZip$ZipSubscriber<T, R>[] subscribers;
    final Ob.h zipper;

    public FlowableZip$ZipCoordinator(Ae.c cVar, Ob.h hVar, int i3, int i10, boolean z10) {
        this.downstream = cVar;
        this.zipper = hVar;
        this.delayErrors = z10;
        FlowableZip$ZipSubscriber<T, R>[] flowableZip$ZipSubscriberArr = new FlowableZip$ZipSubscriber[i3];
        for (int i11 = 0; i11 < i3; i11++) {
            flowableZip$ZipSubscriberArr[i11] = new FlowableZip$ZipSubscriber<>(this, i10);
        }
        this.current = new Object[i3];
        this.subscribers = flowableZip$ZipSubscriberArr;
        this.requested = new AtomicLong();
        this.errors = new AtomicThrowable();
    }

    @Override // Ae.d
    public void cancel() {
        if (this.cancelled) {
            return;
        }
        this.cancelled = true;
        cancelAll();
    }

    public void cancelAll() {
        for (FlowableZip$ZipSubscriber<T, R> flowableZip$ZipSubscriber : this.subscribers) {
            flowableZip$ZipSubscriber.cancel();
        }
    }

    public void drain() {
        long j;
        Object objPoll;
        Object objPoll2;
        if (getAndIncrement() != 0) {
            return;
        }
        Ae.c cVar = this.downstream;
        FlowableZip$ZipSubscriber<T, R>[] flowableZip$ZipSubscriberArr = this.subscribers;
        int length = flowableZip$ZipSubscriberArr.length;
        Object[] objArr = this.current;
        int iAddAndGet = 1;
        do {
            long j2 = this.requested.get();
            long j3 = 0;
            while (true) {
                if (j2 == j3) {
                    j = 0;
                    break;
                }
                if (this.cancelled) {
                    return;
                }
                if (!this.delayErrors && this.errors.get() != null) {
                    cancelAll();
                    this.errors.tryTerminateConsumer(cVar);
                    return;
                }
                boolean z10 = false;
                for (int i3 = 0; i3 < length; i3++) {
                    FlowableZip$ZipSubscriber<T, R> flowableZip$ZipSubscriber = flowableZip$ZipSubscriberArr[i3];
                    if (objArr[i3] == null) {
                        boolean z11 = flowableZip$ZipSubscriber.done;
                        io.reactivex.rxjava3.operators.g gVar = flowableZip$ZipSubscriber.queue;
                        if (gVar != null) {
                            try {
                                objPoll2 = gVar.poll();
                            } catch (Throwable th) {
                                com.facebook.imagepipeline.nativecode.b.j0(th);
                                this.errors.tryAddThrowableOrReport(th);
                                if (!this.delayErrors) {
                                    cancelAll();
                                    this.errors.tryTerminateConsumer(cVar);
                                    return;
                                } else {
                                    objPoll2 = null;
                                    z11 = true;
                                }
                            }
                        } else {
                            objPoll2 = null;
                        }
                        boolean z12 = objPoll2 == null;
                        if (z11 && z12) {
                            cancelAll();
                            this.errors.tryTerminateConsumer(cVar);
                            return;
                        } else if (z12) {
                            z10 = true;
                        } else {
                            objArr[i3] = objPoll2;
                        }
                    }
                }
                j = 0;
                if (z10) {
                    break;
                }
                try {
                    Object objApply = this.zipper.apply(objArr.clone());
                    Objects.requireNonNull(objApply, "The zipper returned a null value");
                    cVar.onNext(objApply);
                    j3++;
                    Arrays.fill(objArr, (Object) null);
                } catch (Throwable th2) {
                    com.facebook.imagepipeline.nativecode.b.j0(th2);
                    cancelAll();
                    this.errors.tryAddThrowableOrReport(th2);
                    this.errors.tryTerminateConsumer(cVar);
                    return;
                }
            }
            if (j2 == j3) {
                if (this.cancelled) {
                    return;
                }
                if (!this.delayErrors && this.errors.get() != null) {
                    cancelAll();
                    this.errors.tryTerminateConsumer(cVar);
                    return;
                }
                for (int i10 = 0; i10 < length; i10++) {
                    FlowableZip$ZipSubscriber<T, R> flowableZip$ZipSubscriber2 = flowableZip$ZipSubscriberArr[i10];
                    if (objArr[i10] == null) {
                        boolean z13 = flowableZip$ZipSubscriber2.done;
                        io.reactivex.rxjava3.operators.g gVar2 = flowableZip$ZipSubscriber2.queue;
                        if (gVar2 != null) {
                            try {
                                objPoll = gVar2.poll();
                            } catch (Throwable th3) {
                                com.facebook.imagepipeline.nativecode.b.j0(th3);
                                this.errors.tryAddThrowableOrReport(th3);
                                if (!this.delayErrors) {
                                    cancelAll();
                                    this.errors.tryTerminateConsumer(cVar);
                                    return;
                                } else {
                                    objPoll = null;
                                    z13 = true;
                                }
                            }
                        } else {
                            objPoll = null;
                        }
                        boolean z14 = objPoll == null;
                        if (z13 && z14) {
                            cancelAll();
                            this.errors.tryTerminateConsumer(cVar);
                            return;
                        } else if (!z14) {
                            objArr[i10] = objPoll;
                        }
                    }
                }
            }
            if (j3 != j) {
                for (FlowableZip$ZipSubscriber<T, R> flowableZip$ZipSubscriber3 : flowableZip$ZipSubscriberArr) {
                    flowableZip$ZipSubscriber3.request(j3);
                }
                if (j2 != Long.MAX_VALUE) {
                    this.requested.addAndGet(-j3);
                }
            }
            iAddAndGet = addAndGet(-iAddAndGet);
        } while (iAddAndGet != 0);
    }

    public void error(FlowableZip$ZipSubscriber<T, R> flowableZip$ZipSubscriber, Throwable th) {
        if (this.errors.tryAddThrowableOrReport(th)) {
            flowableZip$ZipSubscriber.done = true;
            drain();
        }
    }

    @Override // Ae.d
    public void request(long j) {
        if (SubscriptionHelper.validate(j)) {
            com.ugreen.unisdk.h6magic.custom.ota.a.d(this.requested, j);
            drain();
        }
    }

    public void subscribe(Ae.b[] bVarArr, int i3) {
        FlowableZip$ZipSubscriber<T, R>[] flowableZip$ZipSubscriberArr = this.subscribers;
        for (int i10 = 0; i10 < i3 && !this.cancelled; i10++) {
            if (!this.delayErrors && this.errors.get() != null) {
                return;
            }
            bVarArr[i10].subscribe(flowableZip$ZipSubscriberArr[i10]);
        }
    }
}
