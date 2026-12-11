package io.reactivex.rxjava3.internal.operators.observable;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class f0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f32923a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f32924b;
    public final /* synthetic */ Object c;

    public /* synthetic */ f0(int i3, Object obj, Object obj2) {
        this.f32923a = i3;
        this.c = obj;
        this.f32924b = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f32923a) {
            case 0:
                ((g0) this.c).f32901a.subscribe((ObservableSubscribeOn$SubscribeOnObserver) this.f32924b);
                return;
            case 1:
                C1878l c1878l = (C1878l) this.c;
                try {
                    c1878l.f32942a.onError((Throwable) this.f32924b);
                    return;
                } finally {
                    c1878l.f32944d.dispose();
                }
            default:
                ((C1878l) this.c).f32942a.onNext(this.f32924b);
                return;
        }
    }
}
