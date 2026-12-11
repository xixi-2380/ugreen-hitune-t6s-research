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
final class FlowableJoin$JoinSubscription<TLeft, TRight, TLeftEnd, TRightEnd, R> extends AtomicInteger implements Ae.d, p {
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
    final Map<Integer, TLeft> lefts = new LinkedHashMap();
    final Map<Integer, TRight> rights = new LinkedHashMap();
    final AtomicReference<Throwable> error = new AtomicReference<>();
    final AtomicInteger active = new AtomicInteger(2);

    public FlowableJoin$JoinSubscription(Ae.c cVar, Ob.h hVar, Ob.h hVar2, Ob.c cVar2) {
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
        boolean z10 = true;
        int iAddAndGet = 1;
        while (!this.cancelled) {
            if (this.error.get() != null) {
                hVar.clear();
                cancelAll();
                errorAll(cVar);
                return;
            }
            boolean z11 = this.active.get() == 0 ? z10 : false;
            Integer num = (Integer) hVar.poll();
            boolean z12 = num == null ? z10 : false;
            if (z11 && z12) {
                this.lefts.clear();
                this.rights.clear();
                this.disposables.dispose();
                cVar.onComplete();
                return;
            }
            if (z12) {
                iAddAndGet = addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            } else {
                Object objPoll = hVar.poll();
                if (num == LEFT_VALUE) {
                    int i3 = this.leftIndex;
                    this.leftIndex = i3 + 1;
                    this.lefts.put(Integer.valueOf(i3), (TLeft) objPoll);
                    try {
                        Object objApply = this.leftEnd.apply(objPoll);
                        Objects.requireNonNull(objApply, "The leftEnd returned a null Publisher");
                        Ae.b bVar = (Ae.b) objApply;
                        FlowableGroupJoin$LeftRightEndSubscriber flowableGroupJoin$LeftRightEndSubscriber = new FlowableGroupJoin$LeftRightEndSubscriber(this, z10, i3);
                        this.disposables.b(flowableGroupJoin$LeftRightEndSubscriber);
                        bVar.subscribe(flowableGroupJoin$LeftRightEndSubscriber);
                        if (this.error.get() != null) {
                            hVar.clear();
                            cancelAll();
                            errorAll(cVar);
                            return;
                        }
                        long j = this.requested.get();
                        Iterator<TRight> it = this.rights.values().iterator();
                        long j2 = 0;
                        while (it.hasNext()) {
                            try {
                                Object objApply2 = this.resultSelector.apply(objPoll, it.next());
                                Objects.requireNonNull(objApply2, "The resultSelector returned a null value");
                                if (j2 == j) {
                                    io.reactivex.rxjava3.internal.util.d.a(this.error, new MissingBackpressureException("Could not emit value due to lack of requests"));
                                    hVar.clear();
                                    cancelAll();
                                    errorAll(cVar);
                                    return;
                                }
                                cVar.onNext(objApply2);
                                j2++;
                            } catch (Throwable th) {
                                fail(th, cVar, hVar);
                                return;
                            }
                        }
                        if (j2 != 0) {
                            com.ugreen.unisdk.h6magic.custom.ota.a.W(this.requested, j2);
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
                        }
                        long j3 = this.requested.get();
                        Iterator<TLeft> it2 = this.lefts.values().iterator();
                        long j9 = 0;
                        while (it2.hasNext()) {
                            try {
                                Object objApply4 = this.resultSelector.apply(it2.next(), objPoll);
                                Objects.requireNonNull(objApply4, "The resultSelector returned a null value");
                                if (j9 == j3) {
                                    io.reactivex.rxjava3.internal.util.d.a(this.error, new MissingBackpressureException("Could not emit value due to lack of requests"));
                                    hVar.clear();
                                    cancelAll();
                                    errorAll(cVar);
                                    return;
                                }
                                cVar.onNext(objApply4);
                                j9++;
                            } catch (Throwable th3) {
                                fail(th3, cVar, hVar);
                                return;
                            }
                        }
                        if (j9 != 0) {
                            com.ugreen.unisdk.h6magic.custom.ota.a.W(this.requested, j9);
                        }
                    } catch (Throwable th4) {
                        fail(th4, cVar, hVar);
                        return;
                    }
                } else if (num == LEFT_CLOSE) {
                    FlowableGroupJoin$LeftRightEndSubscriber flowableGroupJoin$LeftRightEndSubscriber3 = (FlowableGroupJoin$LeftRightEndSubscriber) objPoll;
                    this.lefts.remove(Integer.valueOf(flowableGroupJoin$LeftRightEndSubscriber3.index));
                    this.disposables.a(flowableGroupJoin$LeftRightEndSubscriber3);
                } else {
                    FlowableGroupJoin$LeftRightEndSubscriber flowableGroupJoin$LeftRightEndSubscriber4 = (FlowableGroupJoin$LeftRightEndSubscriber) objPoll;
                    this.rights.remove(Integer.valueOf(flowableGroupJoin$LeftRightEndSubscriber4.index));
                    this.disposables.a(flowableGroupJoin$LeftRightEndSubscriber4);
                }
                z10 = true;
            }
        }
        hVar.clear();
    }

    public void errorAll(Ae.c cVar) {
        Throwable thD = io.reactivex.rxjava3.internal.util.d.d(this.error);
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
