package io.reactivex.rxjava3.internal.operators.flowable;

import io.reactivex.rxjava3.exceptions.MissingBackpressureException;
import io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import io.reactivex.rxjava3.internal.util.AtomicThrowable;
import io.reactivex.rxjava3.operators.SpscArrayQueue;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
final class FlowableFlatMap$MergeSubscriber<T, U> extends AtomicInteger implements Nb.i, Ae.d {
    private static final long serialVersionUID = -2117620485640801370L;
    final int bufferSize;
    volatile boolean cancelled;
    final boolean delayErrors;
    volatile boolean done;
    final Ae.c downstream;
    final AtomicThrowable errors = new AtomicThrowable();
    long lastId;
    int lastIndex;
    final Ob.h mapper;
    final int maxConcurrency;
    volatile io.reactivex.rxjava3.operators.f queue;
    final AtomicLong requested;
    int scalarEmitted;
    final int scalarLimit;
    final AtomicReference<FlowableFlatMap$InnerSubscriber<?, ?>[]> subscribers;
    long uniqueId;
    Ae.d upstream;
    static final FlowableFlatMap$InnerSubscriber<?, ?>[] EMPTY = new FlowableFlatMap$InnerSubscriber[0];
    static final FlowableFlatMap$InnerSubscriber<?, ?>[] CANCELLED = new FlowableFlatMap$InnerSubscriber[0];

    public FlowableFlatMap$MergeSubscriber(Ae.c cVar, Ob.h hVar, boolean z10, int i3, int i10) {
        AtomicReference<FlowableFlatMap$InnerSubscriber<?, ?>[]> atomicReference = new AtomicReference<>();
        this.subscribers = atomicReference;
        this.requested = new AtomicLong();
        this.downstream = cVar;
        this.mapper = hVar;
        this.delayErrors = z10;
        this.maxConcurrency = i3;
        this.bufferSize = i10;
        this.scalarLimit = Math.max(1, i3 >> 1);
        atomicReference.lazySet(EMPTY);
    }

    public boolean addInner(FlowableFlatMap$InnerSubscriber<T, U> flowableFlatMap$InnerSubscriber) {
        while (true) {
            FlowableFlatMap$InnerSubscriber<?, ?>[] flowableFlatMap$InnerSubscriberArr = this.subscribers.get();
            if (flowableFlatMap$InnerSubscriberArr == CANCELLED) {
                flowableFlatMap$InnerSubscriber.dispose();
                return false;
            }
            int length = flowableFlatMap$InnerSubscriberArr.length;
            FlowableFlatMap$InnerSubscriber[] flowableFlatMap$InnerSubscriberArr2 = new FlowableFlatMap$InnerSubscriber[length + 1];
            System.arraycopy(flowableFlatMap$InnerSubscriberArr, 0, flowableFlatMap$InnerSubscriberArr2, 0, length);
            flowableFlatMap$InnerSubscriberArr2[length] = flowableFlatMap$InnerSubscriber;
            AtomicReference<FlowableFlatMap$InnerSubscriber<?, ?>[]> atomicReference = this.subscribers;
            while (!atomicReference.compareAndSet(flowableFlatMap$InnerSubscriberArr, (FlowableFlatMap$InnerSubscriber<?, ?>[]) flowableFlatMap$InnerSubscriberArr2)) {
                if (atomicReference.get() != flowableFlatMap$InnerSubscriberArr) {
                }
            }
            return true;
        }
    }

    @Override // Ae.d
    public void cancel() {
        io.reactivex.rxjava3.operators.f fVar;
        if (this.cancelled) {
            return;
        }
        this.cancelled = true;
        this.upstream.cancel();
        disposeAll();
        if (getAndIncrement() != 0 || (fVar = this.queue) == null) {
            return;
        }
        fVar.clear();
    }

    public boolean checkTerminate() {
        if (this.cancelled) {
            clearScalarQueue();
            return true;
        }
        if (this.delayErrors || this.errors.get() == null) {
            return false;
        }
        clearScalarQueue();
        this.errors.tryTerminateConsumer(this.downstream);
        return true;
    }

