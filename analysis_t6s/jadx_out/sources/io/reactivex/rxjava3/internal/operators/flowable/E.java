package io.reactivex.rxjava3.internal.operators.flowable;

import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class E extends Nb.g {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Nb.x f32778b;
    public final long c;

    public E(long j, Nb.x xVar) {
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        this.c = j;
        this.f32778b = xVar;
    }

    @Override // Nb.g
    public final void c(Nb.i iVar) {
        FlowableTimer$TimerSubscriber flowableTimer$TimerSubscriber = new FlowableTimer$TimerSubscriber(iVar);
        iVar.onSubscribe(flowableTimer$TimerSubscriber);
        flowableTimer$TimerSubscriber.setResource(this.f32778b.f(flowableTimer$TimerSubscriber, this.c, TimeUnit.MILLISECONDS));
    }
}
