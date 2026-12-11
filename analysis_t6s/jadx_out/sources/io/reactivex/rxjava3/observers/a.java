package io.reactivex.rxjava3.observers;

import Nb.t;
import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class a implements t, io.reactivex.rxjava3.disposables.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AtomicReference f33082a = new AtomicReference();

    @Override // io.reactivex.rxjava3.disposables.b
    public final void dispose() {
        DisposableHelper.dispose(this.f33082a);
    }

    @Override // io.reactivex.rxjava3.disposables.b
    public final boolean isDisposed() {
        return this.f33082a.get() == DisposableHelper.DISPOSED;
    }

    @Override // Nb.t
    public final void onSubscribe(io.reactivex.rxjava3.disposables.b bVar) {
        p058e3.a.D(this.f33082a, bVar, getClass());
    }
}
