package io.reactivex.rxjava3.internal.operators.observable;

import io.reactivex.rxjava3.internal.disposables.DisposableHelper;

/* JADX INFO: renamed from: io.reactivex.rxjava3.internal.operators.observable.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class C1874h implements Nb.t, io.reactivex.rxjava3.disposables.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f32928a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f32929b;
    public long c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public io.reactivex.rxjava3.disposables.b f32930d;

    public /* synthetic */ C1874h(Object obj, int i3) {
        this.f32928a = i3;
        this.f32929b = obj;
    }

    @Override // io.reactivex.rxjava3.disposables.b
    public final void dispose() {
        switch (this.f32928a) {
            case 0:
                this.f32930d.dispose();
                break;
            case 1:
                this.f32930d.dispose();
                break;
            default:
                this.f32930d.dispose();
                this.f32930d = DisposableHelper.DISPOSED;
                break;
        }
    }

    @Override // io.reactivex.rxjava3.disposables.b
    public final boolean isDisposed() {
        switch (this.f32928a) {
            case 0:
                break;
            case 1:
                break;
        }
        return this.f32930d.isDisposed();
    }

    @Override // Nb.t
    public final void onComplete() {
        switch (this.f32928a) {
            case 0:
                Nb.t tVar = (Nb.t) this.f32929b;
                tVar.onNext(Long.valueOf(this.c));
                tVar.onComplete();
                break;
            case 1:
                ((Nb.t) this.f32929b).onComplete();
                break;
            default:
                this.f32930d = DisposableHelper.DISPOSED;
                ((Nb.A) this.f32929b).onSuccess(Long.valueOf(this.c));
                break;
        }
    }

    @Override // Nb.t
    public final void onError(Throwable th) {
        switch (this.f32928a) {
            case 0:
                ((Nb.t) this.f32929b).onError(th);
                break;
            case 1:
                ((Nb.t) this.f32929b).onError(th);
                break;
            default:
                this.f32930d = DisposableHelper.DISPOSED;
                ((Nb.A) this.f32929b).onError(th);
                break;
        }
    }

    @Override // Nb.t
    public final void onNext(Object obj) {
        switch (this.f32928a) {
            case 0:
                this.c++;
                break;
            case 1:
                long j = this.c;
                if (j == 0) {
                    ((Nb.t) this.f32929b).onNext(obj);
                } else {
                    this.c = j - 1;
                }
                break;
            default:
                this.c++;
                break;
        }
    }

    @Override // Nb.t
    public final void onSubscribe(io.reactivex.rxjava3.disposables.b bVar) {
        switch (this.f32928a) {
            case 0:
                if (DisposableHelper.validate(this.f32930d, bVar)) {
                    this.f32930d = bVar;
                    ((Nb.t) this.f32929b).onSubscribe(this);
                }
                break;
            case 1:
                if (DisposableHelper.validate(this.f32930d, bVar)) {
                    this.f32930d = bVar;
                    ((Nb.t) this.f32929b).onSubscribe(this);
                }
                break;
            default:
                if (DisposableHelper.validate(this.f32930d, bVar)) {
                    this.f32930d = bVar;
                    ((Nb.A) this.f32929b).onSubscribe(this);
                }
                break;
        }
    }

    public C1874h(Nb.t tVar) {
        this.f32928a = 1;
        this.f32929b = tVar;
        this.c = 1L;
    }
}
