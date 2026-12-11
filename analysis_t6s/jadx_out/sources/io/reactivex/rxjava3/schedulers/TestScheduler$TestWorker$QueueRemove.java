package io.reactivex.rxjava3.schedulers;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
final class TestScheduler$TestWorker$QueueRemove extends AtomicReference<g> implements io.reactivex.rxjava3.disposables.b {
    private static final long serialVersionUID = -7874968252110604360L;
    final /* synthetic */ f this$1;

    public TestScheduler$TestWorker$QueueRemove(f fVar, g gVar) {
        lazySet(gVar);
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
