package io.reactivex.rxjava3.internal.operators.observable;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class n0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f32956a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f32957b;

    public /* synthetic */ n0(Object obj, int i3) {
        this.f32956a = i3;
        this.f32957b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f32956a) {
            case 0:
                ((ObservableUnsubscribeOn$UnsubscribeObserver) this.f32957b).upstream.dispose();
                return;
            case 1:
                ((ObservableWindowTimed$WindowExactUnboundedObserver) this.f32957b).windowDone();
                return;
            default:
                C1878l c1878l = (C1878l) this.f32957b;
                try {
                    c1878l.f32942a.onComplete();
                    return;
                } finally {
                    c1878l.f32944d.dispose();
                }
        }
    }
}
