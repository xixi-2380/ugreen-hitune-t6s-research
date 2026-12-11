package io.reactivex.rxjava3.internal.operators.parallel;

import Ob.c;
import com.facebook.imagepipeline.nativecode.b;
import io.reactivex.rxjava3.internal.subscriptions.DeferredScalarSubscription;
import io.reactivex.rxjava3.internal.util.AtomicThrowable;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
final class ParallelReduceFull$ParallelReduceFullMainSubscriber<T> extends DeferredScalarSubscription<T> {
    private static final long serialVersionUID = -5370107872170712765L;
    final AtomicReference<ParallelReduceFull$SlotPair<T>> current;
    final AtomicThrowable error;
    final c reducer;
    final AtomicInteger remaining;
    final ParallelReduceFull$ParallelReduceFullInnerSubscriber<T>[] subscribers;

    public ParallelReduceFull$ParallelReduceFullMainSubscriber(Ae.c cVar, int i3, c cVar2) {
        super(cVar);
        this.current = new AtomicReference<>();
        this.remaining = new AtomicInteger();
        this.error = new AtomicThrowable();
        ParallelReduceFull$ParallelReduceFullInnerSubscriber<T>[] parallelReduceFull$ParallelReduceFullInnerSubscriberArr = new ParallelReduceFull$ParallelReduceFullInnerSubscriber[i3];
        for (int i10 = 0; i10 < i3; i10++) {
            parallelReduceFull$ParallelReduceFullInnerSubscriberArr[i10] = new ParallelReduceFull$ParallelReduceFullInnerSubscriber<>(this, cVar2);
        }
        this.subscribers = parallelReduceFull$ParallelReduceFullInnerSubscriberArr;
        this.reducer = cVar2;
        this.remaining.lazySet(i3);
    }

    public ParallelReduceFull$SlotPair<T> addValue(T t3) {
        ParallelReduceFull$SlotPair<T> parallelReduceFull$SlotPair;
        int iTryAcquireSlot;
        while (true) {
            parallelReduceFull$SlotPair = this.current.get();
            if (parallelReduceFull$SlotPair == null) {
                ParallelReduceFull$SlotPair<T> parallelReduceFull$SlotPair2 = new ParallelReduceFull$SlotPair<>();
                AtomicReference<ParallelReduceFull$SlotPair<T>> atomicReference = this.current;
                while (true) {
                    if (atomicReference.compareAndSet(null, parallelReduceFull$SlotPair2)) {
                        parallelReduceFull$SlotPair = parallelReduceFull$SlotPair2;
                    } else if (atomicReference.get() != null) {
                    }
                }
            }
            iTryAcquireSlot = parallelReduceFull$SlotPair.tryAcquireSlot();
            if (iTryAcquireSlot >= 0) {
                break;
            }
            AtomicReference<ParallelReduceFull$SlotPair<T>> atomicReference2 = this.current;
            while (!atomicReference2.compareAndSet(parallelReduceFull$SlotPair, null) && atomicReference2.get() == parallelReduceFull$SlotPair) {
            }
        }
        if (iTryAcquireSlot == 0) {
            parallelReduceFull$SlotPair.first = t3;
        } else {
            parallelReduceFull$SlotPair.second = t3;
        }
        if (!parallelReduceFull$SlotPair.releaseSlot()) {
            return null;
        }
        AtomicReference<ParallelReduceFull$SlotPair<T>> atomicReference3 = this.current;
        while (!atomicReference3.compareAndSet(parallelReduceFull$SlotPair, null)) {
            if (atomicReference3.get() != parallelReduceFull$SlotPair) {
                return parallelReduceFull$SlotPair;
            }
        }
        return parallelReduceFull$SlotPair;
    }

    @Override // io.reactivex.rxjava3.internal.subscriptions.DeferredScalarSubscription, io.reactivex.rxjava3.internal.subscriptions.BasicIntQueueSubscription, Ae.d
    public void cancel() {
        for (ParallelReduceFull$ParallelReduceFullInnerSubscriber<T> parallelReduceFull$ParallelReduceFullInnerSubscriber : this.subscribers) {
            parallelReduceFull$ParallelReduceFullInnerSubscriber.cancel();
        }
    }

    public void innerComplete(T t3) {
        if (t3 != null) {
            while (true) {
                ParallelReduceFull$SlotPair<T> parallelReduceFull$SlotPairAddValue = addValue(t3);
                if (parallelReduceFull$SlotPairAddValue == null) {
                    break;
                }
                try {
                    t3 = (T) this.reducer.apply(parallelReduceFull$SlotPairAddValue.first, parallelReduceFull$SlotPairAddValue.second);
                    Objects.requireNonNull(t3, "The reducer returned a null value");
                } catch (Throwable th) {
                    b.j0(th);
                    innerError(th);
                    return;
                }
            }
        }
        if (this.remaining.decrementAndGet() == 0) {
            ParallelReduceFull$SlotPair<T> parallelReduceFull$SlotPair = this.current.get();
            this.current.lazySet(null);
            if (parallelReduceFull$SlotPair != null) {
                complete(parallelReduceFull$SlotPair.first);
            } else {
                this.downstream.onComplete();
            }
        }
    }

    public void innerError(Throwable th) {
        if (this.error.compareAndSet(null, th)) {
            cancel();
            this.downstream.onError(th);
        } else if (th != this.error.get()) {
            com.ugreen.unisdk.h6magic.custom.ota.a.V(th);
        }
    }
}
