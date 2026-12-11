package io.reactivex.rxjava3.internal.operators.observable;

import Nb.InterfaceC0243c;
import io.reactivex.rxjava3.internal.disposables.DisposableHelper;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class I implements Nb.t, io.reactivex.rxjava3.disposables.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f32865a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f32866b;
    public io.reactivex.rxjava3.disposables.b c;

    public /* synthetic */ I(Object obj, int i3) {
        this.f32865a = i3;
        this.f32866b = obj;
    }

    @Override // io.reactivex.rxjava3.disposables.b
    public final void dispose() {
        switch (this.f32865a) {
            case 0:
                this.c.dispose();
                break;
            case 1:
                this.c.dispose();
                break;
            default:
                this.c.dispose();
                break;
        }
    }

    @Override // io.reactivex.rxjava3.disposables.b
    public final boolean isDisposed() {
        switch (this.f32865a) {
            case 0:
                break;
            case 1:
                break;
        }
        return this.c.isDisposed();
    }

    @Override // Nb.t
    public final void onComplete() {
        switch (this.f32865a) {
            case 0:
                ((Nb.t) this.f32866b).onComplete();
                break;
            case 1:
                ((Nb.t) this.f32866b).onComplete();
                break;
            default:
                ((InterfaceC0243c) this.f32866b).onComplete();
                break;
        }
    }

    @Override // Nb.t
    public final void onError(Throwable th) {
        switch (this.f32865a) {
            case 0:
                ((Nb.t) this.f32866b).onError(th);
                break;
            case 1:
                ((Nb.t) this.f32866b).onComplete();
                break;
            default:
                ((InterfaceC0243c) this.f32866b).onError(th);
                break;
        }
    }

    @Override // Nb.t
    public final void onNext(Object obj) {
        switch (this.f32865a) {
            case 1:
                ((Nb.t) this.f32866b).onNext(obj);
                break;
        }
    }

    @Override // Nb.t
    public final void onSubscribe(io.reactivex.rxjava3.disposables.b bVar) {
        switch (this.f32865a) {
            case 0:
                this.c = bVar;
                ((Nb.t) this.f32866b).onSubscribe(this);
                break;
            case 1:
                if (DisposableHelper.validate(this.c, bVar)) {
                    this.c = bVar;
                    ((Nb.t) this.f32866b).onSubscribe(this);
                }
                break;
            default:
                this.c = bVar;
                ((InterfaceC0243c) this.f32866b).onSubscribe(this);
                break;
        }
    }

    private final void a(Object obj) {
    }

    private final void b(Object obj) {
    }
}
