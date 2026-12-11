package io.reactivex.rxjava3.internal.operators.mixed;

import Ae.d;
import Nb.j;
import Nb.l;
import Nb.m;
import Ob.h;
import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import io.reactivex.rxjava3.internal.util.AtomicThrowable;
import io.reactivex.rxjava3.internal.util.ErrorMode;
import io.reactivex.rxjava3.operators.g;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
final class FlowableConcatMapMaybe$ConcatMapMaybeSubscriber<T, R> extends ConcatMapXMainSubscriber<T> implements d {
    static final int STATE_ACTIVE = 1;
    static final int STATE_INACTIVE = 0;
    static final int STATE_RESULT_VALUE = 2;
    private static final long serialVersionUID = -9140123220065488293L;
    int consumed;
    final Ae.c downstream;
    long emitted;
    final ConcatMapMaybeObserver<R> inner;
    R item;
    final h mapper;
    final AtomicLong requested;
    volatile int state;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static final class ConcatMapMaybeObserver<R> extends AtomicReference<io.reactivex.rxjava3.disposables.b> implements l {
        private static final long serialVersionUID = -3051469169682093892L;
        final FlowableConcatMapMaybe$ConcatMapMaybeSubscriber<?, R> parent;

        public ConcatMapMaybeObserver(FlowableConcatMapMaybe$ConcatMapMaybeSubscriber<?, R> flowableConcatMapMaybe$ConcatMapMaybeSubscriber) {
            this.parent = flowableConcatMapMaybe$ConcatMapMaybeSubscriber;
        }

        public void dispose() {
            DisposableHelper.dispose(this);
        }

        @Override // Nb.l
        public void onComplete() {
            this.parent.innerComplete();
        }

        @Override // Nb.l, Nb.A
        public void onError(Throwable th) {
            this.parent.innerError(th);
        }

        @Override // Nb.l, Nb.A
        public void onSubscribe(io.reactivex.rxjava3.disposables.b bVar) {
            DisposableHelper.replace(this, bVar);
        }

        @Override // Nb.l, Nb.A
        public void onSuccess(R r3) {
            this.parent.innerSuccess(r3);
        }
    }

    public FlowableConcatMapMaybe$ConcatMapMaybeSubscriber(Ae.c cVar, h hVar, int i3, ErrorMode errorMode) {
        super(i3, errorMode);
        this.downstream = cVar;
        this.mapper = hVar;
        this.requested = new AtomicLong();
        this.inner = new ConcatMapMaybeObserver<>(this);
    }

    @Override // Ae.d
    public void cancel() {
        stop();
    }

    @Override // io.reactivex.rxjava3.internal.operators.mixed.ConcatMapXMainSubscriber
    public void clearValue() {
        this.item = null;
    }

    @Override // io.reactivex.rxjava3.internal.operators.mixed.ConcatMapXMainSubscriber
    public void disposeInner() {
        this.inner.dispose();
    }

    @Override // io.reactivex.rxjava3.internal.operators.mixed.ConcatMapXMainSubscriber
    public void drain() {
        if (getAndIncrement() != 0) {
            return;
        }
        Ae.c cVar = this.downstream;
        ErrorMode errorMode = this.errorMode;
        g gVar = this.queue;
        AtomicThrowable atomicThrowable = this.errors;
        AtomicLong atomicLong = this.requested;
        int i3 = this.prefetch;
        int i10 = i3 - (i3 >> 1);
        boolean z10 = this.syncFused;
        int iAddAndGet = 1;
        while (true) {
            if (!this.cancelled) {
                int i11 = this.state;
                if (atomicThrowable.get() != null && (errorMode == ErrorMode.IMMEDIATE || (errorMode == ErrorMode.BOUNDARY && i11 == 0))) {
                    break;
                }
                if (i11 == 0) {
                    boolean z11 = this.done;
                    try {
                        Object objPoll = gVar.poll();
                        boolean z12 = objPoll == null;
                        if (z11 && z12) {
                            atomicThrowable.tryTerminateConsumer(cVar);
                            return;
                        }
                        if (!z12) {
                            if (!z10) {
                                int i12 = this.consumed + 1;
                                if (i12 == i10) {
                                    this.consumed = 0;
                                    this.upstream.request(i10);
                                } else {
                                    this.consumed = i12;
                                }
                            }
                            try {
                                Object objApply = this.mapper.apply(objPoll);
                                Objects.requireNonNull(objApply, "The mapper returned a null MaybeSource");
                                m mVar = (m) objApply;
                                this.state = 1;
                                ((j) mVar).b(this.inner);
                            } catch (Throwable th) {
                                com.facebook.imagepipeline.nativecode.b.j0(th);
                                this.upstream.cancel();
                                gVar.clear();
                                atomicThrowable.tryAddThrowableOrReport(th);
                                atomicThrowable.tryTerminateConsumer(cVar);
                                return;
                            }
                        }
                    } catch (Throwable th2) {
                        com.facebook.imagepipeline.nativecode.b.j0(th2);
                        this.upstream.cancel();
                        atomicThrowable.tryAddThrowableOrReport(th2);
                        atomicThrowable.tryTerminateConsumer(cVar);
                        return;
                    }
                } else if (i11 == 2) {
                    long j = this.emitted;
                    if (j != atomicLong.get()) {
                        R r3 = this.item;
                        this.item = null;
                        cVar.onNext(r3);
                        this.emitted = j + 1;
                        this.state = 0;
                    }
                }
            } else {
                gVar.clear();
                this.item = null;
            }
            iAddAndGet = addAndGet(-iAddAndGet);
            if (iAddAndGet == 0) {
                return;
            }
        }
        gVar.clear();
        this.item = null;
        atomicThrowable.tryTerminateConsumer(cVar);
    }

    public void innerComplete() {
        this.state = 0;
        drain();
    }

    public void innerError(Throwable th) {
        if (this.errors.tryAddThrowableOrReport(th)) {
            if (this.errorMode != ErrorMode.END) {
                this.upstream.cancel();
            }
            this.state = 0;
            drain();
        }
    }

    public void innerSuccess(R r3) {
        this.item = r3;
        this.state = 2;
        drain();
    }

    @Override // io.reactivex.rxjava3.internal.operators.mixed.ConcatMapXMainSubscriber
    public void onSubscribeDownstream() {
        this.downstream.onSubscribe(this);
    }

    @Override // Ae.d
    public void request(long j) {
        com.ugreen.unisdk.h6magic.custom.ota.a.d(this.requested, j);
        drain();
    }
}
