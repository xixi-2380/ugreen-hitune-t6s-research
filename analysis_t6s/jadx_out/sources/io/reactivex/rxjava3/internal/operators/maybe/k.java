package io.reactivex.rxjava3.internal.operators.maybe;

import Nb.x;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class k extends Nb.j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f32842a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final x f32843b;

    public k(long j, x xVar) {
        TimeUnit timeUnit = TimeUnit.SECONDS;
        this.f32842a = j;
        this.f32843b = xVar;
    }

    @Override // Nb.j
    public final void c(Nb.l lVar) {
        MaybeTimer$TimerDisposable maybeTimer$TimerDisposable = new MaybeTimer$TimerDisposable(lVar);
        lVar.onSubscribe(maybeTimer$TimerDisposable);
        maybeTimer$TimerDisposable.setFuture(this.f32843b.f(maybeTimer$TimerDisposable, this.f32842a, TimeUnit.SECONDS));
    }
}
