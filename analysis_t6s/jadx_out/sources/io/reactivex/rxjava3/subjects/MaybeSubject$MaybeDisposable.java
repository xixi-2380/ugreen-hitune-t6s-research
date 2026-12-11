package io.reactivex.rxjava3.subjects;

import Nb.l;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
final class MaybeSubject$MaybeDisposable<T> extends AtomicReference<e> implements io.reactivex.rxjava3.disposables.b {
    private static final long serialVersionUID = -7650903191002190468L;
    final l downstream;

    public MaybeSubject$MaybeDisposable(l lVar, e eVar) {
        this.downstream = lVar;
        lazySet(eVar);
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
