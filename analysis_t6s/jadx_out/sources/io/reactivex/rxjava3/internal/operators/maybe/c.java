package io.reactivex.rxjava3.internal.operators.maybe;

import Nb.A;
import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class c implements Nb.l, A {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f32828a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AtomicReference f32829b;
    public final Nb.l c;

    public /* synthetic */ c(Nb.l lVar, AtomicReference atomicReference, int i3) {
        this.f32828a = i3;
        this.c = lVar;
        this.f32829b = atomicReference;
    }

    @Override // Nb.l
    public void onComplete() {
        switch (this.f32828a) {
            case 0:
                this.c.onComplete();
                break;
            case 1:
            default:
                this.c.onComplete();
                break;
            case 2:
                this.c.onComplete();
                break;
            case 3:
                this.c.onComplete();
                break;
        }
    }

    @Override // Nb.l, Nb.A
    public final void onError(Throwable th) {
        switch (this.f32828a) {
            case 0:
                this.c.onError(th);
                break;
            case 1:
                this.c.onError(th);
                break;
            case 2:
                this.c.onError(th);
                break;
            case 3:
                this.c.onError(th);
                break;
            default:
                this.c.onError(th);
                break;
        }
    }

    @Override // Nb.l, Nb.A
    public final void onSubscribe(io.reactivex.rxjava3.disposables.b bVar) {
        switch (this.f32828a) {
            case 0:
                DisposableHelper.replace(this.f32829b, bVar);
                break;
            case 1:
                DisposableHelper.replace(this.f32829b, bVar);
                break;
            case 2:
                DisposableHelper.setOnce(this.f32829b, bVar);
                break;
            case 3:
                DisposableHelper.setOnce(this.f32829b, bVar);
                break;
            default:
                DisposableHelper.replace(this.f32829b, bVar);
                break;
        }
    }

    @Override // Nb.l, Nb.A
    public final void onSuccess(Object obj) {
        switch (this.f32828a) {
            case 0:
                this.c.onSuccess(obj);
                break;
            case 1:
                this.c.onSuccess(obj);
                break;
            case 2:
                this.c.onSuccess(obj);
                break;
            case 3:
                this.c.onSuccess(obj);
                break;
            default:
                this.c.onSuccess(obj);
                break;
        }
    }

    public /* synthetic */ c(AtomicReference atomicReference, Nb.l lVar, int i3) {
        this.f32828a = i3;
        this.f32829b = atomicReference;
        this.c = lVar;
    }
}
