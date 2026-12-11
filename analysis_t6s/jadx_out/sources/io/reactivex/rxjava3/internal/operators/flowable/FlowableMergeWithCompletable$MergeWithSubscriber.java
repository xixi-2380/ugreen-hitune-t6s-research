package io.reactivex.rxjava3.internal.operators.flowable;

import Nb.InterfaceC0243c;
import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import io.reactivex.rxjava3.internal.util.AtomicThrowable;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
final class FlowableMergeWithCompletable$MergeWithSubscriber<T> extends AtomicInteger implements Nb.i, Ae.d {
    private static final long serialVersionUID = -4592979584110982903L;
    final Ae.c downstream;
    volatile boolean mainDone;
    volatile boolean otherDone;
    final AtomicReference<Ae.d> mainSubscription = new AtomicReference<>();
    final OtherObserver otherObserver = new OtherObserver(this);
    final AtomicThrowable errors = new AtomicThrowable();
    final AtomicLong requested = new AtomicLong();

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static final class OtherObserver extends AtomicReference<io.reactivex.rxjava3.disposables.b> implements InterfaceC0243c {
        private static final long serialVersionUID = -2935427570954647017L;
        final FlowableMergeWithCompletable$MergeWithSubscriber<?> parent;

        public OtherObserver(FlowableMergeWithCompletable$MergeWithSubscriber<?> flowableMergeWithCompletable$MergeWithSubscriber) {
            this.parent = flowableMergeWithCompletable$MergeWithSubscriber;
        }

        @Override // Nb.InterfaceC0243c
        public void onComplete() {
            this.parent.otherComplete();
        }

        @Override // Nb.InterfaceC0243c
        public void onError(Throwable th) {
            this.parent.otherError(th);
        }

        @Override // Nb.InterfaceC0243c
        public void onSubscribe(io.reactivex.rxjava3.disposables.b bVar) {
            DisposableHelper.setOnce(this, bVar);
        }
    }

    public FlowableMergeWithCompletable$MergeWithSubscriber(Ae.c cVar) {
        this.downstream = cVar;
    }

    @Override // Ae.d
    public void cancel() {
        SubscriptionHelper.cancel(this.mainSubscription);
        DisposableHelper.dispose(this.otherObserver);
        this.errors.tryTerminateAndReport();
    }

    @Override // Ae.c
    public void onComplete() {
        this.mainDone = true;
        if (this.otherDone) {
            p078fc.b.K(this.downstream, this, this.errors);
        }
    }

    @Override // Ae.c
    public void onError(Throwable th) {
        DisposableHelper.dispose(this.otherObserver);
        p078fc.b.M(this.downstream, th, this, this.errors);
    }

    @Override // Ae.c
    public void onNext(T t3) {
        p078fc.b.R(this.downstream, t3, this, this.errors);
    }

    @Override // Ae.c
    public void onSubscribe(Ae.d dVar) {
        SubscriptionHelper.deferredSetOnce(this.mainSubscription, this.requested, dVar);
    }

    public void otherComplete() {
        this.otherDone = true;
        if (this.mainDone) {
            p078fc.b.K(this.downstream, this, this.errors);
        }
    }

    public void otherError(Throwable th) {
        SubscriptionHelper.cancel(this.mainSubscription);
        p078fc.b.M(this.downstream, th, this, this.errors);
    }

    @Override // Ae.d
    public void request(long j) {
        SubscriptionHelper.deferredRequest(this.mainSubscription, this.requested, j);
    }
}
