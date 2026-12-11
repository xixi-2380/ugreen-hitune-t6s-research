package io.reactivex.rxjava3.internal.operators.observable;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class b0 implements Nb.t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f32905a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Nb.t f32906b;

    public /* synthetic */ b0(Nb.t tVar, int i3) {
        this.f32905a = i3;
        this.f32906b = tVar;
    }

    @Override // Nb.t
    public final void onComplete() {
        switch (this.f32905a) {
            case 0:
                ((ObservableSampleWithObservable$SampleMainObserver) this.f32906b).complete();
                break;
            default:
                ((C1879m) this.f32906b).f32950b.onComplete();
                break;
        }
    }

    @Override // Nb.t
    public final void onError(Throwable th) {
        switch (this.f32905a) {
            case 0:
                ((ObservableSampleWithObservable$SampleMainObserver) this.f32906b).error(th);
                break;
            default:
                ((C1879m) this.f32906b).f32950b.onError(th);
                break;
        }
    }

    @Override // Nb.t
    public final void onNext(Object obj) {
        switch (this.f32905a) {
            case 0:
                ((ObservableSampleWithObservable$SampleMainObserver) this.f32906b).run();
                break;
            default:
                ((C1879m) this.f32906b).f32950b.onNext(obj);
                break;
        }
    }

    @Override // Nb.t
    public final void onSubscribe(io.reactivex.rxjava3.disposables.b bVar) {
        switch (this.f32905a) {
            case 0:
                ((ObservableSampleWithObservable$SampleMainObserver) this.f32906b).setOther(bVar);
                break;
            default:
                ((C1879m) this.f32906b).f32949a.update(bVar);
                break;
        }
    }
}
