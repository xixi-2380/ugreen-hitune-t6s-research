package io.reactivex.rxjava3.internal.operators.flowable;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class K implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final FlowableWindowTimed$WindowSkipSubscriber f32796a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f32797b;

    public K(FlowableWindowTimed$WindowSkipSubscriber flowableWindowTimed$WindowSkipSubscriber, boolean z10) {
        this.f32796a = flowableWindowTimed$WindowSkipSubscriber;
        this.f32797b = z10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f32796a.boundary(this.f32797b);
    }
}
