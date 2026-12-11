package io.reactivex.rxjava3.internal.operators.mixed;

import Nb.j;
import Nb.l;
import Nb.m;
import Nb.t;
import Ob.h;
import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import io.reactivex.rxjava3.internal.util.AtomicThrowable;
import io.reactivex.rxjava3.internal.util.ErrorMode;
import io.reactivex.rxjava3.operators.g;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
final class ObservableConcatMapMaybe$ConcatMapMaybeMainObserver<T, R> extends ConcatMapXMainObserver<T> {
    static final int STATE_ACTIVE = 1;
    static final int STATE_INACTIVE = 0;
    static final int STATE_RESULT_VALUE = 2;
    private static final long serialVersionUID = -9140123220065488293L;
    final t downstream;
    final ConcatMapMaybeObserver<R> inner;
    R item;
    final h mapper;
    volatile int state;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static final class ConcatMapMaybeObserver<R> extends AtomicReference<io.reactivex.rxjava3.disposables.b> implements l {
        private static final long serialVersionUID = -3051469169682093892L;
        final ObservableConcatMapMaybe$ConcatMapMaybeMainObserver<?, R> parent;

        public ConcatMapMaybeObserver(ObservableConcatMapMaybe$ConcatMapMaybeMainObserver<?, R> observableConcatMapMaybe$ConcatMapMaybeMainObserver) {
            this.parent = observableConcatMapMaybe$ConcatMapMaybeMainObserver;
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

    public ObservableConcatMapMaybe$ConcatMapMaybeMainObserver(t tVar, h hVar, int i3, ErrorMode errorMode) {
        super(i3, errorMode);
        this.downstream = tVar;
        this.mapper = hVar;
        this.inner = new ConcatMapMaybeObserver<>(this);
    }

    @Override // io.reactivex.rxjava3.internal.operators.mixed.ConcatMapXMainObserver
    public void clearValue() {
        this.item = null;
    }

    @Override // io.reactivex.rxjava3.internal.operators.mixed.ConcatMapXMainObserver
    public void disposeInner() {
        this.inner.dispose();
    }

    @Override // io.reactivex.rxjava3.internal.operators.mixed.ConcatMapXMainObserver
    public void drain() {
        if (getAndIncrement() != 0) {
            return;
        }
        t tVar = this.downstream;
        ErrorMode errorMode = this.errorMode;
        g gVar = this.queue;
        AtomicThrowable atomicThrowable = this.errors;
        int iAddAndGet = 1;
        while (true) {
            if (!this.disposed) {
                int i3 = this.state;
                if (atomicThrowable.get() != null && (errorMode == ErrorMode.IMMEDIATE || (errorMode == ErrorMode.BOUNDARY && i3 == 0))) {
                    break;
                }
                if (i3 == 0) {
                    boolean z10 = this.done;
                    try {
                        Object objPoll = gVar.poll();
                        boolean z11 = objPoll == null;
                        if (z10 && z11) {
                            atomicThrowable.tryTerminateConsumer(tVar);
                            return;
                        }
                        if (!z11) {
                            try {
                                Object objApply = this.mapper.apply(objPoll);
                                Objects.requireNonNull(objApply, "The mapper returned a null MaybeSource");
                                m mVar = (m) objApply;
                                this.state = 1;
                                ((j) mVar).b(this.inner);
                            } catch (Throwable th) {
                                com.facebook.imagepipeline.nativecode.b.j0(th);
                                this.upstream.dispose();
                                gVar.clear();
                                atomicThrowable.tryAddThrowableOrReport(th);
                                atomicThrowable.tryTerminateConsumer(tVar);
                                return;
                            }
                        }
                    } catch (Throwable th2) {
                        com.facebook.imagepipeline.nativecode.b.j0(th2);
                        this.disposed = true;
                        this.upstream.dispose();
                        atomicThrowable.tryAddThrowableOrReport(th2);
                        atomicThrowable.tryTerminateConsumer(tVar);
                        return;
                    }
                } else if (i3 == 2) {
                    R r3 = this.item;
                    this.item = null;
                    tVar.onNext(r3);
                    this.state = 0;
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
        atomicThrowable.tryTerminateConsumer(tVar);
    }

    public void innerComplete() {
        this.state = 0;
        drain();
    }

    public void innerError(Throwable th) {
        if (this.errors.tryAddThrowableOrReport(th)) {
            if (this.errorMode != ErrorMode.END) {
                this.upstream.dispose();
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

    @Override // io.reactivex.rxjava3.internal.operators.mixed.ConcatMapXMainObserver
    public void onSubscribeDownstream() {
        this.downstream.onSubscribe(this);
    }
}
