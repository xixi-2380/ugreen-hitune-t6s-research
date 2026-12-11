package io.reactivex.rxjava3.internal.operators.completable;

import Nb.AbstractC0241a;
import Nb.InterfaceC0243c;
import Nb.x;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class j extends AbstractC0241a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f32773a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final x f32774b;

    public j(long j, x xVar) {
        TimeUnit timeUnit = TimeUnit.SECONDS;
        this.f32773a = j;
        this.f32774b = xVar;
    }

    @Override // Nb.AbstractC0241a
    public final void h(InterfaceC0243c interfaceC0243c) {
        CompletableTimer$TimerDisposable completableTimer$TimerDisposable = new CompletableTimer$TimerDisposable(interfaceC0243c);
        interfaceC0243c.onSubscribe(completableTimer$TimerDisposable);
        completableTimer$TimerDisposable.setFuture(this.f32774b.f(completableTimer$TimerDisposable, this.f32773a, TimeUnit.SECONDS));
    }
}
