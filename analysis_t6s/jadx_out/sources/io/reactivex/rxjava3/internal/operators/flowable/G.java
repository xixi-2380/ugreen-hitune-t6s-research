package io.reactivex.rxjava3.internal.operators.flowable;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class G extends io.reactivex.rxjava3.subscribers.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final FlowableWindowBoundary$WindowBoundaryMainSubscriber f32789b;
    public boolean c;

    public G(FlowableWindowBoundary$WindowBoundaryMainSubscriber flowableWindowBoundary$WindowBoundaryMainSubscriber) {
        this.f32789b = flowableWindowBoundary$WindowBoundaryMainSubscriber;
    }

    @Override // Ae.c
    public final void onComplete() {
        if (this.c) {
            return;
        }
        this.c = true;
        this.f32789b.innerComplete();
    }

    @Override // Ae.c
    public final void onError(Throwable th) {
        if (this.c) {
            com.ugreen.unisdk.h6magic.custom.ota.a.V(th);
        } else {
            this.c = true;
            this.f32789b.innerError(th);
        }
    }

    @Override // Ae.c
    public final void onNext(Object obj) {
        if (this.c) {
            return;
        }
        this.f32789b.innerNext();
    }
}
