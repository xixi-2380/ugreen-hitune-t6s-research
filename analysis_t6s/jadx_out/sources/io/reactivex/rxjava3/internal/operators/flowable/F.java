package io.reactivex.rxjava3.internal.operators.flowable;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class F implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f32779a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f32780b;

    public /* synthetic */ F(Object obj, int i3) {
        this.f32779a = i3;
        this.f32780b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f32779a) {
            case 0:
                ((FlowableUnsubscribeOn$UnsubscribeSubscriber) this.f32780b).upstream.cancel();
                break;
            default:
                ((FlowableWindowTimed$WindowExactUnboundedSubscriber) this.f32780b).windowDone();
                break;
        }
    }
}
