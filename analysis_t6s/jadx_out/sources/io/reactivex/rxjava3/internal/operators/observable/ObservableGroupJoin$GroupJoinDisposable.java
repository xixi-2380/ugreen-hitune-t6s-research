package io.reactivex.rxjava3.internal.operators.observable;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
final class ObservableGroupJoin$GroupJoinDisposable<TLeft, TRight, TLeftEnd, TRightEnd, R> extends AtomicInteger implements io.reactivex.rxjava3.disposables.b, H {
    private static final long serialVersionUID = -6071216598687999801L;
    volatile boolean cancelled;
    final Nb.t downstream;
    final Ob.h leftEnd;
    int leftIndex;
    final Ob.c resultSelector;
    final Ob.h rightEnd;
    int rightIndex;
    static final Integer LEFT_VALUE = 1;
    static final Integer RIGHT_VALUE = 2;
    static final Integer LEFT_CLOSE = 3;
    static final Integer RIGHT_CLOSE = 4;
    final io.reactivex.rxjava3.disposables.a disposables = new io.reactivex.rxjava3.disposables.a();
    final io.reactivex.rxjava3.operators.h queue = new io.reactivex.rxjava3.operators.h(Nb.g.f3826a);
    final Map<Integer, io.reactivex.rxjava3.subjects.k> lefts = new LinkedHashMap();
    final Map<Integer, TRight> rights = new LinkedHashMap();
    final AtomicReference<Throwable> error = new AtomicReference<>();
    final AtomicInteger active = new AtomicInteger(2);

    public ObservableGroupJoin$GroupJoinDisposable(Nb.t tVar, Ob.h hVar, Ob.h hVar2, Ob.c cVar) {
        this.downstream = tVar;
        this.leftEnd = hVar;
        this.rightEnd = hVar2;
        this.resultSelector = cVar;
    }

    public void cancelAll() {
        this.disposables.dispose();
    }

    @Override // io.reactivex.rxjava3.disposables.b
    public void dispose() {
        if (this.cancelled) {
            return;
        }
        this.cancelled = true;
        cancelAll();
        if (getAndIncrement() == 0) {
            this.queue.clear();
        }
    }

