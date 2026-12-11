package io.reactivex.rxjava3.internal.operators.observable;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class r0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ObservableWindowTimed$WindowExactBoundedObserver f32973a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f32974b;

    public r0(ObservableWindowTimed$WindowExactBoundedObserver observableWindowTimed$WindowExactBoundedObserver, long j) {
        this.f32973a = observableWindowTimed$WindowExactBoundedObserver;
        this.f32974b = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f32973a.boundary(this);
    }
}
