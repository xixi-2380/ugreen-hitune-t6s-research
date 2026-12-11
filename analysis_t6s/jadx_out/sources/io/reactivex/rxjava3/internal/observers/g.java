package io.reactivex.rxjava3.internal.observers;

import Nb.A;
import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class g implements A {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f32750a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final A f32751b;
    public final AtomicReference c;

    public /* synthetic */ g(AtomicReference atomicReference, A a2, int i3) {
        this.f32750a = i3;
        this.c = atomicReference;
        this.f32751b = a2;
    }

    @Override // Nb.A
    public final void onError(Throwable th) {
        switch (this.f32750a) {
            case 0:
                this.f32751b.onError(th);
                break;
            case 1:
                this.f32751b.onError(th);
                break;
            default:
                this.f32751b.onError(th);
                break;
        }
    }

    @Override // Nb.A
    public final void onSubscribe(io.reactivex.rxjava3.disposables.b bVar) {
        switch (this.f32750a) {
            case 0:
                DisposableHelper.replace(this.c, bVar);
                break;
            case 1:
                DisposableHelper.setOnce(this.c, bVar);
                break;
            default:
                DisposableHelper.replace(this.c, bVar);
                break;
        }
    }

    @Override // Nb.A
    public final void onSuccess(Object obj) {
        switch (this.f32750a) {
            case 0:
                this.f32751b.onSuccess(obj);
                break;
            case 1:
                this.f32751b.onSuccess(obj);
                break;
            default:
                this.f32751b.onSuccess(obj);
                break;
        }
    }

    public g(A a2, AtomicReference atomicReference) {
        this.f32750a = 1;
        this.f32751b = a2;
        this.c = atomicReference;
    }
}