    public void drain() {
        if (getAndIncrement() != 0) {
            return;
        }
        io.reactivex.rxjava3.operators.h hVar = this.queue;
        Nb.t tVar = this.downstream;
        int iAddAndGet = 1;
        while (!this.cancelled) {
            if (this.error.get() != null) {
                hVar.clear();
                cancelAll();
                errorAll(tVar);
                return;
            }
            boolean z10 = this.active.get() == 0;
            Integer num = (Integer) hVar.poll();
            boolean z11 = num == null;
            if (z10 && z11) {
                Iterator<io.reactivex.rxjava3.subjects.k> it = this.lefts.values().iterator();
                while (it.hasNext()) {
                    it.next().onComplete();
                }
                this.lefts.clear();
                this.rights.clear();
                this.disposables.dispose();
                tVar.onComplete();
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
                    io.reactivex.rxjava3.subjects.k kVar = new io.reactivex.rxjava3.subjects.k(Nb.g.f3826a, null);
                    int i3 = this.leftIndex;
                    this.leftIndex = i3 + 1;
                    this.lefts.put(Integer.valueOf(i3), kVar);
                    try {
                        Object objApply = this.leftEnd.apply(objPoll);
                        Objects.requireNonNull(objApply, "The leftEnd returned a null ObservableSource");
                        Nb.r rVar = (Nb.r) objApply;
                        ObservableGroupJoin$LeftRightEndObserver observableGroupJoin$LeftRightEndObserver = new ObservableGroupJoin$LeftRightEndObserver(this, true, i3);
                        this.disposables.b(observableGroupJoin$LeftRightEndObserver);
                        rVar.subscribe(observableGroupJoin$LeftRightEndObserver);
                        if (this.error.get() != null) {
                            hVar.clear();
                            cancelAll();
                            errorAll(tVar);
                            return;
                        }
                        try {
                            Object objApply2 = this.resultSelector.apply(objPoll, kVar);
                            Objects.requireNonNull(objApply2, "The resultSelector returned a null value");
                            tVar.onNext(objApply2);
                            Iterator<TRight> it2 = this.rights.values().iterator();
                            while (it2.hasNext()) {
                                kVar.onNext(it2.next());
                            }
                        } catch (Throwable th) {
                            fail(th, tVar, hVar);
                            return;
                        }
                    } catch (Throwable th2) {
                        fail(th2, tVar, hVar);
                        return;
                    }
                } else if (num == RIGHT_VALUE) {
                    int i10 = this.rightIndex;
                    this.rightIndex = i10 + 1;
                    this.rights.put(Integer.valueOf(i10), (TRight) objPoll);
                    try {
                        Object objApply3 = this.rightEnd.apply(objPoll);
                        Objects.requireNonNull(objApply3, "The rightEnd returned a null ObservableSource");
                        Nb.r rVar2 = (Nb.r) objApply3;
                        ObservableGroupJoin$LeftRightEndObserver observableGroupJoin$LeftRightEndObserver2 = new ObservableGroupJoin$LeftRightEndObserver(this, false, i10);
                        this.disposables.b(observableGroupJoin$LeftRightEndObserver2);
                        rVar2.subscribe(observableGroupJoin$LeftRightEndObserver2);
                        if (this.error.get() != null) {
                            hVar.clear();
                            cancelAll();
                            errorAll(tVar);
                            return;
                        } else {
                            Iterator<io.reactivex.rxjava3.subjects.k> it3 = this.lefts.values().iterator();
                            while (it3.hasNext()) {
                                it3.next().onNext(objPoll);
                            }
                        }
                    } catch (Throwable th3) {
                        fail(th3, tVar, hVar);
                        return;
                    }
                } else if (num == LEFT_CLOSE) {
                    ObservableGroupJoin$LeftRightEndObserver observableGroupJoin$LeftRightEndObserver3 = (ObservableGroupJoin$LeftRightEndObserver) objPoll;
                    io.reactivex.rxjava3.subjects.k kVarRemove = this.lefts.remove(Integer.valueOf(observableGroupJoin$LeftRightEndObserver3.index));
                    this.disposables.a(observableGroupJoin$LeftRightEndObserver3);
                    if (kVarRemove != null) {
                        kVarRemove.onComplete();
                    }
                } else {
                    ObservableGroupJoin$LeftRightEndObserver observableGroupJoin$LeftRightEndObserver4 = (ObservableGroupJoin$LeftRightEndObserver) objPoll;
                    this.rights.remove(Integer.valueOf(observableGroupJoin$LeftRightEndObserver4.index));
                    this.disposables.a(observableGroupJoin$LeftRightEndObserver4);
                }
            }
        }
        hVar.clear();
    }

    public void errorAll(Nb.t tVar) {
        Throwable thD = io.reactivex.rxjava3.internal.util.d.d(this.error);
        Iterator<io.reactivex.rxjava3.subjects.k> it = this.lefts.values().iterator();
        while (it.hasNext()) {
            it.next().onError(thD);
        }
        this.lefts.clear();
        this.rights.clear();
        tVar.onError(thD);
    }

    public void fail(Throwable th, Nb.t tVar, io.reactivex.rxjava3.operators.h hVar) {
        com.facebook.imagepipeline.nativecode.b.j0(th);
        io.reactivex.rxjava3.internal.util.d.a(this.error, th);
        hVar.clear();
        cancelAll();
        errorAll(tVar);
    }

    @Override // io.reactivex.rxjava3.internal.operators.observable.H
    public void innerClose(boolean z10, ObservableGroupJoin$LeftRightEndObserver observableGroupJoin$LeftRightEndObserver) {
        synchronized (this) {
            try {
                this.queue.a(z10 ? LEFT_CLOSE : RIGHT_CLOSE, observableGroupJoin$LeftRightEndObserver);
            } catch (Throwable th) {
                throw th;
            }
        }
        drain();
    }

    @Override // io.reactivex.rxjava3.internal.operators.observable.H
    public void innerCloseError(Throwable th) {
        if (io.reactivex.rxjava3.internal.util.d.a(this.error, th)) {
            drain();
        } else {
            com.ugreen.unisdk.h6magic.custom.ota.a.V(th);
        }
    }

    @Override // io.reactivex.rxjava3.internal.operators.observable.H
    public void innerComplete(ObservableGroupJoin$LeftRightObserver observableGroupJoin$LeftRightObserver) {
        this.disposables.c(observableGroupJoin$LeftRightObserver);
        this.active.decrementAndGet();
        drain();
    }

    @Override // io.reactivex.rxjava3.internal.operators.observable.H
    public void innerError(Throwable th) {
        if (!io.reactivex.rxjava3.internal.util.d.a(this.error, th)) {
            com.ugreen.unisdk.h6magic.custom.ota.a.V(th);
        } else {
            this.active.decrementAndGet();
            drain();
        }
    }

    @Override // io.reactivex.rxjava3.internal.operators.observable.H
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

    @Override // io.reactivex.rxjava3.disposables.b
    public boolean isDisposed() {
        return this.cancelled;
    }
}
