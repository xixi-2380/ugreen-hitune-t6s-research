package io.reactivex.rxjava3.internal.operators.observable;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class Z extends Rb.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final X f32897e = new X(1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Nb.o f32898a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AtomicReference f32899b;
    public final X c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Y f32900d;

    public Z(Y y6, Nb.o oVar, AtomicReference atomicReference, X x) {
        this.f32900d = y6;
        this.f32898a = oVar;
        this.f32899b = atomicReference;
        this.c = x;
    }

    @Override // Nb.o
    public final void o(Nb.t tVar) {
        this.f32900d.subscribe(tVar);
    }

    @Override // Rb.a
    public final void u(Ob.g gVar) {
        ObservableReplay$ReplayObserver observableReplay$ReplayObserver;
        loop0: while (true) {
            AtomicReference atomicReference = this.f32899b;
            observableReplay$ReplayObserver = (ObservableReplay$ReplayObserver) atomicReference.get();
            if (observableReplay$ReplayObserver != null && !observableReplay$ReplayObserver.isDisposed()) {
                break;
            }
            ObservableReplay$ReplayObserver observableReplay$ReplayObserver2 = new ObservableReplay$ReplayObserver(this.c.a(), atomicReference);
            do {
                if (atomicReference.compareAndSet(observableReplay$ReplayObserver, observableReplay$ReplayObserver2)) {
                    observableReplay$ReplayObserver = observableReplay$ReplayObserver2;
                    break loop0;
                }
            } while (atomicReference.get() == observableReplay$ReplayObserver);
        }
        boolean z10 = !observableReplay$ReplayObserver.shouldConnect.get() && observableReplay$ReplayObserver.shouldConnect.compareAndSet(false, true);
        try {
            gVar.accept(observableReplay$ReplayObserver);
            if (z10) {
                this.f32898a.subscribe(observableReplay$ReplayObserver);
            }
        } catch (Throwable th) {
            com.facebook.imagepipeline.nativecode.b.j0(th);
            if (z10) {
                observableReplay$ReplayObserver.shouldConnect.compareAndSet(true, false);
            }
            com.facebook.imagepipeline.nativecode.b.j0(th);
            throw io.reactivex.rxjava3.internal.util.d.f(th);
        }
    }

    @Override // Rb.a
    public final void v() {
        AtomicReference atomicReference = this.f32899b;
        ObservableReplay$ReplayObserver observableReplay$ReplayObserver = (ObservableReplay$ReplayObserver) atomicReference.get();
        if (observableReplay$ReplayObserver == null || !observableReplay$ReplayObserver.isDisposed()) {
            return;
        }
        while (!atomicReference.compareAndSet(observableReplay$ReplayObserver, null) && atomicReference.get() == observableReplay$ReplayObserver) {
        }
    }
}
