package io.reactivex.rxjava3.internal.operators.observable;

import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class ObservableGroupBy$GroupByObserver<T, K, V> extends AtomicInteger implements Nb.t, io.reactivex.rxjava3.disposables.b {
    static final Object NULL_KEY = new Object();
    private static final long serialVersionUID = -3688291656102519502L;
    final int bufferSize;
    final boolean delayError;
    final Nb.t downstream;
    final Ob.h keySelector;
    io.reactivex.rxjava3.disposables.b upstream;
    final Ob.h valueSelector;
    final AtomicBoolean cancelled = new AtomicBoolean();
    final Map<Object, G> groups = new ConcurrentHashMap();

    public ObservableGroupBy$GroupByObserver(Nb.t tVar, Ob.h hVar, Ob.h hVar2, int i3, boolean z10) {
        this.downstream = tVar;
        this.keySelector = hVar;
        this.valueSelector = hVar2;
        this.bufferSize = i3;
        this.delayError = z10;
        lazySet(1);
    }

    public void cancel(K k) {
        if (k == null) {
            k = (K) NULL_KEY;
        }
        this.groups.remove(k);
        if (decrementAndGet() == 0) {
            this.upstream.dispose();
        }
    }

    @Override // io.reactivex.rxjava3.disposables.b
    public void dispose() {
        if (this.cancelled.compareAndSet(false, true) && decrementAndGet() == 0) {
            this.upstream.dispose();
        }
    }

    @Override // io.reactivex.rxjava3.disposables.b
    public boolean isDisposed() {
        return this.cancelled.get();
    }

    @Override // Nb.t
    public void onComplete() {
        ArrayList arrayList = new ArrayList(this.groups.values());
        this.groups.clear();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((G) it.next()).f32864b.onComplete();
        }
        this.downstream.onComplete();
    }

    @Override // Nb.t
    public void onError(Throwable th) {
        ArrayList arrayList = new ArrayList(this.groups.values());
        this.groups.clear();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((G) it.next()).f32864b.onError(th);
        }
        this.downstream.onError(th);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // Nb.t
    public void onNext(T t3) {
        boolean z10;
        try {
            Object objApply = this.keySelector.apply(t3);
            Object obj = objApply != null ? objApply : NULL_KEY;
            G g3 = this.groups.get(obj);
            if (g3 != null) {
                z10 = false;
            } else {
                if (this.cancelled.get()) {
                    return;
                }
                g3 = new G(objApply, new ObservableGroupBy$State(this.bufferSize, this, objApply, this.delayError));
                this.groups.put(obj, g3);
                getAndIncrement();
                z10 = true;
            }
            try {
                ObservableGroupBy$State observableGroupBy$State = g3.f32864b;
                Object objApply2 = this.valueSelector.apply(t3);
                Objects.requireNonNull(objApply2, "The value supplied is null");
                observableGroupBy$State.onNext(objApply2);
                if (z10) {
                    this.downstream.onNext(g3);
                    if (observableGroupBy$State.tryAbandon()) {
                        cancel(objApply);
                        observableGroupBy$State.onComplete();
                    }
                }
            } catch (Throwable th) {
                com.facebook.imagepipeline.nativecode.b.j0(th);
                this.upstream.dispose();
                if (z10) {
                    this.downstream.onNext(g3);
                }
                onError(th);
            }
        } catch (Throwable th2) {
            com.facebook.imagepipeline.nativecode.b.j0(th2);
            this.upstream.dispose();
            onError(th2);
        }
    }

    @Override // Nb.t
    public void onSubscribe(io.reactivex.rxjava3.disposables.b bVar) {
        if (DisposableHelper.validate(this.upstream, bVar)) {
            this.upstream = bVar;
            this.downstream.onSubscribe(this);
        }
    }
}
