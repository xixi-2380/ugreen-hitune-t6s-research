package io.reactivex.rxjava3.internal.operators.flowable;

import io.reactivex.rxjava3.exceptions.MissingBackpressureException;
import io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
final class FlowableGroupJoin$GroupJoinSubscription<TLeft, TRight, TLeftEnd, TRightEnd, R> extends AtomicInteger implements Ae.d, p {
    private static final long serialVersionUID = -6071216598687999801L;
    volatile boolean cancelled;
    final Ae.c downstream;
    final Ob.h leftEnd;
    int leftIndex;
    final Ob.c resultSelector;
    final Ob.h rightEnd;
    int rightIndex;
    static final Integer LEFT_VALUE = 1;
    static final Integer RIGHT_VALUE = 2;
    static final Integer LEFT_CLOSE = 3;
    static final Integer RIGHT_CLOSE = 4;
    final AtomicLong requested = new AtomicLong();
    final io.reactivex.rxjava3.disposables.a disposables = new io.reactivex.rxjava3.disposables.a();
    final io.reactivex.rxjava3.operators.h queue = new io.reactivex.rxjava3.operators.h(Nb.g.f3826a);
    final Map<Integer, io.reactivex.rxjava3.processors.h> lefts = new LinkedHashMap();
    final Map<Integer, TRight> rights = new LinkedHashMap();
    final AtomicReference<Throwable> error = new AtomicReference<>();
    final AtomicInteger active = new AtomicInteger(2);

    public FlowableGroupJoin$GroupJoinSubscription(Ae.c cVar, Ob.h hVar, Ob.h hVar2, Ob.c cVar2) {
        this.downstream = cVar;
        this.leftEnd = hVar;
        this.rightEnd = hVar2;
        this.resultSelector = cVar2;
    }

    @Override // Ae.d
    public void cancel() {
        if (this.cancelled) {
            return;
        }
        this.cancelled = true;
        cancelAll();
        if (getAndIncrement() == 0) {
            this.queue.clear();
        }
    }

    public void cancelAll() {
        this.disposables.dispose();
    }

    public void drain() {
        if (getAndIncrement() != 0) {
            return;
        }
        io.reactivex.rxjava3.operators.h hVar = this.queue;
        Ae.c cVar = this.downstream;
        int iAddAndGet = 1;
        while (!this.cancelled) {
            if (this.error.get() != null) {
                hVar.clear();
                cancelAll();
                errorAll(cVar);
                return;
            }
            boolean z10 = this.active.get() == 0;
            Integer num = (Integer) hVar.poll();
            boolean z11 = num == null;
            if (z10 && z11) {
                Iterator<io.reactivex.rxjava3.processors.h> it = this.lefts.values().iterator();
                while (it.hasNext()) {
                    it.next().onComplete();
                }
                this.lefts.clear();
                this.rights.clear();
                this.disposables.dispose();
                cVar.onComplete();
                return;
            }
            if (z11) {
                iAddAndGet = addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            } else {
                Object objPoll = hVar.poll();
                if (num == LEFT_VALUE) {
                    io.reactivex.rxjava3.processors.h hVar2 = new io.reactivex.rxjava3.processors.h(Nb.g.f3826a, null);
                    int i3 = this.leftIndex;
                    this.leftIndex = i3 + 1;
                    this.lefts.put(Integer.valueOf(i3), hVar2);
                    try {
                        Object objApply = this.leftEnd.apply(objPoll);
                        Objects.requireNonNull(objApply, "The leftEnd returned a null Publisher");
                        Ae.b bVar = (Ae.b) objApply;
                        FlowableGroupJoin$LeftRightEndSubscriber flowableGroupJoin$LeftRightEndSubscriber = new FlowableGroupJoin$LeftRightEndSubscriber(this, true, i3);
                        this.disposables.b(flowableGroupJoin$LeftRightEndSubscriber);
                        bVar.subscribe(flowableGroupJoin$LeftRightEndSubscriber);
                        if (this.error.get() != null) {
                            hVar.clear();
                            cancelAll();
                            errorAll(cVar);
                            return;
                        }
                        try {
                            Object objApply2 = this.resultSelector.apply(objPoll, hVar2);
                            Objects.requireNonNull(objApply2, "The resultSelector returned a null value");
                            if (this.requested.get() == 0) {
                                fail(new MissingBackpressureException("Could not emit value due to lack of requests"), cVar, hVar);
                                return;
                            }
                            cVar.onNext(objApply2);
                            com.ugreen.unisdk.h6magic.custom.ota.a.W(this.requested, 1L);
                            Iterator<TRight> it2 = this.rights.values().iterator();
                            while (it2.hasNext()) {
                                hVar2.onNext(it2.next());
                            }
                        } catch (Throwable th) {
                            fail(th, cVar, hVar);
                            return;
                        }
                    } catch (Throwable th2) {
                        fail(th2, cVar, hVar);
                        return;
                    }
                } else if (num == RIGHT_VALUE) {
                    int i10 = this.rightIndex;
                    this.rightIndex = i10 + 1;
                    this.rights.put(Integer.valueOf(i10), (TRight) objPoll);
                    try {
                        Object objApply3 = this.rightEnd.apply(objPoll);
                        Objects.requireNonNull(objApply3, "The rightEnd returned a null Publisher");
                        Ae.b bVar2 = (Ae.b) objApply3;
                        FlowableGroupJoin$LeftRightEndSubscriber flowableGroupJoin$LeftRightEndSubscriber2 = new FlowableGroupJoin$LeftRightEndSubscriber(this, false, i10);
                        this.disposables.b(flowableGroupJoin$LeftRightEndSubscriber2);
                        bVar2.subscribe(flowableGroupJoin$LeftRightEndSubscriber2);
                        if (this.error.get() != null) {
                            hVar.clear();
                            cancelAll();
                            errorAll(cVar);
                            return;
                        } else {
                            Iterator<io.reactivex.rxjava3.processors.h> it3 = this.lefts.values().iterator();
                            while (it3.hasNext()) {
                                it3.next().onNext(objPoll);
                            }
                        }
                    } catch (Throwable th3) {
                        fail(th3, cVar, hVar);
                        return;
                    }
                } else if (num == LEFT_CLOSE) {
                    FlowableGroupJoin$LeftRightEndSubscriber flowableGroupJoin$LeftRightEndSubscriber3 = (FlowableGroupJoin$LeftRightEndSubscriber) objPoll;
                    io.reactivex.rxjava3.processors.h hVarRemove = this.lefts.remove(Integer.valueOf(flowableGroupJoin$LeftRightEndSubscriber3.index));
                    this.disposables.a(flowableGroupJoin$LeftRightEndSubscriber3);
                    if (hVarRemove != null) {
                        hVarRemove.onComplete();
                    }
                } else {
                    FlowableGroupJoin$LeftRightEndSubscriber flowableGroupJoin$LeftRightEndSubscriber4 = (FlowableGroupJoin$LeftRightEndSubscriber) objPoll;
                    this.rights.remove(Integer.valueOf(flowableGroupJoin$LeftRightEndSubscriber4.index));
                    this.disposables.a(flowableGroupJoin$LeftRightEndSubscriber4);
                }
            }
        }
        hVar.clear();
    }

