package io.reactivex.rxjava3.internal.operators.observable;

import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
final class ObservableRefCount$RefConnection extends AtomicReference<io.reactivex.rxjava3.disposables.b> implements Runnable, Ob.g {
    private static final long serialVersionUID = -4552101107598366241L;
    boolean connected;
    boolean disconnectedEarly;
    final U parent;
    long subscriberCount;
    io.reactivex.rxjava3.disposables.b timer;

    public ObservableRefCount$RefConnection(U u3) {
        this.parent = u3;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.parent.v(this);
    }

    @Override // Ob.g
    public void accept(io.reactivex.rxjava3.disposables.b bVar) {
        DisposableHelper.replace(this, bVar);
        synchronized (this.parent) {
            try {
                if (this.disconnectedEarly) {
                    this.parent.f32891a.v();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
