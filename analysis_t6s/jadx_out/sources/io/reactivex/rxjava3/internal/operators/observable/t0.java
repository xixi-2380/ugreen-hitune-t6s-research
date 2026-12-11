package io.reactivex.rxjava3.internal.operators.observable;

import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class t0 implements Nb.t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ObservableZip$ZipCoordinator f32982a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final io.reactivex.rxjava3.operators.h f32983b;
    public volatile boolean c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Throwable f32984d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final AtomicReference f32985e = new AtomicReference();

    public t0(ObservableZip$ZipCoordinator observableZip$ZipCoordinator, int i3) {
        this.f32982a = observableZip$ZipCoordinator;
        this.f32983b = new io.reactivex.rxjava3.operators.h(i3);
    }

    @Override // Nb.t
    public final void onComplete() {
        this.c = true;
        this.f32982a.drain();
    }

    @Override // Nb.t
    public final void onError(Throwable th) {
        this.f32984d = th;
        this.c = true;
        this.f32982a.drain();
    }

    @Override // Nb.t
    public final void onNext(Object obj) {
        this.f32983b.offer(obj);
        this.f32982a.drain();
    }

    @Override // Nb.t
    public final void onSubscribe(io.reactivex.rxjava3.disposables.b bVar) {
        DisposableHelper.setOnce(this.f32985e, bVar);
    }
}
