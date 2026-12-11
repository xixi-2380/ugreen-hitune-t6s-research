package io.reactivex.rxjava3.internal.operators.flowable;

import io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import io.reactivex.rxjava3.internal.util.AtomicThrowable;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.atomic.AtomicReferenceArray;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
final class FlowableWithLatestFromMany$WithLatestFromSubscriber<T, R> extends AtomicInteger implements io.reactivex.rxjava3.operators.a, Ae.d {
    private static final long serialVersionUID = 1577321883966341961L;
    final Ob.h combiner;
    volatile boolean done;
    final Ae.c downstream;
    final AtomicThrowable error;
    final AtomicLong requested;
    final FlowableWithLatestFromMany$WithLatestInnerSubscriber[] subscribers;
    final AtomicReference<Ae.d> upstream;
    final AtomicReferenceArray<Object> values;

    public FlowableWithLatestFromMany$WithLatestFromSubscriber(Ae.c cVar, Ob.h hVar, int i3) {
        this.downstream = cVar;
        this.combiner = hVar;
        FlowableWithLatestFromMany$WithLatestInnerSubscriber[] flowableWithLatestFromMany$WithLatestInnerSubscriberArr = new FlowableWithLatestFromMany$WithLatestInnerSubscriber[i3];
        for (int i10 = 0; i10 < i3; i10++) {
            flowableWithLatestFromMany$WithLatestInnerSubscriberArr[i10] = new FlowableWithLatestFromMany$WithLatestInnerSubscriber(this, i10);
        }
        this.subscribers = flowableWithLatestFromMany$WithLatestInnerSubscriberArr;
        this.values = new AtomicReferenceArray<>(i3);
        this.upstream = new AtomicReference<>();
        this.requested = new AtomicLong();
        this.error = new AtomicThrowable();
    }

    @Override // Ae.d
    public void cancel() {
        SubscriptionHelper.cancel(this.upstream);
        for (FlowableWithLatestFromMany$WithLatestInnerSubscriber flowableWithLatestFromMany$WithLatestInnerSubscriber : this.subscribers) {
            flowableWithLatestFromMany$WithLatestInnerSubscriber.dispose();
        }
    }

    public void cancelAllBut(int i3) {
        FlowableWithLatestFromMany$WithLatestInnerSubscriber[] flowableWithLatestFromMany$WithLatestInnerSubscriberArr = this.subscribers;
        for (int i10 = 0; i10 < flowableWithLatestFromMany$WithLatestInnerSubscriberArr.length; i10++) {
            if (i10 != i3) {
                flowableWithLatestFromMany$WithLatestInnerSubscriberArr[i10].dispose();
            }
        }
    }

    public void innerComplete(int i3, boolean z10) {
        if (z10) {
            return;
        }
        this.done = true;
        SubscriptionHelper.cancel(this.upstream);
        cancelAllBut(i3);
        p078fc.b.K(this.downstream, this, this.error);
    }

    public void innerError(int i3, Throwable th) {
        this.done = true;
        SubscriptionHelper.cancel(this.upstream);
        cancelAllBut(i3);
        p078fc.b.M(this.downstream, th, this, this.error);
    }

    public void innerNext(int i3, Object obj) {
        this.values.set(i3, obj);
    }

    @Override // Ae.c
    public void onComplete() {
        if (this.done) {
            return;
        }
        this.done = true;
        cancelAllBut(-1);
        p078fc.b.K(this.downstream, this, this.error);
    }

    @Override // Ae.c
    public void onError(Throwable th) {
        if (this.done) {
            com.ugreen.unisdk.h6magic.custom.ota.a.V(th);
            return;
        }
        this.done = true;
        cancelAllBut(-1);
        p078fc.b.M(this.downstream, th, this, this.error);
    }

    @Override // Ae.c
    public void onNext(T t3) {
        if (tryOnNext(t3) || this.done) {
            return;
        }
        this.upstream.get().request(1L);
    }

    @Override // Ae.c
    public void onSubscribe(Ae.d dVar) {
        SubscriptionHelper.deferredSetOnce(this.upstream, this.requested, dVar);
    }

    @Override // Ae.d
    public void request(long j) {
        SubscriptionHelper.deferredRequest(this.upstream, this.requested, j);
    }

    public void subscribe(Ae.b[] bVarArr, int i3) {
        FlowableWithLatestFromMany$WithLatestInnerSubscriber[] flowableWithLatestFromMany$WithLatestInnerSubscriberArr = this.subscribers;
        AtomicReference<Ae.d> atomicReference = this.upstream;
        for (int i10 = 0; i10 < i3 && atomicReference.get() != SubscriptionHelper.CANCELLED; i10++) {
            bVarArr[i10].subscribe(flowableWithLatestFromMany$WithLatestInnerSubscriberArr[i10]);
        }
    }

    @Override // io.reactivex.rxjava3.operators.a
    public boolean tryOnNext(T t3) {
        if (this.done) {
            return false;
        }
        AtomicReferenceArray<Object> atomicReferenceArray = this.values;
        int length = atomicReferenceArray.length();
        Object[] objArr = new Object[length + 1];
        objArr[0] = t3;
        int i3 = 0;
        while (i3 < length) {
            Object obj = atomicReferenceArray.get(i3);
            if (obj == null) {
                return false;
            }
            i3++;
            objArr[i3] = obj;
        }
        try {
            Object objApply = this.combiner.apply(objArr);
            Objects.requireNonNull(objApply, "The combiner returned a null value");
            p078fc.b.R(this.downstream, objApply, this, this.error);
            return true;
        } catch (Throwable th) {
            com.facebook.imagepipeline.nativecode.b.j0(th);
            cancel();
            onError(th);
            return false;
        }
    }
}