    public void clearScalarQueue() {
        io.reactivex.rxjava3.operators.f fVar = this.queue;
        if (fVar != null) {
            fVar.clear();
        }
    }

    public void disposeAll() {
        AtomicReference<FlowableFlatMap$InnerSubscriber<?, ?>[]> atomicReference = this.subscribers;
        FlowableFlatMap$InnerSubscriber<?, ?>[] flowableFlatMap$InnerSubscriberArr = CANCELLED;
        FlowableFlatMap$InnerSubscriber<?, ?>[] andSet = atomicReference.getAndSet(flowableFlatMap$InnerSubscriberArr);
        if (andSet != flowableFlatMap$InnerSubscriberArr) {
            for (FlowableFlatMap$InnerSubscriber<?, ?> flowableFlatMap$InnerSubscriber : andSet) {
                flowableFlatMap$InnerSubscriber.dispose();
            }
            this.errors.tryTerminateAndReport();
        }
    }

    public void drain() {
        if (getAndIncrement() == 0) {
            drainLoop();
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x015d  */
    /* JADX WARN: Code duplicated, block: B:106:0x0167  */
    /* JADX WARN: Code duplicated, block: B:108:0x016d  */
    /* JADX WARN: Code duplicated, block: B:124:0x00e1 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:129:0x01a5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:130:0x01a5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:132:0x01a5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:141:0x0175 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:142:0x0165 A[EDGE_INSN: B:142:0x0165->B:105:0x0165 BREAK  A[LOOP:2: B:56:0x00b9->B:109:0x016e], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:145:0x016e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:148:0x00ca A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:150:0x0117 A[EDGE_INSN: B:150:0x0117->B:82:0x0117 BREAK  A[LOOP:4: B:65:0x00d5->B:73:0x00e8], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:57:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:60:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:64:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:67:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:73:0x00e8 A[LOOP:4: B:65:0x00d5->B:73:0x00e8, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:84:0x011b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:85:0x011d  */
    /* JADX WARN: Code duplicated, block: B:86:0x0128  */
    /* JADX WARN: Code duplicated, block: B:88:0x0135  */
    /* JADX WARN: Multi-variable type inference failed */
    public void drainLoop() {
        boolean z10;
        long j;
        int i3;
        long j2;
        boolean z11;
        long j3;
        int i10;
        int i11;
        boolean z12;
        FlowableFlatMap$InnerSubscriber<T, U> flowableFlatMap$InnerSubscriber;
        Object objPoll;
        io.reactivex.rxjava3.operators.g gVar;
        int i12;
        boolean z13;
        long j9;
        long jAddAndGet;
        Ae.c cVar = this.downstream;
        int iAddAndGet = 1;
        while (!checkTerminate()) {
            io.reactivex.rxjava3.operators.f fVar = this.queue;
            long jAddAndGet2 = this.requested.get();
            boolean z14 = jAddAndGet2 == Long.MAX_VALUE;
            if (fVar != null) {
                long j10 = 0;
                j = 0;
                while (true) {
                    if (jAddAndGet2 == 0) {
                        z10 = true;
                        break;
                    }
                    z10 = true;
                    Object objPoll2 = fVar.poll();
                    if (checkTerminate()) {
                        return;
                    }
                    if (objPoll2 == null) {
                        break;
                    }
                    cVar.onNext(objPoll2);
                    j++;
                    j10++;
                    jAddAndGet2--;
                }
                if (j10 != 0) {
                    jAddAndGet2 = z14 ? Long.MAX_VALUE : this.requested.addAndGet(-j10);
                }
            } else {
                z10 = true;
                j = 0;
            }
            boolean z15 = this.done;
            io.reactivex.rxjava3.operators.f fVar2 = this.queue;
            FlowableFlatMap$InnerSubscriber<?, ?>[] flowableFlatMap$InnerSubscriberArr = this.subscribers.get();
            int length = flowableFlatMap$InnerSubscriberArr.length;
            if (z15 && ((fVar2 == null || fVar2.isEmpty()) && length == 0)) {
                this.errors.tryTerminateConsumer(this.downstream);
                return;
            }
            if (length != 0) {
                long j11 = this.lastId;
                int i13 = this.lastIndex;
                if (length > i13) {
                    j2 = 0;
                    if (flowableFlatMap$InnerSubscriberArr[i13].f32782id != j11) {
                    }
                    j3 = jAddAndGet2;
                    i10 = 0;
                    i11 = i13;
                    z12 = false;
                    while (true) {
                        if (i10 < length) {
                            i3 = iAddAndGet;
                            flowableFlatMap$InnerSubscriberArr = flowableFlatMap$InnerSubscriberArr;
                            break;
                        }
                        if (checkTerminate()) {
                            return;
                        }
                        flowableFlatMap$InnerSubscriber = flowableFlatMap$InnerSubscriberArr[i11];
                        objPoll = null;
                        while (true) {
                            gVar = flowableFlatMap$InnerSubscriber.queue;
                            if (gVar != null) {
                                i3 = iAddAndGet;
                                i10 = i10;
                                flowableFlatMap$InnerSubscriberArr = flowableFlatMap$InnerSubscriberArr;
                                break;
                            }
                            i3 = iAddAndGet;
                            j9 = j2;
                            while (j3 != j2) {
                                if (checkTerminate()) {
                                    return;
                                }
                                try {
                                    objPoll = gVar.poll();
                                    if (objPoll == null) {
                                        break;
                                    }
                                    cVar.onNext(objPoll);
                                    j3--;
                                    j9++;
                                } catch (Throwable th) {
                                    com.facebook.imagepipeline.nativecode.b.j0(th);
                                    flowableFlatMap$InnerSubscriber.dispose();
                                    this.errors.tryAddThrowableOrReport(th);
                                    if (!this.delayErrors) {
                                        this.upstream.cancel();
                                    }
                                    if (checkTerminate()) {
                                        return;
                                    }
                                    removeInner(flowableFlatMap$InnerSubscriber);
                                    i12 = i10 + 1;
                                    flowableFlatMap$InnerSubscriberArr = flowableFlatMap$InnerSubscriberArr;
                                    z12 = z10;
                                }
                            }
                            if (j9 != j2) {
                                if (z14) {
                                    jAddAndGet = Long.MAX_VALUE;
                                } else {
                                    jAddAndGet = this.requested.addAndGet(-j9);
                                }
                                flowableFlatMap$InnerSubscriber.requestMore(j9);
                                j3 = jAddAndGet;
                            } else {
                                i10 = i10;
                                flowableFlatMap$InnerSubscriberArr = flowableFlatMap$InnerSubscriberArr;
                            }
                            if (j3 == j2 || objPoll == null) {
                                break;
                            }
                            flowableFlatMap$InnerSubscriberArr = flowableFlatMap$InnerSubscriberArr;
                            iAddAndGet = i3;
                            i10 = i10;
                        }
                        z13 = flowableFlatMap$InnerSubscriber.done;
                        io.reactivex.rxjava3.operators.g gVar2 = flowableFlatMap$InnerSubscriber.queue;
                        if (z13 && (gVar2 == null || gVar2.isEmpty())) {
                            removeInner(flowableFlatMap$InnerSubscriber);
                            if (checkTerminate()) {
                                return;
                            }
                            j++;
                            z12 = z10;
                        }
                        if (j3 == j2) {
                            break;
                        }
                        i11++;
                        i12 = i10;
                        if (i11 == length) {
                            i11 = 0;
                        }
                        i10 = i12 + 1;
                        flowableFlatMap$InnerSubscriberArr = flowableFlatMap$InnerSubscriberArr;
                        iAddAndGet = i3;
                    }
                    z11 = z12;
                    this.lastIndex = i11;
                    this.lastId = flowableFlatMap$InnerSubscriberArr[i11].f32782id;
                } else {
                    j2 = 0;
                }
                if (length <= i13) {
                    i13 = 0;
                }
                for (int i14 = 0; i14 < length && flowableFlatMap$InnerSubscriberArr[i13].f32782id != j11; i14++) {
                    i13++;
                    if (i13 == length) {
                        i13 = 0;
                    }
                }
                this.lastIndex = i13;
                this.lastId = flowableFlatMap$InnerSubscriberArr[i13].f32782id;
                j3 = jAddAndGet2;
                i10 = 0;
                i11 = i13;
                z12 = false;
                while (true) {
                    if (i10 < length) {
                        i3 = iAddAndGet;
                        flowableFlatMap$InnerSubscriberArr = flowableFlatMap$InnerSubscriberArr;
                        break;
                    }
                    if (checkTerminate()) {
                        return;
                    }
                    flowableFlatMap$InnerSubscriber = flowableFlatMap$InnerSubscriberArr[i11];
                    objPoll = null;
                    while (true) {
                        gVar = flowableFlatMap$InnerSubscriber.queue;
                        if (gVar != null) {
                            i3 = iAddAndGet;
                            j9 = j2;
                            while (j3 != j2) {
                                if (checkTerminate()) {
                                    return;
                                }
                                objPoll = gVar.poll();
                                if (objPoll == null) {
                                    break;
                                    break;
                                } else {
                                    cVar.onNext(objPoll);
                                    j3--;
                                    j9++;
                                }
                            }
                            if (j9 != j2) {
                                if (z14) {
                                    jAddAndGet = this.requested.addAndGet(-j9);
                                } else {
                                    jAddAndGet = Long.MAX_VALUE;
                                }
                                flowableFlatMap$InnerSubscriber.requestMore(j9);
                                j3 = jAddAndGet;
                            } else {
                                i10 = i10;
                                flowableFlatMap$InnerSubscriberArr = flowableFlatMap$InnerSubscriberArr;
                            }
                            if (j3 == j2) {
                                break;
                            }
                            break;
                            break;
                        }
                        i3 = iAddAndGet;
                        i10 = i10;
                        flowableFlatMap$InnerSubscriberArr = flowableFlatMap$InnerSubscriberArr;
                        break;
                        flowableFlatMap$InnerSubscriberArr = flowableFlatMap$InnerSubscriberArr;
                        iAddAndGet = i3;
                        i10 = i10;
                    }
                    z13 = flowableFlatMap$InnerSubscriber.done;
                    io.reactivex.rxjava3.operators.g gVar3 = flowableFlatMap$InnerSubscriber.queue;
                    if (z13) {
                        removeInner(flowableFlatMap$InnerSubscriber);
                        if (checkTerminate()) {
                            return;
                        }
                        j++;
                        z12 = z10;
                    }
                    if (j3 == j2) {
                        break;
                        break;
                    }
                    i11++;
                    i12 = i10;
                    if (i11 == length) {
                        i11 = 0;
                    }
                    i10 = i12 + 1;
                    flowableFlatMap$InnerSubscriberArr = flowableFlatMap$InnerSubscriberArr;
                    iAddAndGet = i3;
                }
                z11 = z12;
                this.lastIndex = i11;
                this.lastId = flowableFlatMap$InnerSubscriberArr[i11].f32782id;
            } else {
                i3 = iAddAndGet;
                j2 = 0;
                z11 = false;
            }
            long j12 = j;
            if (j12 != j2 && !this.cancelled) {
                this.upstream.request(j12);
            }
            if (z11) {
                iAddAndGet = i3;
            } else {
                iAddAndGet = addAndGet(-i3);
                if (iAddAndGet == 0) {
                    return;
                }
            }
        }
    }

    public io.reactivex.rxjava3.operators.g getMainQueue() {
        io.reactivex.rxjava3.operators.f hVar = this.queue;
        if (hVar == null) {
            hVar = this.maxConcurrency == Integer.MAX_VALUE ? new io.reactivex.rxjava3.operators.h(this.bufferSize) : new SpscArrayQueue(this.maxConcurrency);
            this.queue = hVar;
        }
        return hVar;
    }

    public void innerError(FlowableFlatMap$InnerSubscriber<T, U> flowableFlatMap$InnerSubscriber, Throwable th) {
        if (this.errors.tryAddThrowableOrReport(th)) {
            flowableFlatMap$InnerSubscriber.done = true;
            if (!this.delayErrors) {
                this.upstream.cancel();
                for (FlowableFlatMap$InnerSubscriber<?, ?> flowableFlatMap$InnerSubscriber2 : this.subscribers.getAndSet(CANCELLED)) {
                    flowableFlatMap$InnerSubscriber2.dispose();
                }
            }
            drain();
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
        if (this.done) {
            com.ugreen.unisdk.h6magic.custom.ota.a.V(th);
            return;
        }
        if (this.errors.tryAddThrowableOrReport(th)) {
            this.done = true;
            if (!this.delayErrors) {
                for (FlowableFlatMap$InnerSubscriber<?, ?> flowableFlatMap$InnerSubscriber : this.subscribers.getAndSet(CANCELLED)) {
                    flowableFlatMap$InnerSubscriber.dispose();
                }
            }
            drain();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // Ae.c
    public void onNext(T t3) {
        if (this.done) {
            return;
        }
        try {
            Object objApply = this.mapper.apply(t3);
            Objects.requireNonNull(objApply, "The mapper returned a null Publisher");
            Ae.b bVar = (Ae.b) objApply;
            if (!(bVar instanceof Ob.j)) {
                int i3 = this.bufferSize;
                long j = this.uniqueId;
                this.uniqueId = 1 + j;
                FlowableFlatMap$InnerSubscriber flowableFlatMap$InnerSubscriber = new FlowableFlatMap$InnerSubscriber(this, i3, j);
                if (addInner(flowableFlatMap$InnerSubscriber)) {
                    bVar.subscribe(flowableFlatMap$InnerSubscriber);
                    return;
                }
                return;
            }
            try {
                Object obj = ((Ob.j) bVar).get();
                if (obj != null) {
                    tryEmitScalar(obj);
                    return;
                }
                if (this.maxConcurrency == Integer.MAX_VALUE || this.cancelled) {
                    return;
                }
                int i10 = this.scalarEmitted + 1;
                this.scalarEmitted = i10;
                int i11 = this.scalarLimit;
                if (i10 == i11) {
                    this.scalarEmitted = 0;
                    this.upstream.request(i11);
                }
            } catch (Throwable th) {
                com.facebook.imagepipeline.nativecode.b.j0(th);
                this.errors.tryAddThrowableOrReport(th);
                drain();
            }
        } catch (Throwable th2) {
            com.facebook.imagepipeline.nativecode.b.j0(th2);
            this.upstream.cancel();
            onError(th2);
        }
    }

    @Override // Ae.c
    public void onSubscribe(Ae.d dVar) {
        if (SubscriptionHelper.validate(this.upstream, dVar)) {
            this.upstream = dVar;
            this.downstream.onSubscribe(this);
            if (this.cancelled) {
                return;
            }
            int i3 = this.maxConcurrency;
            if (i3 == Integer.MAX_VALUE) {
                dVar.request(Long.MAX_VALUE);
            } else {
                dVar.request(i3);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void removeInner(FlowableFlatMap$InnerSubscriber<T, U> flowableFlatMap$InnerSubscriber) {
        FlowableFlatMap$InnerSubscriber<?, ?>[] flowableFlatMap$InnerSubscriberArr;
        while (true) {
            FlowableFlatMap$InnerSubscriber<?, ?>[] flowableFlatMap$InnerSubscriberArr2 = this.subscribers.get();
            int length = flowableFlatMap$InnerSubscriberArr2.length;
            if (length == 0) {
                return;
            }
            int i3 = 0;
            while (true) {
                if (i3 >= length) {
                    i3 = -1;
                    break;
                } else if (flowableFlatMap$InnerSubscriberArr2[i3] == flowableFlatMap$InnerSubscriber) {
                    break;
                } else {
                    i3++;
                }
            }
            if (i3 < 0) {
                return;
            }
            if (length == 1) {
                flowableFlatMap$InnerSubscriberArr = EMPTY;
            } else {
                FlowableFlatMap$InnerSubscriber<?, ?>[] flowableFlatMap$InnerSubscriberArr3 = new FlowableFlatMap$InnerSubscriber[length - 1];
                System.arraycopy(flowableFlatMap$InnerSubscriberArr2, 0, flowableFlatMap$InnerSubscriberArr3, 0, i3);
                System.arraycopy(flowableFlatMap$InnerSubscriberArr2, i3 + 1, flowableFlatMap$InnerSubscriberArr3, i3, (length - i3) - 1);
                flowableFlatMap$InnerSubscriberArr = flowableFlatMap$InnerSubscriberArr3;
            }
            AtomicReference<FlowableFlatMap$InnerSubscriber<?, ?>[]> atomicReference = this.subscribers;
            while (!atomicReference.compareAndSet(flowableFlatMap$InnerSubscriberArr2, flowableFlatMap$InnerSubscriberArr)) {
                if (atomicReference.get() != flowableFlatMap$InnerSubscriberArr2) {
                }
            }
            return;
        }
    }

    @Override // Ae.d
    public void request(long j) {
        if (SubscriptionHelper.validate(j)) {
            com.ugreen.unisdk.h6magic.custom.ota.a.d(this.requested, j);
            drain();
        }
    }

    public void tryEmit(U u3, FlowableFlatMap$InnerSubscriber<T, U> flowableFlatMap$InnerSubscriber) {
        if (get() == 0 && compareAndSet(0, 1)) {
            long j = this.requested.get();
            io.reactivex.rxjava3.operators.g spscArrayQueue = flowableFlatMap$InnerSubscriber.queue;
            if (j == 0 || !(spscArrayQueue == null || spscArrayQueue.isEmpty())) {
                if (spscArrayQueue == null) {
                    spscArrayQueue = new SpscArrayQueue(this.bufferSize);
                    flowableFlatMap$InnerSubscriber.queue = spscArrayQueue;
                }
                if (!spscArrayQueue.offer(u3)) {
                    onError(new MissingBackpressureException("Inner queue full?!"));
                }
            } else {
                this.downstream.onNext(u3);
                if (j != Long.MAX_VALUE) {
                    this.requested.decrementAndGet();
                }
                flowableFlatMap$InnerSubscriber.requestMore(1L);
            }
            if (decrementAndGet() == 0) {
                return;
            }
        } else {
            io.reactivex.rxjava3.operators.g spscArrayQueue2 = flowableFlatMap$InnerSubscriber.queue;
            if (spscArrayQueue2 == null) {
                spscArrayQueue2 = new SpscArrayQueue(this.bufferSize);
                flowableFlatMap$InnerSubscriber.queue = spscArrayQueue2;
            }
            if (!spscArrayQueue2.offer(u3)) {
                onError(new MissingBackpressureException("Inner queue full?!"));
                return;
            } else if (getAndIncrement() != 0) {
                return;
            }
        }
        drainLoop();
    }

    public void tryEmitScalar(U u3) {
        if (get() == 0 && compareAndSet(0, 1)) {
            long j = this.requested.get();
            io.reactivex.rxjava3.operators.g mainQueue = this.queue;
            if (j == 0 || !(mainQueue == null || mainQueue.isEmpty())) {
                if (mainQueue == null) {
                    mainQueue = getMainQueue();
                }
                if (!mainQueue.offer(u3)) {
                    onError(new MissingBackpressureException("Scalar queue full?!"));
                }
            } else {
                this.downstream.onNext(u3);
                if (j != Long.MAX_VALUE) {
                    this.requested.decrementAndGet();
                }
                if (this.maxConcurrency != Integer.MAX_VALUE && !this.cancelled) {
                    int i3 = this.scalarEmitted + 1;
                    this.scalarEmitted = i3;
                    int i10 = this.scalarLimit;
                    if (i3 == i10) {
                        this.scalarEmitted = 0;
                        this.upstream.request(i10);
                    }
                }
            }
            if (decrementAndGet() == 0) {
                return;
            }
        } else if (!getMainQueue().offer(u3)) {
            onError(new MissingBackpressureException("Scalar queue full?!"));
            return;
        } else if (getAndIncrement() != 0) {
            return;
        }
        drainLoop();
    }
}
