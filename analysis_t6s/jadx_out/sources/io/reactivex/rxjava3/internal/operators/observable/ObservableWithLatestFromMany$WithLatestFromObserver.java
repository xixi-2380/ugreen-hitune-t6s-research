package io.reactivex.rxjava3.internal.operators.observable;

import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import io.reactivex.rxjava3.internal.util.AtomicThrowable;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.atomic.AtomicReferenceArray;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
final class ObservableWithLatestFromMany$WithLatestFromObserver<T, R> extends AtomicInteger implements Nb.t, io.reactivex.rxjava3.disposables.b {
    private static final long serialVersionUID = 1577321883966341961L;
    final Ob.h combiner;
    volatile boolean done;
    final Nb.t downstream;
    final AtomicThrowable error;
    final ObservableWithLatestFromMany$WithLatestInnerObserver[] observers;
    final AtomicReference<io.reactivex.rxjava3.disposables.b> upstream;
    final AtomicReferenceArray<Object> values;

    public ObservableWithLatestFromMany$WithLatestFromObserver(Nb.t tVar, Ob.h hVar, int i3) {
        this.downstream = tVar;
        this.combiner = hVar;
        ObservableWithLatestFromMany$WithLatestInnerObserver[] observableWithLatestFromMany$WithLatestInnerObserverArr = new ObservableWithLatestFromMany$WithLatestInnerObserver[i3];
        for (int i10 = 0; i10 < i3; i10++) {
            observableWithLatestFromMany$WithLatestInnerObserverArr[i10] = new ObservableWithLatestFromMany$WithLatestInnerObserver(this, i10);
        }
        this.observers = observableWithLatestFromMany$WithLatestInnerObserverArr;
        this.values = new AtomicReferenceArray<>(i3);
        this.upstream = new AtomicReference<>();
        this.error = new AtomicThrowable();
    }

    public void cancelAllBut(int i3) {
        ObservableWithLatestFromMany$WithLatestInnerObserver[] observableWithLatestFromMany$WithLatestInnerObserverArr = this.observers;
        for (int i10 = 0; i10 < observableWithLatestFromMany$WithLatestInnerObserverArr.length; i10++) {
            if (i10 != i3) {
                observableWithLatestFromMany$WithLatestInnerObserverArr[i10].dispose();
            }
        }
    }

    @Override // io.reactivex.rxjava3.disposables.b
    public void dispose() {
        DisposableHelper.dispose(this.upstream);
        for (ObservableWithLatestFromMany$WithLatestInnerObserver observableWithLatestFromMany$WithLatestInnerObserver : this.observers) {
            observableWithLatestFromMany$WithLatestInnerObserver.dispose();
        }
    }

    public void innerComplete(int i3, boolean z10) {
        if (z10) {
            return;
        }
        this.done = true;
        cancelAllBut(i3);
        p078fc.b.L(this.downstream, this, this.error);
    }

    public void innerError(int i3, Throwable th) {
        this.done = true;
        DisposableHelper.dispose(this.upstream);
        cancelAllBut(i3);
        p078fc.b.N(this.downstream, th, this, this.error);
    }

    public void innerNext(int i3, Object obj) {
        this.values.set(i3, obj);
    }

    @Override // io.reactivex.rxjava3.disposables.b
    public boolean isDisposed() {
        return DisposableHelper.isDisposed(this.upstream.get());
    }

    @Override // Nb.t
    public void onComplete() {
        if (this.done) {
            return;
        }
        this.done = true;
        cancelAllBut(-1);
        p078fc.b.L(this.downstream, this, this.error);
    }

    @Override // Nb.t
    public void onError(Throwable th) {
        if (this.done) {
            com.ugreen.unisdk.h6magic.custom.ota.a.V(th);
            return;
        }
        this.done = true;
        cancelAllBut(-1);
        p078fc.b.N(this.downstream, th, this, this.error);
    }

    @Override // Nb.t
    public void onNext(T t3) {
        if (this.done) {
            return;
        }
        AtomicReferenceArray<Object> atomicReferenceArray = this.values;
        int length = atomicReferenceArray.length();
        Object[] objArr = new Object[length + 1];
        int i3 = 0;
        objArr[0] = t3;
        while (i3 < length) {
            Object obj = atomicReferenceArray.get(i3);
            if (obj == null) {
                return;
            }
            i3++;
            objArr[i3] = obj;
        }
        try {
            Object objApply = this.combiner.apply(objArr);
            Objects.requireNonNull(objApply, "combiner returned a null value");
            p078fc.b.Q(this.downstream, objApply, this, this.error);
        } catch (Throwable th) {
            com.facebook.imagepipeline.nativecode.b.j0(th);
            dispose();
            onError(th);
        }
    }

    @Override // Nb.t
    public void onSubscribe(io.reactivex.rxjava3.disposables.b bVar) {
        DisposableHelper.setOnce(this.upstream, bVar);
    }

    public void subscribe(Nb.r[] rVarArr, int i3) {
        ObservableWithLatestFromMany$WithLatestInnerObserver[] observableWithLatestFromMany$WithLatestInnerObserverArr = this.observers;
        AtomicReference<io.reactivex.rxjava3.disposables.b> atomicReference = this.upstream;
        for (int i10 = 0; i10 < i3 && !DisposableHelper.isDisposed(atomicReference.get()) && !this.done; i10++) {
            rVarArr[i10].subscribe(observableWithLatestFromMany$WithLatestInnerObserverArr[i10]);
        }
    }
}
