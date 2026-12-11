package io.reactivex.rxjava3.internal.operators.flowable;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class J implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final FlowableWindowTimed$WindowExactBoundedSubscriber f32794a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f32795b;

    public J(FlowableWindowTimed$WindowExactBoundedSubscriber flowableWindowTimed$WindowExactBoundedSubscriber, long j) {
        this.f32794a = flowableWindowTimed$WindowExactBoundedSubscriber;
        this.f32795b = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f32794a.boundary(this);
    }
}
