package io.reactivex.rxjava3.internal.operators.parallel;

import Ae.d;
import Nb.i;
import Ob.c;
import com.facebook.imagepipeline.nativecode.b;
import io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
final class ParallelReduceFull$ParallelReduceFullInnerSubscriber<T> extends AtomicReference<d> implements i {
    private static final long serialVersionUID = -7954444275102466525L;
    boolean done;
    final ParallelReduceFull$ParallelReduceFullMainSubscriber<T> parent;
    final c reducer;
    T value;

    public ParallelReduceFull$ParallelReduceFullInnerSubscriber(ParallelReduceFull$ParallelReduceFullMainSubscriber<T> parallelReduceFull$ParallelReduceFullMainSubscriber, c cVar) {
        this.parent = parallelReduceFull$ParallelReduceFullMainSubscriber;
        this.reducer = cVar;
    }

    public void cancel() {
        SubscriptionHelper.cancel(this);
    }

    @Override // Ae.c
    public void onComplete() {
        if (this.done) {
            return;
        }
        this.done = true;
        this.parent.innerComplete(this.value);
    }

    @Override // Ae.c
    public void onError(Throwable th) {
        if (this.done) {
            com.ugreen.unisdk.h6magic.custom.ota.a.V(th);
        } else {
            this.done = true;
            this.parent.innerError(th);
        }
    }

    @Override // Ae.c
    public void onNext(T t3) {
        if (this.done) {
            return;
        }
        T t8 = this.value;
        if (t8 == null) {
            this.value = t3;
            return;
        }
        try {
            T t10 = (T) this.reducer.apply(t8, t3);
            Objects.requireNonNull(t10, "The reducer returned a null value");
            this.value = t10;
        } catch (Throwable th) {
            b.j0(th);
            get().cancel();
            onError(th);
        }
    }

    @Override // Ae.c
    public void onSubscribe(d dVar) {
        SubscriptionHelper.setOnce(this, dVar, Long.MAX_VALUE);
    }
}
