package io.reactivex.rxjava3.internal.operators.observable;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class o0 extends io.reactivex.rxjava3.observers.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ObservableWindowBoundary$WindowBoundaryMainObserver f32960b;
    public boolean c;

    public o0(ObservableWindowBoundary$WindowBoundaryMainObserver observableWindowBoundary$WindowBoundaryMainObserver) {
        this.f32960b = observableWindowBoundary$WindowBoundaryMainObserver;
    }

    @Override // Nb.t
    public final void onComplete() {
        if (this.c) {
            return;
        }
        this.c = true;
        this.f32960b.innerComplete();
    }

    @Override // Nb.t
    public final void onError(Throwable th) {
        if (this.c) {
            com.ugreen.unisdk.h6magic.custom.ota.a.V(th);
        } else {
            this.c = true;
            this.f32960b.innerError(th);
        }
    }

    @Override // Nb.t
    public final void onNext(Object obj) {
        if (this.c) {
            return;
        }
        this.f32960b.innerNext();
    }
}
