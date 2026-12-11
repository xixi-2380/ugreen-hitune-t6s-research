package io.reactivex.rxjava3.internal.operators.flowable;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class y implements Nb.i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final FlowableSamplePublisher$SamplePublisherSubscriber f32823a;

    public y(FlowableSamplePublisher$SamplePublisherSubscriber flowableSamplePublisher$SamplePublisherSubscriber) {
        this.f32823a = flowableSamplePublisher$SamplePublisherSubscriber;
    }

    @Override // Ae.c
    public final void onComplete() {
        this.f32823a.complete();
    }

    @Override // Ae.c
    public final void onError(Throwable th) {
        this.f32823a.error(th);
    }

    @Override // Ae.c
    public final void onNext(Object obj) {
        this.f32823a.run();
    }

    @Override // Ae.c
    public final void onSubscribe(Ae.d dVar) {
        this.f32823a.setOther(dVar);
    }
}
