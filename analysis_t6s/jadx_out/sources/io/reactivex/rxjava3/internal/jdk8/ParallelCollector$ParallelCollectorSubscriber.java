package io.reactivex.rxjava3.internal.jdk8;

import Ae.c;
import com.facebook.imagepipeline.nativecode.b;
import io.reactivex.rxjava3.internal.subscriptions.DeferredScalarSubscription;
import io.reactivex.rxjava3.internal.util.AtomicThrowable;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.BinaryOperator;
import java.util.function.Function;
import java.util.stream.Collector;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
final class ParallelCollector$ParallelCollectorSubscriber<T, A, R> extends DeferredScalarSubscription<R> {
    private static final long serialVersionUID = -5370107872170712765L;
    final AtomicReference<ParallelCollector$SlotPair<A>> current;
    final AtomicThrowable error;
    final Function<A, R> finisher;
    final AtomicInteger remaining;
    final ParallelCollector$ParallelCollectorInnerSubscriber<T, A, R>[] subscribers;

    public ParallelCollector$ParallelCollectorSubscriber(c cVar, int i3, Collector<T, A, R> collector) {
        super(cVar);
        this.current = new AtomicReference<>();
        this.remaining = new AtomicInteger();
        this.error = new AtomicThrowable();
        this.finisher = collector.finisher();
        ParallelCollector$ParallelCollectorInnerSubscriber<T, A, R>[] parallelCollector$ParallelCollectorInnerSubscriberArr = new ParallelCollector$ParallelCollectorInnerSubscriber[i3];
        for (int i10 = 0; i10 < i3; i10++) {
            parallelCollector$ParallelCollectorInnerSubscriberArr[i10] = new ParallelCollector$ParallelCollectorInnerSubscriber<>(this, collector.supplier().get(), collector.accumulator(), collector.combiner());
        }
        this.subscribers = parallelCollector$ParallelCollectorInnerSubscriberArr;
        this.remaining.lazySet(i3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ParallelCollector$SlotPair<A> addValue(A a2) {
        ParallelCollector$SlotPair<A> parallelCollector$SlotPair;
        int iTryAcquireSlot;
        while (true) {
            parallelCollector$SlotPair = this.current.get();
            if (parallelCollector$SlotPair == null) {
                ParallelCollector$SlotPair<A> parallelCollector$SlotPair2 = new ParallelCollector$SlotPair<>();
                AtomicReference<ParallelCollector$SlotPair<A>> atomicReference = this.current;
                while (true) {
                    if (atomicReference.compareAndSet(null, parallelCollector$SlotPair2)) {
                        parallelCollector$SlotPair = parallelCollector$SlotPair2;
                    } else if (atomicReference.get() != null) {
                    }
                }
            }
            iTryAcquireSlot = parallelCollector$SlotPair.tryAcquireSlot();
            if (iTryAcquireSlot >= 0) {
                break;
            }
            AtomicReference<ParallelCollector$SlotPair<A>> atomicReference2 = this.current;
            while (!atomicReference2.compareAndSet(parallelCollector$SlotPair, null) && atomicReference2.get() == parallelCollector$SlotPair) {
            }
        }
        if (iTryAcquireSlot == 0) {
            parallelCollector$SlotPair.first = a2;
        } else {
            parallelCollector$SlotPair.second = a2;
        }
        if (!parallelCollector$SlotPair.releaseSlot()) {
            return null;
        }
        AtomicReference<ParallelCollector$SlotPair<A>> atomicReference3 = this.current;
        while (!atomicReference3.compareAndSet(parallelCollector$SlotPair, null)) {
            if (atomicReference3.get() != parallelCollector$SlotPair) {
                return parallelCollector$SlotPair;
            }
        }
        return parallelCollector$SlotPair;
    }

    @Override // io.reactivex.rxjava3.internal.subscriptions.DeferredScalarSubscription, io.reactivex.rxjava3.internal.subscriptions.BasicIntQueueSubscription, Ae.d
    public void cancel() {
        for (ParallelCollector$ParallelCollectorInnerSubscriber<T, A, R> parallelCollector$ParallelCollectorInnerSubscriber : this.subscribers) {
            parallelCollector$ParallelCollectorInnerSubscriber.cancel();
        }
    }

    public void innerComplete(A a2, BinaryOperator<A> binaryOperator) {
        while (true) {
            ParallelCollector$SlotPair<A> parallelCollector$SlotPairAddValue = addValue(a2);
            if (parallelCollector$SlotPairAddValue == null) {
                break;
            }
            try {
                a2 = (A) binaryOperator.apply(parallelCollector$SlotPairAddValue.first, parallelCollector$SlotPairAddValue.second);
            } catch (Throwable th) {
                b.j0(th);
                innerError(th);
                return;
            }
        }
        if (this.remaining.decrementAndGet() == 0) {
            ParallelCollector$SlotPair<A> parallelCollector$SlotPair = this.current.get();
            this.current.lazySet(null);
            try {
                R rApply = this.finisher.apply(parallelCollector$SlotPair.first);
                Objects.requireNonNull(rApply, "The finisher returned a null value");
                complete(rApply);
            } catch (Throwable th2) {
                b.j0(th2);
                innerError(th2);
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