    public void errorAll(Ae.c cVar) {
        Throwable thD = io.reactivex.rxjava3.internal.util.d.d(this.error);
        Iterator<io.reactivex.rxjava3.processors.h> it = this.lefts.values().iterator();
        while (it.hasNext()) {
            it.next().onError(thD);
        }
        this.lefts.clear();
        this.rights.clear();
        cVar.onError(thD);
    }

    public void fail(Throwable th, Ae.c cVar, io.reactivex.rxjava3.operators.g gVar) {
        com.facebook.imagepipeline.nativecode.b.j0(th);
        io.reactivex.rxjava3.internal.util.d.a(this.error, th);
        gVar.clear();
        cancelAll();
        errorAll(cVar);
    }

    @Override // io.reactivex.rxjava3.internal.operators.flowable.p
    public void innerClose(boolean z10, FlowableGroupJoin$LeftRightEndSubscriber flowableGroupJoin$LeftRightEndSubscriber) {
        synchronized (this) {
            try {
                this.queue.a(z10 ? LEFT_CLOSE : RIGHT_CLOSE, flowableGroupJoin$LeftRightEndSubscriber);
            } catch (Throwable th) {
                throw th;
            }
        }
        drain();
    }

    @Override // io.reactivex.rxjava3.internal.operators.flowable.p
    public void innerCloseError(Throwable th) {
        if (io.reactivex.rxjava3.internal.util.d.a(this.error, th)) {
            drain();
        } else {
            com.ugreen.unisdk.h6magic.custom.ota.a.V(th);
        }
    }

    @Override // io.reactivex.rxjava3.internal.operators.flowable.p
    public void innerComplete(FlowableGroupJoin$LeftRightSubscriber flowableGroupJoin$LeftRightSubscriber) {
        this.disposables.c(flowableGroupJoin$LeftRightSubscriber);
        this.active.decrementAndGet();
        drain();
    }

    @Override // io.reactivex.rxjava3.internal.operators.flowable.p
    public void innerError(Throwable th) {
        if (!io.reactivex.rxjava3.internal.util.d.a(this.error, th)) {
            com.ugreen.unisdk.h6magic.custom.ota.a.V(th);
        } else {
            this.active.decrementAndGet();
            drain();
        }
    }

    @Override // io.reactivex.rxjava3.internal.operators.flowable.p
    public void innerValue(boolean z10, Object obj) {
        synchronized (this) {
            try {
                this.queue.a(z10 ? LEFT_VALUE : RIGHT_VALUE, obj);
            } catch (Throwable th) {
                throw th;
            }
        }
        drain();
    }

    @Override // Ae.d
    public void request(long j) {
        if (SubscriptionHelper.validate(j)) {
            com.ugreen.unisdk.h6magic.custom.ota.a.d(this.requested, j);
        }
    }
}
