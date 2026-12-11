package io.reactivex.rxjava3.internal.schedulers;

import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
final class ExecutorScheduler$ExecutorWorker$BooleanRunnable extends AtomicBoolean implements Runnable, io.reactivex.rxjava3.disposables.b {
    private static final long serialVersionUID = -2421395018820541164L;
    final Runnable actual;

    public ExecutorScheduler$ExecutorWorker$BooleanRunnable(Runnable runnable) {
        this.actual = runnable;
    }

    @Override // io.reactivex.rxjava3.disposables.b
    public void dispose() {
        lazySet(true);
    }

    @Override // io.reactivex.rxjava3.disposables.b
    public boolean isDisposed() {
        return get();
    }

    @Override // java.lang.Runnable
    public void run() {
        if (get()) {
            return;
        }
        try {
            this.actual.run();
            lazySet(true);
        } catch (Throwable th) {
            try {
                com.ugreen.unisdk.h6magic.custom.ota.a.V(th);
                throw th;
            } catch (Throwable th2) {
                lazySet(true);
                throw th2;
            }
        }
    }
}
