package io.reactivex.rxjava3.internal.operators.single;

import Nb.A;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
final class SingleZipArray$ZipCoordinator<T, R> extends AtomicInteger implements io.reactivex.rxjava3.disposables.b {
    private static final long serialVersionUID = -5556924161382950569L;
    final A downstream;
    final SingleZipArray$ZipSingleObserver<T>[] observers;
    Object[] values;
    final Ob.h zipper;

    public SingleZipArray$ZipCoordinator(A a2, int i3, Ob.h hVar) {
        super(i3);
        this.downstream = a2;
        this.zipper = hVar;
        SingleZipArray$ZipSingleObserver<T>[] singleZipArray$ZipSingleObserverArr = new SingleZipArray$ZipSingleObserver[i3];
        for (int i10 = 0; i10 < i3; i10++) {
            singleZipArray$ZipSingleObserverArr[i10] = new SingleZipArray$ZipSingleObserver<>(this, i10);
        }
        this.observers = singleZipArray$ZipSingleObserverArr;
        this.values = new Object[i3];
    }

    @Override // io.reactivex.rxjava3.disposables.b
    public void dispose() {
        if (getAndSet(0) > 0) {
            for (SingleZipArray$ZipSingleObserver<T> singleZipArray$ZipSingleObserver : this.observers) {
                singleZipArray$ZipSingleObserver.dispose();
            }
            this.values = null;
        }
    }

    public void disposeExcept(int i3) {
        SingleZipArray$ZipSingleObserver<T>[] singleZipArray$ZipSingleObserverArr = this.observers;
        int length = singleZipArray$ZipSingleObserverArr.length;
        for (int i10 = 0; i10 < i3; i10++) {
            singleZipArray$ZipSingleObserverArr[i10].dispose();
        }
        while (true) {
            i3++;
            if (i3 >= length) {
                return;
            } else {
                singleZipArray$ZipSingleObserverArr[i3].dispose();
            }
        }
    }

    public void innerError(Throwable th, int i3) {
        if (getAndSet(0) <= 0) {
            com.ugreen.unisdk.h6magic.custom.ota.a.V(th);
            return;
        }
        disposeExcept(i3);
        this.values = null;
        this.downstream.onError(th);
    }

    public void innerSuccess(T t3, int i3) {
        Object[] objArr = this.values;
        if (objArr != null) {
            objArr[i3] = t3;
        }
        if (decrementAndGet() == 0) {
            try {
                Object objApply = this.zipper.apply(objArr);
                Objects.requireNonNull(objApply, "The zipper returned a null value");
                this.values = null;
                this.downstream.onSuccess(objApply);
            } catch (Throwable th) {
                com.facebook.imagepipeline.nativecode.b.j0(th);
                this.values = null;
                this.downstream.onError(th);
            }
        }
    }

    @Override // io.reactivex.rxjava3.disposables.b
    public boolean isDisposed() {
        return get() <= 0;
    }
}
