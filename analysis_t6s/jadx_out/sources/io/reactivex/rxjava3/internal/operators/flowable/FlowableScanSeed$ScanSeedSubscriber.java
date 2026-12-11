package io.reactivex.rxjava3.internal.operators.flowable;

import io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import io.reactivex.rxjava3.operators.SpscArrayQueue;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
final class FlowableScanSeed$ScanSeedSubscriber<T, R> extends AtomicInteger implements Nb.i, Ae.d {
    private static final long serialVersionUID = -1776795561228106469L;
    final Ob.c accumulator;
    volatile boolean cancelled;
    int consumed;
    volatile boolean done;
    final Ae.c downstream;
    Throwable error;
    final int limit;
    final int prefetch;
    final io.reactivex.rxjava3.operators.f queue;
    final AtomicLong requested;
    Ae.d upstream;
    R value;

    public FlowableScanSeed$ScanSeedSubscriber(Ae.c cVar, Ob.c cVar2, R r3, int i3) {
        this.downstream = cVar;
        this.accumulator = cVar2;
        this.value = r3;
        this.prefetch = i3;
        this.limit = i3 - (i3 >> 2);
        SpscArrayQueue spscArrayQueue = new SpscArrayQueue(i3);
        this.queue = spscArrayQueue;
        spscArrayQueue.offer(r3);
        this.requested = new AtomicLong();
    }

    @Override // Ae.d
    public void cancel() {
        this.cancelled = true;
        this.upstream.cancel();
        if (getAndIncrement() == 0) {
            this.queue.clear();
        }
    }

    public void drain() {
        Throwable th;
        if (getAndIncrement() != 0) {
            return;
        }
        Ae.c cVar = this.downstream;
        io.reactivex.rxjava3.operators.f fVar = this.queue;
        int i3 = this.limit;
        int i10 = this.consumed;
        int iAddAndGet = 1;
        do {
            long j = this.requested.get();
            long j2 = 0;
            while (j2 != j) {
                if (this.cancelled) {
                    fVar.clear();
                    return;
                }
                boolean z10 = this.done;
                if (z10 && (th = this.error) != null) {
                    fVar.clear();
                    cVar.onError(th);
                    return;
                }
                Object objPoll = fVar.poll();
                boolean z11 = objPoll == null;
                if (z10 && z11) {
                    cVar.onComplete();
                    return;
                }
                if (z11) {
                    break;
                }
                cVar.onNext(objPoll);
                j2++;
                i10++;
                if (i10 == i3) {
                    this.upstream.request(i3);
                    i10 = 0;
                }
            }
            if (j2 == j && this.done) {
                Throwable th2 = this.error;
                if (th2 != null) {
                    fVar.clear();
                    cVar.onError(th2);
                    return;
                } else if (fVar.isEmpty()) {
                    cVar.onComplete();
                    return;
                }
            }
            if (j2 != 0) {
                com.ugreen.unisdk.h6magic.custom.ota.a.W(this.requested, j2);
            }
            this.consumed = i10;
            iAddAndGet = addAndGet(-iAddAndGet);
        } while (iAddAndGet != 0);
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
        if (this.done) {
            com.ugreen.unisdk.h6magic.custom.ota.a.V(th);
            return;
        }
        this.error = th;
        this.done = true;
        drain();
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // Ae.c
    public void onNext(T t3) {
        if (this.done) {
            return;
        }
        try {
            R r3 = (R) this.accumulator.apply(this.value, t3);
            Objects.requireNonNull(r3, "The accumulator returned a null value");
            this.value = r3;
            this.queue.offer(r3);
            drain();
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
            dVar.request(this.prefetch - 1);
        }
    }

    @Override // Ae.d
    public void request(long j) {
        if (SubscriptionHelper.validate(j)) {
            com.ugreen.unisdk.h6magic.custom.ota.a.d(this.requested, j);
            drain();
        }
    }
}
