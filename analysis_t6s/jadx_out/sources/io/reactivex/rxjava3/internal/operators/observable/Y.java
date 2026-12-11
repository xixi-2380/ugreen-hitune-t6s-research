package io.reactivex.rxjava3.internal.operators.observable;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class Y implements Nb.r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AtomicReference f32895a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final X f32896b;

    public Y(AtomicReference atomicReference, X x) {
        this.f32895a = atomicReference;
        this.f32896b = x;
    }

    @Override // Nb.r
    public final void subscribe(Nb.t tVar) {
        ObservableReplay$ReplayObserver observableReplay$ReplayObserver;
        loop0: while (true) {
            AtomicReference atomicReference = this.f32895a;
            observableReplay$ReplayObserver = (ObservableReplay$ReplayObserver) atomicReference.get();
            if (observableReplay$ReplayObserver != null) {
                break;
            }
            ObservableReplay$ReplayObserver observableReplay$ReplayObserver2 = new ObservableReplay$ReplayObserver(this.f32896b.a(), atomicReference);
            do {
                if (atomicReference.compareAndSet(null, observableReplay$ReplayObserver2)) {
                    observableReplay$ReplayObserver = observableReplay$ReplayObserver2;
                    break loop0;
                }
            } while (atomicReference.get() == null);
        }
        ObservableReplay$InnerDisposable observableReplay$InnerDisposable = new ObservableReplay$InnerDisposable(observableReplay$ReplayObserver, tVar);
        tVar.onSubscribe(observableReplay$InnerDisposable);
        observableReplay$ReplayObserver.add(observableReplay$InnerDisposable);
        if (observableReplay$InnerDisposable.isDisposed()) {
            observableReplay$ReplayObserver.remove(observableReplay$InnerDisposable);
        } else {
            observableReplay$ReplayObserver.buffer.replay(observableReplay$InnerDisposable);
        }
    }
}
