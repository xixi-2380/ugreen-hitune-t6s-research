package io.reactivex.rxjava3.internal.operators.flowable;

import Nb.InterfaceC0243c;
import io.reactivex.rxjava3.internal.disposables.DisposableHelper;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class n implements InterfaceC0243c, io.reactivex.rxjava3.operators.d, io.reactivex.rxjava3.operators.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f32813a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public io.reactivex.rxjava3.disposables.b f32814b;
    public final Object c;

    public /* synthetic */ n(Object obj, int i3) {
        this.f32813a = i3;
        this.c = obj;
    }

    @Override // Ae.d
    public void cancel() {
        switch (this.f32813a) {
            case 0:
                this.f32814b.dispose();
                this.f32814b = DisposableHelper.DISPOSED;
                break;
        }
    }

    @Override // io.reactivex.rxjava3.disposables.b
    public void dispose() {
        switch (this.f32813a) {
            case 1:
                this.f32814b.dispose();
                this.f32814b = DisposableHelper.DISPOSED;
                break;
        }
    }

    @Override // io.reactivex.rxjava3.disposables.b
    public boolean isDisposed() {
        switch (this.f32813a) {
            case 1:
                return this.f32814b.isDisposed();
            default:
                return false;
        }
    }

    @Override // io.reactivex.rxjava3.operators.g
    public final boolean isEmpty() {
        return true;
    }

    @Override // io.reactivex.rxjava3.operators.g
    public final boolean offer(Object obj) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    @Override // Nb.InterfaceC0243c
    public final void onComplete() {
        switch (this.f32813a) {
            case 0:
                this.f32814b = DisposableHelper.DISPOSED;
                ((Ae.c) this.c).onComplete();
                break;
            default:
                this.f32814b = DisposableHelper.DISPOSED;
                ((Nb.t) this.c).onComplete();
                break;
        }
    }

    @Override // Nb.InterfaceC0243c
    public final void onError(Throwable th) {
        switch (this.f32813a) {
            case 0:
                this.f32814b = DisposableHelper.DISPOSED;
                ((Ae.c) this.c).onError(th);
                break;
            default:
                this.f32814b = DisposableHelper.DISPOSED;
                ((Nb.t) this.c).onError(th);
                break;
        }
    }

    @Override // Nb.InterfaceC0243c
    public final void onSubscribe(io.reactivex.rxjava3.disposables.b bVar) {
        switch (this.f32813a) {
            case 0:
                if (DisposableHelper.validate(this.f32814b, bVar)) {
                    this.f32814b = bVar;
                    ((Ae.c) this.c).onSubscribe(this);
                }
                break;
            default:
                if (DisposableHelper.validate(this.f32814b, bVar)) {
                    this.f32814b = bVar;
                    ((Nb.t) this.c).onSubscribe(this);
                }
                break;
        }
    }

    @Override // io.reactivex.rxjava3.operators.g
    public final Object poll() {
        return null;
    }

    @Override // io.reactivex.rxjava3.operators.c
    public final int requestFusion(int i3) {
        return i3 & 2;
    }

    public final void a() {
    }

    public final void b() {
    }

    @Override // io.reactivex.rxjava3.operators.g
    public final void clear() {
    }

    @Override // Ae.d
    public final void request(long j) {
    }
}
