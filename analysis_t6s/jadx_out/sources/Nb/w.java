package Nb;

import io.reactivex.rxjava3.internal.disposables.EmptyDisposable;
import io.reactivex.rxjava3.internal.disposables.SequentialDisposable;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class w implements io.reactivex.rxjava3.disposables.b {
    public io.reactivex.rxjava3.disposables.b a(Runnable runnable) {
        return b(runnable, 0L, TimeUnit.NANOSECONDS);
    }

    public abstract io.reactivex.rxjava3.disposables.b b(Runnable runnable, long j, TimeUnit timeUnit);

    public final io.reactivex.rxjava3.disposables.b c(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        SequentialDisposable sequentialDisposable = new SequentialDisposable();
        SequentialDisposable sequentialDisposable2 = new SequentialDisposable(sequentialDisposable);
        long nanos = timeUnit.toNanos(j2);
        long jA = x.a(TimeUnit.NANOSECONDS);
        io.reactivex.rxjava3.disposables.b bVarB = b(new v(this, timeUnit.toNanos(j) + jA, runnable, jA, sequentialDisposable2, nanos), j, timeUnit);
        if (bVarB == EmptyDisposable.INSTANCE) {
            return bVarB;
        }
        sequentialDisposable.replace(bVarB);
        return sequentialDisposable2;
    }
}
