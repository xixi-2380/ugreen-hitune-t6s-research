package io.reactivex.rxjava3.internal.operators.completable;

import Nb.InterfaceC0243c;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
final class CompletableCache$InnerCompletableCache extends AtomicBoolean implements io.reactivex.rxjava3.disposables.b {
    private static final long serialVersionUID = 8943152917179642732L;
    final InterfaceC0243c downstream;
    final /* synthetic */ b this$0;

    public CompletableCache$InnerCompletableCache(b bVar, InterfaceC0243c interfaceC0243c) {
        this.downstream = interfaceC0243c;
    }

    @Override // io.reactivex.rxjava3.disposables.b
    public void dispose() {
        if (compareAndSet(false, true)) {
            throw null;
        }
    }

    @Override // io.reactivex.rxjava3.disposables.b
    public boolean isDisposed() {
        return get();
    }
}
