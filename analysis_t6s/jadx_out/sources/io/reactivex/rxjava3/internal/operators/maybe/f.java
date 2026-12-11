package io.reactivex.rxjava3.internal.operators.maybe;

import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class f implements Nb.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f32834a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AtomicReference f32835b;

    public /* synthetic */ f(AtomicReference atomicReference, int i3) {
        this.f32834a = i3;
        this.f32835b = atomicReference;
    }

    @Override // Nb.l
    public final void onComplete() {
        switch (this.f32834a) {
            case 0:
                ((MaybeFlatMapNotification$FlatMapMaybeObserver) this.f32835b).downstream.onComplete();
                break;
            default:
                ((MaybeFlatten$FlatMapMaybeObserver) this.f32835b).downstream.onComplete();
                break;
        }
    }

    @Override // Nb.l, Nb.A
    public final void onError(Throwable th) {
        switch (this.f32834a) {
            case 0:
                ((MaybeFlatMapNotification$FlatMapMaybeObserver) this.f32835b).downstream.onError(th);
                break;
            default:
                ((MaybeFlatten$FlatMapMaybeObserver) this.f32835b).downstream.onError(th);
                break;
        }
    }

    @Override // Nb.l, Nb.A
    public final void onSubscribe(io.reactivex.rxjava3.disposables.b bVar) {
        switch (this.f32834a) {
            case 0:
                DisposableHelper.setOnce((MaybeFlatMapNotification$FlatMapMaybeObserver) this.f32835b, bVar);
                break;
            default:
                DisposableHelper.setOnce((MaybeFlatten$FlatMapMaybeObserver) this.f32835b, bVar);
                break;
        }
    }

    @Override // Nb.l, Nb.A
    public final void onSuccess(Object obj) {
        switch (this.f32834a) {
            case 0:
                ((MaybeFlatMapNotification$FlatMapMaybeObserver) this.f32835b).downstream.onSuccess(obj);
                break;
            default:
                ((MaybeFlatten$FlatMapMaybeObserver) this.f32835b).downstream.onSuccess(obj);
                break;
        }
    }
}
