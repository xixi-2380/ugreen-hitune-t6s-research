package io.reactivex.rxjava3.internal.operators.observable;

import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class m0 extends Nb.o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Nb.x f32952a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f32953b;
    public final TimeUnit c;

    public m0(long j, TimeUnit timeUnit, Nb.x xVar) {
        this.f32953b = j;
        this.c = timeUnit;
        this.f32952a = xVar;
    }

    @Override // Nb.o
    public final void o(Nb.t tVar) {
        ObservableTimer$TimerObserver observableTimer$TimerObserver = new ObservableTimer$TimerObserver(tVar);
        tVar.onSubscribe(observableTimer$TimerObserver);
        observableTimer$TimerObserver.setResource(this.f32952a.f(observableTimer$TimerObserver, this.f32953b, this.c));
    }
}
