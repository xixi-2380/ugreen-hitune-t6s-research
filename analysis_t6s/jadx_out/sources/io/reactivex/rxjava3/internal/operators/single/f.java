package io.reactivex.rxjava3.internal.operators.single;

import Nb.A;
import io.reactivex.rxjava3.internal.disposables.DisposableHelper;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class f implements A {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SingleFlatMapNotification$FlatMapSingleObserver f33012a;

    public f(SingleFlatMapNotification$FlatMapSingleObserver singleFlatMapNotification$FlatMapSingleObserver) {
        this.f33012a = singleFlatMapNotification$FlatMapSingleObserver;
    }

    @Override // Nb.A
    public final void onError(Throwable th) {
        this.f33012a.downstream.onError(th);
    }

    @Override // Nb.A
    public final void onSubscribe(io.reactivex.rxjava3.disposables.b bVar) {
        DisposableHelper.setOnce(this.f33012a, bVar);
    }

    @Override // Nb.A
    public final void onSuccess(Object obj) {
        this.f33012a.downstream.onSuccess(obj);
    }
}
