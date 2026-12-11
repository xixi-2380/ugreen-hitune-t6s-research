package io.reactivex.rxjava3.internal.operators.flowable;

import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
final class FlowableRefCount$RefConnection extends AtomicReference<io.reactivex.rxjava3.disposables.b> implements Runnable, Ob.g {
    private static final long serialVersionUID = -4552101107598366241L;
    boolean connected;
    boolean disconnectedEarly;
    final u parent;
    long subscriberCount;
    io.reactivex.rxjava3.disposables.b timer;

    public FlowableRefCount$RefConnection(u uVar) {
    }

    @Override // java.lang.Runnable
    public void run() {
        throw null;
    }

    @Override // Ob.g
    public void accept(io.reactivex.rxjava3.disposables.b bVar) {
        DisposableHelper.replace(this, bVar);
        throw null;
    }
}
