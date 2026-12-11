package io.reactivex.rxjava3.internal.operators.observable;

import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class l0 extends AbstractC1867a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f32946b = 0;
    public final long c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Nb.x f32947d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f32948e;

    public l0(Nb.o oVar, long j, TimeUnit timeUnit, Nb.x xVar) {
        super(oVar);
        this.c = j;
        this.f32948e = timeUnit;
        this.f32947d = xVar;
    }

    @Override // Nb.o
    public final void o(Nb.t tVar) {
        switch (this.f32946b) {
            case 0:
                Nb.r rVar = (Nb.r) this.f32948e;
                Nb.r rVar2 = this.f32901a;
                Nb.x xVar = this.f32947d;
                if (rVar != null) {
                    ObservableTimeoutTimed$TimeoutFallbackObserver observableTimeoutTimed$TimeoutFallbackObserver = new ObservableTimeoutTimed$TimeoutFallbackObserver(tVar, this.c, TimeUnit.SECONDS, xVar.b(), (Nb.r) this.f32948e);
                    tVar.onSubscribe(observableTimeoutTimed$TimeoutFallbackObserver);
                    observableTimeoutTimed$TimeoutFallbackObserver.startTimeout(0L);
                    rVar2.subscribe(observableTimeoutTimed$TimeoutFallbackObserver);
                } else {
                    ObservableTimeoutTimed$TimeoutObserver observableTimeoutTimed$TimeoutObserver = new ObservableTimeoutTimed$TimeoutObserver(tVar, this.c, TimeUnit.SECONDS, xVar.b());
                    tVar.onSubscribe(observableTimeoutTimed$TimeoutObserver);
                    observableTimeoutTimed$TimeoutObserver.startTimeout(0L);
                    rVar2.subscribe(observableTimeoutTimed$TimeoutObserver);
                }
                break;
            default:
                io.reactivex.rxjava3.observers.b bVar = new io.reactivex.rxjava3.observers.b(tVar);
                Nb.w wVarB = this.f32947d.b();
                this.f32901a.subscribe(new C1878l(bVar, this.c, (TimeUnit) this.f32948e, wVarB));
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l0(Nb.o oVar, long j, Nb.x xVar, Nb.r rVar) {
        super(oVar);
        TimeUnit timeUnit = TimeUnit.SECONDS;
        this.c = j;
        this.f32947d = xVar;
        this.f32948e = rVar;
    }
}
