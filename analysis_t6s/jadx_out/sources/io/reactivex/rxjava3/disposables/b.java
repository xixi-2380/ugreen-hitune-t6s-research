package io.reactivex.rxjava3.disposables;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public interface b {
    static b d(Runnable runnable) {
        return new RunnableDisposable(runnable);
    }

    static b e(p098h6.b bVar) {
        return new ActionDisposable(bVar);
    }

    void dispose();

    boolean isDisposed();
}
