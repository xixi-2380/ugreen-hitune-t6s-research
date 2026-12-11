package p074f6;

import Nb.t;
import io.reactivex.rxjava3.disposables.b;
import p113i6.r;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a implements t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ r f30337a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ c f30338b;

    public a(c cVar, r rVar) {
        this.f30338b = cVar;
        this.f30337a = rVar;
    }

    @Override // Nb.t
    public final void onComplete() {
        byte[] bArr = this.f30338b.f30349i;
        r rVar = this.f30337a;
        rVar.onNext(bArr);
        rVar.onComplete();
    }

    @Override // Nb.t
    public final void onError(Throwable th) {
        this.f30337a.onError(th);
    }

    @Override // Nb.t
    public final /* bridge */ /* synthetic */ void onNext(Object obj) {
    }

    @Override // Nb.t
    public final void onSubscribe(b bVar) {
    }
}
