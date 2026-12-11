package io.reactivex.rxjava3.internal.operators.flowable;

import io.reactivex.rxjava3.exceptions.CompositeException;
import io.reactivex.rxjava3.internal.subscriptions.SubscriptionArbiter;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
final class FlowableConcatArray$ConcatArraySubscriber<T> extends SubscriptionArbiter implements Nb.i {
    private static final long serialVersionUID = -8158322871608889516L;
    final boolean delayError;
    final Ae.c downstream;
    List<Throwable> errors;
    int index;
    long produced;
    final Ae.b[] sources;
    final AtomicInteger wip;

    public FlowableConcatArray$ConcatArraySubscriber(Ae.b[] bVarArr, boolean z10, Ae.c cVar) {
        super(false);
        this.downstream = cVar;
        this.sources = bVarArr;
        this.delayError = z10;
        this.wip = new AtomicInteger();
    }

    @Override // Ae.c
    public void onComplete() {
        if (this.wip.getAndIncrement() == 0) {
            Ae.b[] bVarArr = this.sources;
            int length = bVarArr.length;
            int i3 = this.index;
            while (i3 != length) {
                Ae.b bVar = bVarArr[i3];
                if (bVar == null) {
                    NullPointerException nullPointerException = new NullPointerException("A Publisher entry is null");
                    if (!this.delayError) {
                        this.downstream.onError(nullPointerException);
                        return;
                    }
                    List arrayList = this.errors;
                    if (arrayList == null) {
                        arrayList = new ArrayList((length - i3) + 1);
                        this.errors = arrayList;
                    }
                    arrayList.add(nullPointerException);
                    i3++;
                } else {
                    long j = this.produced;
                    if (j != 0) {
                        this.produced = 0L;
                        produced(j);
                    }
                    bVar.subscribe(this);
                    i3++;
                    this.index = i3;
                    if (this.wip.decrementAndGet() == 0) {
                        return;
                    }
                }
            }
            List<Throwable> list = this.errors;
            if (list == null) {
                this.downstream.onComplete();
            } else if (list.size() == 1) {
                this.downstream.onError(list.get(0));
            } else {
                this.downstream.onError(new CompositeException(list));
            }
        }
    }

    @Override // Ae.c
    public void onError(Throwable th) {
        if (!this.delayError) {
            this.downstream.onError(th);
            return;
        }
        List arrayList = this.errors;
        if (arrayList == null) {
            arrayList = new ArrayList((this.sources.length - this.index) + 1);
            this.errors = arrayList;
        }
        arrayList.add(th);
        onComplete();
    }

    @Override // Ae.c
    public void onNext(T t3) {
        this.produced++;
        this.downstream.onNext(t3);
    }

    @Override // Ae.c
    public void onSubscribe(Ae.d dVar) {
        setSubscription(dVar);
    }
}
