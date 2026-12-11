package io.reactivex.rxjava3.internal.operators.observable;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class s0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ObservableWindowTimed$WindowSkipObserver f32976a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f32977b;

    public s0(ObservableWindowTimed$WindowSkipObserver observableWindowTimed$WindowSkipObserver, boolean z10) {
        this.f32976a = observableWindowTimed$WindowSkipObserver;
        this.f32977b = z10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f32976a.boundary(this.f32977b);
    }
}
