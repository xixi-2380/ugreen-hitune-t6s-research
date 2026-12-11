package io.reactivex.rxjava3.internal.operators.flowable;

import io.reactivex.rxjava3.exceptions.MissingBackpressureException;
import io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import java.util.Iterator;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class FlowableGroupBy$GroupBySubscriber<T, K, V> extends AtomicLong implements Nb.i, Ae.d {
    static final Object NULL_KEY = new Object();
    private static final long serialVersionUID = -3688291656102519502L;
    final int bufferSize;
    final boolean delayError;
    boolean done;
    final Ae.c downstream;
    long emittedGroups;
    final Queue<o> evictedGroups;
    final Map<Object, o> groups;
    final Ob.h keySelector;
    final int limit;
    Ae.d upstream;
    final Ob.h valueSelector;
    final AtomicBoolean cancelled = new AtomicBoolean();
    final AtomicInteger groupCount = new AtomicInteger(1);
    final AtomicLong groupConsumed = new AtomicLong();

    public FlowableGroupBy$GroupBySubscriber(Ae.c cVar, Ob.h hVar, Ob.h hVar2, int i3, boolean z10, Map<Object, o> map, Queue<o> queue) {
        this.downstream = cVar;
        this.keySelector = hVar;
        this.valueSelector = hVar2;
        this.bufferSize = i3;
        this.limit = i3 - (i3 >> 2);
        this.delayError = z10;
        this.groups = map;
        this.evictedGroups = queue;
    }

    private void completeEvictions() {
        if (this.evictedGroups != null) {
            int i3 = 0;
            while (true) {
                o oVarPoll = this.evictedGroups.poll();
                if (oVarPoll == null) {
                    break;
                } else if (oVarPoll.c.tryComplete()) {
                    i3++;
                }
            }
            if (i3 != 0) {
                this.groupCount.addAndGet(-i3);
            }
        }
    }

    public static String groupHangWarning(long j) {
        return androidx.compose.foundation.text.o.j(j, "Unable to emit a new group (#", ") due to lack of requests. Please make sure the downstream can always accept a new group as well as each group is consumed in order for the whole operator to be able to proceed.");
    }

    @Override // Ae.d
    public void cancel() {
        if (this.cancelled.compareAndSet(false, true)) {
            completeEvictions();
            if (this.groupCount.decrementAndGet() == 0) {
                this.upstream.cancel();
            }
        }
    }

    @Override // Ae.c
    public void onComplete() {
        if (this.done) {
            return;
        }
        Iterator<o> it = this.groups.values().iterator();
        while (it.hasNext()) {
            it.next().c.onComplete();
        }
        this.groups.clear();
        completeEvictions();
        this.done = true;
        this.downstream.onComplete();
    }

    @Override // Ae.c
    public void onError(Throwable th) {
        if (this.done) {
            com.ugreen.unisdk.h6magic.custom.ota.a.V(th);
            return;
        }
        this.done = true;
        Iterator<o> it = this.groups.values().iterator();
        while (it.hasNext()) {
            it.next().c.onError(th);
        }
        this.groups.clear();
        completeEvictions();
        this.downstream.onError(th);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // Ae.c
    public void onNext(T t3) {
        boolean z10;
        if (this.done) {
            return;
        }
        try {
            Object objApply = this.keySelector.apply(t3);
            Object obj = objApply != null ? objApply : NULL_KEY;
            o oVar = this.groups.get(obj);
            if (oVar != null) {
                z10 = false;
            } else {
                if (this.cancelled.get()) {
                    return;
                }
                int i3 = this.bufferSize;
                boolean z11 = this.delayError;
                int i10 = o.f32815d;
                oVar = new o(objApply, new FlowableGroupBy$State(i3, this, objApply, z11));
                this.groups.put(obj, oVar);
                this.groupCount.getAndIncrement();
                z10 = true;
            }
            try {
                FlowableGroupBy$State flowableGroupBy$State = oVar.c;
                Object objApply2 = this.valueSelector.apply(t3);
                if (objApply2 == null) {
                    throw io.reactivex.rxjava3.internal.util.d.b("The valueSelector returned a null value.");
                }
                Throwable th = io.reactivex.rxjava3.internal.util.d.f33081a;
                flowableGroupBy$State.onNext(objApply2);
                completeEvictions();
                if (z10) {
                    if (this.emittedGroups == get()) {
                        this.upstream.cancel();
                        onError(new MissingBackpressureException(groupHangWarning(this.emittedGroups)));
                        return;
                    }
                    this.emittedGroups++;
                    this.downstream.onNext(oVar);
                    if (flowableGroupBy$State.tryAbandon()) {
                        cancel(objApply);
                        flowableGroupBy$State.onComplete();
                        requestGroup(1L);
                    }
                }
            } catch (Throwable th2) {
                com.facebook.imagepipeline.nativecode.b.j0(th2);
                this.upstream.cancel();
                if (z10) {
                    if (this.emittedGroups == get()) {
                        MissingBackpressureException missingBackpressureException = new MissingBackpressureException(groupHangWarning(this.emittedGroups));
                        missingBackpressureException.initCause(th2);
                        onError(missingBackpressureException);
                        return;
                    }
                    this.downstream.onNext(oVar);
                }
                onError(th2);
            }
        } catch (Throwable th3) {
            com.facebook.imagepipeline.nativecode.b.j0(th3);
            this.upstream.cancel();
            onError(th3);
        }
    }

    @Override // Ae.c
    public void onSubscribe(Ae.d dVar) {
        if (SubscriptionHelper.validate(this.upstream, dVar)) {
            this.upstream = dVar;
            this.downstream.onSubscribe(this);
            dVar.request(this.bufferSize);
        }
    }

    @Override // Ae.d
    public void request(long j) {
        if (SubscriptionHelper.validate(j)) {
            com.ugreen.unisdk.h6magic.custom.ota.a.d(this, j);
        }
    }

    public void requestGroup(long j) {
        long j2;
        long jF;
        AtomicLong atomicLong = this.groupConsumed;
        int i3 = this.limit;
        do {
            j2 = atomicLong.get();
            jF = com.ugreen.unisdk.h6magic.custom.ota.a.f(j2, j);
        } while (!atomicLong.compareAndSet(j2, jF));
        while (true) {
            long j3 = i3;
            if (jF < j3) {
                return;
            }
            if (atomicLong.compareAndSet(jF, jF - j3)) {
                this.upstream.request(j3);
            }
            jF = atomicLong.get();
        }
    }

    public void cancel(K k) {
        if (k == null) {
            k = (K) NULL_KEY;
        }
        if (this.groups.remove(k) == null || this.groupCount.decrementAndGet() != 0) {
            return;
        }
        this.upstream.cancel();
    }
}
