package io.reactivex.rxjava3.internal.operators.flowable;

import io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import io.reactivex.rxjava3.internal.util.AtomicThrowable;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
final class FlowableSequenceEqualSingle$EqualCoordinator<T> extends AtomicInteger implements io.reactivex.rxjava3.disposables.b, A {
    private static final long serialVersionUID = -6178010334400373240L;
    final Ob.d comparer;
    final Nb.A downstream;
    final AtomicThrowable errors = new AtomicThrowable();
    final FlowableSequenceEqual$EqualSubscriber<T> first;
    final FlowableSequenceEqual$EqualSubscriber<T> second;
    T v1;

    /* JADX INFO: renamed from: v2, reason: collision with root package name */
    T f32788v2;

    public FlowableSequenceEqualSingle$EqualCoordinator(Nb.A a2, int i3, Ob.d dVar) {
        this.downstream = a2;
        this.comparer = dVar;
        this.first = new FlowableSequenceEqual$EqualSubscriber<>(this, i3);
        this.second = new FlowableSequenceEqual$EqualSubscriber<>(this, i3);
    }

    public void cancelAndClear() {
        this.first.cancel();
        this.first.clear();
        this.second.cancel();
        this.second.clear();
    }

    @Override // io.reactivex.rxjava3.disposables.b
    public void dispose() {
        this.first.cancel();
        this.second.cancel();
        this.errors.tryTerminateAndReport();
        if (getAndIncrement() == 0) {
            this.first.clear();
            this.second.clear();
        }
    }

    @Override // io.reactivex.rxjava3.internal.operators.flowable.A
    public void drain() {
        if (getAndIncrement() != 0) {
            return;
        }
        int iAddAndGet = 1;
        do {
            io.reactivex.rxjava3.operators.g gVar = this.first.queue;
            io.reactivex.rxjava3.operators.g gVar2 = this.second.queue;
            if (gVar != null && gVar2 != null) {
                while (true) {
                    if (isDisposed()) {
                        this.first.clear();
                        this.second.clear();
                        return;
                    }
                    if (this.errors.get() != null) {
                        cancelAndClear();
                        this.errors.tryTerminateConsumer(this.downstream);
                        return;
                    }
                    boolean z10 = this.first.done;
                    T t3 = this.v1;
                    if (t3 == null) {
                        try {
                            t3 = (T) gVar.poll();
                            this.v1 = t3;
                        } catch (Throwable th) {
                            com.facebook.imagepipeline.nativecode.b.j0(th);
                            cancelAndClear();
                            this.errors.tryAddThrowableOrReport(th);
                            this.errors.tryTerminateConsumer(this.downstream);
                            return;
                        }
                    }
                    boolean z11 = t3 == null;
                    boolean z12 = this.second.done;
                    T t8 = this.f32788v2;
                    if (t8 == null) {
                        try {
                            t8 = (T) gVar2.poll();
                            this.f32788v2 = t8;
                        } catch (Throwable th2) {
                            com.facebook.imagepipeline.nativecode.b.j0(th2);
                            cancelAndClear();
                            this.errors.tryAddThrowableOrReport(th2);
                            this.errors.tryTerminateConsumer(this.downstream);
                            return;
                        }
                    }
                    boolean z13 = t8 == null;
                    if (z10 && z12 && z11 && z13) {
                        this.downstream.onSuccess(Boolean.TRUE);
                        return;
                    }
                    if (z10 && z12 && z11 != z13) {
                        cancelAndClear();
                        this.downstream.onSuccess(Boolean.FALSE);
                        return;
                    }
                    if (z11 || z13) {
                        break;
                    }
                    try {
                        ((w2.c) this.comparer).getClass();
                        if (!Objects.equals(t3, t8)) {
                            cancelAndClear();
                            this.downstream.onSuccess(Boolean.FALSE);
                            return;
                        } else {
                            this.v1 = null;
                            this.f32788v2 = null;
                            this.first.request();
                            this.second.request();
                        }
                    } catch (Throwable th3) {
                        com.facebook.imagepipeline.nativecode.b.j0(th3);
                        cancelAndClear();
                        this.errors.tryAddThrowableOrReport(th3);
                        this.errors.tryTerminateConsumer(this.downstream);
                        return;
                    }
                }
            } else if (isDisposed()) {
                this.first.clear();
                this.second.clear();
                return;
            } else if (this.errors.get() != null) {
                cancelAndClear();
                this.errors.tryTerminateConsumer(this.downstream);
                return;
            }
            iAddAndGet = addAndGet(-iAddAndGet);
        } while (iAddAndGet != 0);
    }

    @Override // io.reactivex.rxjava3.internal.operators.flowable.A
    public void innerError(Throwable th) {
        if (this.errors.tryAddThrowableOrReport(th)) {
            drain();
        }
    }

    @Override // io.reactivex.rxjava3.disposables.b
    public boolean isDisposed() {
        return this.first.get() == SubscriptionHelper.CANCELLED;
    }

    public void subscribe(Ae.b bVar, Ae.b bVar2) {
        bVar.subscribe(this.first);
        bVar2.subscribe(this.second);
    }
}
