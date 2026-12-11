package io.reactivex.rxjava3.internal.operators.observable;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class S extends Rb.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Nb.o f32887a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AtomicReference f32888b = new AtomicReference();

    public S(Nb.o oVar) {
        this.f32887a = oVar;
    }

    @Override // Nb.o
    public final void o(Nb.t tVar) {
        ObservablePublish$PublishConnection observablePublish$PublishConnection;
        loop0: while (true) {
            AtomicReference atomicReference = this.f32888b;
            observablePublish$PublishConnection = (ObservablePublish$PublishConnection) atomicReference.get();
            if (observablePublish$PublishConnection != null) {
                break;
            }
            ObservablePublish$PublishConnection observablePublish$PublishConnection2 = new ObservablePublish$PublishConnection(atomicReference);
            do {
                if (atomicReference.compareAndSet(observablePublish$PublishConnection, observablePublish$PublishConnection2)) {
                    observablePublish$PublishConnection = observablePublish$PublishConnection2;
                    break loop0;
                }
            } while (atomicReference.get() == observablePublish$PublishConnection);
        }
        ObservablePublish$InnerDisposable observablePublish$InnerDisposable = new ObservablePublish$InnerDisposable(tVar, observablePublish$PublishConnection);
        tVar.onSubscribe(observablePublish$InnerDisposable);
        if (observablePublish$PublishConnection.add(observablePublish$InnerDisposable)) {
            if (observablePublish$InnerDisposable.isDisposed()) {
                observablePublish$PublishConnection.remove(observablePublish$InnerDisposable);
            }
        } else {
            Throwable th = observablePublish$PublishConnection.error;
            if (th != null) {
                tVar.onError(th);
            } else {
                tVar.onComplete();
            }
        }
    }

    @Override // Rb.a
    public final void u(Ob.g gVar) {
        ObservablePublish$PublishConnection observablePublish$PublishConnection;
        loop0: while (true) {
            AtomicReference atomicReference = this.f32888b;
            observablePublish$PublishConnection = (ObservablePublish$PublishConnection) atomicReference.get();
            if (observablePublish$PublishConnection != null && !observablePublish$PublishConnection.isDisposed()) {
                break;
            }
            ObservablePublish$PublishConnection observablePublish$PublishConnection2 = new ObservablePublish$PublishConnection(atomicReference);
            do {
                if (atomicReference.compareAndSet(observablePublish$PublishConnection, observablePublish$PublishConnection2)) {
                    observablePublish$PublishConnection = observablePublish$PublishConnection2;
                    break loop0;
                }
            } while (atomicReference.get() == observablePublish$PublishConnection);
        }
        boolean z10 = false;
        if (!observablePublish$PublishConnection.connect.get() && observablePublish$PublishConnection.connect.compareAndSet(false, true)) {
            z10 = true;
        }
        try {
            gVar.accept(observablePublish$PublishConnection);
            if (z10) {
                this.f32887a.subscribe(observablePublish$PublishConnection);
            }
        } catch (Throwable th) {
            com.facebook.imagepipeline.nativecode.b.j0(th);
            throw io.reactivex.rxjava3.internal.util.d.f(th);
        }
    }

    @Override // Rb.a
    public final void v() {
        AtomicReference atomicReference = this.f32888b;
        ObservablePublish$PublishConnection observablePublish$PublishConnection = (ObservablePublish$PublishConnection) atomicReference.get();
        if (observablePublish$PublishConnection == null || !observablePublish$PublishConnection.isDisposed()) {
            return;
        }
        while (!atomicReference.compareAndSet(observablePublish$PublishConnection, null) && atomicReference.get() == observablePublish$PublishConnection) {
        }
    }
}
