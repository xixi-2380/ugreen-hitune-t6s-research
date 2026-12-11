package io.reactivex.rxjava3.internal.operators.observable;

import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class T implements Nb.t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f32889a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AtomicReference f32890b;
    public final Nb.t c;

    public /* synthetic */ T(Nb.t tVar, AtomicReference atomicReference, int i3) {
        this.f32889a = i3;
        this.c = tVar;
        this.f32890b = atomicReference;
    }

    @Override // Nb.t
    public final void onComplete() {
        switch (this.f32889a) {
            case 0:
                ((io.reactivex.rxjava3.subjects.f) this.c).onComplete();
                break;
            default:
                this.c.onComplete();
                break;
        }
    }

    @Override // Nb.t
    public final void onError(Throwable th) {
        switch (this.f32889a) {
            case 0:
                ((io.reactivex.rxjava3.subjects.f) this.c).onError(th);
                break;
            default:
                this.c.onError(th);
                break;
        }
    }

    @Override // Nb.t
    public final void onNext(Object obj) {
        switch (this.f32889a) {
            case 0:
                ((io.reactivex.rxjava3.subjects.f) this.c).onNext(obj);
                break;
            default:
                this.c.onNext(obj);
                break;
        }
    }

    @Override // Nb.t
    public final void onSubscribe(io.reactivex.rxjava3.disposables.b bVar) {
        switch (this.f32889a) {
            case 0:
                DisposableHelper.setOnce(this.f32890b, bVar);
                break;
            default:
                DisposableHelper.replace(this.f32890b, bVar);
                break;
        }
    }
}
