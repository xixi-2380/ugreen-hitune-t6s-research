package io.reactivex.rxjava3.internal.operators.maybe;

import io.reactivex.rxjava3.internal.disposables.SequentialDisposable;
import io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import io.reactivex.rxjava3.internal.util.AtomicThrowable;
import io.reactivex.rxjava3.internal.util.NotificationLite;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
final class MaybeConcatArrayDelayError$ConcatMaybeObserver<T> extends AtomicInteger implements Nb.l, Ae.d {
    private static final long serialVersionUID = 3520831347801429610L;
    final Ae.c downstream;
    int index;
    long produced;
    final Nb.m[] sources;
    final AtomicLong requested = new AtomicLong();
    final SequentialDisposable disposables = new SequentialDisposable();
    final AtomicReference<Object> current = new AtomicReference<>(NotificationLite.COMPLETE);
    final AtomicThrowable errors = new AtomicThrowable();

    public MaybeConcatArrayDelayError$ConcatMaybeObserver(Ae.c cVar, Nb.m[] mVarArr) {
        this.downstream = cVar;
        this.sources = mVarArr;
    }

    @Override // Ae.d
    public void cancel() {
        this.disposables.dispose();
        this.errors.tryTerminateAndReport();
    }

    public void drain() {
        if (getAndIncrement() != 0) {
            return;
        }
        AtomicReference<Object> atomicReference = this.current;
        Ae.c cVar = this.downstream;
        SequentialDisposable sequentialDisposable = this.disposables;
        while (!sequentialDisposable.isDisposed()) {
            Object obj = atomicReference.get();
            if (obj != null) {
                if (obj != NotificationLite.COMPLETE) {
                    long j = this.produced;
                    if (j != this.requested.get()) {
                        this.produced = j + 1;
                        atomicReference.lazySet(null);
                        cVar.onNext(obj);
                    }
                } else {
                    atomicReference.lazySet(null);
                }
                if (!sequentialDisposable.isDisposed()) {
                    int i3 = this.index;
                    Nb.m[] mVarArr = this.sources;
                    if (i3 == mVarArr.length) {
                        this.errors.tryTerminateConsumer(this.downstream);
                        return;
                    } else {
                        this.index = i3 + 1;
                        ((Nb.j) mVarArr[i3]).b(this);
                    }
                }
            }
            if (decrementAndGet() == 0) {
                return;
            }
        }
        atomicReference.lazySet(null);
    }

    @Override // Nb.l
    public void onComplete() {
        this.current.lazySet(NotificationLite.COMPLETE);
        drain();
    }

    @Override // Nb.l, Nb.A
    public void onError(Throwable th) {
        this.current.lazySet(NotificationLite.COMPLETE);
        if (this.errors.tryAddThrowableOrReport(th)) {
            drain();
        }
    }

    @Override // Nb.l, Nb.A
    public void onSubscribe(io.reactivex.rxjava3.disposables.b bVar) {
        this.disposables.replace(bVar);
    }

    @Override // Nb.l, Nb.A
    public void onSuccess(T t3) {
        this.current.lazySet(t3);
        drain();
    }

    @Override // Ae.d
    public void request(long j) {
        if (SubscriptionHelper.validate(j)) {
            com.ugreen.unisdk.h6magic.custom.ota.a.d(this.requested, j);
            drain();
        }
    }
}
