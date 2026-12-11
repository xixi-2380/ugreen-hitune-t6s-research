package io.reactivex.rxjava3.internal.operators.maybe;

import io.reactivex.rxjava3.internal.disposables.SequentialDisposable;
import io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import io.reactivex.rxjava3.internal.util.NotificationLite;
import java.util.Iterator;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
final class MaybeConcatIterable$ConcatMaybeObserver<T> extends AtomicInteger implements Nb.l, Ae.d {
    private static final long serialVersionUID = 3520831347801429610L;
    final Ae.c downstream;
    long produced;
    final Iterator<? extends Nb.m> sources;
    final AtomicLong requested = new AtomicLong();
    final SequentialDisposable disposables = new SequentialDisposable();
    final AtomicReference<Object> current = new AtomicReference<>(NotificationLite.COMPLETE);

    public MaybeConcatIterable$ConcatMaybeObserver(Ae.c cVar, Iterator<? extends Nb.m> it) {
        this.downstream = cVar;
        this.sources = it;
    }

    @Override // Ae.d
    public void cancel() {
        this.disposables.dispose();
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
                    try {
                        if (this.sources.hasNext()) {
                            try {
                                Nb.m next = this.sources.next();
                                Objects.requireNonNull(next, "The source Iterator returned a null MaybeSource");
                                ((Nb.j) next).b(this);
                            } catch (Throwable th) {
                                com.facebook.imagepipeline.nativecode.b.j0(th);
                                cVar.onError(th);
                                return;
                            }
                        } else {
                            cVar.onComplete();
                        }
                    } catch (Throwable th2) {
                        com.facebook.imagepipeline.nativecode.b.j0(th2);
                        cVar.onError(th2);
                        return;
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
        this.downstream.onError(th);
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
