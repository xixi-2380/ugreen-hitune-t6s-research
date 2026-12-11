package io.reactivex.rxjava3.internal.schedulers;

import io.reactivex.rxjava3.internal.disposables.EmptyDisposable;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class y extends Nb.x {
    public static final y c = new y();

    @Override // Nb.x
    public final Nb.w b() {
        return new x();
    }

    @Override // Nb.x
    public final io.reactivex.rxjava3.disposables.b c(Runnable runnable) {
        runnable.run();
        return EmptyDisposable.INSTANCE;
    }

    @Override // Nb.x
    public final io.reactivex.rxjava3.disposables.b f(Runnable runnable, long j, TimeUnit timeUnit) {
        try {
            timeUnit.sleep(j);
            runnable.run();
        } catch (InterruptedException e10) {
            Thread.currentThread().interrupt();
            com.ugreen.unisdk.h6magic.custom.ota.a.V(e10);
        }
        return EmptyDisposable.INSTANCE;
    }
}
