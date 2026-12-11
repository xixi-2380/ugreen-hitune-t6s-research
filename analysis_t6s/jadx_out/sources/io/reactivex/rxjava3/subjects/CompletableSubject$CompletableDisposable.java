package io.reactivex.rxjava3.subjects;

import Nb.InterfaceC0243c;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
final class CompletableSubject$CompletableDisposable extends AtomicReference<d> implements io.reactivex.rxjava3.disposables.b {
    private static final long serialVersionUID = -7650903191002190468L;
    final InterfaceC0243c downstream;

    public CompletableSubject$CompletableDisposable(InterfaceC0243c interfaceC0243c, d dVar) {
        this.downstream = interfaceC0243c;
        lazySet(dVar);
    }

    @Override // io.reactivex.rxjava3.disposables.b
    public void dispose() {
        if (getAndSet(null) != null) {
            throw new ClassCastException();
        }
    }

    @Override // io.reactivex.rxjava3.disposables.b
    public boolean isDisposed() {
        return get() == null;
    }
}
