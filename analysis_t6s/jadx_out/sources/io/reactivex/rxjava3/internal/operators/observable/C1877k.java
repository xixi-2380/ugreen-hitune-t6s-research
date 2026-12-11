package io.reactivex.rxjava3.internal.operators.observable;

import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: io.reactivex.rxjava3.internal.operators.observable.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class C1877k implements Nb.t, io.reactivex.rxjava3.disposables.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final io.reactivex.rxjava3.observers.b f32937a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Nb.w f32938b;
    public io.reactivex.rxjava3.disposables.b c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public io.reactivex.rxjava3.disposables.b f32939d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public volatile long f32940e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f32941f;

    public C1877k(io.reactivex.rxjava3.observers.b bVar, Nb.w wVar) {
        TimeUnit timeUnit = TimeUnit.SECONDS;
        this.f32937a = bVar;
        this.f32938b = wVar;
    }

    @Override // io.reactivex.rxjava3.disposables.b
    public final void dispose() {
        this.c.dispose();
        this.f32938b.dispose();
    }

    @Override // io.reactivex.rxjava3.disposables.b
    public final boolean isDisposed() {
        return this.f32938b.isDisposed();
    }

    @Override // Nb.t
    public final void onComplete() {
        if (this.f32941f) {
            return;
        }
        this.f32941f = true;
        io.reactivex.rxjava3.disposables.b bVar = this.f32939d;
        if (bVar != null) {
            bVar.dispose();
        }
        ObservableDebounceTimed$DebounceEmitter observableDebounceTimed$DebounceEmitter = (ObservableDebounceTimed$DebounceEmitter) bVar;
        if (observableDebounceTimed$DebounceEmitter != null) {
            observableDebounceTimed$DebounceEmitter.run();
        }
        this.f32937a.onComplete();
        this.f32938b.dispose();
    }

    @Override // Nb.t
    public final void onError(Throwable th) {
        if (this.f32941f) {
            com.ugreen.unisdk.h6magic.custom.ota.a.V(th);
            return;
        }
        io.reactivex.rxjava3.disposables.b bVar = this.f32939d;
        if (bVar != null) {
            bVar.dispose();
        }
        this.f32941f = true;
        this.f32937a.onError(th);
        this.f32938b.dispose();
    }

    @Override // Nb.t
    public final void onNext(Object obj) {
        if (this.f32941f) {
            return;
        }
        long j = this.f32940e + 1;
        this.f32940e = j;
        io.reactivex.rxjava3.disposables.b bVar = this.f32939d;
        if (bVar != null) {
            bVar.dispose();
        }
        ObservableDebounceTimed$DebounceEmitter observableDebounceTimed$DebounceEmitter = new ObservableDebounceTimed$DebounceEmitter(obj, j, this);
        this.f32939d = observableDebounceTimed$DebounceEmitter;
        observableDebounceTimed$DebounceEmitter.setResource(this.f32938b.b(observableDebounceTimed$DebounceEmitter, 10L, TimeUnit.SECONDS));
    }

    @Override // Nb.t
    public final void onSubscribe(io.reactivex.rxjava3.disposables.b bVar) {
        if (DisposableHelper.validate(this.c, bVar)) {
            this.c = bVar;
            this.f32937a.onSubscribe(this);
        }
    }
}
